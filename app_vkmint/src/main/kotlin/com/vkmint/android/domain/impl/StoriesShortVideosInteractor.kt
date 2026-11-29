package com.vkmint.android.domain.impl

import com.vkmint.android.api.Fields
import com.vkmint.android.api.interfaces.INetworker
import com.vkmint.android.api.model.AccessIdPair
import com.vkmint.android.api.model.VKApiStory
import com.vkmint.android.api.model.response.StoryBlockResponse
import com.vkmint.android.domain.FetchMode
import com.vkmint.android.domain.interfaces.IOwnersRepository
import com.vkmint.android.domain.interfaces.IStoriesShortVideosInteractor
import com.vkmint.android.domain.mappers.Dto2Model
import com.vkmint.android.domain.mappers.Dto2Model.transform
import com.vkmint.android.domain.mappers.Dto2Model.transformNarrative
import com.vkmint.android.domain.mappers.Dto2Model.transformOwner
import com.vkmint.android.domain.mappers.MapUtil
import com.vkmint.android.model.Narratives
import com.vkmint.android.model.Owner
import com.vkmint.android.model.Story
import com.vkmint.android.model.Video
import com.vkmint.android.nonNullNoEmpty
import com.vkmint.android.requireNonNull
import com.vkmint.android.settings.Settings
import com.vkmint.android.util.Utils
import com.vkmint.android.util.Utils.listEmptyIfNull
import com.vkmint.android.util.VKOwnIds
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flatMapConcat
import kotlinx.coroutines.flow.map

class StoriesShortVideosInteractor(
    private val networker: INetworker,
    private val ownersRepository: IOwnersRepository
) :
    IStoriesShortVideosInteractor {
    override fun getStoriesViewers(
        accountId: Long,
        ownerId: Long,
        storyId: Int,
        count: Int,
        offset: Int
    ): Flow<List<Pair<Owner, Boolean>>> {
        return networker.vkDefault(accountId)
            .stories()
            .getStoriesViewers(
                ownerId,
                storyId,
                offset,
                count
            )
            .map { response ->
                val dtos = listEmptyIfNull(response.ownersWithLikes)
                val owners: MutableList<Pair<Owner, Boolean>> = ArrayList(dtos.size)
                for ((first, second) in dtos) {
                    transformOwner(first)?.let { owners.add(Pair(it, second)) }
                }
                owners
            }
    }

    private fun parseParentStory(story: List<VKApiStory>, dtos: MutableList<VKApiStory>) {
        for (i in story) {
            i.parent_story.requireNonNull {
                dtos.add(it)
            }
        }
    }

    private fun parseStoryBlock(resp: StoryBlockResponse, dtos: MutableList<VKApiStory>) {
        resp.stories.nonNullNoEmpty {
            parseParentStory(it, dtos)
            dtos.addAll(it)
        }
        resp.grouped.nonNullNoEmpty {
            for (i in it) {
                parseStoryBlock(i, dtos)
            }
        }
    }

    override fun getNarratives(
        accountId: Long,
        owner_id: Long,
        offset: Int?,
        count: Int?
    ): Flow<List<Narratives>> {
        return networker.vkDefault(accountId)
            .stories()
            .getNarratives(owner_id, offset, count)
            .map { story ->
                val dtos = listEmptyIfNull(story.items)
                MapUtil.mapAll(dtos) { transformNarrative(it) }
            }
    }

    override fun getStoryById(accountId: Long, stories: List<AccessIdPair>): Flow<List<Story>> {
        return networker.vkDefault(accountId)
            .stories()
            .getStoryById(stories, 1, Fields.FIELDS_BASE_OWNER)
            .flatMapConcat { story ->
                val dtos = listEmptyIfNull(story.items)
                val owners = Dto2Model.transformOwners(story.profiles, story.groups)
                val ownIds = VKOwnIds()
                for (news in dtos) {
                    ownIds.appendStory(news)
                }
                ownersRepository.findBaseOwnersDataAsBundle(
                    accountId,
                    ownIds.all,
                    FetchMode.ANY,
                    owners
                )
                    .map { owners1 ->
                        val storiesDto: MutableList<Story> = ArrayList(dtos.size)
                        for (dto in dtos) {
                            storiesDto.add(Dto2Model.transformStory(dto, owners1))
                        }
                        storiesDto
                    }
            }
    }

    override fun stories_delete(accountId: Long, owner_id: Long, story_id: Int): Flow<Int> {
        return networker.vkDefault(accountId)
            .stories().stories_delete(owner_id, story_id)
    }

    override fun getStories(accountId: Long, owner_id: Long?): Flow<List<Story>> {
        return networker.vkDefault(accountId)
            .stories()
            .getStories(owner_id, 1, Fields.FIELDS_BASE_OWNER)
            .flatMapConcat { story ->
                val dtos_multy = listEmptyIfNull(story.items)
                val dtos: MutableList<VKApiStory> = ArrayList()
                for (itst in dtos_multy) {
                    parseStoryBlock(itst, dtos)
                }
                val owners = Dto2Model.transformOwners(story.profiles, story.groups)
                val ownIds = VKOwnIds()
                for (news in dtos) {
                    ownIds.appendStory(news)
                }
                ownersRepository.findBaseOwnersDataAsBundle(
                    accountId,
                    ownIds.all,
                    FetchMode.ANY,
                    owners
                )
                    .map { owners1 ->
                        val blockAds = Settings.get().main().isAd_block_story_news
                        val stories: MutableList<Story> = ArrayList()
                        for (dto in dtos) {
                            if (dto.is_ads && blockAds) {
                                continue
                            }
                            stories.add(Dto2Model.transformStory(dto, owners1))
                        }
                        stories
                    }
            }
    }

    override fun searchStories(
        accountId: Long,
        q: String?,
        mentioned_id: Long?
    ): Flow<List<Story>> {
        return networker.vkDefault(accountId)
            .stories()
            .searchStories(q, mentioned_id, 1000, 1, Fields.FIELDS_BASE_OWNER)
            .flatMapConcat { story ->
                val dtos_multy = listEmptyIfNull(story.items)
                val dtos: MutableList<VKApiStory> = ArrayList()
                for (itst in dtos_multy) {
                    parseStoryBlock(itst, dtos)
                }
                val owners = Dto2Model.transformOwners(story.profiles, story.groups)
                val ownIds = VKOwnIds()
                for (news in dtos) {
                    ownIds.appendStory(news)
                }
                ownersRepository.findBaseOwnersDataAsBundle(
                    accountId,
                    ownIds.all,
                    FetchMode.ANY,
                    owners
                )
                    .map { owners1 ->
                        val stories: MutableList<Story> = ArrayList(dtos.size)
                        for (dto in dtos) {
                            stories.add(Dto2Model.transformStory(dto, owners1))
                        }
                        stories
                    }
            }
    }

    override fun getShortVideos(
        accountId: Long,
        ownerId: Long?,
        startFrom: String?,
        count: Int?
    ): Flow<Pair<List<Video>, String?>> {
        return networker.vkDefault(accountId)
            .stories()
            .getShortVideos(ownerId, startFrom, count, 1, Fields.FIELDS_BASE_OWNER)
            .map { response ->
                val nextFrom = response.nextFrom
                val videos = listEmptyIfNull(response.items)
                val dbos: MutableList<Video> = ArrayList(videos.size)
                for (i in videos) {
                    dbos.add(
                        transform(i).setOptionalOwner(
                            transformOwner(
                                Utils.ownerOfApiOwner(
                                    response.profiles,
                                    response.groups,
                                    i.owner_id
                                )
                            )
                        )
                    )
                }
                Pair(dbos, nextFrom)
            }
    }

    override fun subscribe(accountId: Long, owner_id: Long): Flow<Int> {
        return networker.vkDefault(accountId)
            .stories()
            .subscribe(owner_id)
    }

    override fun unsubscribe(accountId: Long, owner_id: Long): Flow<Int> {
        return networker.vkDefault(accountId)
            .stories()
            .unsubscribe(owner_id)
    }
}
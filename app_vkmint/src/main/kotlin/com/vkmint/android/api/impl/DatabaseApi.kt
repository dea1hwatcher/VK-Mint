package com.vkmint.android.api.impl

import com.vkmint.android.api.TokenType
import com.vkmint.android.api.interfaces.IDatabaseApi
import com.vkmint.android.api.interfaces.providers.IServiceProvider
import com.vkmint.android.api.model.Items
import com.vkmint.android.api.model.VKApiCity
import com.vkmint.android.api.model.VKApiCountry
import com.vkmint.android.api.model.database.ChairDto
import com.vkmint.android.api.model.database.FacultyDto
import com.vkmint.android.api.model.database.SchoolClazzDto
import com.vkmint.android.api.model.database.SchoolDto
import com.vkmint.android.api.model.database.UniversityDto
import com.vkmint.android.api.services.IDatabaseService
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flatMapConcat
import kotlinx.coroutines.flow.map

internal class DatabaseApi(accountId: Long, provider: IServiceProvider) :
    AbsApi(accountId, provider), IDatabaseApi {
    override fun getCitiesById(cityIds: Collection<Int>): Flow<List<VKApiCity>> {
        return provideService(IDatabaseService(), TokenType.USER)
            .flatMapConcat { s ->
                s.getCitiesById(join(cityIds, ",") { it.toString() })
                    .map(extractResponseWithErrorHandling())
            }
    }

    override fun getCountries(
        needAll: Boolean?,
        code: String?,
        offset: Int?,
        count: Int?
    ): Flow<Items<VKApiCountry>> {
        return provideService(IDatabaseService(), TokenType.USER)
            .flatMapConcat {
                it.getCountries(integerFromBoolean(needAll), code, offset, count)
                    .map(extractResponseWithErrorHandling())
            }
    }

    override fun getSchoolClasses(countryId: Int?): Flow<List<SchoolClazzDto>> {
        return provideService(IDatabaseService(), TokenType.USER)
            .flatMapConcat {
                it.getSchoolClasses(countryId)
                    .map(extractResponseWithErrorHandling())
            }
    }

    override fun getChairs(facultyId: Int, offset: Int?, count: Int?): Flow<Items<ChairDto>> {
        return provideService(IDatabaseService(), TokenType.USER)
            .flatMapConcat {
                it.getChairs(facultyId, offset, count)
                    .map(extractResponseWithErrorHandling())
            }
    }

    override fun getFaculties(
        universityId: Int,
        offset: Int?,
        count: Int?
    ): Flow<Items<FacultyDto>> {
        return provideService(IDatabaseService(), TokenType.USER)
            .flatMapConcat {
                it.getFaculties(universityId, offset, count)
                    .map(extractResponseWithErrorHandling())
            }
    }

    override fun getUniversities(
        query: String?,
        countryId: Int?,
        cityId: Int?,
        offset: Int?,
        count: Int?
    ): Flow<Items<UniversityDto>> {
        return provideService(IDatabaseService(), TokenType.USER)
            .flatMapConcat {
                it.getUniversities(query, countryId, cityId, offset, count)
                    .map(extractResponseWithErrorHandling())
            }
    }

    override fun getSchools(
        query: String?,
        cityId: Int,
        offset: Int?,
        count: Int?
    ): Flow<Items<SchoolDto>> {
        return provideService(IDatabaseService(), TokenType.USER)
            .flatMapConcat {
                it.getSchools(query, cityId, offset, count)
                    .map(extractResponseWithErrorHandling())
            }
    }

    override fun getCities(
        countryId: Int,
        regionId: Int?,
        query: String?,
        needAll: Boolean?,
        offset: Int?,
        count: Int?
    ): Flow<Items<VKApiCity>> {
        return provideService(IDatabaseService(), TokenType.USER)
            .flatMapConcat {
                it.getCities(
                    countryId,
                    regionId,
                    query,
                    integerFromBoolean(needAll),
                    offset,
                    count
                )
                    .map(extractResponseWithErrorHandling())
            }
    }
}
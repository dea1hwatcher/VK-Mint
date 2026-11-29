package com.vkmint.android.api.interfaces

import androidx.annotation.CheckResult
import com.vkmint.android.api.model.Items
import com.vkmint.android.api.model.VKApiCity
import com.vkmint.android.api.model.VKApiCountry
import com.vkmint.android.api.model.database.ChairDto
import com.vkmint.android.api.model.database.FacultyDto
import com.vkmint.android.api.model.database.SchoolClazzDto
import com.vkmint.android.api.model.database.SchoolDto
import com.vkmint.android.api.model.database.UniversityDto
import kotlinx.coroutines.flow.Flow

interface IDatabaseApi {
    @CheckResult
    fun getCitiesById(cityIds: Collection<Int>): Flow<List<VKApiCity>>

    @CheckResult
    fun getCountries(
        needAll: Boolean?,
        code: String?,
        offset: Int?,
        count: Int?
    ): Flow<Items<VKApiCountry>>

    @CheckResult
    fun getSchoolClasses(countryId: Int?): Flow<List<SchoolClazzDto>>

    @CheckResult
    fun getChairs(facultyId: Int, offset: Int?, count: Int?): Flow<Items<ChairDto>>

    @CheckResult
    fun getFaculties(universityId: Int, offset: Int?, count: Int?): Flow<Items<FacultyDto>>

    @CheckResult
    fun getUniversities(
        query: String?, countryId: Int?, cityId: Int?,
        offset: Int?, count: Int?
    ): Flow<Items<UniversityDto>>

    @CheckResult
    fun getSchools(
        query: String?,
        cityId: Int,
        offset: Int?,
        count: Int?
    ): Flow<Items<SchoolDto>>

    @CheckResult
    fun getCities(
        countryId: Int,
        regionId: Int?,
        query: String?,
        needAll: Boolean?,
        offset: Int?,
        count: Int?
    ): Flow<Items<VKApiCity>>
}
package com.thousandcourses2.feature.courses.domain.repository

import com.thousandcourses2.core.model.Course
import com.thousandcourses2.core.model.api.response.CoursesResponse
import kotlinx.coroutines.flow.Flow

interface CoursesRepository {

    fun getCourses(): Flow<CoursesResponse>

    suspend fun insertCourseToFavorites(courseForInsert: Course)

    suspend fun deleteCourseFromFavorites(courseForDelete: Course)

}
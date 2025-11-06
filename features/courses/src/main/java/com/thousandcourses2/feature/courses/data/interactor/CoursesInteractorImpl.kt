package com.thousandcourses2.feature.courses.data.interactor

import com.thousandcourses2.core.model.Course
import com.thousandcourses2.core.model.api.response.CoursesResponse
import com.thousandcourses2.feature.courses.domain.interactor.CoursesInteractor
import com.thousandcourses2.feature.courses.domain.repository.CoursesRepository
import kotlinx.coroutines.flow.Flow

class CoursesInteractorImpl(
    private val coursesRepository: CoursesRepository
) : CoursesInteractor {

    override fun getCourses(): Flow<CoursesResponse> {
        return coursesRepository.getCourses()
    }

    override suspend fun insertCourseToFavorites(courseForInsert: Course) {
        coursesRepository.insertCourseToFavorites(courseForInsert)
    }

    override suspend fun deleteCourseFromFavorites(courseForDelete: Course) {
        coursesRepository.deleteCourseFromFavorites(courseForDelete)
    }

}
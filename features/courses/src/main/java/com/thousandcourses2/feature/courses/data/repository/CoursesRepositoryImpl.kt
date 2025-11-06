package com.thousandcourses2.feature.courses.data.repository

import com.thousandcourses2.core.database.dao.FavoriteCoursesDao
import com.thousandcourses2.core.database.extensions.toRoomEntity
import com.thousandcourses2.core.model.Course
import com.thousandcourses2.core.model.api.request.CoursesRequest
import com.thousandcourses2.core.model.api.response.CoursesResponse
import com.thousandcourses2.core.model.mapper.CourseMapper
import com.thousandcourses2.core.network.client.NetworkClient
import com.thousandcourses2.core.network.client.RetrofitNetworkClient
import com.thousandcourses2.feature.courses.domain.repository.CoursesRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

class CoursesRepositoryImpl(
    private val networkClient: NetworkClient,
    private val favoriteCoursesDao: FavoriteCoursesDao,
    private val courseMapper: CourseMapper
) : CoursesRepository {

    override fun getCourses(): Flow<CoursesResponse> {
        return flow {
            val response = networkClient.doRequest(CoursesRequest())
            val userFavoriteCoursesIds =
                favoriteCoursesDao.getFavoriteCoursesList().map { it.id }.toSet()

            when (response.code) {
                RetrofitNetworkClient.HTTP_OK_CODE -> {
                    with(response as CoursesResponse) {
                        val changedResponse = CoursesResponse(
                            response.courses.map { courseByServer ->
                                if (userFavoriteCoursesIds.contains(courseByServer.id)) {
                                    courseByServer.copy(hasLike = true)
                                } else {
                                    courseByServer.copy(hasLike = false)
                                }
                            }
                        )
                        emit(changedResponse)
                    }
                }
            }
        }
    }

    override suspend fun insertCourseToFavorites(courseForInsert: Course) {
        favoriteCoursesDao.insertFavoriteCourse(courseMapper.toEntity(courseForInsert).toRoomEntity())
    }

    override suspend fun deleteCourseFromFavorites(courseForDelete: Course) {
        favoriteCoursesDao.deleteCourseFromFavorites(courseForDelete.id)
    }

}
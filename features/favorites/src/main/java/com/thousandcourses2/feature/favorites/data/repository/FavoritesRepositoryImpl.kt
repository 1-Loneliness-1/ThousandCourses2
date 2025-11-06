package com.thousandcourses2.feature.favorites.data.repository

import android.database.sqlite.SQLiteException
import com.thousandcourses2.core.database.dao.FavoriteCoursesDao
import com.thousandcourses2.core.database.extensions.toDomainEntity
import com.thousandcourses2.core.model.Course
import com.thousandcourses2.core.model.mapper.CourseMapper
import com.thousandcourses2.feature.favorites.domain.repository.FavoritesRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

class FavoritesRepositoryImpl(
    private val favoriteCoursesDao: FavoriteCoursesDao,
    private val courseMapper: CourseMapper
) : FavoritesRepository {

    override fun getFavoriteCourses(): Flow<List<Course>?> {
        return flow {
            try {
                val foundedFavoriteCourses =
                    favoriteCoursesDao.getFavoriteCoursesList()
                        .map { favoriteCourse ->
                            courseMapper.toDomain(favoriteCourse.toDomainEntity())
                        }
                emit(foundedFavoriteCourses)
            } catch (_: SQLiteException) {
                emit(null)
            }
        }
    }

    override suspend fun deleteCourseFromFavorites(courseForDelete: Course) {
        favoriteCoursesDao.deleteCourseFromFavorites(courseForDelete.id)
    }

}
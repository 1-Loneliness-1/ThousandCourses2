package com.thousandcourses2.feature.favorites.domain.repository

import com.thousandcourses2.core.model.Course
import kotlinx.coroutines.flow.Flow

interface FavoritesRepository {

    fun getFavoriteCourses(): Flow<List<Course>?>

    suspend fun deleteCourseFromFavorites(courseForDelete: Course)

}
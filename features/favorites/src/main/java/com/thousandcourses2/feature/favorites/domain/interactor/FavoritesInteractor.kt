package com.thousandcourses2.feature.favorites.domain.interactor

import com.thousandcourses2.core.model.Course
import kotlinx.coroutines.flow.Flow

interface FavoritesInteractor {

    suspend fun deleteCourseFromFavorites(courseForDelete: Course)

    fun getFavoriteCourses(): Flow<List<Course>?>

}
package com.thousandcourses2.feature.favorites.data.interactor

import com.thousandcourses2.core.model.Course
import com.thousandcourses2.feature.favorites.domain.interactor.FavoritesInteractor
import com.thousandcourses2.feature.favorites.domain.repository.FavoritesRepository
import kotlinx.coroutines.flow.Flow

class FavoritesInteractorImpl(
    private val favoritesRepository: FavoritesRepository
) : FavoritesInteractor {

    override suspend fun deleteCourseFromFavorites(courseForDelete: Course) {
        favoritesRepository.deleteCourseFromFavorites(courseForDelete)
    }

    override fun getFavoriteCourses(): Flow<List<Course>?> {
        return favoritesRepository.getFavoriteCourses()
    }

}
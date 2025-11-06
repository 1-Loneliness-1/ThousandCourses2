package com.thousandcourses2.feature.favorites.ui.list

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.thousandcourses2.core.model.Course
import com.thousandcourses2.core.model.state.favorites.FavoritesScreenState
import com.thousandcourses2.feature.favorites.domain.interactor.FavoritesInteractor
import kotlinx.coroutines.launch

class FavoritesViewModel(
    private val favoritesInteractor: FavoritesInteractor
) : ViewModel() {

    private val favoritesScreenStateLiveData = MutableLiveData<FavoritesScreenState>()
    fun getFavoritesScreenStateLiveData(): LiveData<FavoritesScreenState> =
        favoritesScreenStateLiveData

    fun getFavoriteCourses() {
        viewModelScope.launch {
            favoritesInteractor.getFavoriteCourses().collect { listOfFavoriteCourses ->
                if (listOfFavoriteCourses == null) {
                    favoritesScreenStateLiveData.postValue(FavoritesScreenState.Content(emptyList()))
                } else {
                    favoritesScreenStateLiveData.postValue(
                        FavoritesScreenState.Content(
                            listOfFavoriteCourses
                        )
                    )
                }
            }
        }
    }

    fun deleteCourseFromFavorite(courseForDelete: Course) {
        viewModelScope.launch {
            favoritesInteractor.deleteCourseFromFavorites(courseForDelete)
        }
    }

}
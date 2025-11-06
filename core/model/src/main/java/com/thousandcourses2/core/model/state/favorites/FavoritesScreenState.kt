package com.thousandcourses2.core.model.state.favorites

import com.thousandcourses2.core.model.Course

sealed class FavoritesScreenState {

    data class Content(val favoriteCourses: List<Course>) : FavoritesScreenState()

}
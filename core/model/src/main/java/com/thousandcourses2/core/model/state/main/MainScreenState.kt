package com.thousandcourses2.core.model.state.main

import com.thousandcourses2.core.model.Course

sealed class MainScreenState {

    data class Content(val foundedCourses: List<Course>) : MainScreenState()

}
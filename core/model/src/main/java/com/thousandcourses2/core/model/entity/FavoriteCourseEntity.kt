package com.thousandcourses2.core.model.entity

data class FavoriteCourseEntity(
    val id: String,
    val title: String,
    val text: String,
    val price: String,
    val rate: Float,
    val startDate: String,
    val hasLike: Boolean,
    val publishDate: String
)
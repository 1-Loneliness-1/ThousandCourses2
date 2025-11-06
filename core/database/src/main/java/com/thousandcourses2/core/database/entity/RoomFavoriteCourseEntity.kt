package com.thousandcourses2.core.database.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "favorite_courses_table")
data class RoomFavoriteCourseEntity(
    @PrimaryKey val id: String,
    val title: String,
    val text: String,
    val price: String,
    val rate: Float,
    @ColumnInfo(name = "start_date") val startDate: String,
    @ColumnInfo(name = "has_like") val hasLike: Boolean,
    @ColumnInfo(name = "publish_date") val publishDate: String
)
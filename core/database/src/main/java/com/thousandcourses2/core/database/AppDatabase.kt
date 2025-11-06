package com.thousandcourses2.core.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.thousandcourses2.core.database.dao.FavoriteCoursesDao
import com.thousandcourses2.core.database.entity.RoomFavoriteCourseEntity

@Database(version = 1, entities = [RoomFavoriteCourseEntity::class])
abstract class AppDatabase : RoomDatabase() {

    abstract fun favoriteCoursesDao(): FavoriteCoursesDao

}
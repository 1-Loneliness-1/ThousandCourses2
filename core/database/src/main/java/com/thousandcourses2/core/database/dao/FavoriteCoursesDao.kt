package com.thousandcourses2.core.database.dao

import androidx.room.*
import com.thousandcourses2.core.database.entity.RoomFavoriteCourseEntity

@Dao
interface FavoriteCoursesDao {

    @Insert(RoomFavoriteCourseEntity::class, OnConflictStrategy.REPLACE)
    suspend fun insertFavoriteCourse(course: RoomFavoriteCourseEntity)

    @Query("DELETE FROM favorite_courses_table WHERE id = :id")
    suspend fun deleteCourseFromFavorites(id: String)

    @Query("SELECT * FROM favorite_courses_table")
    suspend fun getFavoriteCoursesList(): List<RoomFavoriteCourseEntity>

}
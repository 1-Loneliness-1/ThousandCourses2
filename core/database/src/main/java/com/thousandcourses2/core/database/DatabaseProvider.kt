package com.thousandcourses2.core.database

import android.content.Context
import androidx.room.Room

object DatabaseProvider {

    fun createDatabase(context: Context): AppDatabase {
        return Room.databaseBuilder(context.applicationContext, AppDatabase::class.java, "database.db")
            .fallbackToDestructiveMigration(true)
            .build()
    }

}
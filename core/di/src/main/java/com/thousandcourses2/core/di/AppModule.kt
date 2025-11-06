package com.thousandcourses2.core.di

import com.thousandcourses2.core.database.AppDatabase
import com.thousandcourses2.core.database.DatabaseProvider
import com.thousandcourses2.core.database.dao.FavoriteCoursesDao
import org.koin.android.ext.koin.androidContext
import org.koin.dsl.module

val appModule = module {

    single<AppDatabase> {
        DatabaseProvider.createDatabase(androidContext())
    }

    single<FavoriteCoursesDao> { get<AppDatabase>().favoriteCoursesDao() }

}
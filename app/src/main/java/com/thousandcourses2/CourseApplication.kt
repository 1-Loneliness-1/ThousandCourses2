package com.thousandcourses2

import android.app.Application
import com.thousandcourses2.core.di.appModule
import com.thousandcourses2.core.di.dataModule
import com.thousandcourses2.core.di.mappersModule
import com.thousandcourses2.di.navigationModule
import com.thousandcourses2.feature.auth.ui.login.di.authModule
import com.thousandcourses2.feature.courses.di.coursesModule
import com.thousandcourses2.feature.favorites.di.favoritesModule
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin

class CourseApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        startKoin {
            androidContext(this@CourseApplication)
            modules(appModule, dataModule, coursesModule, favoritesModule, authModule,
                mappersModule, navigationModule
            )
        }
    }
}
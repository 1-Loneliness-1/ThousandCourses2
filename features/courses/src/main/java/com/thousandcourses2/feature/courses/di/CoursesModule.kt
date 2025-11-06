package com.thousandcourses2.feature.courses.di

import com.thousandcourses2.feature.courses.data.interactor.CoursesInteractorImpl
import com.thousandcourses2.feature.courses.data.repository.CoursesRepositoryImpl
import com.thousandcourses2.feature.courses.domain.interactor.CoursesInteractor
import com.thousandcourses2.feature.courses.domain.repository.CoursesRepository
import com.thousandcourses2.feature.courses.ui.list.CoursesViewModel
import org.koin.androidx.viewmodel.dsl.viewModelOf
import org.koin.dsl.module

val coursesModule = module {

    viewModelOf(::CoursesViewModel)

    factory<CoursesInteractor> {
        CoursesInteractorImpl(get())
    }

    factory<CoursesRepository> {
        CoursesRepositoryImpl(get(), get(), get())
    }

}
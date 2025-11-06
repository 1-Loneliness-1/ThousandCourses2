package com.thousandcourses2.feature.favorites.di

import com.thousandcourses2.feature.favorites.data.interactor.FavoritesInteractorImpl
import com.thousandcourses2.feature.favorites.data.repository.FavoritesRepositoryImpl
import com.thousandcourses2.feature.favorites.domain.interactor.FavoritesInteractor
import com.thousandcourses2.feature.favorites.domain.repository.FavoritesRepository
import com.thousandcourses2.feature.favorites.ui.list.FavoritesViewModel
import org.koin.androidx.viewmodel.dsl.viewModelOf
import org.koin.dsl.module

val favoritesModule = module {

    viewModelOf(::FavoritesViewModel)

    factory<FavoritesInteractor> {
        FavoritesInteractorImpl(get())
    }

    factory<FavoritesRepository> {
        FavoritesRepositoryImpl(get(), get())
    }

}
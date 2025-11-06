package com.thousandcourses2.feature.auth.ui.login.di

import com.thousandcourses2.feature.auth.ui.login.LoginViewModel
import org.koin.androidx.viewmodel.dsl.viewModelOf
import org.koin.dsl.module

val authModule = module {

    viewModelOf(::LoginViewModel)

}
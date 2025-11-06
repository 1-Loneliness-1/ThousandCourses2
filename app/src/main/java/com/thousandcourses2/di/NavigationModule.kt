package com.thousandcourses2.di

import androidx.navigation.NavController
import com.thousandcourses2.core.navigation.LoginNavigator
import com.thousandcourses2.navigation.LoginNavigatorImpl
import org.koin.dsl.module

val navigationModule = module {

    factory { (navController: NavController) ->
        LoginNavigatorImpl(navController) as LoginNavigator
    }

}
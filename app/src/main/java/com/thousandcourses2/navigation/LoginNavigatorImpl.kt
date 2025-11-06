package com.thousandcourses2.navigation

import androidx.navigation.NavController
import com.thousandcourses2.R
import com.thousandcourses2.core.navigation.LoginNavigator

class LoginNavigatorImpl(
    private val navController: NavController
) : LoginNavigator {

    override fun openDashboard() {
        navController.navigate(R.id.action_loginFragment_to_coursesFragment)
    }
}
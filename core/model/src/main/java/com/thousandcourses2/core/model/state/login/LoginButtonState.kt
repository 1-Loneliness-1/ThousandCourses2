package com.thousandcourses2.core.model.state.login

sealed interface LoginButtonState {

    data object AuthFailed : LoginButtonState

    data object AuthSuccess : LoginButtonState

}
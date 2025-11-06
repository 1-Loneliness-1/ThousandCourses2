package com.thousandcourses2.feature.auth.ui.login

import android.util.Patterns
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.thousandcourses2.core.model.state.login.LoginButtonState

class LoginViewModel : ViewModel() {

    private val loginButtonStateLiveData = MutableLiveData<LoginButtonState>()
    fun getLoginButtonStateLiveData(): LiveData<LoginButtonState> = loginButtonStateLiveData

    fun updateStateOfLoginButton(email: String, password: String) {
        loginButtonStateLiveData.postValue(
            if (Patterns.EMAIL_ADDRESS.matcher(email)
                    .matches() && password.isNotBlank() && password.isNotEmpty()
            ) {
                LoginButtonState.AuthSuccess
            } else {
                LoginButtonState.AuthFailed
            }
        )
    }

}
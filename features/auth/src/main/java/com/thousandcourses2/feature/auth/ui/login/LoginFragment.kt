package com.thousandcourses2.feature.auth.ui.login

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.core.widget.addTextChangedListener
import androidx.fragment.app.Fragment
import com.thousandcourses2.core.model.state.login.LoginButtonState
import org.koin.androidx.viewmodel.ext.android.viewModel
import androidx.core.net.toUri
import androidx.navigation.fragment.findNavController
import com.thousandcourses2.core.navigation.LoginNavigator
import com.thousandcourses2.feature.auth.databinding.FragmentLoginBinding
import org.koin.android.ext.android.inject
import org.koin.core.parameter.parametersOf

class LoginFragment : Fragment() {

    private var _binding: FragmentLoginBinding? = null
    private val loginNavigator: LoginNavigator by inject { parametersOf(findNavController()) }
    private val binding get() = _binding!!
    private val viewModel: LoginViewModel by viewModel()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = FragmentLoginBinding.inflate(inflater, container, false)
        return _binding?.root
    }

    override fun onViewCreated(
        view: View,
        savedInstanceState: Bundle?
    ) {
        super.onViewCreated(view, savedInstanceState)

        val emailEditText = binding.etLoginEmail
        val passwordEditText = binding.etLoginPassword
        val loginButton = binding.bLogin
        val openVkButton = binding.ibVkAuth
        val openOkButton = binding.ibOkAuth

        viewModel.getLoginButtonStateLiveData().observe(viewLifecycleOwner) { loginButtonState ->
            loginButton.isEnabled = loginButtonState is LoginButtonState.AuthSuccess
        }

        emailEditText.filters = arrayOf(LatinInputFilter())
        emailEditText.addTextChangedListener { s ->
            viewModel.updateStateOfLoginButton(s.toString(), passwordEditText.text.toString())
        }

        passwordEditText.addTextChangedListener { s ->
            viewModel.updateStateOfLoginButton(emailEditText.text.toString(), s.toString())
        }

        loginButton.setOnClickListener {
            loginNavigator.openDashboard()
        }

        openVkButton.setOnClickListener {
            openUrlInBrowser(URL_OF_VK)
        }

        openOkButton.setOnClickListener {
            openUrlInBrowser(URL_OF_OK)
        }

    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    private fun openUrlInBrowser(url: String) {
        try {
            val intent = Intent(Intent.ACTION_VIEW, url.toUri())
            startActivity(intent)
        } catch (_: Exception) {
            Toast.makeText(requireContext(), "Ошибка при открытии ссылки", Toast.LENGTH_SHORT)
                .show()
        }
    }

    companion object {
        private const val URL_OF_VK = "https://vk.com"
        private const val URL_OF_OK = "https://ok.ru"
    }

}
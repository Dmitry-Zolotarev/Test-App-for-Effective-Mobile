package com.example.testtask.feature.auth.presentation

import android.content.Intent
import android.net.Uri
import android.view.View
import androidx.lifecycle.lifecycleScope
import com.example.testtask.core.base.BaseFragment
import com.example.testtask.core.navigation.Navigator
import com.example.testtask.feature.auth.R
import com.example.testtask.feature.auth.databinding.FragmentLoginBinding
import kotlinx.coroutines.launch
import org.koin.androidx.viewmodel.ext.android.viewModel

class LoginFragment : BaseFragment<FragmentLoginBinding>(R.layout.fragment_login) {

    private val viewModel: LoginViewModel by viewModel()

    override fun createBinding(view: View): FragmentLoginBinding {
        return FragmentLoginBinding.bind(view)
    }

    override fun onInitViews() {
        binding.btnLogin.setOnClickListener {
            val email = binding.etEmail.text.toString()
            val pass = binding.etPassword.text.toString()
            
            if (pass.length < 8) {
                binding.etPassword.error = getString(R.string.error_password_short)
            } else {
                viewModel.login(email, pass)
            }
        }

        binding.btnVk.setOnClickListener {
            openUrl("https://vk.com/")
        }

        binding.btnOk.setOnClickListener {
            openUrl("https://ok.ru/")
        }
    }

    private fun openUrl(url: String) {
        val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
        startActivity(intent)
    }

    override fun onInitObservers() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.loginSuccess.collect {
                (activity as? Navigator)?.navigateToMain()
            }
        }
    }
}

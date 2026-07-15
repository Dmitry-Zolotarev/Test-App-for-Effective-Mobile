package com.example.testtask.feature.courses.presentation

import android.view.View
import androidx.lifecycle.lifecycleScope
import com.example.testtask.core.base.BaseFragment
import com.example.testtask.core.navigation.Navigator
import com.example.testtask.feature.courses.R
import com.example.testtask.feature.courses.databinding.FragmentProfileBinding
import kotlinx.coroutines.launch
import org.koin.androidx.viewmodel.ext.android.viewModel

class ProfileFragment : BaseFragment<FragmentProfileBinding>(R.layout.fragment_profile) {

    private val viewModel: ProfileViewModel by viewModel()

    override fun createBinding(view: View): FragmentProfileBinding {
        return FragmentProfileBinding.bind(view)
    }

    override fun onInitViews() {
        binding.btnLogout.setOnClickListener {
            (activity as? Navigator)?.logout()
        }
    }

    override fun onInitObservers() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.userEmail.collect { email ->
                binding.tvUserName.text = email ?: "Гость"
            }
        }
    }
}

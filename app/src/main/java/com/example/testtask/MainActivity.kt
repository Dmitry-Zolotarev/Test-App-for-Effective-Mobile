package com.example.testtask

import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.testtask.core.navigation.Navigator
import com.example.testtask.databinding.ActivityMainBinding
import com.example.testtask.feature.auth.presentation.LoginFragment
import com.example.testtask.feature.courses.presentation.CourseListFragment
import com.example.testtask.feature.courses.presentation.FavoritesFragment
import com.example.testtask.feature.courses.presentation.ProfileFragment

class MainActivity : AppCompatActivity(), Navigator {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { _, insets ->
            val isKeyboardVisible = insets.isVisible(WindowInsetsCompat.Type.ime())
            binding.bottomNavigation.visibility = if (isKeyboardVisible) View.GONE else View.VISIBLE
            insets
        }

        if (savedInstanceState == null) {
            showLogin()
        }

        binding.bottomNavigation.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_home -> {
                    supportFragmentManager.beginTransaction()
                        .replace(R.id.nav_host_fragment, CourseListFragment())
                        .commit()
                    true
                }
                R.id.nav_favorites -> {
                    supportFragmentManager.beginTransaction()
                        .replace(R.id.nav_host_fragment, FavoritesFragment())
                        .commit()
                    true
                }
                R.id.nav_profile -> {
                    supportFragmentManager.beginTransaction()
                        .replace(R.id.nav_host_fragment, ProfileFragment())
                        .commit()
                    true
                }
                else -> false
            }
        }
    }

    private fun showLogin() {
        binding.bottomNavigation.visibility = View.GONE
        supportFragmentManager.beginTransaction()
            .replace(R.id.nav_host_fragment, LoginFragment())
            .commit()
    }

    fun showMain() {
        binding.bottomNavigation.visibility = View.VISIBLE
        supportFragmentManager.beginTransaction()
            .replace(R.id.nav_host_fragment, CourseListFragment())
            .commit()
    }

    override fun navigateToMain() {
        showMain()
    }

    override fun logout() {
        showLogin()
    }
}

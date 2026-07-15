package com.example.testtask.feature.courses.di

import com.example.testtask.feature.courses.presentation.CourseListViewModel
import com.example.testtask.feature.courses.presentation.FavoritesViewModel
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.dsl.module

val coursesModule = module {
    viewModel { CourseListViewModel(get()) }
    viewModel { FavoritesViewModel(get()) }
    viewModel { com.example.testtask.feature.courses.presentation.ProfileViewModel(get()) }
}

package com.example.testtask.domain.repository

import com.example.testtask.domain.model.Course
import kotlinx.coroutines.flow.Flow

interface CourseRepository {
    fun getCourses(): Flow<List<Course>>
    suspend fun toggleFavorite(courseId: Int)
    fun getFavorites(): Flow<List<Course>>
}

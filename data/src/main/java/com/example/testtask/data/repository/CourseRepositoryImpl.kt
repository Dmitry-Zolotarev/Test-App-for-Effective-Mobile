package com.example.testtask.data.repository

import com.example.testtask.data.remote.CourseApi
import com.example.testtask.domain.model.Course
import com.example.testtask.domain.repository.CourseRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map

class CourseRepositoryImpl(
    private val api: CourseApi
) : CourseRepository {

    private val favoriteIds = MutableStateFlow<Set<Int>>(emptySet())
    private val coursesCache = MutableStateFlow<List<Course>>(emptyList())

    override fun getCourses(): Flow<List<Course>> = combine(
        flow {
            if (coursesCache.value.isEmpty()) {
                val url = "https://drive.google.com/uc?export=download&id=15arTK7XT2b7Yv4BJsmDctA4Hg-BbS8-q"
                val response = api.getCourses(url)
                val mapped = response.courses.map { dto ->
                    Course(
                        id = dto.id,
                        title = dto.title,
                        text = dto.text,
                        price = dto.price,
                        rate = dto.rate,
                        startDate = dto.startDate,
                        hasLike = false, // Force false by default as requested
                        publishDate = dto.publishDate
                    )
                }
                coursesCache.value = mapped
            }
            emit(coursesCache.value)
        },
        favoriteIds
    ) { courses, favorites ->
        courses.map { it.copy(hasLike = favorites.contains(it.id)) }
    }

    override suspend fun toggleFavorite(courseId: Int) {
        val current = favoriteIds.value
        if (current.contains(courseId)) {
            favoriteIds.value = current - courseId
        } else {
            favoriteIds.value = current + courseId
        }
    }

    override fun getFavorites(): Flow<List<Course>> {
        return getCourses().map { list -> list.filter { it.hasLike } }
    }
}

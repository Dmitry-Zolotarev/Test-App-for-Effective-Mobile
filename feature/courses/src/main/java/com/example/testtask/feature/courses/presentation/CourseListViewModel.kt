package com.example.testtask.feature.courses.presentation

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.testtask.domain.model.Course
import com.example.testtask.domain.repository.CourseRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class CourseListViewModel(
    private val repository: CourseRepository
) : ViewModel() {

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    private val _isSortedDesc = MutableStateFlow(false)
    val isSortedDesc: StateFlow<Boolean> = _isSortedDesc.asStateFlow()

    val courses: StateFlow<List<Course>> = combine(
        repository.getCourses(),
        _searchQuery,
        _isSortedDesc
    ) { list, query, sorted ->
        var filtered = if (query.isEmpty()) {
            list
        } else {
            list.filter { it.title.contains(query, ignoreCase = true) || it.text.contains(query, ignoreCase = true) }
        }
        
        if (sorted) {
            filtered = filtered.sortedByDescending { it.publishDate }
        }
        filtered
    }.stateIn(viewModelScope, SharingStarted.Lazily, emptyList())

    fun onSearchQueryChanged(query: String) {
        _searchQuery.value = query
    }

    fun toggleSort() {
        _isSortedDesc.value = !_isSortedDesc.value
    }

    fun toggleFavorite(course: Course) {
        viewModelScope.launch {
            repository.toggleFavorite(course.id)
        }
    }
}

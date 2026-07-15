package com.example.testtask.data.remote

import retrofit2.http.GET
import retrofit2.http.Url

interface CourseApi {
    @GET
    suspend fun getCourses(@Url url: String): CoursesResponse
}

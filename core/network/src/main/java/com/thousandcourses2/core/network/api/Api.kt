package com.thousandcourses2.core.network.api

import com.thousandcourses2.core.model.api.response.CoursesResponse
import retrofit2.http.GET
import retrofit2.http.Url

interface Api {

    @GET
    suspend fun getCoursesFromUrl(@Url url: String): CoursesResponse

}
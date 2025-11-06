package com.thousandcourses2.core.network.factory

import com.thousandcourses2.core.network.api.Api
import retrofit2.Retrofit

class ApiServiceFactory(
    private val retrofitFactory: RetrofitFactory
) {
    private val retrofit: Retrofit by lazy { retrofitFactory.create() }

    fun createJsonApi(): Api = retrofit.create(Api::class.java)
}
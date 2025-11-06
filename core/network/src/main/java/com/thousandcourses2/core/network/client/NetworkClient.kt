package com.thousandcourses2.core.network.client

import com.thousandcourses2.core.model.api.Response

interface NetworkClient {
    suspend fun doRequest(dto: Any): Response
}
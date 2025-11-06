package com.thousandcourses2.core.network.client

import android.net.ConnectivityManager
import android.net.NetworkCapabilities
import com.thousandcourses2.core.model.api.Response
import com.thousandcourses2.core.model.api.request.CoursesRequest
import com.thousandcourses2.core.network.api.Api
import java.io.IOException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import retrofit2.HttpException

class RetrofitNetworkClient(
    private val connectivityManager: ConnectivityManager,
    private val apiService: Api
) : NetworkClient {

    override suspend fun doRequest(dto: Any): Response {
        if (!isConnected()) {
            return Response(INTERNET_NOT_CONNECT)
        }
        return when (dto) {
            is CoursesRequest -> getCourses()
            else -> {
                return Response().apply {
                    code = HTTP_BAD_REQUEST_CODE
                }
            }
        }
    }

    private suspend fun getCourses(): Response {
        return withContext(Dispatchers.IO) {
            try {
                apiService.getCoursesFromUrl(URL_WITH_JSON)
                    .apply {
                        code = HTTP_OK_CODE
                    }
            } catch (e: HttpException) {
                when (e.code()) {
                    HTTP_PAGE_NOT_FOUND_CODE -> Response().apply { code = HTTP_PAGE_NOT_FOUND_CODE }
                    else -> Response().apply { code = HTTP_CODE_0 }
                }
            } catch (_: IOException) {
                Response().apply { code = HTTP_INTERNAL_SERVER_ERROR_CODE }
            }
        }
    }

    private fun isConnected(): Boolean {
        val capabilities =
            connectivityManager.getNetworkCapabilities(connectivityManager.activeNetwork)
        return if (capabilities != null) {
            when {
                capabilities.hasTransport(NetworkCapabilities.TRANSPORT_CELLULAR) -> true
                capabilities.hasTransport(NetworkCapabilities.TRANSPORT_WIFI) -> true
                capabilities.hasTransport(NetworkCapabilities.TRANSPORT_ETHERNET) -> true
                else -> false
            }
        } else {
            false
        }
    }

    companion object {
        const val HTTP_BAD_REQUEST_CODE = 400
        const val HTTP_OK_CODE = 200
        const val HTTP_INTERNAL_SERVER_ERROR_CODE = 500
        const val HTTP_PAGE_NOT_FOUND_CODE = 404
        const val HTTP_CODE_0 = 0
        const val INTERNET_NOT_CONNECT = -1
        const val URL_WITH_JSON =
            "https://drive.usercontent.google.com/u/0/uc?id=15arTK7XT2b7Yv4BJsmDctA4Hg-BbS8-q&export=download/"
    }

}
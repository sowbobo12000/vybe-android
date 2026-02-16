package com.vybe.app.data.remote.interceptor

import android.util.Log
import okhttp3.Interceptor
import okhttp3.Response
import java.io.IOException
import java.net.SocketTimeoutException
import java.net.UnknownHostException
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ErrorInterceptor @Inject constructor() : Interceptor {

    companion object {
        private const val TAG = "ErrorInterceptor"
    }

    override fun intercept(chain: Interceptor.Chain): Response {
        val request = chain.request()

        val response = try {
            chain.proceed(request)
        } catch (e: SocketTimeoutException) {
            Log.e(TAG, "Request timeout: ${request.url}", e)
            throw NetworkException.Timeout(
                "The request timed out. Please check your connection and try again."
            )
        } catch (e: UnknownHostException) {
            Log.e(TAG, "No internet: ${request.url}", e)
            throw NetworkException.NoInternet(
                "No internet connection. Please check your network settings."
            )
        } catch (e: IOException) {
            Log.e(TAG, "Network error: ${request.url}", e)
            throw NetworkException.Unknown(
                "A network error occurred. Please try again."
            )
        }

        when (response.code) {
            401 -> {
                Log.w(TAG, "Unauthorized: ${request.url}")
                // Token refresh is handled by the authenticator
            }
            403 -> {
                Log.w(TAG, "Forbidden: ${request.url}")
            }
            404 -> {
                Log.w(TAG, "Not found: ${request.url}")
            }
            in 500..599 -> {
                Log.e(TAG, "Server error ${response.code}: ${request.url}")
            }
        }

        return response
    }
}

sealed class NetworkException(message: String, cause: Throwable? = null) :
    IOException(message, cause) {

    class NoInternet(message: String) : NetworkException(message)
    class Timeout(message: String) : NetworkException(message)
    class ServerError(val code: Int, message: String) : NetworkException(message)
    class Unknown(message: String, cause: Throwable? = null) : NetworkException(message, cause)
}

package com.example.quickcontact.data.api

import okhttp3.Interceptor
import okhttp3.Response

class ApiKeyInterceptor : Interceptor {
    override fun intercept(chain: Interceptor.Chain): Response {
        val originalRequest = chain.request()
        val requestBuilder = originalRequest.newBuilder()
        if (originalRequest.header("ApiKey") == null) {
            requestBuilder.addHeader("ApiKey", "260c20a7-2a5d-43cb-b0ec-0348b5445776")
        }

        return chain.proceed(requestBuilder.build())
    }
}
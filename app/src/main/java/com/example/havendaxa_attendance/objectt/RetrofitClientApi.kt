package com.example.havendaxa_attendance.objectt

import com.example.havendaxa_attendance.Interface.TaskApiService
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import kotlin.jvm.java


object RetrofitClientApi {
    //const val EMP_ID = "HDVS01" // Your fixed employee ID

    private val logging = HttpLoggingInterceptor().apply {
        setLevel(HttpLoggingInterceptor.Level.BODY)
    }
    private val httpClient = OkHttpClient.Builder()
        .addInterceptor(logging)
        .build()
    val api: TaskApiService by lazy {
        Retrofit.Builder()
            .baseUrl("https://havendaxa.com/app-attendance/")
            .addConverterFactory(GsonConverterFactory.create())
            .client(httpClient) // Add the custom http client with logging
            .build()
            .create(TaskApiService::class.java)
    }
}

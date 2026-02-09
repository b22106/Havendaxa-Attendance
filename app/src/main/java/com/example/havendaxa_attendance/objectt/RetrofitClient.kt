package com.example.havendaxa_attendance.objectt
import com.example.havendaxa_attendance.Interface.ApiService
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import kotlinx.serialization.json.Json

object RetrofitClient {
//    private val json = Json { ignoreUnknownKeys = true }
    private const val BASE_URL = "https://sales.havendaxa.com/"
    val apiService: ApiService by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(ApiService::class.java)
    }
}

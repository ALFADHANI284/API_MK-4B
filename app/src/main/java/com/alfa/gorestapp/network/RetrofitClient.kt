package com.alfa.gorestapp.network

import com.alfa.gorestapp.network.ApiService
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitClient {
    // object = Singleton (hanya ada 1 instance di seluruh aplikasi)
    private const val BASE_URL = "https://gorest.co.in/"
    // BASE_URL harus diakhiri dengan '/' !!
// Logging Interceptor → mencetak semua request & response ke Logcat
    private val logging = HttpLoggingInterceptor().apply {
        level = HttpLoggingInterceptor.Level.BODY // tampilkan BODY juga
    }
    // OkHttpClient = HTTP client yang mengelola koneksi
    private val client = OkHttpClient.Builder()
        .addInterceptor(logging) // pasang interceptor logging
        .build()
    // instance Retrofit yang siap pakai
    val instance: ApiService by lazy {
        Retrofit.Builder()
            .addConverterFactory(GsonConverterFactory.create())
            .baseUrl(BASE_URL)
            .client(client)
            .build()
            .create(ApiService::class.java)
    }
}
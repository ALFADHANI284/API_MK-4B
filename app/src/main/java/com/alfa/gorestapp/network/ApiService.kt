package com.alfa.gorestapp.network

import com.alfa.gorestapp.model.CreateUserRequest
import com.alfa.gorestapp.model.User
import retrofit2.Call
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.POST
import retrofit2.http.Path
import retrofit2.http.Query

interface ApiService {
    // ── GET SEMUA USER (halaman terakhir) ──────────────────────────
// @GET menentukan endpoint (relatif terhadap base URL)
    @GET("public/v2/users")
    fun getUsers(
        @Query("page") page: Int = 1
    ): Call<List<User>>
    // Call<List<User>> = respons berupa List of User (dalam format async)
// ── GET DETAIL USER BERDASARKAN ID ─────────────────────────────
// {id} adalah path parameter → diisi oleh @Path
    @GET("public/v2/users/{id}")
    fun getUserDetail(
        @Path("id") userId: Int // menggantikan {id} di URL
    ): Call<User>
    // ── SEARCH USER BERDASARKAN NAMA ───────────────────────────────
    @GET("public/v2/users")
    fun searchUsers(
        @Query("name") name: String // query param: ?name=xxx
    ): Call<List<User>>
    // ----------------------------------------------------
    // POST USER BARU (Bagian 4.2 dari Modul)
    // ----------------------------------------------------
    @POST("public/v2/users")
    fun createUser(
        @Header("Authorization") token: String, // Bearer <token>
        @Body user: CreateUserRequest // body JSON yang dikirim
    ): Call<User> // Retrofit otomatis serialisasi 'user' menjadi JSON
}
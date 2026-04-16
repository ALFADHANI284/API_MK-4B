package com.alfa.gorestapp.model

import com.google.gson.annotations.SerializedName

data class User(
    @SerializedName("id") // ← nama field di JSON
    val id: Int, // ← variabel Kotlin yang menerima nilai
    @SerializedName("name")
    val name: String,
    @SerializedName("email")
    val email: String,
    @SerializedName("gender")
    val gender: String,
    @SerializedName("status")
    val status: String
)
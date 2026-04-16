package com.alfa.gorestapp.model

import com.google.gson.annotations.SerializedName

data class CreateUserRequest(
    @SerializedName("name") val name: String,
    @SerializedName("email") val email: String,
    @SerializedName("gender") val gender: String, // "male" atau "female"
    @SerializedName("status") val status: String // "active" atau "inactive"
)

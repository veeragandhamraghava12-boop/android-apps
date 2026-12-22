package com.example.jsonrecycler

import com.google.gson.annotations.SerializedName

data class Json(
    @SerializedName("name")  val name: String,
    @SerializedName("email") val email: String
)

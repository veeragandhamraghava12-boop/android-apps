package com.example.profile

import retrofit2.Call
import retrofit2.http.GET

interface ProfileServices {
    @GET("users")
    fun getProfiles(): Call<List<Profile>>
}
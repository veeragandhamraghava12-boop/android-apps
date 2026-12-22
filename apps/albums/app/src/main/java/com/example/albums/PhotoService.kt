package com.example.albums
import retrofit2.Call
import retrofit2.http.GET
import retrofit2.http.Query

interface PhotoService {
    @GET("photos")
    fun getPhotos(@Query("albumId") albumId: Int): Call<List<Photo>>
}

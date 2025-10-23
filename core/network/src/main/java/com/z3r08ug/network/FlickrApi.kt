package com.z3r08ug.network

import retrofit2.http.GET
import retrofit2.http.Query

interface FlickrApi {
    @GET("?method=flickr.photos.search&format=json&nojsoncallback=1")
    suspend fun searchPhotos(
        @Query("text") query: String,
        @Query("page") page: Int,
        @Query("per_page") perPage: Int
    ): FlickrPhotosResponse

    @GET("?method=flickr.photos.getRecent&format=json&nojsoncallback=1")
    suspend fun getRecentPhotos(
        @Query("page") page: Int,
        @Query("per_page") perPage: Int
    ): FlickrPhotosResponse
}
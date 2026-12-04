package com.example.cinelist.data.remote

import retrofit2.http.GET
import retrofit2.http.Query


interface Api {
    @GET("/")
    suspend fun searchMovieByName(
        @Query("apikey") apiKey: String,
        @Query("s") query: String,
        @Query("type") type: String = "movie"
    ): MoviesByNameResponse

    @GET("/")
    suspend fun detailMovie(
        @Query("apikey") apiKey: String,
        @Query("i") imdbId: String,
        @Query("type") type: String = "movie"
    ): MovieDetailResponse
}
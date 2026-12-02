package com.example.cinelist.data.repository

import com.example.cinelist.data.remote.Api
import com.example.cinelist.data.remote.Movie


class MovieRepository (
    private val movieApi: Api,
    private val apiKey: String
){
    suspend fun searchMoviesByName(query: String): List<Movie> {

        val response = movieApi.searchMovieByName(
            apiKey = apiKey,
            query = query
        )

        return response.Search ?: emptyList()
    }
}
package com.example.movieapp.data.api

import com.example.movieapp.data.models.MovieResponse
import retrofit2.http.GET

interface MovieApiService {
    @GET("v1/121aa6a0-87d3-4692-828d-eee784c870e4")
    suspend fun getMovies(): MovieResponse
}
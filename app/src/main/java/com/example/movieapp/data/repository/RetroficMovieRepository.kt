package com.example.movieapp.data.repository

import android.util.Log
import com.example.movieapp.data.api.RetrofitClient
import com.example.movieapp.data.models.Movie

class RetroficMovieRepository {
    suspend fun fetchMovies(): List<Movie> {
        return try {
            val response = RetrofitClient.apiService.getMovies()
            response.movies
        } catch (e: Exception) {
            Log.e("RetroficMovieRepository", "Lỗi gọi API: ${e.message}")
            emptyList()
        }
    }
}
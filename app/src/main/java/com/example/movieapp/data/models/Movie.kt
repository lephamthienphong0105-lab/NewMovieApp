package com.example.movieapp.data.models

import com.google.gson.annotations.SerializedName
import java.io.Serializable

data class MovieResponse(
    @SerializedName("movies") val movies: List<Movie>
)

data class Movie(
    @SerializedName("title") val title: String,
    @SerializedName("imageUrl") val imageUrl: String,
    @SerializedName("rating") val rating: Float,
    @SerializedName("description") val description: String,
    @SerializedName("cast") val cast: List<CastMember>
) : Serializable
package com.example.movieapp.data.models

import CastMember
import android.os.Parcelable
import kotlinx.parcelize.Parcelize
import com.google.gson.annotations.SerializedName

@Parcelize
data class MovieResponse(
    @SerializedName("movies") val movies: List<Movie>
) : Parcelable

@Parcelize
data class Movie(
    @SerializedName("title") val title: String,
    @SerializedName("imageUrl") val imageUrl: String,
    @SerializedName("rating") val rating: Float,
    @SerializedName("description") val description: String,
    @SerializedName("cast") val cast: List<CastMember>
) : Parcelable
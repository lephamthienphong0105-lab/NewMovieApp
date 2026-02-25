package com.example.movieapp.data.models

import com.example.movieapp.data.models.CastMember
import java.io.Serializable

data class Movie(
    val title: String,
    val posterUrl: String,
    val rating: Float,
    val description: String,
    val cast: List<CastMember>
) : Serializable
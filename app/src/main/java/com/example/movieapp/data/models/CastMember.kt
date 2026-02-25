package com.example.movieapp.data.models

import com.google.gson.annotations.SerializedName
import java.io.Serializable

data class CastMember(
    @SerializedName("name") val name: String,
    @SerializedName("imageUrl") val imageUrl: String
) : Serializable
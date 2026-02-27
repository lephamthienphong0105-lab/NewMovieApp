package com.example.movieapp.data.models

import android.os.Parcelable
import com.google.gson.annotations.SerializedName
import kotlinx.parcelize.Parcelize

@Parcelize
data class CastMember(
    @SerializedName("name") val name: String? = "Unknown",

    @SerializedName("imageUrl") val imageUrl: String? = ""
) : Parcelable
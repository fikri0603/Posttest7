package com.fikri.posttest7

import android.os.Parcelable
import com.google.gson.annotations.SerializedName
import kotlinx.parcelize.Parcelize

@Parcelize
data class Book(
    @SerializedName("number")
    val number: Int?,

    @SerializedName("title")
    val title: String?,

    @SerializedName("originalTitle")
    val originalTitle: String?,

    @SerializedName("releaseDate")
    val releaseDate: String?,

    @SerializedName("description")
    val description: String?,

    @SerializedName("pages")
    val pages: Int?,

    @SerializedName("cover")
    val cover: String?
) : Parcelable
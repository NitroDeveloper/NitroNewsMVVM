package com.nitro.infinite.nitronewsmvvm.domain.model


import android.os.Parcelable
import androidx.room.Entity
import androidx.room.PrimaryKey
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.parcelize.Parcelize

@Parcelize
@Entity
@Serializable
data class Article(
    @SerialName("author")
    val author: String? = "",
    @SerialName("content")
    val content: String? = "",
    @SerialName("description")
    val description: String? = "",
    @SerialName("publishedAt")
    val publishedAt: String? = "",
    @SerialName("source")
    val source: Source? = Source(),
    @SerialName("title")
    val title: String? = "",
    @PrimaryKey
    @SerialName("url")
    val url: String,
    @SerialName("urlToImage")
    val urlToImage: String? = ""
) : Parcelable
package com.nitro.infinite.nitronewsmvvm.domain.model


import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class ArticleResponseModel(
    @SerialName("articles")
    val articles: List<ArticleModel> = listOf(),
    @SerialName("status")
    val status: String? = "",
    @SerialName("totalResults")
    val totalResults: Int? = 0
)
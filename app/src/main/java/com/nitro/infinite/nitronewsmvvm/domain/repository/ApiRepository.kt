package com.nitro.infinite.nitronewsmvvm.domain.repository

import com.nitro.infinite.nitronewsmvvm.domain.model.ArticleResponse
import com.skydoves.sandwich.ApiResponse

interface ApiRepository {

    suspend fun getArticles(): ApiResponse<ArticleResponse>
}
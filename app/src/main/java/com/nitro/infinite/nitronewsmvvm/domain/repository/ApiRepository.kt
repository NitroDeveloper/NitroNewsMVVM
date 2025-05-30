package com.nitro.infinite.nitronewsmvvm.domain.repository

import com.nitro.infinite.nitronewsmvvm.domain.model.ArticleResponseModel
import com.skydoves.sandwich.ApiResponse

interface ApiRepository {

    suspend fun getAllArticles(): ApiResponse<ArticleResponseModel>
}
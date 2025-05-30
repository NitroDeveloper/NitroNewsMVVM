package com.nitro.infinite.nitronewsmvvm.data.repository

import com.nitro.infinite.nitronewsmvvm.domain.model.ArticleResponseModel
import com.nitro.infinite.nitronewsmvvm.domain.repository.ApiRepository
import com.skydoves.sandwich.ApiResponse
import com.skydoves.sandwich.ktor.getApiResponse
import io.ktor.client.HttpClient

class ApiRepositoryImpl(
    private val httpClient: HttpClient
) : ApiRepository {

    companion object {
        const val BASE_URL = "https://newsapi.org/"
        const val API_KEY = "27e9ed7ff538463eae22ccdefcadc104"
    }

    override suspend fun getAllArticles(): ApiResponse<ArticleResponseModel> =
        httpClient.getApiResponse("v2/everything?apiKey=$API_KEY&q=tesla")

}
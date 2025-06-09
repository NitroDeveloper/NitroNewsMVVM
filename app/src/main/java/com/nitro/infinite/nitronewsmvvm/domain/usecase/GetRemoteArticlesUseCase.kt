package com.nitro.infinite.nitronewsmvvm.domain.usecase


import com.nitro.infinite.nitronewsmvvm.domain.model.ArticleResponse
import com.nitro.infinite.nitronewsmvvm.domain.repository.ApiRepository
import com.skydoves.sandwich.ApiResponse
import javax.inject.Inject

class GetRemoteArticlesUseCase @Inject constructor(
    private val apiRepository: ApiRepository
) {
    suspend operator fun invoke(): ApiResponse<ArticleResponse> {
        return apiRepository.getArticles()
    }
}
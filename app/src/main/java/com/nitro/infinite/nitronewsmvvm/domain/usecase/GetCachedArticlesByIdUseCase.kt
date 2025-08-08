package com.nitro.infinite.nitronewsmvvm.domain.usecase

import com.nitro.infinite.nitronewsmvvm.domain.model.Article
import com.nitro.infinite.nitronewsmvvm.domain.repository.ArticleCacheRepository
import javax.inject.Inject

class GetCachedArticlesByIdUseCase @Inject constructor(
    private val articleCacheRepository: ArticleCacheRepository
) {
    suspend operator fun invoke(id: String): Article {
        return articleCacheRepository.getCachedArticleById(id)
    }
}
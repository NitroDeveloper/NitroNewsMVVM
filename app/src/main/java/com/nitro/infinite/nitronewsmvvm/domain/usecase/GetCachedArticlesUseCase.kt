package com.nitro.infinite.nitronewsmvvm.domain.usecase

import com.nitro.infinite.nitronewsmvvm.domain.model.Article
import com.nitro.infinite.nitronewsmvvm.domain.repository.ArticleCacheRepository
import javax.inject.Inject

class GetCachedArticlesUseCase @Inject constructor(
    private val articleCacheRepository: ArticleCacheRepository
) {
    suspend operator fun invoke(): List<Article> {
        return articleCacheRepository.getCachedArticles()
    }
}
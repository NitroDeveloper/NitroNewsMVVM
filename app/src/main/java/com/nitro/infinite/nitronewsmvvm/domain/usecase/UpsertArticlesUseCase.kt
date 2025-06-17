package com.nitro.infinite.nitronewsmvvm.domain.usecase

import com.nitro.infinite.nitronewsmvvm.domain.model.Article
import com.nitro.infinite.nitronewsmvvm.domain.repository.ArticleCacheRepository
import javax.inject.Inject

class UpsertArticlesUseCase @Inject constructor(
    private val articleCacheRepository: ArticleCacheRepository
) {
    suspend operator fun invoke(articles: List<Article>) {
        articleCacheRepository.upsertArticles(articles)
    }
}
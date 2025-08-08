package com.nitro.infinite.nitronewsmvvm.domain.repository

import com.nitro.infinite.nitronewsmvvm.domain.model.Article

interface ArticleCacheRepository {
    suspend fun upsertArticles(articles: List<Article>)
    suspend fun getCachedArticles(): List<Article>
    suspend fun getCachedArticleById(id: String): Article
}
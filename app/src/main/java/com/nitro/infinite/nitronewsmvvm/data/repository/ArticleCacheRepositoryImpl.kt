package com.nitro.infinite.nitronewsmvvm.data.repository

import com.nitro.infinite.nitronewsmvvm.data.local.CachedArticleDao
import com.nitro.infinite.nitronewsmvvm.data.mapper.ArticleMapper.toArticleEntity
import com.nitro.infinite.nitronewsmvvm.data.mapper.ArticleMapper.toArticleModel
import com.nitro.infinite.nitronewsmvvm.domain.model.Article
import com.nitro.infinite.nitronewsmvvm.domain.repository.ArticleCacheRepository
import kotlinx.coroutines.flow.first
import javax.inject.Inject

class ArticleCacheRepositoryImpl @Inject constructor(
    private val articleDao: CachedArticleDao
) : ArticleCacheRepository {
    override suspend fun upsertArticles(articles: List<Article>) {
        val cachedEntities = articles.map { it.toArticleEntity() }
        articleDao.upsertAll(cachedEntities)
    }

    override suspend fun getCachedArticles(): List<Article> {
        return articleDao.getAll()
            .first()
            .map { it.toArticleModel() }
    }

    override suspend fun getCachedArticleById(id: String): Article {
        return articleDao.getById(id = id).toArticleModel()
    }
}
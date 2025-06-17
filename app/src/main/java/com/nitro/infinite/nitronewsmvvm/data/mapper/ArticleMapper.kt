package com.nitro.infinite.nitronewsmvvm.data.mapper

import com.nitro.infinite.nitronewsmvvm.domain.model.Article
import com.nitro.infinite.nitronewsmvvm.domain.model.entities.ArticleEntity
import com.nitro.infinite.nitronewsmvvm.domain.model.entities.BookmarkedEntity

object ArticleMapper {

    fun Article.toBookmarkedEntity() = BookmarkedEntity(
        url = url,
        author = author,
        content = content,
        description = description,
        publishedAt = publishedAt,
        source = source,
        title = title,
        urlToImage = urlToImage
    )

    fun Article.toArticleEntity() = ArticleEntity(
        url = url,
        author = author,
        content = content,
        description = description,
        publishedAt = publishedAt,
        source = source,
        title = title,
        urlToImage = urlToImage
    )

    fun BookmarkedEntity.toBookmarkedModel() = Article(
        url = url,
        author = author,
        content = content,
        description = description,
        publishedAt = publishedAt,
        source = source,
        title = title,
        urlToImage = urlToImage
    )

    fun ArticleEntity.toArticleModel() = Article(
        url = url,
        author = author,
        content = content,
        description = description,
        publishedAt = publishedAt,
        source = source,
        title = title,
        urlToImage = urlToImage
    )

}
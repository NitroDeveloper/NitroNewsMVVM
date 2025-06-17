package com.nitro.infinite.nitronewsmvvm.domain.usecase


import com.nitro.infinite.nitronewsmvvm.data.local.BookmarkedDao
import com.nitro.infinite.nitronewsmvvm.data.mapper.ArticleMapper.toBookmarkedEntity
import com.nitro.infinite.nitronewsmvvm.domain.model.Article
import javax.inject.Inject

class UpsertLocalBookmarkUseCase @Inject constructor(
    private val newsDao: BookmarkedDao
) {
    suspend operator fun invoke(article: Article) {
        return newsDao.upsert(article = article.toBookmarkedEntity())
    }
}
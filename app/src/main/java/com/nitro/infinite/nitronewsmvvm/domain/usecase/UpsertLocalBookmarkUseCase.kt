package com.nitro.infinite.nitronewsmvvm.domain.usecase


import com.nitro.infinite.nitronewsmvvm.data.local.NewsDao
import com.nitro.infinite.nitronewsmvvm.domain.model.Article
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class UpsertLocalBookmarkUseCase @Inject constructor(
    private val newsDao: NewsDao
) {
    suspend operator fun invoke(article: Article) {
        return newsDao.upsertBookmark(article = article)
    }
}
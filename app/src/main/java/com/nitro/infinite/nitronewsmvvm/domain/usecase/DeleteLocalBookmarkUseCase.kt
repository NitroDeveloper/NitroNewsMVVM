package com.nitro.infinite.nitronewsmvvm.domain.usecase


import com.nitro.infinite.nitronewsmvvm.data.local.NewsDao
import com.nitro.infinite.nitronewsmvvm.domain.model.Article
import javax.inject.Inject

class DeleteLocalBookmarkUseCase @Inject constructor(
    private val newsDao: NewsDao
) {
    suspend operator fun invoke(article: Article) {
        return newsDao.deleteBookmark(article = article)
    }
}
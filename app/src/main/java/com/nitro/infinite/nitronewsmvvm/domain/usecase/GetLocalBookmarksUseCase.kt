package com.nitro.infinite.nitronewsmvvm.domain.usecase


import com.nitro.infinite.nitronewsmvvm.data.local.NewsDao
import com.nitro.infinite.nitronewsmvvm.domain.model.Article
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetLocalBookmarksUseCase @Inject constructor(
    private val newsDao: NewsDao
) {
    operator fun invoke(): Flow<List<Article>> {
        return newsDao.getBookmarks()
    }
}
package com.nitro.infinite.nitronewsmvvm.domain.usecase


import com.nitro.infinite.nitronewsmvvm.data.local.NewsDao
import com.nitro.infinite.nitronewsmvvm.domain.model.Article
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetLocalBookmarkByIdUseCase @Inject constructor(
    private val newsDao: NewsDao
) {
    suspend operator fun invoke(url: String): Article? {
        return newsDao.getBookmarkById(url = url)
    }
}
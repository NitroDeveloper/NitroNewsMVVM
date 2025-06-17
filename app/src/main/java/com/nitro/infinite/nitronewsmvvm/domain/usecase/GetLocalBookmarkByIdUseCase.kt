package com.nitro.infinite.nitronewsmvvm.domain.usecase


import com.nitro.infinite.nitronewsmvvm.data.local.BookmarkedDao
import com.nitro.infinite.nitronewsmvvm.data.mapper.ArticleMapper.toBookmarkedModel
import com.nitro.infinite.nitronewsmvvm.domain.model.Article
import javax.inject.Inject

class GetLocalBookmarkByIdUseCase @Inject constructor(
    private val newsDao: BookmarkedDao
) {
    suspend operator fun invoke(url: String): Article? {
        return newsDao.getById(url = url)?.toBookmarkedModel()
    }
}
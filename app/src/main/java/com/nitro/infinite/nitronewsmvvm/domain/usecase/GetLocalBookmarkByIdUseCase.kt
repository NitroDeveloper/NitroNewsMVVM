package com.nitro.infinite.nitronewsmvvm.domain.usecase


import com.nitro.infinite.nitronewsmvvm.data.local.BookmarkedDao
import com.nitro.infinite.nitronewsmvvm.data.mapper.ArticleMapper.toBookmarkedModel
import com.nitro.infinite.nitronewsmvvm.domain.model.Article
import javax.inject.Inject

class GetLocalBookmarkByIdUseCase @Inject constructor(
    private val newsDao: BookmarkedDao
) {
    suspend operator fun invoke(id: String): Article? {
        return newsDao.getById(id = id)?.toBookmarkedModel()
    }
}
package com.nitro.infinite.nitronewsmvvm.domain.usecase


import com.nitro.infinite.nitronewsmvvm.data.local.BookmarkedDao
import com.nitro.infinite.nitronewsmvvm.data.mapper.ArticleMapper.toBookmarkedModel
import com.nitro.infinite.nitronewsmvvm.domain.model.Article
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class GetLocalBookmarksUseCase @Inject constructor(
    private val newsDao: BookmarkedDao
) {
    operator fun invoke(): Flow<List<Article>> {
        return newsDao.getAll()
            .map { entities ->
                entities.map { it.toBookmarkedModel() }
            }
    }
}
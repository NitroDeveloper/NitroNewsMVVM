package com.nitro.infinite.nitronewsmvvm.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.nitro.infinite.nitronewsmvvm.domain.model.entities.ArticleEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface CachedArticleDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertAll(articles: List<ArticleEntity>)

    @Query("SELECT * FROM cached_articles")
    fun getAll(): Flow<List<ArticleEntity>>

    @Query("SELECT * FROM cached_articles WHERE publishedAt=:id")
    suspend fun getById(id: String): ArticleEntity
}
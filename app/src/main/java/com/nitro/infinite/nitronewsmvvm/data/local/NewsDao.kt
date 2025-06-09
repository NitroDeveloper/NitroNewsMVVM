package com.nitro.infinite.nitronewsmvvm.data.local

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.nitro.infinite.nitronewsmvvm.domain.model.Article
import kotlinx.coroutines.flow.Flow

@Dao
interface NewsDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertBookmark(article: Article)

    @Delete
    suspend fun deleteBookmark(article: Article)

    @Query("SELECT * FROM Article")
    fun getBookmarks(): Flow<List<Article>>

    @Query("SELECT * FROM Article WHERE url=:url")
    suspend fun getBookmarkById(url: String): Article?

}
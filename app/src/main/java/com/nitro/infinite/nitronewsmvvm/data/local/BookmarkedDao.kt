package com.nitro.infinite.nitronewsmvvm.data.local

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.nitro.infinite.nitronewsmvvm.domain.model.entities.BookmarkedEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface BookmarkedDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsert(article: BookmarkedEntity)

    @Delete
    suspend fun delete(article: BookmarkedEntity)

    @Query("SELECT * FROM bookmarked_articles")
    fun getAll(): Flow<List<BookmarkedEntity>>

    @Query("SELECT * FROM bookmarked_articles WHERE publishedAt=:id")
    suspend fun getById(id: String): BookmarkedEntity?

}
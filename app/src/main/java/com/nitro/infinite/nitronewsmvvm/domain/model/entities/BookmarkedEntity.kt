package com.nitro.infinite.nitronewsmvvm.domain.model.entities

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.nitro.infinite.nitronewsmvvm.domain.model.Source

@Entity(tableName = "bookmarked_articles")
data class BookmarkedEntity(
    @PrimaryKey val publishedAt: String,
    val title: String?,
    val author: String?,
    val content: String?,
    val description: String?,
    val source: Source?,
    val url: String?,
    val urlToImage: String?
)
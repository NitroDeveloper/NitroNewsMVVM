package com.nitro.infinite.nitronewsmvvm.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.nitro.infinite.nitronewsmvvm.domain.model.entities.ArticleEntity
import com.nitro.infinite.nitronewsmvvm.domain.model.entities.BookmarkedEntity
import com.nitro.infinite.nitronewsmvvm.domain.model.entities.ProfileEntity

@Database(
    entities = [
        BookmarkedEntity::class,
        ArticleEntity::class,
        ProfileEntity::class
    ],
    version = 1
)
@TypeConverters(Convertors::class)
abstract class NewsDatabase : RoomDatabase() {
    abstract val bookmarkDao: BookmarkedDao
    abstract val cachedArticleDao: CachedArticleDao
    abstract val profileDao: ProfileDao
}
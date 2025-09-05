package com.nitro.infinite.nitronewsmvvm.data.di

import android.app.Application
import android.content.Context
import androidx.room.Room
import com.nitro.infinite.nitronewsmvvm.data.local.CachedArticleDao
import com.nitro.infinite.nitronewsmvvm.data.local.LanguageDataStore
import com.nitro.infinite.nitronewsmvvm.data.local.BookmarkedDao
import com.nitro.infinite.nitronewsmvvm.data.local.NewsDatabase
import com.nitro.infinite.nitronewsmvvm.data.local.Convertors
import com.nitro.infinite.nitronewsmvvm.data.local.ProfileDao
import com.nitro.infinite.nitronewsmvvm.data.repository.RemoteNewsRepositoryImpl
import com.nitro.infinite.nitronewsmvvm.data.repository.ArticleCacheRepositoryImpl
import com.nitro.infinite.nitronewsmvvm.data.repository.LanguageRepositoryImpl
import com.nitro.infinite.nitronewsmvvm.domain.repository.ApiRepository
import com.nitro.infinite.nitronewsmvvm.domain.repository.ArticleCacheRepository
import com.nitro.infinite.nitronewsmvvm.domain.repository.LanguageRepository
import com.nitro.infinite.nitronewsmvvm.presentation.util.Constants.DATABASE_NAME
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import io.ktor.client.HttpClient
import io.ktor.client.engine.okhttp.OkHttp
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.plugins.defaultRequest
import io.ktor.client.request.header
import io.ktor.http.HttpHeaders
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideHttpClient(): HttpClient =
        HttpClient(OkHttp.create()) {
            defaultRequest {
                url(RemoteNewsRepositoryImpl.BASE_URL)
                header(HttpHeaders.ContentType, "application/json")
            }

            install(ContentNegotiation) {
                json(
                    Json {
                        ignoreUnknownKeys = true
                    }
                )
            }
        }

    //// Local Database ////

    @Provides
    @Singleton
    fun provideNewsDatabase(
        application: Application
    ): NewsDatabase {
        return Room.databaseBuilder(
            context = application,
            klass = NewsDatabase::class.java,
            name = DATABASE_NAME
        ).addTypeConverter(Convertors())
            .fallbackToDestructiveMigration(false)
            .build()
    }

    @Provides
    @Singleton
    fun provideLanguageDataStore(@ApplicationContext context: Context): LanguageDataStore =
        LanguageDataStore(context)

    //// Local Database ////

    //// Dao ////

    @Provides
    @Singleton
    fun provideNewsDao(newsDatabase: NewsDatabase): BookmarkedDao = newsDatabase.bookmarkDao

    @Provides
    @Singleton
    fun provideArticleDao(newsDatabase: NewsDatabase): CachedArticleDao = newsDatabase.cachedArticleDao

    @Provides
    @Singleton
    fun provideProfileDao(newsDatabase: NewsDatabase): ProfileDao = newsDatabase.profileDao

    //// Dao ////

    //// Repository ////

    @Provides
    @Singleton
    fun provideLanguageRepository(dataStore: LanguageDataStore): LanguageRepository =
        LanguageRepositoryImpl(dataStore)

    @Provides
    @Singleton
    fun provideApiRepository(httpClient: HttpClient): ApiRepository =
        RemoteNewsRepositoryImpl(httpClient = httpClient)

    @Provides
    @Singleton
    fun provideArticleCacheRepository(articleDao: CachedArticleDao): ArticleCacheRepository =
        ArticleCacheRepositoryImpl(articleDao)

    //// Repository ////

}
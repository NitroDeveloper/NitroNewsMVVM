package com.nitro.infinite.nitronewsmvvm.presentation.screen.article_details

import com.nitro.infinite.nitronewsmvvm.domain.model.Article

sealed class ArticleEvent {
    data class UpsertDeleteBookmark(val article: Article) : ArticleEvent()
    data class OnOpenBrowser(
        val title: String,
        val desc: String,
        val submitText: String,
        val dismissText: String,
        val url: String
    ) : ArticleEvent()
}
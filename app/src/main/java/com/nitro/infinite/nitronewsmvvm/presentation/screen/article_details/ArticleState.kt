package com.nitro.infinite.nitronewsmvvm.presentation.screen.article_details

import com.nitro.infinite.nitronewsmvvm.domain.model.Article

data class ArticleState(
    val isBookmarked: Boolean = false,
    val article: Article? = null,
)

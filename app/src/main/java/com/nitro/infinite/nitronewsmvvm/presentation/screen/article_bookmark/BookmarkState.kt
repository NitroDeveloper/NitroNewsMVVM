package com.nitro.infinite.nitronewsmvvm.presentation.screen.article_bookmark

import com.nitro.infinite.nitronewsmvvm.domain.model.Article
import com.nitro.infinite.nitronewsmvvm.presentation.components.UiState

data class BookmarkState(
    val status: UiState = UiState.Loading,
    val articles: List<Article> = emptyList(),
)

package com.nitro.infinite.nitronewsmvvm.presentation.screen.article_list

import com.nitro.infinite.nitronewsmvvm.domain.model.Article
import com.nitro.infinite.nitronewsmvvm.presentation.components.UiState

data class ArticleListState(
    val status: UiState = UiState.Loading,
    val searchText: String = "",
    val isRefreshing: Boolean = false,
    val articles: List<Article> = emptyList(),
    val filteredArticles: List<Article> = emptyList(),
)

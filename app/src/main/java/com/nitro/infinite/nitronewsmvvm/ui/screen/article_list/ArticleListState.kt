package com.nitro.infinite.nitronewsmvvm.ui.screen.article_list

import com.nitro.infinite.nitronewsmvvm.domain.model.ArticleModel

data class ArticleListState(
    val searchText: String = "",
    val articles: List<ArticleModel> = emptyList(),
    val filteredArticles: List<ArticleModel> = emptyList(),
)

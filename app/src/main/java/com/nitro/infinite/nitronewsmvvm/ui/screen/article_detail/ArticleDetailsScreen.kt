package com.nitro.infinite.nitronewsmvvm.ui.screen.article_detail

import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import com.nitro.infinite.nitronewsmvvm.domain.model.ArticleModel

@Composable
fun ArticleDetailsScreen(
    article: ArticleModel
) {
    Scaffold { innerPadding ->
        LazyColumn(
            contentPadding = innerPadding
        ) {
            item {

            }
        }
    }
}
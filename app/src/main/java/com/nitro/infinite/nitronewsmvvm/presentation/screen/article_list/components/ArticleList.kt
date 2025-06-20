package com.nitro.infinite.nitronewsmvvm.presentation.screen.article_list.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.nitro.infinite.nitronewsmvvm.domain.model.Article


@Composable
fun ArticleList(
    articles: List<Article>,
    onClick: (Article) -> Unit
) {
    LazyColumn(
        verticalArrangement = Arrangement.spacedBy(24.dp),
    ) {
        items(articles) { article ->
            ArticleCard(
                article = article,
                modifier = Modifier
                    .animateItem()
                    .clickable {
                        onClick(article)
                    }
            )
        }
    }
}
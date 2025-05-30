package com.nitro.infinite.nitronewsmvvm.ui.screen.article_list

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.nitro.infinite.nitronewsmvvm.domain.model.ArticleModel
import com.nitro.infinite.nitronewsmvvm.ui.screen.article_list.composable.ArticleCard

@Composable
fun ArticleListScreen(
    state: ArticleListState,
    navigate: (ArticleModel) -> Unit
) {
    Scaffold { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
                .padding(horizontal = 20.dp)
        ) {
            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(16.dp),
            ) {
                items(state.filteredArticles.ifEmpty { state.articles }) { article ->
                    ArticleCard(
                        article = article,
                        modifier = Modifier
                            .animateItem()
                            .clickable {
                                article.let(navigate)
                            }
                    )
                }
            }
        }
    }
}
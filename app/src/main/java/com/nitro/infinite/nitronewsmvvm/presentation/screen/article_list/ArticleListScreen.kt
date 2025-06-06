package com.nitro.infinite.nitronewsmvvm.presentation.screen.article_list

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.nitro.infinite.nitronewsmvvm.domain.model.Article
import com.nitro.infinite.nitronewsmvvm.presentation.common.UiState
import com.nitro.infinite.nitronewsmvvm.presentation.screen.article_list.composable.ArticleCard
import com.nitro.infinite.nitronewsmvvm.presentation.util.clearFocusOnTapOrScroll

@Composable
fun ArticleListScreen(
    state: ArticleListState,
    navigate: (Article) -> Unit,
    onValueChange: (String) -> Unit,
    onRefreshData: () -> Unit
) {

    when (val status = state.status) {
        is UiState.Loading -> {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator()
            }
        }

        is UiState.Success -> {
            Scaffold(
                modifier = Modifier.clearFocusOnTapOrScroll()
            ) { innerPadding ->
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(horizontal = 20.dp)
                    ) {
                        OutlinedTextField(
                            value = state.searchText,
                            onValueChange = onValueChange,
                            placeholder = {
                                Text(text = "Search for title")
                            },
                            leadingIcon = {
                                Icon(
                                    imageVector = Icons.Rounded.Search,
                                    contentDescription = null
                                )
                            },
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 20.dp)
                        )

                        LazyColumn(
                            verticalArrangement = Arrangement.spacedBy(24.dp),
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
        }

        is UiState.Error -> {
            Box(
                Modifier
                    .fillMaxSize()
                    .padding(horizontal = 20.dp),
                contentAlignment = Alignment.Center
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                ) {
                    Text(
                        text = "Error: ${status.message}",
                        style = TextStyle(textAlign = TextAlign.Center)
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Button(onClick = onRefreshData) {
                        Text("Retry")
                    }
                }
            }
        }
    }
}

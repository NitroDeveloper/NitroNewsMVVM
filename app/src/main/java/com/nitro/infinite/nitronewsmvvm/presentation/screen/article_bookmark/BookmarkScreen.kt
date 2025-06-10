package com.nitro.infinite.nitronewsmvvm.presentation.screen.article_bookmark

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.nitro.infinite.nitronewsmvvm.domain.model.Article
import com.nitro.infinite.nitronewsmvvm.presentation.common.UiState
import com.nitro.infinite.nitronewsmvvm.presentation.screen.article_list.composable.ArticleList
import com.nitro.infinite.nitronewsmvvm.presentation.screen.common.EmptyScreen

@Composable
fun BookmarkScreen(
    state: BookmarkState,
    navigate: (Article) -> Unit,
) {

    when (val status = state.status) {
        is UiState.Loading -> {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator()
            }
        }

        is UiState.Success -> {
            Scaffold { innerPadding ->
                Column(
                    modifier = Modifier
                        .padding(innerPadding)
                        .padding(20.dp)
                ) {
                    Text(
                        text = "Bookmark",
                        style = MaterialTheme.typography.headlineLarge,
                        fontWeight = FontWeight.Bold,
                    )
                    Spacer(modifier = Modifier.height(36.dp))

                    if (state.articles.isNotEmpty()) {
                        ArticleList(
                            articles = state.articles,
                            onClick = { article ->
                                navigate(article)
                            }
                        )
                    } else {
                        EmptyScreen(msg = "You have not saved news so far !")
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
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun EmptyScreenPreview() {
    BookmarkScreen(
        state = BookmarkState(status = UiState.Success),
        navigate = {}
    )
}

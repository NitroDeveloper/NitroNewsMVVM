package com.nitro.infinite.nitronewsmvvm.presentation.screen.article_list

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.nitro.infinite.nitronewsmvvm.R
import com.nitro.infinite.nitronewsmvvm.domain.model.Article
import com.nitro.infinite.nitronewsmvvm.presentation.common.UiState
import com.nitro.infinite.nitronewsmvvm.presentation.navigation.composable.stringResourceAppContext
import com.nitro.infinite.nitronewsmvvm.presentation.screen.article_list.composable.ArticleList
import com.nitro.infinite.nitronewsmvvm.presentation.screen.common.ArticleCardShimmer
import com.nitro.infinite.nitronewsmvvm.presentation.screen.common.SearchShimmer
import com.nitro.infinite.nitronewsmvvm.presentation.util.clearFocusOnTapOrScroll
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ArticleListScreen(
    state: ArticleListState,
    navigate: (Article) -> Unit,
    onValueChange: (String) -> Unit,
    onRefreshData: () -> Unit
) {

    when (val status = state.status) {
        is UiState.Loading -> {
            ShimmerEffect()
        }

        is UiState.Success -> {
            val isRefreshing = state.isRefreshing
            val coroutineScope = rememberCoroutineScope()

            PullToRefreshBox(
                isRefreshing = isRefreshing,
                onRefresh = {
                    coroutineScope.launch {
                        onRefreshData()
                    }
                },
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.TopCenter,
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(horizontal = 20.dp)
                        .clearFocusOnTapOrScroll()
                ) {

                    OutlinedTextField(
                        value = state.searchText,
                        onValueChange = onValueChange,
                        placeholder = {
                            Text(text = stringResourceAppContext(R.string.search_for_title))
                        },
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.Rounded.Search,
                                contentDescription = null
                            )
                        },
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.fillMaxWidth()
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    ArticleList(
                        articles = state.filteredArticles.ifEmpty { state.articles },
                        onClick = { article ->
                            navigate(article)
                        }
                    )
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


@Composable
fun ShimmerEffect() {
    Column(
        modifier = Modifier.padding(horizontal = 24.dp, vertical = 0.dp),
        verticalArrangement = Arrangement.spacedBy(24.dp)
    ) {
        SearchShimmer()
        repeat(10) {
            ArticleCardShimmer()
        }
    }
}

package com.nitro.infinite.nitronewsmvvm.presentation.screen.article_details

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import com.nitro.infinite.nitronewsmvvm.R
import com.nitro.infinite.nitronewsmvvm.domain.model.Article
import com.nitro.infinite.nitronewsmvvm.domain.model.Source
import com.nitro.infinite.nitronewsmvvm.presentation.navigation.LocalizedContext
import com.nitro.infinite.nitronewsmvvm.presentation.screen.article_details.components.ArticleHeader
import com.nitro.infinite.nitronewsmvvm.presentation.screen.article_details.components.ArticleTopBar
import com.nitro.infinite.nitronewsmvvm.presentation.theme.NitroNewsMVVMTheme
import com.nitro.infinite.nitronewsmvvm.presentation.util.stringResAppContext

@Composable
fun ArticleScreen(
    state: ArticleState,
    article: Article,
    onBackClick: () -> Unit,
    event: (ArticleEvent) -> Unit,
) {
    val linkTitle = stringResAppContext(R.string.website_link_title)
    val linkDesc = stringResAppContext(R.string.website_link_desc)
    val linkSubmitText = stringResAppContext(R.string.confirm)
    val linkDismissText = stringResAppContext(R.string.cancel)

    Column(
        modifier = Modifier.fillMaxSize()
    ) {
        ArticleTopBar(
            isBookmarked = state.isBookmarked,
            onBackClick = onBackClick,
            onBookMarkClick = {
                event(ArticleEvent.UpsertDeleteBookmark(article))
            },
            onShareClick = {},
            onBrowsingClick = {
                article.url?.let {
                    event(
                        ArticleEvent.OnOpenBrowser(
                            title = linkTitle,
                            desc = linkDesc,
                            submitText = linkSubmitText,
                            dismissText = linkDismissText,
                            url = it
                        )
                    )
                }
            },
        )

        LazyColumn(
            modifier = Modifier.fillMaxWidth(),
        ) {
            item {
                AsyncImage(
                    model = article.urlToImage,
                    contentDescription = null,
                    contentScale = ContentScale.FillWidth,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(200.dp)
                )
                ArticleHeader(
                    article = article,
                    modifier = Modifier.padding(
                        horizontal = 16.dp,
                        vertical = 12.dp
                    )
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ArticleScreenPreview() {
    CompositionLocalProvider(LocalizedContext provides LocalContext.current) {
        NitroNewsMVVMTheme {
            ArticleScreen(
                state = ArticleState(isBookmarked = true),
                article = Article(
                    author = "Andrew J. Hawkins",
                    title = "Coinbase says Apple blocked its last app release on NFTs in Wallet ... - CryptoSaurus",
                    description = "Coinbase says Apple blocked its last app release on NFTs in Wallet ... - CryptoSaurus",
                    content = "We use cookies and data to Deliver and maintain Google services Track outages and protect against spam, fraud, and abuse Measure audience engagement and site statistics to unde… [+1131 chars]",
                    publishedAt = "2023-06-16T22:24:33Z",
                    source = Source(
                        id = "b-b-c", name = "bbc"
                    ),
                    url = "https://consent.google.com/ml?continue=https://news.google.com/rss/articles/CBMiaWh0dHBzOi8vY3J5cHRvc2F1cnVzLnRlY2gvY29pbmJhc2Utc2F5cy1hcHBsZS1ibG9ja2VkLWl0cy1sYXN0LWFwcC1yZWxlYXNlLW9uLW5mdHMtaW4td2FsbGV0LXJldXRlcnMtY29tL9IBAA?oc%3D5&gl=FR&hl=en-US&cm=2&pc=n&src=1",
                    urlToImage = "https://media.wired.com/photos/6495d5e893ba5cd8bbdc95af/191:100/w_1280,c_limit/The-EU-Rules-Phone-Batteries-Must-Be-Replaceable-Gear-2BE6PRN.jpg"
                ),
                onBackClick = {},
                event = {},
            )
        }
    }
}
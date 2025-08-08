package com.nitro.infinite.nitronewsmvvm.presentation.navigation

import com.nitro.infinite.nitronewsmvvm.presentation.util.NavArgs

sealed class Route(
    val route: String
) {
    object HomeScreen : Route("homeScreen")
    object BookmarkScreen : Route("bookmarkScreen")
    object ProfileScreen : Route("profileScreen")

    object ArticleScreen : Route("articleScreen/{${NavArgs.ARTICLE_ID}}") {
        fun createRoute(articleId: String) = "articleScreen/$articleId"
    }
}
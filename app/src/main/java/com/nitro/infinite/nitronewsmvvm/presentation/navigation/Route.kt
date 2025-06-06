package com.nitro.infinite.nitronewsmvvm.presentation.navigation

sealed class Route(
    val route: String
) {
    object HomeScreen : Route(route = "homeScreen")
    object BookmarkScreen : Route(route = "bookmarkScreen")
    object DetailsScreen : Route(route = "articleDetails")
}
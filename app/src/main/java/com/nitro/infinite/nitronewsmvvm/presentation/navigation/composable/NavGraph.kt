package com.nitro.infinite.nitronewsmvvm.presentation.navigation.composable

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.nitro.infinite.nitronewsmvvm.R
import com.nitro.infinite.nitronewsmvvm.domain.model.Article
import com.nitro.infinite.nitronewsmvvm.presentation.navigation.Route
import com.nitro.infinite.nitronewsmvvm.presentation.screen.article_bookmark.BookmarkScreen
import com.nitro.infinite.nitronewsmvvm.presentation.screen.article_bookmark.BookmarkViewModel
import com.nitro.infinite.nitronewsmvvm.presentation.screen.article_detail.ArticleDetailsScreen
import com.nitro.infinite.nitronewsmvvm.presentation.screen.article_list.ArticleListScreen
import com.nitro.infinite.nitronewsmvvm.presentation.screen.article_list.ArticleListViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NavGraph() {

    val bottomNavigationItems = remember {
        listOf(
            BottomNavigationItem(icon = R.drawable.ic_home, text = "Home"),
            BottomNavigationItem(icon = R.drawable.ic_bookmark, text = "Bookmark"),
        )
    }

    val navController = rememberNavController()
    val backStackState = navController.currentBackStackEntryAsState().value
    var selectedItem by rememberSaveable {
        mutableIntStateOf(0)
    }
    selectedItem = when (backStackState?.destination?.route) {
        Route.HomeScreen.route -> 0
        Route.BookmarkScreen.route -> 1
        else -> 0
    }

    val isBottomBarVisible = remember(key1 = backStackState) {
        backStackState?.destination?.route == Route.HomeScreen.route ||
                backStackState?.destination?.route == Route.BookmarkScreen.route
    }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        bottomBar = {
            if (isBottomBarVisible) {
                BottomNavigation(
                    items = bottomNavigationItems,
                    selectedItem = selectedItem,
                    onItemClick = { index ->
                        when (index) {
                            0 -> navigateToTab(
                                navController = navController,
                                route = Route.HomeScreen.route
                            )

                            1 -> navigateToTab(
                                navController = navController,
                                route = Route.BookmarkScreen.route
                            )
                        }
                    }
                )
            }
        }) {
        val bottomPadding = it.calculateBottomPadding()

        NavHost(
            navController = navController,
            startDestination = Route.HomeScreen.route,
            modifier = Modifier.padding(bottom = bottomPadding)
        ) {
            composable(route = Route.HomeScreen.route) {

                val viewModel = hiltViewModel<ArticleListViewModel>()
                val state by viewModel.state.collectAsStateWithLifecycle()

                ArticleListScreen(
                    state = state,
                    navigate = { article ->
                        navigateToDetails(
                            navController = navController,
                            article = article
                        )
                    },
                    onValueChange = viewModel::onSearchTextChange,
                    onRefreshData = viewModel::onRefreshData
                )
            }
            composable(route = Route.DetailsScreen.route) {
                navController.previousBackStackEntry?.savedStateHandle?.get<Article?>("article")
                    ?.let { article ->
                        ArticleDetailsScreen(article = article)
                    }

            }
            composable(route = Route.BookmarkScreen.route) {
                val viewModel = hiltViewModel<BookmarkViewModel>()
                val state by viewModel.state.collectAsStateWithLifecycle()

                BookmarkScreen(
                    state = state,
                    navigate = { article ->
                        navigateToDetails(
                            navController = navController,
                            article = article
                        )
                    },
                )
            }
        }
    }
}

private fun navigateToTab(navController: NavController, route: String) {
    navController.navigate(route) {
        navController.graph.startDestinationRoute?.let { screenRoute ->
            popUpTo(screenRoute) {
                saveState = true
            }
        }
        launchSingleTop = true
        restoreState = true
    }
}

private fun navigateToDetails(navController: NavController, article: Article) {
    navController.currentBackStackEntry?.savedStateHandle?.set("article", article)
    navController.navigate(
        route = Route.DetailsScreen.route
    )
}
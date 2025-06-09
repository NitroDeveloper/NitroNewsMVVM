package com.nitro.infinite.nitronewsmvvm.presentation.navigation.composable

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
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
import com.nitro.infinite.nitronewsmvvm.presentation.screen.article_details.ArticleDetailsScreen
import com.nitro.infinite.nitronewsmvvm.presentation.screen.article_details.DetailsViewModel
import com.nitro.infinite.nitronewsmvvm.presentation.screen.article_list.ArticleListScreen
import com.nitro.infinite.nitronewsmvvm.presentation.screen.article_list.ArticleListViewModel
import com.nitro.infinite.nitronewsmvvm.presentation.util.UIEffectHandler
import kotlinx.coroutines.flow.merge

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NavGraph() {
    val navController = rememberNavController()

    //// BottomNavigation
    val bottomNavigationItems = remember {
        listOf(
            BottomNavigationItem(icon = R.drawable.ic_home, text = "Home"),
            BottomNavigationItem(icon = R.drawable.ic_bookmark, text = "Bookmark"),
        )
    }

    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route

    val selectedItem by remember(currentRoute) {
        derivedStateOf {
            when (currentRoute) {
                Route.HomeScreen.route -> 0
                Route.BookmarkScreen.route -> 1
                else -> 0
            }
        }
    }

    val isBottomBarVisible by remember(currentRoute) {
        derivedStateOf {
            currentRoute in listOf(
                Route.HomeScreen.route,
                Route.BookmarkScreen.route
            )
        }
    }
    //// BottomNavigation

    //// ViewModel & UIEffectHandler
    val homeViewModel = hiltViewModel<ArticleListViewModel>()
    val detailsViewModel = hiltViewModel<DetailsViewModel>()
    val bookmarkViewModel = hiltViewModel<BookmarkViewModel>()

    val mergedEffect = remember(homeViewModel, detailsViewModel, bookmarkViewModel) {
        merge(
            homeViewModel.sideEffect,
            detailsViewModel.sideEffect,
            bookmarkViewModel.sideEffect
        )
    }
    UIEffectHandler(effectFlow = mergedEffect)
    //// ViewModel & UIEffectHandler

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

        NavHost(
            navController = navController,
            startDestination = Route.HomeScreen.route,
            modifier = Modifier.padding(
                bottom = it.calculateBottomPadding()
            )
        ) {
            composable(route = Route.HomeScreen.route) {
                val state by homeViewModel.state.collectAsStateWithLifecycle()

                ArticleListScreen(
                    state = state,
                    navigate = { article ->
                        navigateToDetails(
                            navController = navController,
                            article = article
                        )
                    },
                    onValueChange = homeViewModel::onSearchTextChange,
                    onRefreshData = homeViewModel::onRefreshData
                )
            }
            composable(route = Route.DetailsScreen.route) {
                navController.previousBackStackEntry?.savedStateHandle?.get<Article?>("article")
                    ?.let { article ->
                        val state by detailsViewModel.state.collectAsStateWithLifecycle()

                        LaunchedEffect(article) {
                            detailsViewModel.checkIfBookmarked(article.url)
                        }

                        ArticleDetailsScreen(
                            state = state,
                            article = article,
                            navigateUp = { navController.navigateUp() },
                            event = detailsViewModel::onEvent,
                        )
                    }
            }
            composable(route = Route.BookmarkScreen.route) {
                val state by bookmarkViewModel.state.collectAsStateWithLifecycle()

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
    navController.navigate(route = Route.DetailsScreen.route)
}
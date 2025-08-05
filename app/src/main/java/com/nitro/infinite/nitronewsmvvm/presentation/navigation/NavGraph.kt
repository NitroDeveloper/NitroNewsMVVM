package com.nitro.infinite.nitronewsmvvm.presentation.navigation

import android.content.Context
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.nitro.infinite.nitronewsmvvm.domain.model.Article
import com.nitro.infinite.nitronewsmvvm.presentation.components.UIEffectHandler
import com.nitro.infinite.nitronewsmvvm.presentation.navigation.components.BottomNavigation
import com.nitro.infinite.nitronewsmvvm.presentation.navigation.components.TopAppBarCustom
import com.nitro.infinite.nitronewsmvvm.presentation.screen.article_bookmark.BookmarkScreen
import com.nitro.infinite.nitronewsmvvm.presentation.screen.article_bookmark.BookmarkViewModel
import com.nitro.infinite.nitronewsmvvm.presentation.screen.article_details.ArticleDetailsScreen
import com.nitro.infinite.nitronewsmvvm.presentation.screen.article_details.DetailsViewModel
import com.nitro.infinite.nitronewsmvvm.presentation.screen.article_list.ArticleListScreen
import com.nitro.infinite.nitronewsmvvm.presentation.screen.article_list.ArticleListViewModel
import com.nitro.infinite.nitronewsmvvm.presentation.screen.language.LanguageViewModel
import com.nitro.infinite.nitronewsmvvm.presentation.util.setLocale
import kotlinx.coroutines.flow.merge

val LocalAppContext = staticCompositionLocalOf<Context> { error("No context") }

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NavGraph() {
    val navController = rememberNavController()
    val context = LocalContext.current

    // --- Setup Language ---
    val languageViewModel = hiltViewModel<LanguageViewModel>()
    val currentLanguage by languageViewModel.language.collectAsStateWithLifecycle()
    val updatedContext = remember(currentLanguage) {
        setLocale(context, currentLanguage.code)
    }

    // --- ViewModels ---
    val homeViewModel = hiltViewModel<ArticleListViewModel>()
    val detailsViewModel = hiltViewModel<DetailsViewModel>()
    val bookmarkViewModel = hiltViewModel<BookmarkViewModel>()

    // --- Effect Handling ---
    val mergedEffect = remember(homeViewModel, detailsViewModel, bookmarkViewModel) {
        merge(
            homeViewModel.effect,
            detailsViewModel.effect,
            bookmarkViewModel.effect
        )
    }
    UIEffectHandler(effectFlow = mergedEffect)

    // --- Bottom Navigation ---
    val bottomNavItems = rememberBottomNavItems()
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

    val isTopAndBottomBarVisible by remember(currentRoute) {
        derivedStateOf {
            currentRoute in listOf(
                Route.HomeScreen.route,
                Route.BookmarkScreen.route
            )
        }
    }

    CompositionLocalProvider(LocalAppContext provides updatedContext) {
        Scaffold(
            modifier = Modifier.fillMaxSize(),
            topBar = {
                if (isTopAndBottomBarVisible) {
                    TopAppBarCustom(
                        bottomNavItems[selectedItem].title,
                        currentLanguage = currentLanguage,
                        onLanguageSelected = languageViewModel::setLanguage
                    )
                }
            },
            content = { paddingValues ->
                NavigationHost(
                    navController = navController,
                    paddingValues = paddingValues,
                    homeViewModel = homeViewModel,
                    detailsViewModel = detailsViewModel,
                    bookmarkViewModel = bookmarkViewModel
                )
            },
            bottomBar = {
                if (isTopAndBottomBarVisible) {
                    BottomNavigation(
                        items = bottomNavItems,
                        selectedItem = selectedItem,
                        onItemClick = { index ->
                            when (index) {
                                0 -> navigateToTab(navController, Route.HomeScreen.route)
                                1 -> navigateToTab(navController, Route.BookmarkScreen.route)
                            }
                        }
                    )
                }
            }
        )
    }
}

@Composable
fun NavigationHost(
    navController: NavHostController,
    paddingValues: PaddingValues,
    homeViewModel: ArticleListViewModel,
    detailsViewModel: DetailsViewModel,
    bookmarkViewModel: BookmarkViewModel
) {
    NavHost(
        navController = navController,
        startDestination = Route.HomeScreen.route,
        modifier = Modifier.padding(paddingValues)
    ) {
        composable(route = Route.HomeScreen.route) {
            val state by homeViewModel.state.collectAsStateWithLifecycle()

            ArticleListScreen(
                state = state,
                navigate = { article ->
                    navigateToDetails(navController, article)
                },
                onValueChange = homeViewModel::onSearchTextChange,
                onRefreshData = homeViewModel::onRefreshData,
            )
        }
        composable(route = Route.DetailsScreen.route) {
            navController.previousBackStackEntry?.savedStateHandle?.get<Article?>(Route.DetailsScreen.route)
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
                    navigateToDetails(navController, article)
                },
            )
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
    navController.currentBackStackEntry?.savedStateHandle?.set(Route.DetailsScreen.route, article)
    navController.navigate(route = Route.DetailsScreen.route)
}
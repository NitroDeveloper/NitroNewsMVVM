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
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.nitro.infinite.nitronewsmvvm.domain.model.Article
import com.nitro.infinite.nitronewsmvvm.presentation.components.UIEffectHandler
import com.nitro.infinite.nitronewsmvvm.presentation.navigation.components.BottomNavigation
import com.nitro.infinite.nitronewsmvvm.presentation.navigation.components.MainTopAppBar
import com.nitro.infinite.nitronewsmvvm.presentation.screen.article_bookmark.BookmarkScreen
import com.nitro.infinite.nitronewsmvvm.presentation.screen.article_bookmark.BookmarkViewModel
import com.nitro.infinite.nitronewsmvvm.presentation.screen.article_details.ArticleScreen
import com.nitro.infinite.nitronewsmvvm.presentation.screen.article_details.ArticleViewModel
import com.nitro.infinite.nitronewsmvvm.presentation.screen.article_list.ArticleListScreen
import com.nitro.infinite.nitronewsmvvm.presentation.screen.article_list.ArticleListViewModel
import com.nitro.infinite.nitronewsmvvm.presentation.screen.language.LanguageViewModel
import com.nitro.infinite.nitronewsmvvm.presentation.screen.profile.ProfileScreen
import com.nitro.infinite.nitronewsmvvm.presentation.util.NavArgs
import com.nitro.infinite.nitronewsmvvm.presentation.util.navigateTo
import com.nitro.infinite.nitronewsmvvm.presentation.util.navigateToTab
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
    val articleViewModel = hiltViewModel<ArticleViewModel>()
    val bookmarkViewModel = hiltViewModel<BookmarkViewModel>()

    // --- Effect Handling ---
    val mergedEffect = remember(homeViewModel, articleViewModel, bookmarkViewModel) {
        merge(
            homeViewModel.effect,
            articleViewModel.effect,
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
                    MainTopAppBar(
                        bottomNavItems[selectedItem].title,
                        currentLanguage = currentLanguage,
                        onAvatarImgClick = { navController.navigateTo(Route.ProfileScreen.route) },
                        onLanguageSelected = languageViewModel::setLanguage
                    )
                }
            },
            content = { paddingValues ->
                NavigationHost(
                    navController = navController,
                    paddingValues = paddingValues,
                    homeViewModel = homeViewModel,
                    articleViewModel = articleViewModel,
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
                                0 -> navController.navigateToTab(Route.HomeScreen.route)
                                1 -> navController.navigateToTab(Route.BookmarkScreen.route)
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
    articleViewModel: ArticleViewModel,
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
                    navigateToArticleScreen(navController, article)
                },
                onValueChange = homeViewModel::onSearchTextChange,
                onRefreshData = homeViewModel::onRefreshData,
            )
        }
        composable(
            route = Route.ArticleScreen.route,
            arguments = listOf(
                navArgument(NavArgs.ARTICLE_ID) {
                    type = NavType.StringType
                }
            )) { backStackEntry ->

            val id = backStackEntry.arguments?.getString(NavArgs.ARTICLE_ID)
            if (id != null) {
                val state by articleViewModel.state.collectAsStateWithLifecycle()

                LaunchedEffect(id) {
                    articleViewModel.loadArticleById(id)
                }

                state.article?.let {
                    ArticleScreen(
                        state = state,
                        article = it,
                        onBackClick = { navController.navigateUp() },
                        event = articleViewModel::onEvent,
                    )
                }
            }
        }
        composable(route = Route.BookmarkScreen.route) {
            val state by bookmarkViewModel.state.collectAsStateWithLifecycle()

            BookmarkScreen(
                state = state,
                navigate = { article ->
                    navigateToArticleScreen(navController, article)
                },
            )
        }
        composable(route = Route.ProfileScreen.route) {
            ProfileScreen(
                onBackClick = { navController.navigateUp() }
            )
        }
    }
}

private fun navigateToArticleScreen(navController: NavController, article: Article) {
    navController.navigateTo(Route.ArticleScreen.createRoute(articleId = article.publishedAt))
}

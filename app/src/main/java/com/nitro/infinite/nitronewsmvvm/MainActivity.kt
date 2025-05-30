package com.nitro.infinite.nitronewsmvvm

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.material3.Text
import androidx.compose.runtime.getValue
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.nitro.infinite.nitronewsmvvm.domain.model.ArticleModel
import com.nitro.infinite.nitronewsmvvm.ui.navigation.ArticleNavType
import com.nitro.infinite.nitronewsmvvm.ui.navigation.Routes
import com.nitro.infinite.nitronewsmvvm.ui.navigation.Routes.buildArticleDetailsRoute
import com.nitro.infinite.nitronewsmvvm.ui.screen.article_detail.ArticleDetailsScreen
import com.nitro.infinite.nitronewsmvvm.ui.screen.article_list.ArticleListScreen
import com.nitro.infinite.nitronewsmvvm.ui.screen.article_list.ArticleListViewModel
import com.nitro.infinite.nitronewsmvvm.ui.theme.NitroNewsMVVMTheme
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.serialization.json.Json

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            NitroNewsMVVMTheme {
                val navController = rememberNavController()

                NavHost(
                    navController = navController,
                    startDestination = Routes.ARTICLE_LIST
                ) {
                    composable(
                        route = Routes.ARTICLE_LIST
                    ) {

                        val articleListViewModel = hiltViewModel<ArticleListViewModel>()
                        val state by articleListViewModel.state.collectAsStateWithLifecycle()

                        ArticleListScreen(
                            state = state,
//                            onValueChange = viewModel::onSearchTextChange,
                            navigate = { article ->
                                navController.navigate(buildArticleDetailsRoute(article))
                            }
                        )
                    }
                    composable(
                        route = "${Routes.ARTICLE_DETAILS}/{article}",
                        arguments = listOf(
                            navArgument("article") {
                                type = ArticleNavType
                            },
                        )
                    ) { backStackEntry ->

                        val article = backStackEntry.arguments?.getString("article")?.let { json ->
                            Json.decodeFromString<ArticleModel>(json)
                        }

                        if (article != null) {
                            ArticleDetailsScreen(article = article)
                        } else {
                            Text("Error: Article not found")
                        }

                    }
                }
            }
        }
    }
}

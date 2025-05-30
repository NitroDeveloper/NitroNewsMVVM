package com.nitro.infinite.nitronewsmvvm.ui.navigation

import android.net.Uri
import com.nitro.infinite.nitronewsmvvm.domain.model.ArticleModel
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json

object Routes {
    const val ARTICLE_LIST = "article_list"
    const val ARTICLE_DETAILS = "article_details"

    fun buildArticleDetailsRoute(article: ArticleModel): String {
        return "$ARTICLE_DETAILS/${Uri.encode(Json.encodeToString(article))}"
    }
}
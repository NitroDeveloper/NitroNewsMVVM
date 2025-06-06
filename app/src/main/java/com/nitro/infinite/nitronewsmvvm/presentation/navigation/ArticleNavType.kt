package com.nitro.infinite.nitronewsmvvm.presentation.navigation

import android.os.Bundle
import androidx.navigation.NavType
import com.nitro.infinite.nitronewsmvvm.domain.model.Article
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json

object ArticleNavType : NavType<Article>(isNullableAllowed = false) {
    override fun get(bundle: Bundle, key: String): Article {
        return Json.decodeFromString(bundle.getString(key)!!)
    }

    override fun parseValue(value: String): Article {
        return Json.decodeFromString(value)
    }

    override fun put(bundle: Bundle, key: String, value: Article) {
        bundle.putString(key, Json.encodeToString(value))
    }
}
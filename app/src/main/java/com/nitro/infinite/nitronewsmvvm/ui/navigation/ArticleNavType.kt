package com.nitro.infinite.nitronewsmvvm.ui.navigation

import android.os.Bundle
import androidx.navigation.NavType
import com.nitro.infinite.nitronewsmvvm.domain.model.ArticleModel
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json

object ArticleNavType : NavType<ArticleModel>(isNullableAllowed = false) {
    override fun get(bundle: Bundle, key: String): ArticleModel {
        return Json.decodeFromString(bundle.getString(key)!!)
    }

    override fun parseValue(value: String): ArticleModel {
        return Json.decodeFromString(value)
    }

    override fun put(bundle: Bundle, key: String, value: ArticleModel) {
        bundle.putString(key, Json.encodeToString(value))
    }
}
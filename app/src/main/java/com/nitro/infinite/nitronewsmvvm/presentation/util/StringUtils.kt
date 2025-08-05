package com.nitro.infinite.nitronewsmvvm.presentation.util

import androidx.annotation.StringRes
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import com.nitro.infinite.nitronewsmvvm.presentation.navigation.LocalAppContext

@Composable
fun stringResAppContext(@StringRes id: Int): String {
    val context = LocalAppContext.current
    return remember(id, context) {
        context.getString(id)
    }
}
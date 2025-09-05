package com.nitro.infinite.nitronewsmvvm.presentation.util

import androidx.annotation.StringRes
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import com.nitro.infinite.nitronewsmvvm.presentation.navigation.LocalizedContext

@Composable
fun stringResAppContext(@StringRes id: Int): String {
    val context = LocalizedContext.current
    return remember(id, context) {
        context.getString(id)
    }
}
package com.nitro.infinite.nitronewsmvvm.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import com.nitro.infinite.nitronewsmvvm.R
import com.nitro.infinite.nitronewsmvvm.presentation.navigation.model.BottomNavigationItem

@Composable
fun rememberBottomNavItems(): List<BottomNavigationItem> = remember {
    listOf(
        BottomNavigationItem(
            icon = R.drawable.ic_home,
            text = R.string.menu_home,
            title = R.string.app_name
        ),
        BottomNavigationItem(
            icon = R.drawable.ic_bookmark,
            text = R.string.menu_bookmark,
            title = R.string.menu_bookmark
        )
    )
}
package com.nitro.infinite.nitronewsmvvm.presentation.util

import androidx.navigation.NavController

fun NavController.navigateTo(route: String) {
    navigate(route)
}

fun NavController.navigateToTab(route: String) {
    navigate(route) {
        graph.startDestinationRoute?.let { screenRoute ->
            popUpTo(screenRoute) {
                saveState = true
            }
        }
        launchSingleTop = true
        restoreState = true
    }
}




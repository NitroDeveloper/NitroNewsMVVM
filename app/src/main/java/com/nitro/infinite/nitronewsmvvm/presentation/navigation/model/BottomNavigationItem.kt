package com.nitro.infinite.nitronewsmvvm.presentation.navigation.model

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes

data class BottomNavigationItem(
    @DrawableRes val icon: Int,
    @StringRes val text: Int,
    @StringRes val title: Int
)
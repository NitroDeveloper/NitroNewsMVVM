package com.nitro.infinite.nitronewsmvvm.domain.model

import androidx.annotation.DrawableRes
import com.nitro.infinite.nitronewsmvvm.R

enum class Language(
    val code: String,
    val displayName: String,
    @DrawableRes val flagRes: Int
) {
    ENGLISH("en", "English", R.drawable.img_flag_uk),
    THAI("th", "ไทย", R.drawable.img_flag_th)
}

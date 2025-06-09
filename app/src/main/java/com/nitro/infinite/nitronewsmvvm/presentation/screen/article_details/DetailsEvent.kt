package com.nitro.infinite.nitronewsmvvm.presentation.screen.article_details

import com.nitro.infinite.nitronewsmvvm.domain.model.Article

sealed class DetailsEvent {
    data class UpsertDeleteBookmark(val article: Article) : DetailsEvent()

//    object RemoveSideEffect : DetailsEvent()

}
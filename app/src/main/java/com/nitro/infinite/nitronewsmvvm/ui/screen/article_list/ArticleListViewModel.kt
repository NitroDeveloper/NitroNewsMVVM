package com.nitro.infinite.nitronewsmvvm.ui.screen.article_list

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.nitro.infinite.nitronewsmvvm.domain.model.ArticleModel
import com.nitro.infinite.nitronewsmvvm.domain.repository.ApiRepository
import com.skydoves.sandwich.message
import com.skydoves.sandwich.onError
import com.skydoves.sandwich.onSuccess
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ArticleListViewModel @Inject constructor(
    private val apiRepository: ApiRepository
) : ViewModel() {

    private val _state = MutableStateFlow(ArticleListState())
    val state = _state.asStateFlow()

    init {
        viewModelScope.launch {
            apiRepository.getAllArticles()
                .onSuccess {
                    _state.update {
                        it.copy(
                            articles = data.articles
                        )
                    }
                }
                .onError {
                    Log.d(TAG, "getAllArticles error: ${message()}")
                }
        }
    }

    companion object {
        const val TAG = "ArticleListViewModel"
    }
}
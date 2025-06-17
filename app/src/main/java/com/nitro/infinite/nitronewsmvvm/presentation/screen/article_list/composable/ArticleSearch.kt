package com.nitro.infinite.nitronewsmvvm.presentation.screen.article_list.composable

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.nitro.infinite.nitronewsmvvm.R
import com.nitro.infinite.nitronewsmvvm.presentation.navigation.stringResAppContext

@Composable
fun ArticleSearch(
    searchText: String,
    onSearch: (String) -> Unit
) {
    OutlinedTextField(
        modifier = Modifier
            .widthIn(max = 400.dp)
            .fillMaxWidth(),
        value = searchText,
        onValueChange = onSearch,
        placeholder = {
            Text(text = stringResAppContext(R.string.search_for_title))
        },
        leadingIcon = {
            Icon(
                imageVector = Icons.Rounded.Search,
                contentDescription = null
            )
        },
        shape = RoundedCornerShape(12.dp),
    )
}
package com.nitro.infinite.nitronewsmvvm.presentation.screen.profile

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.nitro.infinite.nitronewsmvvm.R
import com.nitro.infinite.nitronewsmvvm.presentation.components.AppTopAppBar
import com.nitro.infinite.nitronewsmvvm.presentation.theme.NitroNewsMVVMTheme
import com.nitro.infinite.nitronewsmvvm.presentation.util.stringResAppContext

@Composable
fun ProfileScreen(
    onBackClick: () -> Unit,
) {
    Column(
        modifier = Modifier.fillMaxSize()
    ) {
        AppTopAppBar(
            title = stringResAppContext(R.string.my_profile),
            onBackClick = onBackClick
        )
    }
}

@Preview(showBackground = true)
@Composable
fun ProfileScreenPreview() {
    NitroNewsMVVMTheme(dynamicColor = false) {
        ProfileScreen(
            onBackClick = {},
        )
    }
}
package com.nitro.infinite.nitronewsmvvm.presentation.navigation.composable

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.nitro.infinite.nitronewsmvvm.R
import com.nitro.infinite.nitronewsmvvm.domain.model.Language
import com.nitro.infinite.nitronewsmvvm.presentation.screen.language.LanguageScreen

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CustomTopAppBar(
    title: Int,
    currentLanguage: Language,
    onLanguageEvent: (Language) -> Unit
) {
    Box(
        modifier = Modifier
            .statusBarsPadding()
            .fillMaxWidth()
            .height(64.dp),
        contentAlignment = Alignment.Center
    ) {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = stringResourceAppContext(title),
                color = colorResource(id = R.color.body),
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold,
            )

            LanguageScreen(
                currentLanguage = currentLanguage,
                onEvent = onLanguageEvent
            )
//            IconButton(
//                onClick = {}
//            ) {
//                Icon(
//                    Icons.Default.Settings,
//                    contentDescription = "Change Language",
//                    tint = colorResource(id = R.color.body)
//                )
//            }
        }
    }
}

@Preview
@Composable
fun CustomTopAppBarPreview() {
    CustomTopAppBar(
        R.string.app_name,
        currentLanguage = Language.ENGLISH,
        onLanguageEvent = { }
    )
}
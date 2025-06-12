package com.nitro.infinite.nitronewsmvvm.presentation.screen.language

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.nitro.infinite.nitronewsmvvm.domain.model.Language

@Composable
fun LanguageScreen(
    currentLanguage: Language,
    onEvent: (Language) -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.End
    ) {
//        Text(
//            text = stringResourceAppContext(R.string.select_language),
//            style = MaterialTheme.typography.titleMedium
//        )
//        Spacer(modifier = Modifier.height(8.dp))

        Language.entries.forEach { language ->
            Row(
                modifier = Modifier.clickable {
                    onEvent(language)
                },
                verticalAlignment = Alignment.CenterVertically
            ) {
                RadioButton(
                    selected = currentLanguage == language,
                    onClick = { onEvent(language) }
                )
//                Spacer(modifier = Modifier.width(8.dp))
                Text(language.code)
            }
        }
    }
}

@Preview
@Composable
fun LanguageScreenPreview() {
    LanguageScreen(
        currentLanguage = Language.ENGLISH,
        onEvent = { },
    )
}
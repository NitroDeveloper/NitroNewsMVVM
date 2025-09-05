package com.nitro.infinite.nitronewsmvvm.presentation.navigation.components

import android.util.Log
import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.core.net.toUri
import coil3.compose.rememberAsyncImagePainter
import coil3.request.ImageRequest
import coil3.request.crossfade
import com.nitro.infinite.nitronewsmvvm.R
import com.nitro.infinite.nitronewsmvvm.domain.model.Language
import com.nitro.infinite.nitronewsmvvm.domain.model.Profile
import com.nitro.infinite.nitronewsmvvm.presentation.navigation.LocalizedContext
import com.nitro.infinite.nitronewsmvvm.presentation.screen.language.LanguageDropdown
import com.nitro.infinite.nitronewsmvvm.presentation.screen.profile.components.ProfileDetail
import com.nitro.infinite.nitronewsmvvm.presentation.util.stringResAppContext
import org.threeten.bp.LocalDate
import java.io.File

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainTopAppBar(
    titleRes: Int,
    profile: Profile?,
    currentLanguage: Language,
    onAvatarImgClick: () -> Unit,
    onLanguageSelected: (Language) -> Unit,
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(70.dp),
        contentAlignment = Alignment.Center
    ) {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {

            Row(
                modifier = Modifier.weight(1f),
                verticalAlignment = Alignment.CenterVertically,
            ) {

                val imageUri = profile?.imageUri?.toUri()
                Log.d("ImagePicker", "Saved image uri = $imageUri")
                Log.d("ImagePicker", "File exists = ${File(imageUri?.path ?: "").exists()}")

                Image(
                    painter = rememberAsyncImagePainter(
                        ImageRequest.Builder(LocalContext.current)
                            .data(imageUri ?: R.drawable.img_android_nitro)
                            .crossfade(true)
                            .build()
                    ),
                    contentDescription = null,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .size(34.dp)
                        .clip(CircleShape)
                        .border(
                            width = 1.7.dp,
                            shape = CircleShape,
                            color = MaterialTheme.colorScheme.primary
                        )
                        .clickable {
                            onAvatarImgClick()
                        }
                )

                Spacer(modifier = Modifier.width(12.dp))

                Column(
                    modifier = Modifier.weight(1f),
                ) {
                    Text(
                        text = stringResAppContext(titleRes),
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.Bold,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    ProfileDetail(profile = profile)
                }

            }

            LanguageDropdown(
                currentLanguage = currentLanguage,
                onLanguageSelected = onLanguageSelected
            )

        }
    }
}

@Preview(showBackground = true)
@Composable
fun MainTopAppBarPreview() {
    CompositionLocalProvider(LocalizedContext provides LocalContext.current) {
        MainTopAppBar(
            R.string.app_name,
            profile = Profile(
                id = 0,
                firstName = "Jameson",
                lastName = "Perez",
                birthday = LocalDate.parse("2538-04-12"),
                imageUri = null,
            ),
            currentLanguage = Language.ENGLISH,
            onAvatarImgClick = { },
            onLanguageSelected = { },
        )
    }
}
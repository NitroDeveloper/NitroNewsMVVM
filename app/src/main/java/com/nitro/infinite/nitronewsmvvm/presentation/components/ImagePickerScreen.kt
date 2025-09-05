package com.nitro.infinite.nitronewsmvvm.presentation.components

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ListItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil3.compose.rememberAsyncImagePainter
import coil3.request.CachePolicy
import coil3.request.ImageRequest
import com.nitro.infinite.nitronewsmvvm.R
import com.nitro.infinite.nitronewsmvvm.presentation.navigation.LocalizedContext
import com.nitro.infinite.nitronewsmvvm.presentation.util.copyUriToCache
import com.nitro.infinite.nitronewsmvvm.presentation.util.createTempUri
import com.nitro.infinite.nitronewsmvvm.presentation.util.stringResAppContext

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ImagePickerScreen(
    image: String?,
    onUpdateProfileImage: (String) -> Unit
) {
    val context = LocalContext.current
    var imageUri by remember { mutableStateOf<Uri?>(null) }

    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    var showSheet by remember { mutableStateOf(false) }

    // --- Camera ---
    val cameraLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.TakePicture()
    ) { success ->
        if (success && imageUri != null) {
            onUpdateProfileImage(imageUri.toString())
        }
    }

    // --- Gallery ---
    val galleryLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri ->
        copyUriToCache(context, uri ?: return@rememberLauncherForActivityResult)?.let { safeUri ->
            imageUri = safeUri
            onUpdateProfileImage(safeUri.toString())
        }
    }

    if (showSheet) {
        ModalBottomSheet(
            onDismissRequest = { showSheet = false },
            sheetState = sheetState
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
            ) {
                Text(
                    stringResAppContext(R.string.select_image_from),
                    style = MaterialTheme.typography.titleMedium,
                    modifier = Modifier.padding(bottom = 8.dp)
                )

                ListItem(
                    headlineContent = { Text("📷  " + stringResAppContext(R.string.camera)) },
                    modifier = Modifier.clickable {
                        showSheet = false
                        val newUri = createTempUri(context)
                        imageUri = newUri
                        cameraLauncher.launch(newUri)
                    }
                )
                ListItem(
                    headlineContent = { Text("🖼️  " + stringResAppContext(R.string.gallery)) },
                    modifier = Modifier.clickable {
                        showSheet = false
                        galleryLauncher.launch("image/*")
                    }
                )
                Spacer(Modifier.height(12.dp))
            }
        }
    }

    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Image(
            painter = rememberAsyncImagePainter(
                ImageRequest.Builder(context)
                    .data(image ?: R.drawable.img_android_nitro)
                    .diskCachePolicy(CachePolicy.DISABLED)
                    .memoryCachePolicy(CachePolicy.DISABLED)
                    .build()
            ),
            contentDescription = stringResource(R.string.select_image),
            modifier = Modifier
                .size(200.dp)
                .clip(RoundedCornerShape(24.dp))
                .border(
                    width = 1.7.dp,
                    shape = RoundedCornerShape(24.dp),
                    color = MaterialTheme.colorScheme.primary
                ),
            contentScale = ContentScale.Crop
        )

        Spacer(modifier = Modifier.height(16.dp))

        Button(onClick = { showSheet = true }) {
            Text(stringResAppContext(R.string.select_image))
        }
    }
}

@Preview(showBackground = true)
@Composable
fun MainTopAppBarPreview() {
    CompositionLocalProvider(LocalizedContext provides LocalContext.current) {
        ImagePickerScreen(
            image = null,
            onUpdateProfileImage = {}
        )
    }
}
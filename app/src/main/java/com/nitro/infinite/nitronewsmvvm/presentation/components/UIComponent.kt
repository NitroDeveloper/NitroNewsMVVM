package com.nitro.infinite.nitronewsmvvm.presentation.components

import android.content.Context
import android.content.Intent
import android.widget.Toast
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.LocalContext
import androidx.core.net.toUri
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.collectLatest

sealed class UIComponent {

    data class Toast(val message: String) : UIComponent()

    data class Dialog(
        val title: String,
        val message: String,
        val submitText: String,
        val dismissText: String,
        val onConfirm: () -> Unit
    ) : UIComponent()

    data class OpenBrowser(val url: String) : UIComponent()

    data class None(val message: String? = null) : UIComponent()

}

@Composable
fun UIEffectHandler(effectFlow: Flow<UIComponent>) {
    val context = LocalContext.current
    var dialogState by remember { mutableStateOf<UIComponent.Dialog?>(null) }

    LaunchedEffect(Unit) {
        effectFlow.collectLatest { effect ->
            when (effect) {
                is UIComponent.Toast -> {
                    Toast.makeText(context, effect.message, Toast.LENGTH_SHORT).show()
                }

                is UIComponent.Dialog -> {
                    dialogState = effect
                }

                is UIComponent.OpenBrowser -> {
                    openBrowser(context, effect.url)
                }

                is UIComponent.None -> Unit
            }
        }
    }

    dialogState?.let { dialog ->
        DialogMessageBox(
            title = dialog.title,
            message = dialog.message,
            submitText = dialog.submitText,
            dismissText = dialog.dismissText,
            onDismiss = { dialogState = null },
            onConfirm = {
                dialog.onConfirm.invoke()
                dialogState = null
            }
        )
    }
}

@Composable
fun DialogMessageBox(
    title: String,
    message: String,
    submitText: String,
    dismissText: String,
    onDismiss: () -> Unit,
    onConfirm: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(title) },
        text = { Text(message) },
        confirmButton = {
            TextButton(onClick = onConfirm) {
                Text(submitText)
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text(dismissText)
            }
        }
    )
}

fun openBrowser(context: Context, url: String) {
    runCatching {
        val intent = Intent(Intent.ACTION_VIEW, url.toUri())
        if (intent.resolveActivity(context.packageManager) != null) {
            context.startActivity(intent)
        }
    }
}

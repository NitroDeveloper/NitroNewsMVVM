package com.nitro.infinite.nitronewsmvvm.presentation.components

import android.widget.Toast
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.platform.LocalContext
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.collectLatest

sealed class UIComponent {

    data class Toast(val message: String) : UIComponent()

    data class Dialog(val title: String, val message: String) : UIComponent()

    data class None(val message: String? = null) : UIComponent()

}

@Composable
fun UIEffectHandler(effectFlow: Flow<UIComponent>) {
    val context = LocalContext.current

    LaunchedEffect(Unit) {
        effectFlow.collectLatest { effect ->
            when (effect) {
                is UIComponent.Toast -> {
                    Toast.makeText(context, effect.message, Toast.LENGTH_SHORT).show()
                }

                is UIComponent.Dialog -> {
                    // Handle dialog if needed
                }

                is UIComponent.None -> Unit
            }
        }
    }
}
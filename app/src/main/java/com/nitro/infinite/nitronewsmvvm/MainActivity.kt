package com.nitro.infinite.nitronewsmvvm

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.nitro.infinite.nitronewsmvvm.presentation.navigation.composable.NavGraph
import com.nitro.infinite.nitronewsmvvm.presentation.theme.NitroNewsMVVMTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            NitroNewsMVVMTheme {
                NavGraph()
            }
        }
    }
}

package com.nitro.infinite.nitronewsmvvm.presentation.screen.profile

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.nitro.infinite.nitronewsmvvm.R
import com.nitro.infinite.nitronewsmvvm.presentation.components.AppTopAppBar
import com.nitro.infinite.nitronewsmvvm.presentation.components.UiState
import com.nitro.infinite.nitronewsmvvm.presentation.navigation.LocalizedContext
import com.nitro.infinite.nitronewsmvvm.presentation.screen.profile.components.ProfileForm
import com.nitro.infinite.nitronewsmvvm.presentation.theme.NitroNewsMVVMTheme
import com.nitro.infinite.nitronewsmvvm.presentation.util.stringResAppContext

@Composable
fun ProfileScreen(
    state: ProfileState,
    onBackClick: () -> Unit,
    event: (ProfileEvent) -> Unit,
) {
    Column(
        modifier = Modifier.fillMaxSize()
    ) {
        AppTopAppBar(
            title = stringResAppContext(R.string.my_profile),
            onBackClick = onBackClick
        )
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
        ) {
            ProfileForm(
                profile = state.profile,
                event = event,
                onRegisterClick = { profile ->
                    event(ProfileEvent.UpsertProfile(profile = profile))
                }
            )
        }
    }
}

//@Preview(
//    name = "Phone",
//    showBackground = true,
//    widthDp = 411, //360, 411
//    heightDp = 891,//640, 891
//)
//@Preview(
//    name = "Tablet",
//    showBackground = true,
//    widthDp = 600,
//    heightDp = 1024
//)
@Preview(showBackground = true)
@Composable
fun ProfileScreenPreview() {
    CompositionLocalProvider(LocalizedContext provides LocalContext.current) {
        NitroNewsMVVMTheme {
            ProfileScreen(
                state = ProfileState(
                    status = UiState.Success,
                ),
                onBackClick = {},
                event = {}
            )
        }
    }
}
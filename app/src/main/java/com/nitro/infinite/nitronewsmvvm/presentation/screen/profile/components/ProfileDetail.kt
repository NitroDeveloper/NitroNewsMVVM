package com.nitro.infinite.nitronewsmvvm.presentation.screen.profile.components

import androidx.compose.foundation.layout.Row
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextOverflow
import com.nitro.infinite.nitronewsmvvm.R
import com.nitro.infinite.nitronewsmvvm.domain.model.Profile
import com.nitro.infinite.nitronewsmvvm.presentation.util.stringResAppContext

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileDetail(profile: Profile?) {
    profile?.firstName?.let {
        Row {
            Text(
                text = stringResAppContext(R.string.hello_prefix),
                modifier = Modifier.alignByBaseline(),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                overflow = TextOverflow.Ellipsis,
                maxLines = 1,
            )
            Text(
                text = profile.firstName + " " + profile.lastName,
                modifier = Modifier.alignByBaseline(),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                overflow = TextOverflow.Ellipsis,
                maxLines = 1,
            )
        }
    }
}
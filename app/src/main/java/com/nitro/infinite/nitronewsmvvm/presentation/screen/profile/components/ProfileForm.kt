package com.nitro.infinite.nitronewsmvvm.presentation.screen.profile.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.Button
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.nitro.infinite.nitronewsmvvm.R
import com.nitro.infinite.nitronewsmvvm.domain.model.Profile
import com.nitro.infinite.nitronewsmvvm.presentation.components.ImagePickerScreen
import com.nitro.infinite.nitronewsmvvm.presentation.screen.profile.ProfileEvent
import com.nitro.infinite.nitronewsmvvm.presentation.util.stringResAppContext
import com.nitro.infinite.nitronewsmvvm.presentation.util.toLocalDateFromUtc
import com.nitro.infinite.nitronewsmvvm.presentation.util.toUtcStartOfDayMillis
import org.threeten.bp.LocalDate

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileForm(
    profile: Profile?,
    event: (ProfileEvent) -> Unit,
    onRegisterClick: (Profile) -> Unit,
) {
    var firstName by remember { mutableStateOf("") }
    var lastName by remember { mutableStateOf("") }
    var birthDate by remember { mutableStateOf<LocalDate?>(null) }
    var showDatePicker by remember { mutableStateOf(false) }

    val birthdayMillis = profile?.birthday
        ?.toUtcStartOfDayMillis()
        ?: System.currentTimeMillis()
    val datePickerState = rememberDatePickerState(
        initialSelectedDateMillis = birthdayMillis
    )

    LaunchedEffect(profile) {
        profile?.let {
            firstName = it.firstName.orEmpty()
            lastName = it.lastName.orEmpty()
            birthDate = it.birthday
        }
    }

    if (showDatePicker) {
        DatePickerDialog(
            onDismissRequest = { showDatePicker = false },
            confirmButton = {
                TextButton(
                    onClick = {
                        birthDate = datePickerState.selectedDateMillis?.toLocalDateFromUtc()
                        showDatePicker = false
                    }
                ) {
                    Text(stringResAppContext(R.string.confirm))
                }
            },
            dismissButton = {
                TextButton(onClick = { showDatePicker = false }) {
                    Text(stringResAppContext(R.string.cancel))
                }
            },
        ) {
            DatePicker(state = datePickerState)
        }
    }

    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        ImagePickerScreen(
            image = profile?.imageUri,
            onUpdateProfileImage = { imageUri ->
                event(ProfileEvent.UpdateImageProfile(imageUri = imageUri))
            }
        )

        OutlinedTextField(
            value = firstName,
            onValueChange = {
                firstName = it
            },
            label = { Text(stringResAppContext(R.string.firstname)) },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = lastName,
            onValueChange = {
                lastName = it
            },
            label = { Text(stringResAppContext(R.string.surname)) },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = birthDate?.toString() ?: "",
            onValueChange = {},
            label = { Text(stringResAppContext(R.string.select_birthday)) },
            readOnly = true,
            trailingIcon = {
                Icon(
                    imageVector = Icons.Default.Edit,
                    contentDescription = stringResource(R.string.select_birthday),
                    modifier = Modifier.clickable { showDatePicker = true }
                )
            },
            modifier = Modifier.fillMaxWidth()
        )

        Button(
            onClick = {
                birthDate?.let {
                    onRegisterClick(
                        Profile(
                            id = 0,
                            firstName = firstName,
                            lastName = lastName,
                            birthday = it,
                            imageUri = profile?.imageUri
                        )
                    )
                }
            },
            enabled = firstName.isNotBlank() && lastName.isNotBlank() && birthDate != null,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                stringResAppContext(R.string.update_profile),
                modifier = Modifier.padding(6.dp)
            )
        }
    }
}
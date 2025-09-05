package com.nitro.infinite.nitronewsmvvm.domain.model

import android.os.Parcelable
import androidx.room.Entity
import androidx.room.PrimaryKey
import kotlinx.parcelize.Parcelize
import org.threeten.bp.LocalDate

@Parcelize
@Entity
data class Profile(
    @PrimaryKey
    val id: Int?,
    val firstName: String?,
    val lastName: String?,
    val birthday: LocalDate?,
    val imageUri: String?,
) : Parcelable
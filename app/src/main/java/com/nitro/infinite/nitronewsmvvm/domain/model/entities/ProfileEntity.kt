package com.nitro.infinite.nitronewsmvvm.domain.model.entities

import androidx.room.Entity
import androidx.room.PrimaryKey
import org.threeten.bp.LocalDate

@Entity(tableName = "profile")
data class ProfileEntity(
    @PrimaryKey val id: Int? = 0,
    val firstName: String?,
    val lastName: String?,
    val birthday: LocalDate?,
    val imageUri: String?,
)
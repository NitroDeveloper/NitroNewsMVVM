package com.nitro.infinite.nitronewsmvvm.data.mapper

import com.nitro.infinite.nitronewsmvvm.domain.model.Profile
import com.nitro.infinite.nitronewsmvvm.domain.model.entities.ProfileEntity

object ProfileMapper {

    fun Profile.toEntity() = ProfileEntity(
        id = id,
        firstName = firstName,
        lastName = lastName,
        birthday = birthday,
        imageUri = imageUri,
    )

    fun ProfileEntity?.toModel(): Profile? {
        return this?.let {
            Profile(
                id = id,
                firstName = firstName,
                lastName = lastName,
                birthday = birthday,
                imageUri = imageUri,
            )
        }
    }

}
package com.nitro.infinite.nitronewsmvvm.domain.usecase

import com.nitro.infinite.nitronewsmvvm.data.local.ProfileDao
import javax.inject.Inject

class UpdateImageProfileUseCase @Inject constructor(
    private val profileDao: ProfileDao
) {
    suspend operator fun invoke(imageUri: String) {
        return profileDao.updateImageUri(id = 0, imageUri = imageUri)
    }
}
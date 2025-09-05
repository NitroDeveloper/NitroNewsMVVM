package com.nitro.infinite.nitronewsmvvm.domain.usecase

import com.nitro.infinite.nitronewsmvvm.data.local.ProfileDao
import com.nitro.infinite.nitronewsmvvm.data.mapper.ProfileMapper.toEntity
import com.nitro.infinite.nitronewsmvvm.domain.model.Profile
import javax.inject.Inject

class UpsertLocalProfileUseCase @Inject constructor(
    private val profileDao: ProfileDao
) {
    suspend operator fun invoke(profile: Profile) {
        return profileDao.upsert(profile = profile.toEntity())
    }
}
package com.nitro.infinite.nitronewsmvvm.domain.usecase

import com.nitro.infinite.nitronewsmvvm.data.local.ProfileDao
import com.nitro.infinite.nitronewsmvvm.data.mapper.ProfileMapper.toModel
import com.nitro.infinite.nitronewsmvvm.domain.model.Profile
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject


class GetLocalProfileUseCase @Inject constructor(
    private val profileDao: ProfileDao
) {
    operator fun invoke(): Flow<Profile?> {
        return profileDao.get().map { entity ->
            entity?.toModel()
        }
    }
}

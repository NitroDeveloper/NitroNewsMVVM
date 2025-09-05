package com.nitro.infinite.nitronewsmvvm.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.nitro.infinite.nitronewsmvvm.domain.model.entities.ProfileEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface ProfileDao {
    @Query("SELECT * FROM profile")
    fun get(): Flow<ProfileEntity?>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsert(profile: ProfileEntity)


    @Query("UPDATE profile SET imageUri = :imageUri WHERE id = :id")
    suspend fun updateImageUri(id: Int, imageUri: String?)
}
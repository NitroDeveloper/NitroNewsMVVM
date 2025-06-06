package com.nitro.infinite.nitronewsmvvm.domain.model


import android.os.Parcelable
import kotlinx.parcelize.Parcelize
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Parcelize
@Serializable
data class Source(
    @SerialName("id")
    val id: String? = "",
    @SerialName("name")
    val name: String? = ""
) : Parcelable
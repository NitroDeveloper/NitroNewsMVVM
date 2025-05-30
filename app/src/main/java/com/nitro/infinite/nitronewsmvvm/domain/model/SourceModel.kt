package com.nitro.infinite.nitronewsmvvm.domain.model


import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class SourceModel(
    @SerialName("id")
    val id: String? = "",
    @SerialName("name")
    val name: String? = ""
)
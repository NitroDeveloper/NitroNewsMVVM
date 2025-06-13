package com.nitro.infinite.nitronewsmvvm.data.local

import androidx.room.ProvidedTypeConverter
import androidx.room.TypeConverter
import com.nitro.infinite.nitronewsmvvm.domain.model.Source
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json

@ProvidedTypeConverter
class NewsTypeConvertor {

    @TypeConverter
    fun sourceToJson(source: Source): String {
        return Json.encodeToString(source)
    }

    @TypeConverter
    fun jsonToSource(json: String): Source {
        return Json.decodeFromString(json)
    }

}
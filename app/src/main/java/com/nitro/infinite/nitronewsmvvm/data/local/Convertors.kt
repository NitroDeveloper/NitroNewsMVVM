package com.nitro.infinite.nitronewsmvvm.data.local

import androidx.room.ProvidedTypeConverter
import androidx.room.TypeConverter
import com.nitro.infinite.nitronewsmvvm.domain.model.Source
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json
import org.threeten.bp.LocalDate

@ProvidedTypeConverter
class Convertors {

    @TypeConverter
    fun sourceToJson(source: Source): String {
        return Json.encodeToString(source)
    }

    @TypeConverter
    fun jsonToSource(json: String): Source {
        return Json.decodeFromString(json)
    }

    @TypeConverter
    fun fromLocalDate(date: LocalDate?): String? {
        return date?.toString()
    }

    @TypeConverter
    fun toLocalDate(dateString: String?): LocalDate? {
        return dateString?.let { LocalDate.parse(it) }
    }

}
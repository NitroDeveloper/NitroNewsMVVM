package com.nitro.infinite.nitronewsmvvm.data.local

import androidx.room.ProvidedTypeConverter
import androidx.room.TypeConverter
import com.nitro.infinite.nitronewsmvvm.domain.model.Source
//import kotlinx.serialization.encodeToString
//import kotlinx.serialization.json.Json

@ProvidedTypeConverter
class NewsTypeConvertor {

//    @TypeConverter
//    fun sourceToJson(source: Source): String {
//        return Json.encodeToString(source)
//    }
//
//    @TypeConverter
//    fun jsonToSource(json: String): Source {
//        return Json.decodeFromString(json)
//    }

    @TypeConverter
    fun sourceToString(source: Source): String{
        return "${source.id},${source.name}"
    }

    @TypeConverter
    fun stringToSource(source: String): Source{
        return source.split(',').let { sourceArray ->
              Source(id = sourceArray[0], name = sourceArray[1])
        }
    }
}
package com.example.thecodecup.data.local

import androidx.room.TypeConverter
import com.example.thecodecup.data.model.ItemType
import org.json.JSONObject

class Converters {
    @TypeConverter
    fun fromItemType(type: ItemType): String = type.name

    @TypeConverter
    fun toItemType(value: String): ItemType = ItemType.valueOf(value)

    @TypeConverter
    fun fromStringMap(map: Map<String, String>): String {
        return JSONObject(map).toString()
    }

    @TypeConverter
    fun toStringMap(value: String): Map<String, String> {
        val map = mutableMapOf<String, String>()
        val json = JSONObject(value)
        for (key in json.keys()) {
            map[key] = json.getString(key)
        }
        return map
    }
}

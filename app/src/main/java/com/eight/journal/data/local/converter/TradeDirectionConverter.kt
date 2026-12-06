package com.eight.journal.data.local.converter

import androidx.room.TypeConverter
import com.eight.journal.domain.model.TradeDirection

class TradeDirectionConverter {
    @TypeConverter
    fun fromString(value: String?): TradeDirection? {
        return value?.let { TradeDirection.valueOf(it) }
    }

    @TypeConverter
    fun toString(direction: TradeDirection?): String? {
        return direction?.name
    }
}
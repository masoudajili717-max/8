package com.eight.journal.data.local.converter

import androidx.room.TypeConverter
import com.eight.journal.domain.model.TradeResult

class TradeResultConverter {
    @TypeConverter
    fun fromString(value: String?): TradeResult? {
        return value?.let { TradeResult.valueOf(it) }
    }

    @TypeConverter
    fun toString(result: TradeResult?): String? {
        return result?.name
    }
}
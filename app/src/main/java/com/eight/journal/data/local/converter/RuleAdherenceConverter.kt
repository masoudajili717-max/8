package com.eight.journal.data.local.converter

import androidx.room.TypeConverter
import com.eight.journal.domain.model.RuleAdherence

class RuleAdherenceConverter {
    @TypeConverter
    fun fromInt(value: Int?): RuleAdherence? {
        return value?.let { RuleAdherence.fromValue(it) }
    }

    @TypeConverter
    fun toInt(adherence: RuleAdherence?): Int? {
        return adherence?.value
    }
}
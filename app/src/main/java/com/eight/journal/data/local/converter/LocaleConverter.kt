package com.eight.journal.data.local.converter

import androidx.room.TypeConverter
import java.util.Locale

class LocaleConverter {
    @TypeConverter
    fun fromString(value: String?): Locale? {
        return value?.let { Locale.forLanguageTag(it) }
    }

    @TypeConverter
    fun toString(locale: Locale?): String? {
        return locale?.toLanguageTag()
    }
}
package com.eight.journal.data.local.converter

import androidx.room.TypeConverter
import com.eight.journal.domain.model.ThemeMode

class ThemeModeConverter {
    @TypeConverter
    fun fromString(value: String?): ThemeMode? {
        return value?.let { ThemeMode.valueOf(it) }
    }

    @TypeConverter
    fun toString(mode: ThemeMode?): String? {
        return mode?.name
    }
}
package com.eight.journal.data.local.converter

import androidx.room.TypeConverter
import com.eight.journal.domain.model.MentalState

class MentalStateConverter {
    @TypeConverter
    fun fromInt(value: Int?): MentalState? {
        return value?.let { MentalState.fromValue(it) }
    }

    @TypeConverter
    fun toInt(state: MentalState?): Int? {
        return state?.value
    }
}
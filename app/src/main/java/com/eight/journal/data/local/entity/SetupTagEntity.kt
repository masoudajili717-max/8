package com.eight.journal.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.TypeConverters
import com.eight.journal.data.local.converter.DateTimeConverter
import kotlinx.datetime.LocalDateTime

@Entity(tableName = "setup_tags")
@TypeConverters(DateTimeConverter::class)
data class SetupTagEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val name: String,
    val color: Int,
    val isActive: Boolean,
    val createdAt: LocalDateTime,
    val updatedAt: LocalDateTime
) {
    fun toDomain(): com.eight.journal.domain.model.SetupTag {
        return com.eight.journal.domain.model.SetupTag(
            id = id,
            name = name,
            color = color,
            isActive = isActive,
            createdAt = createdAt,
            updatedAt = updatedAt
        )
    }

    companion object {
        fun fromDomain(tag: com.eight.journal.domain.model.SetupTag): SetupTagEntity {
            return SetupTagEntity(
                id = tag.id,
                name = tag.name,
                color = tag.color,
                isActive = tag.isActive,
                createdAt = tag.createdAt,
                updatedAt = tag.updatedAt
            )
        }
    }
}
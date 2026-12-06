package com.eight.journal.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.TypeConverters
import com.eight.journal.data.local.converter.DateTimeConverter
import kotlinx.datetime.LocalDateTime

@Entity(tableName = "rules")
@TypeConverters(DateTimeConverter::class)
data class RuleEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val title: String,
    val description: String?,
    val category: String,
    val isActive: Boolean,
    val createdAt: LocalDateTime,
    val updatedAt: LocalDateTime
) {
    fun toDomain(): com.eight.journal.domain.model.Rule {
        return com.eight.journal.domain.model.Rule(
            id = id,
            title = title,
            description = description,
            category = category,
            isActive = isActive,
            createdAt = createdAt,
            updatedAt = updatedAt
        )
    }

    companion object {
        fun fromDomain(rule: com.eight.journal.domain.model.Rule): RuleEntity {
            return RuleEntity(
                id = rule.id,
                title = rule.title,
                description = rule.description,
                category = rule.category,
                isActive = rule.isActive,
                createdAt = rule.createdAt,
                updatedAt = rule.updatedAt
            )
        }
    }
}
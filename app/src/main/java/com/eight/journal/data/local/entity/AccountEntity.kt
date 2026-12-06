package com.eight.journal.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.TypeConverters
import com.eight.journal.data.local.converter.DateTimeConverter
import kotlinx.datetime.LocalDateTime

@Entity(tableName = "accounts")
@TypeConverters(DateTimeConverter::class)
data class AccountEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val name: String,
    val currency: String,
    val initialBalance: Double,
    val currentBalance: Double,
    val isDefault: Boolean,
    val createdAt: LocalDateTime,
    val updatedAt: LocalDateTime
) {
    fun toDomain(): com.eight.journal.domain.model.Account {
        return com.eight.journal.domain.model.Account(
            id = id,
            name = name,
            currency = currency,
            initialBalance = initialBalance,
            currentBalance = currentBalance,
            isDefault = isDefault,
            createdAt = createdAt,
            updatedAt = updatedAt
        )
    }

    companion object {
        fun fromDomain(account: com.eight.journal.domain.model.Account): AccountEntity {
            return AccountEntity(
                id = account.id,
                name = account.name,
                currency = account.currency,
                initialBalance = account.initialBalance,
                currentBalance = account.currentBalance,
                isDefault = account.isDefault,
                createdAt = account.createdAt,
                updatedAt = account.updatedAt
            )
        }
    }
}
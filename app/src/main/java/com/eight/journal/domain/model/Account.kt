package com.eight.journal.domain.model

import kotlinx.datetime.LocalDateTime

data class Account(
    val id: Long = 0,
    val name: String,
    val currency: String,
    val initialBalance: Double,
    val currentBalance: Double,
    val isDefault: Boolean = false,
    val createdAt: LocalDateTime = LocalDateTime.now(),
    val updatedAt: LocalDateTime = LocalDateTime.now()
) {
    fun copyWithUpdatedBalance(newBalance: Double): Account {
        return copy(currentBalance = newBalance, updatedAt = LocalDateTime.now())
    }
}
package com.eight.journal.domain.model

import kotlinx.datetime.LocalDateTime

data class Rule(
    val id: Long = 0,
    val title: String,
    val description: String? = null,
    val category: String = "General",
    val isActive: Boolean = true,
    val createdAt: LocalDateTime = LocalDateTime.now(),
    val updatedAt: LocalDateTime = LocalDateTime.now()
) {
    fun toggleActive(): Rule {
        return copy(isActive = !isActive, updatedAt = LocalDateTime.now())
    }
}
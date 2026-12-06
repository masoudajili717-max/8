package com.eight.journal.domain.model

import kotlinx.datetime.LocalDateTime

data class SetupTag(
    val id: Long = 0,
    val name: String,
    val color: Int = 0xFFC0C0C0,
    val isActive: Boolean = true,
    val createdAt: LocalDateTime = LocalDateTime.now(),
    val updatedAt: LocalDateTime = LocalDateTime.now()
)
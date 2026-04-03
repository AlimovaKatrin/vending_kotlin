package com.vending.warehouse.dto

import java.time.LocalDateTime

data class WarehouseResponseDto(
    val id: Long,
    val name: String,
    val address: String,
    val isActive: Boolean,
    val createdAt: LocalDateTime,
    val updatedAt: LocalDateTime,
)

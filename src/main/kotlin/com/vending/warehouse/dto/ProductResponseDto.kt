package com.vending.warehouse.dto

import java.math.BigDecimal
import java.time.LocalDateTime

data class ProductResponseDto(
    val id: Long,
    val name: String,
    val price: BigDecimal,
    val description: String?,
    val isActive: Boolean,
    val createdAt: LocalDateTime,
    val updatedAt: LocalDateTime,
)
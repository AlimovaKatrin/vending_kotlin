package com.vending.warehouse.dto

import java.time.LocalDateTime

data class StockResponseDto(
    val id: Long,
    val productId: Long,
    val productName: String,
    val warehouseId: Long,
    val warehouseName: String,
    val quantity: Int,
    val minQuantity: Int?,
    val updatedAt: LocalDateTime,
)
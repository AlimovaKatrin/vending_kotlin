package com.vending.warehouse.dto

import jakarta.validation.constraints.NotNull
import jakarta.validation.constraints.PositiveOrZero

data class AddToStockRequestDto(
    @NotNull(message = "Product ID is required")
    val productId: Long,
    @NotNull(message = "Warehouse ID is required")
    val warehouseId: Long,
    @NotNull(message = "Quantity is required")
    val quantity: Int,
    @PositiveOrZero(message = "Quantity must be positive or zero")
    val minQuantity: Int?
)
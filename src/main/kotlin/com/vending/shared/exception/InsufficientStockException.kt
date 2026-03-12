package com.vending.shared.exception

class InsufficientStockException(
    productId: Long,
    warehouseId: Long,
    requested: Int,
    available: Int,
) : RuntimeException(
        "Insufficient stock for product $productId in warehouse $warehouseId. Requested: $requested, Available: $available",
    )

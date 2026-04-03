package com.vending.warehouse.mapper

import com.vending.warehouse.dto.StockResponseDto
import com.vending.warehouse.model.Stock
import org.springframework.stereotype.Component

@Component
class StockMapper {
    fun toDto(stock: Stock): StockResponseDto =
        StockResponseDto(
            id = stock.id!!,
            productId = stock.product.id!!,
            productName = stock.product.name,
            warehouseId = stock.warehouse.id!!,
            warehouseName = stock.warehouse.name,
            quantity = stock.quantity,
            minQuantity = stock.minQuantity,
            updatedAt = stock.updatedAt,
        )

    fun toDtoList(stocks: List<Stock>): List<StockResponseDto> = stocks.map { toDto(it) }
}

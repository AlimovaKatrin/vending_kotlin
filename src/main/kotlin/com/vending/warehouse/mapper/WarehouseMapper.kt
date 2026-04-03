package com.vending.warehouse.mapper

import com.vending.warehouse.dto.WarehouseResponseDto
import com.vending.warehouse.model.Warehouse
import org.springframework.stereotype.Component

@Component
class WarehouseMapper {
    fun toDto(warehouse: Warehouse): WarehouseResponseDto =
        WarehouseResponseDto(
            id = warehouse.id!!,
            name = warehouse.name,
            address = warehouse.address,
            isActive = warehouse.isActive,
            createdAt = warehouse.createdAt,
            updatedAt = warehouse.updatedAt,
        )

    fun toDtoList(warehouses: List<Warehouse>): List<WarehouseResponseDto> = warehouses.map { toDto(it) }
}

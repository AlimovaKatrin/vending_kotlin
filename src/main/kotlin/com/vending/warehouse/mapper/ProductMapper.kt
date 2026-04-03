package com.vending.warehouse.mapper

import com.vending.warehouse.dto.CreateProductRequestDto
import com.vending.warehouse.dto.ProductResponseDto
import com.vending.warehouse.model.Product
import org.springframework.stereotype.Component
import java.time.LocalDateTime

@Component
class ProductMapper {
    fun toEntity(dto: CreateProductRequestDto): Product =
        Product().apply {
            name = dto.name
            price = dto.price
            description = dto.description
            isActive = dto.isActive ?: true
        }

    fun toDto(product: Product): ProductResponseDto =
        ProductResponseDto(
            id = product.id!!,
            name = product.name,
            price = product.price,
            description = product.description,
            isActive = product.isActive,
            createdAt = product.createdAt,
            updatedAt = product.updatedAt,
        )

    fun toDtoList(products: List<Product>): List<ProductResponseDto> = products.map { toDto(it) }

    fun updateEntity(
        product: Product,
        dto: CreateProductRequestDto,
    ): Product =
        product.apply {
            name = dto.name
            price = dto.price
            description = dto.description
            dto.isActive?.let { isActive = it }
            updatedAt = LocalDateTime.now()
        }
}

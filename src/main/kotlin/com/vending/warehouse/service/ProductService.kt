package com.vending.warehouse.service

import com.vending.warehouse.dto.CreateProductRequestDto
import com.vending.warehouse.mapper.ProductMapper
import com.vending.warehouse.model.Product
import com.vending.warehouse.repository.ProductRepository
import org.springframework.stereotype.Service

@Service
class ProductService(
    val productRepository: ProductRepository,
    val productMapper: ProductMapper
) {
    fun createProduct(product: CreateProductRequestDto): Product {
        val productEntity = productMapper.toEntity(product)
        return productRepository.save(productEntity)
    }
}
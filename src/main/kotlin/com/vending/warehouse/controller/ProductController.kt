package com.vending.warehouse.controller

import com.vending.warehouse.dto.CreateProductRequestDto
import com.vending.warehouse.model.Product
import com.vending.warehouse.service.ProductService
import jakarta.validation.Valid
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

interface ProductController {
    fun create(product: CreateProductRequestDto): Product
    fun getAllProduct(): List<Any>
}

@RestController
@RequestMapping("/api/products")
class ProductControllerImpl(private val productService: ProductService) : ProductController {
    @GetMapping()
    override fun getAllProduct(): List<Any> {
        return listOf("fdfdf dfdf")
    }

    @PostMapping
    override fun create(@Valid @RequestBody product: CreateProductRequestDto): Product {
        return productService.createProduct(product)
    }

}
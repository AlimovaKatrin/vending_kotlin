package com.vending.warehouse.dto

import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.NotNull
import jakarta.validation.constraints.Positive
import java.math.BigDecimal

data class CreateProductRequestDto(
    @field:NotBlank(message = "Product name is required")
    val name: String,
    @field:NotNull(message = "Price is required")
    @field:Positive(message = "Price must be positive")
    val price: BigDecimal,
    val description: String? = null,
    val isActive: Boolean? = true,
)

package com.vending.warehouse.repository

import com.vending.warehouse.model.Stock
import org.springframework.data.jpa.repository.JpaRepository

interface StockRepository : JpaRepository<Stock, Long>
package com.vending.warehouse.repository

import com.vending.warehouse.model.Warehouse
import org.springframework.data.jpa.repository.JpaRepository

interface WarehouseRepository : JpaRepository<Warehouse, Long>
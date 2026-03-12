package com.vending.warehouse.model

import jakarta.persistence.*
import java.time.LocalDateTime

@Entity
@Table(name = "warehouses")
class Warehouse {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long? = null

    @Column(nullable = false)
    var name: String = ""

    @Column(nullable = false, columnDefinition = "TEXT")
    var address: String = ""

    @Column(name = "is_active", nullable = false)
    var isActive: Boolean = true

    @Column(name = "created_at", nullable = false, updatable = false)
    val createdAt: LocalDateTime = LocalDateTime.now()

    @Column(name = "updated_at", nullable = false)
    var updatedAt: LocalDateTime = LocalDateTime.now()
}
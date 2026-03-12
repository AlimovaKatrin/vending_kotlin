package com.vending.shared.exception

class ResourceNotFoundException(
    resourceType: String,
    id: Long,
) : RuntimeException("$resourceType with id $id not found")

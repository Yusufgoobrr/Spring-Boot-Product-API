package org.amigoscode.product;

import jakarta.persistence.Column;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

public record ProductResponseDTO(
        UUID id,
        String name,
        String description,
        BigDecimal price,
        String imageUrl,
        Integer stockLevel,
        Instant createdAt,
        Instant updatedAt,
        Instant deletedAt
){

}

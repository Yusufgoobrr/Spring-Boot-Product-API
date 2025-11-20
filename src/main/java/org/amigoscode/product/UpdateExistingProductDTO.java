package org.amigoscode.product;

import jakarta.validation.constraints.*;
import org.aspectj.bridge.Message;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

public record UpdateExistingProductDTO(UUID id,
                                       @NotBlank
                                       @Size(min = 2,max = 500)
                                       String name,
                                       String description,
                                       @NotNull
                                       @DecimalMin(value = "0.1", message = "The price cant be less than 1 cents.")
                                       BigDecimal price,
                                       String imageUrl,
                                       @NotNull
                                       @Min(value = 1)
                                       Integer stockLevel) {
}

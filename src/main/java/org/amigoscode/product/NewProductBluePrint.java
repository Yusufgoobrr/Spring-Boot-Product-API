package org.amigoscode.product;

import jakarta.validation.constraints.*;

import java.math.BigDecimal;

public record NewProductBluePrint(
        @NotBlank
        @Size(min = 2, max = 50, message = "Name must be between 2 and 50 characters")
        String name,
        @Size(min = 1)
        String description,
        @NotNull(message = "The price is required.")
        @DecimalMin(value = "0.1",message = "The minimum value must be greater than 1 cent.")
        BigDecimal price,
        @NotNull
        @Min(value = 1, message = "The stock level cant be 0")
        Integer stockLevel,
        String imageUrl
) {
}

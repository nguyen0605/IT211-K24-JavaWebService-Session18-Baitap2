package com.example.bt2.dto.product;

import java.math.BigDecimal;
import lombok.Builder;

@Builder
public record ProductResponse(
    Long id,
    String name,
    String description,
    BigDecimal price,
    String size,
    String toppings
) {
}


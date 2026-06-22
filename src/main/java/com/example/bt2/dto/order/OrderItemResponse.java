package com.example.bt2.dto.order;

import java.math.BigDecimal;
import lombok.Builder;

@Builder
public record OrderItemResponse(
    Long productId,
    String productName,
    Integer quantity,
    BigDecimal priceBuy
) {
}


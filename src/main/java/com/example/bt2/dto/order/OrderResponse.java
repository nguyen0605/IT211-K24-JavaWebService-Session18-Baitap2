package com.example.bt2.dto.order;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import lombok.Builder;

@Builder
public record OrderResponse(
    Long id,
    String customerEmail,
    LocalDateTime createdDate,
    String status,
    BigDecimal totalMoney,
    List<OrderItemResponse> items
) {
}


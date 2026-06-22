package com.example.bt2.dto.report;

import java.math.BigDecimal;
import lombok.Builder;

@Builder
public record RevenueReportResponse(
    String type,
    String period,
    BigDecimal revenue
) {
}


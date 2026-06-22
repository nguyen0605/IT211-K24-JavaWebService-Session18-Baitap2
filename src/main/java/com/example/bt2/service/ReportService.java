package com.example.bt2.service;

import com.example.bt2.domain.Order;
import com.example.bt2.dto.report.RevenueReportResponse;
import com.example.bt2.exception.BadRequestException;
import java.math.BigDecimal;
import java.time.format.DateTimeFormatter;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ReportService {

    private final OrderService orderService;

    public List<RevenueReportResponse> getRevenueReport(String type) {
        String normalizedType = type == null ? "month" : type.trim().toLowerCase();
        List<Order> completedOrders = orderService.getCompletedOrders();

        Map<String, BigDecimal> grouped = switch (normalizedType) {
            case "day" -> groupByDay(completedOrders);
            case "month" -> groupByMonth(completedOrders);
            case "year" -> groupByYear(completedOrders);
            default -> throw new BadRequestException("type chá»‰ cháº¥p nháº­n: day, month hoáº·c year");
        };

        return grouped.entrySet().stream()
            .map(entry -> RevenueReportResponse.builder()
                .type(normalizedType)
                .period(entry.getKey())
                .revenue(entry.getValue())
                .build())
            .toList();
    }

    private Map<String, BigDecimal> groupByDay(List<Order> orders) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        Map<String, BigDecimal> result = new LinkedHashMap<>();
        orders.stream()
            .sorted((a, b) -> a.getCreatedDate().compareTo(b.getCreatedDate()))
            .forEach(order -> result.merge(order.getCreatedDate().format(formatter), order.getTotalMoney(), BigDecimal::add));
        return result;
    }

    private Map<String, BigDecimal> groupByMonth(List<Order> orders) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM/yyyy");
        Map<String, BigDecimal> result = new LinkedHashMap<>();
        orders.stream()
            .sorted((a, b) -> a.getCreatedDate().compareTo(b.getCreatedDate()))
            .forEach(order -> result.merge(order.getCreatedDate().format(formatter), order.getTotalMoney(), BigDecimal::add));
        return result;
    }

    private Map<String, BigDecimal> groupByYear(List<Order> orders) {
        Map<String, BigDecimal> result = new LinkedHashMap<>();
        orders.stream()
            .sorted((a, b) -> a.getCreatedDate().compareTo(b.getCreatedDate()))
            .forEach(order -> result.merge(String.valueOf(order.getCreatedDate().getYear()), order.getTotalMoney(), BigDecimal::add));
        return result;
    }
}


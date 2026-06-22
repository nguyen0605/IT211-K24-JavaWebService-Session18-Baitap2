package com.example.bt2.controller;

import com.example.bt2.dto.report.RevenueReportResponse;
import com.example.bt2.service.ReportService;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/reports")
@RequiredArgsConstructor
public class ReportController {

    private final ReportService reportService;

    @GetMapping("/revenue")
    @PreAuthorize("hasRole('ADMIN')")
    public List<RevenueReportResponse> getRevenueReport(@RequestParam(defaultValue = "month") String type) {
        return reportService.getRevenueReport(type);
    }
}


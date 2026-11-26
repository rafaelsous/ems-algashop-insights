package com.rafaelsousa.algashop.insights.presentation.insights;

import com.rafaelsousa.algashop.insights.application.insights.InsightsQueryService;
import com.rafaelsousa.algashop.insights.application.insights.TopSellingProductOutput;
import com.rafaelsousa.algashop.insights.infrastructure.security.check.SecurityAnnotations.CanReadMetrics;

import lombok.RequiredArgsConstructor;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.YearMonth;
import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/insights")
public class InsightsController {
    private final InsightsQueryService insightsQueryService;

    @CanReadMetrics
    @GetMapping("/top-selling-products")
    public List<TopSellingProductOutput> getTopSellingProducts(
            @RequestParam @DateTimeFormat(pattern = "yyyy-MM") YearMonth yearMonth) {
        return insightsQueryService.getTopSellingProducts(yearMonth);
    }
}

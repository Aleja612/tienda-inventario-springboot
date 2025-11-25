package com.test.store.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.test.store.dto.StatisticsDto;
import com.test.store.service.SalesAndStatisticsService;

@RestController
@RequestMapping("/api/statistics")
public class StatisticsController {

    private final SalesAndStatisticsService salesService;

    public StatisticsController(SalesAndStatisticsService salesService) {
        this.salesService = salesService;
    }

    @GetMapping
    public ResponseEntity<StatisticsDto> getStatistics() {
        return ResponseEntity.ok(salesService.getStatistics());
    }
}
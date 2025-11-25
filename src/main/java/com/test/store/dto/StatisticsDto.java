package com.test.store.dto;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class StatisticsDto {
    private String mostSoldProduct;
    private String leastSoldProduct;
    private Double totalRevenue;
    private Double averageSaleValue;
    
    public StatisticsDto(String mostSold, String leastSold, Double revenue, Double average) {
        this.mostSoldProduct = mostSold;
        this.leastSoldProduct = leastSold;
        this.totalRevenue = revenue;
        this.averageSaleValue = average;
    }
    
}

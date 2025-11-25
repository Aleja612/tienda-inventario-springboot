package com.test.store.service;

import org.springframework.stereotype.Service;

import com.test.store.dto.StatisticsDto;
import com.test.store.model.Product;
import com.test.store.model.Sale;
import com.test.store.repository.ProductRepository;
import com.test.store.repository.SaleRepository;

import jakarta.transaction.Transactional;
@Service
public class SalesAndStatisticsService {
    private final SaleRepository saleRepository;
    private final ProductRepository productRepository;

    public SalesAndStatisticsService(SaleRepository saleRepository, ProductRepository productRepository) {
        this.saleRepository = saleRepository;
        this.productRepository = productRepository;
    }

    // Registers the financial transaction
    @Transactional
    public Sale registerSale(String productName, int quantity, double unitFinalPrice) {
        Sale sale = new Sale(productName, quantity, unitFinalPrice);
        sale.setTotalSale(quantity * unitFinalPrice);
        return saleRepository.save(sale);
    }
    
    public StatisticsDto getStatistics() {
        Product mostSold = productRepository.findTopByOrderByUnitsSoldDesc().orElse(null);
        Product leastSold = productRepository.findTopByUnitsSoldGreaterThanOrderByUnitsSoldAsc(0L).orElse(null);
        Double totalRevenue = saleRepository.sumTotalSale(); 
        
        Long totalUnitsSold = productRepository.sumUnitsSold();
        double average = 0;
        
        if (totalUnitsSold != null && totalUnitsSold > 0 && totalRevenue != null) {
            average = totalRevenue / totalUnitsSold;
        }

        return new StatisticsDto(
            mostSold != null ? mostSold.getName() : "N/A",
            leastSold != null ? leastSold.getName() : "N/A",
            totalRevenue != null ? totalRevenue : 0.0,
            average
        );
    }
}

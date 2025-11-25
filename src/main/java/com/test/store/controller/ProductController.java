package com.test.store.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.test.store.dto.SaleRequest;
import com.test.store.dto.SaleResponse;
import com.test.store.model.OrderRequest;
import com.test.store.model.Product;
import com.test.store.model.Sale;
import com.test.store.service.InventoryService;
import com.test.store.service.OrderManagementService;
import com.test.store.service.SalesAndStatisticsService;

@RestController
@RequestMapping("/api/products")
public class ProductController {
    private final InventoryService inventoryService;
    private final SalesAndStatisticsService salesService;
    private final OrderManagementService orderManagementService;

    public ProductController(InventoryService inventoryService, SalesAndStatisticsService salesService, OrderManagementService orderManagementService) {
        this.inventoryService = inventoryService;
        this.salesService = salesService;
        this.orderManagementService = orderManagementService;
    }

    @GetMapping
    public ResponseEntity<List<Product>> listProducts() {
        return ResponseEntity.ok(inventoryService.findAllProducts());
    }

    @PostMapping("/sell")
    public ResponseEntity<SaleResponse> sellProduct(@RequestBody SaleRequest request) {
        
        Product updatedProduct = inventoryService.sellProduct(
            request.getProductName(), 
            request.getQuantity()
        );
        
        double finalPrice = updatedProduct.calculateFinalPrice();
        Sale sale = salesService.registerSale(request.getProductName(), request.getQuantity(), finalPrice);
        
        OrderRequest order = orderManagementService.createOrderRequestIfNeeded(updatedProduct);
        
        return ResponseEntity.ok(new SaleResponse(sale, order != null));
    }
}

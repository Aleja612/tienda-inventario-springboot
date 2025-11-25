package com.test.store.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.test.store.dto.OrderReceiveRequest;
import com.test.store.model.OrderRequest;
import com.test.store.model.Product;
import com.test.store.service.OrderManagementService;

@RestController
@RequestMapping("/api/orders")
public class OrderController {
    private final OrderManagementService orderManagementService;

    public OrderController(OrderManagementService orderManagementService) {
        this.orderManagementService = orderManagementService;
    }

    @GetMapping("/pending")
    public ResponseEntity<List<OrderRequest>> listPendingOrders() {
        return ResponseEntity.ok(orderManagementService.listPendingOrders());
    }

    @PostMapping("/receive")
    public ResponseEntity<String> receiveOrder(@RequestBody OrderReceiveRequest request) {
        
        // Llama al servicio que actualiza el estado del pedido y delega al InventoryService
        Product updatedProduct = orderManagementService.receiveOrder(request.getIdRequest());
        
        return ResponseEntity.ok("Order ID " + request.getIdRequest() + 
                                 " received. Stock of " + updatedProduct.getName() + 
                                 " updated to " + updatedProduct.getCurrentQuantity());
    }
}

package com.test.store.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.test.store.exception.BusinessLogicException;
import com.test.store.exception.ResourceNotFoundException;
import com.test.store.model.OrderRequest;
import com.test.store.model.OrderStatus;
import com.test.store.model.Product;
import com.test.store.repository.OrderRequestRepository;
import com.test.store.repository.ProductRepository;

import jakarta.transaction.Transactional;

@Service
public class OrderManagementService {
    private final OrderRequestRepository orderRequestRepository;
    private final ProductRepository productRepository;
    private final InventoryService inventoryService; 

    public OrderManagementService(OrderRequestRepository orderRequestRepository, ProductRepository productRepository, InventoryService inventoryService) {
        this.orderRequestRepository = orderRequestRepository;
        this.productRepository = productRepository;
        this.inventoryService = inventoryService;
    }

    @Transactional
    public OrderRequest createOrderRequestIfNeeded(Product product) {
        if (product.requiresOrder()) {
            boolean alreadyPending = orderRequestRepository.findByProductNameAndStatus(
                product.getName(), OrderStatus.PENDING).isPresent();

            if (!alreadyPending) {
                int orderQuantity = product.getMinimumForOrder() * 3;
                OrderRequest order = new OrderRequest(product.getName(), orderQuantity, OrderStatus.PENDING);
                return orderRequestRepository.save(order);
            }
        }
        return null;
    }
    
    @Transactional
    public Product receiveOrder(Long idRequest) {
        OrderRequest request = orderRequestRepository.findById(idRequest)
            .orElseThrow(() -> new ResourceNotFoundException("Order Request ID not found: " + idRequest));

        if (request.getStatus() == OrderStatus.RECEIVED) {
            throw new BusinessLogicException("This order has already been marked as received.");
        }
        
        Product product = inventoryService.increaseStock(request.getProductName(), request.getRequestedQuantity());

        request.setStatus(OrderStatus.RECEIVED);
        orderRequestRepository.save(request);
        
        return product;
    }

    public List<OrderRequest> listPendingOrders() {
        return orderRequestRepository.findByStatus(OrderStatus.PENDING);
    }
}

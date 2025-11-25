package com.test.store.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.test.store.model.OrderRequest;
import com.test.store.model.OrderStatus;

public interface OrderRequestRepository extends JpaRepository<OrderRequest, Long> {
    Optional<OrderRequest> findByProductNameAndStatus(String productName, OrderStatus status);

    List<OrderRequest> findByStatus(OrderStatus status);

}

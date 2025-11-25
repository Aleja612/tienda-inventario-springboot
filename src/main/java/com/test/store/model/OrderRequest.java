package com.test.store.model;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class OrderRequest {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idRequest;
    private String productName;
    private int requestedQuantity;
    private LocalDateTime requestDate = LocalDateTime.now();
    @Enumerated(EnumType.STRING)
    private OrderStatus status;

    public OrderRequest(String productName, int requestedQuantity, OrderStatus status) {
        this.productName = productName;
        this.requestedQuantity = requestedQuantity;
        this.status = status;
    }
}

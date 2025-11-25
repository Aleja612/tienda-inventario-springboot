package com.test.store.model;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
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
public class Product {
    @Id
    private String name;
    @Enumerated(EnumType.STRING)
    private ProductType type;
    private int currentQuantity;
    private int minimumForOrder;
    private double baseSalePrice;
    private long unitsSold = 0;

    public double calculateFinalPrice() {
        return baseSalePrice * (1 + type.getVatRate());
    }

    public boolean sell(int quantity) {
        if (quantity <= 0 || quantity > currentQuantity) return false;
        this.currentQuantity -= quantity;
        this.unitsSold += quantity;
        return true;
    }
    
    public boolean requiresOrder() {
        return this.currentQuantity < this.minimumForOrder;
    }
}

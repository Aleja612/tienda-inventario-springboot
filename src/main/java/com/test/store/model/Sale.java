package com.test.store.model;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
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
public class Sale {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idSale;

    private String productName;

    private int quantitySold;

    private double unitFinalPrice;
 private double totalSale;
    
    
    private LocalDateTime saleDate = LocalDateTime.now();

    public Sale(String productName, int quantitySold, double unitFinalPrice) {
        this.productName = productName;
        this.quantitySold = quantitySold;
        this.unitFinalPrice = unitFinalPrice;
    }

}

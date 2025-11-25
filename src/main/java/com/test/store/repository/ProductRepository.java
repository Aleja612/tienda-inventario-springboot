package com.test.store.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.test.store.model.Product;

public interface ProductRepository extends JpaRepository<Product, String> {
    
    Optional<Product> findTopByOrderByUnitsSoldDesc();

    Optional<Product> findTopByUnitsSoldGreaterThanOrderByUnitsSoldAsc(Long minSales);

    @Query("SELECT SUM(p.unitsSold) FROM Product p")
    Long sumUnitsSold();
}

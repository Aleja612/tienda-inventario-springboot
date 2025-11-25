package com.test.store.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.test.store.model.Sale;

public interface SaleRepository extends JpaRepository<Sale, Long> {
    @Query("SELECT SUM(v.totalSale) FROM Sale v")
    Double sumTotalSale();
}

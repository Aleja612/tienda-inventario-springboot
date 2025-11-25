package com.test.store.dto;

import com.test.store.model.Sale;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class SaleResponse {
    private String message;
    private Sale saleDetail;
    private boolean orderRequired;

    public SaleResponse(Sale sale, boolean orderRequired) {
        this.saleDetail = sale;
        this.orderRequired = orderRequired;
        this.message = orderRequired 
            ? "Sale successful. ALERT! New order request created."
            : "Sale successful. Stock updated.";
    }
}

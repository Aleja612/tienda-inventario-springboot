package com.test.store.dto;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class SaleRequest {
    private String productName;
    private int quantity;
}

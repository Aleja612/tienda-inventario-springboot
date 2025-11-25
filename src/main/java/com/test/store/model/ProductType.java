package com.test.store.model;

public enum ProductType {
    STATIONERY(0.16),
    SUPERMARKET(0.04),
    DRUGSTORE(0.12);

    private final double vatRate;

    ProductType(double vatRate) {
        this.vatRate = vatRate;
    }

    public double getVatRate() {
        return vatRate;
    }
}

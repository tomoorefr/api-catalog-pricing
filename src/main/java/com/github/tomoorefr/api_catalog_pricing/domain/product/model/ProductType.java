package com.github.tomoorefr.api_catalog_pricing.domain.product.model;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.math.BigDecimal;
import java.util.Arrays;

public enum ProductType {

    NOURRITURE(0.00),
    MEDICAMENTS(0.00),
    LIVRES(0.10),
    AUTRES(0.20);

    private static final Logger log = LoggerFactory.getLogger(ProductType.class);

    private final BigDecimal vatRate;

    ProductType(double vatRate) {
        this.vatRate = BigDecimal.valueOf(vatRate);
    }

    public static ProductType fromString(String name) {
        return Arrays.stream(ProductType.values())
                .filter(productType -> productType.name().equals(name))
                .findFirst()
                .orElseThrow(() -> {
                    log.error("Unhandled product type name: {}", name);
                    return new IllegalArgumentException("Unhandled product type name: " + name);
                });
    }

    public BigDecimal getVatRate() {
        return vatRate;
    }
}

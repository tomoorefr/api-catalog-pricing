package com.github.tomoorefr.api_catalog_pricing.domain.product.exception;

public class ProductNotFoundException extends RuntimeException {
    public ProductNotFoundException(int productId) {
        super("Product not found: " + productId);
    }
}

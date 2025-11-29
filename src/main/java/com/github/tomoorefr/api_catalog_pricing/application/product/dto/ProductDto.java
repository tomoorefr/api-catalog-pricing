package com.github.tomoorefr.api_catalog_pricing.application.product.dto;

import java.math.BigDecimal;

public record ProductDto(int productId, String label, Boolean imported, String productType, BigDecimal priceExclTax, BigDecimal priceInclTax) {
}

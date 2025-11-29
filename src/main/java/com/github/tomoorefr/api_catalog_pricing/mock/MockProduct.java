package com.github.tomoorefr.api_catalog_pricing.mock;

import java.math.BigDecimal;

public record MockProduct(int productId, String label, Boolean imported, String productType, BigDecimal priceExclTax) {
}
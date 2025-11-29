package com.github.tomoorefr.api_catalog_pricing.application.cart.dto;

import java.math.BigDecimal;

public record InvoiceLineDto(
    int productId,
    String productLabel,
    Integer quantity,
    BigDecimal priceExclTaxPerUnit,
    BigDecimal priceInclTaxPerUnit,
    BigDecimal totalExclTax,
    BigDecimal totalInclTax
) {
}
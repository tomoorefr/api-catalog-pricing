package com.github.tomoorefr.api_catalog_pricing.application.cart.dto;

import java.math.BigDecimal;
import java.util.List;

public record InvoiceDto(List<InvoiceLineDto> items, BigDecimal totalExclTax, BigDecimal totalInclTax, BigDecimal totalTax) {
}
package com.github.tomoorefr.api_catalog_pricing.application.cart.dto;

import jakarta.validation.constraints.Positive;

public record CartLineDto(
    @Positive
    int productId,
    @Positive
    int quantity
) {
}
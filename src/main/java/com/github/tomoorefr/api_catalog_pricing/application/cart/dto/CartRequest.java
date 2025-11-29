package com.github.tomoorefr.api_catalog_pricing.application.cart.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import java.util.List;

public record CartRequest(
    @NotEmpty(message = "Cart items cannot be empty")
    @Valid
    List<CartLineDto> items
) {
}
package com.github.tomoorefr.api_catalog_pricing.domain.cart.model;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;

public class Cart {

    private final List<CartLine> items = new ArrayList<>();

    public void addItem(CartLine cartLine) {
        if(cartLine == null) throw new IllegalArgumentException("Added cartLine cannot be null");
        items.add(cartLine);
    }

    public BigDecimal getTotalExclTax() {
        return items.stream()
                .map(CartLine::computeTotalExclTax)
                .reduce(BigDecimal.ZERO.setScale(2, RoundingMode.UNNECESSARY), BigDecimal::add);
    }

    public BigDecimal getTotalInclTax() {
        return items.stream()
                .map(CartLine::computeTotalInclTax)
                .reduce(BigDecimal.ZERO.setScale(2, RoundingMode.UNNECESSARY), BigDecimal::add);
    }

    public List<CartLine> getItems() {
        return List.copyOf(items);
    }

}

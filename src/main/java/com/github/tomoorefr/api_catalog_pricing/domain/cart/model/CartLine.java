package com.github.tomoorefr.api_catalog_pricing.domain.cart.model;

import java.math.BigDecimal;

public class CartLine {

    private final int productId;
    private Integer quantity;
    private final BigDecimal priceExclTaxPerUnit;
    private final BigDecimal priceInclTaxPerUnit;

    public CartLine(int productId, Integer quantity,
                   BigDecimal priceExclTaxPerUnit, BigDecimal priceInclTaxPerUnit) {
        validateInput(productId, quantity, priceExclTaxPerUnit, priceInclTaxPerUnit);
        this.productId = productId;
        this.quantity = quantity;
        this.priceExclTaxPerUnit = priceExclTaxPerUnit;
        this.priceInclTaxPerUnit = priceInclTaxPerUnit;
    }

    public BigDecimal computeTotalExclTax() {
        return priceExclTaxPerUnit.multiply(BigDecimal.valueOf(quantity));
    }

    public BigDecimal computeTotalInclTax() {
        return priceInclTaxPerUnit.multiply(BigDecimal.valueOf(quantity));
    }

    private static void validateInput(int productId, Integer quantity, BigDecimal priceExclTax, BigDecimal priceInclTax) {
        if (productId <= 0) {
            throw new IllegalArgumentException("Product ID cannot be equals to 0");
        }
        if (quantity == null) {
            throw new IllegalArgumentException("Quantity cannot be null");
        }
        if (priceExclTax == null) {
            throw new IllegalArgumentException("Price (excl tax) cannot be null");
        }
        if (priceExclTax.scale() != 2) {
            throw new IllegalArgumentException("Price (excl tax) must have exactly 2 decimal places");
        }
        if (priceInclTax == null) {
            throw new IllegalArgumentException("Price (incl tax) cannot be null");
        }
        if (priceInclTax.scale() != 2) {
            throw new IllegalArgumentException("Price (incl tax) must have exactly 2 decimal places");
        }
    }

    public int getProductId() {
        return productId;
    }

    public int getQuantity() {
        return quantity;
    }

    public BigDecimal getPriceExclTaxPerUnit() {
        return priceExclTaxPerUnit;
    }

    public BigDecimal getPriceInclTaxPerUnit() {
        return priceInclTaxPerUnit;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;

        CartLine cartLine = (CartLine) o;
        return productId == cartLine.productId && quantity.equals(cartLine.quantity);
    }

    @Override
    public int hashCode() {
        int result = productId;
        result = 31 * result + quantity.hashCode();
        return result;
    }
}

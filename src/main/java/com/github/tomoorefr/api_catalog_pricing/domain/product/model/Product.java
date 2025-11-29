package com.github.tomoorefr.api_catalog_pricing.domain.product.model;

import com.github.tomoorefr.api_catalog_pricing.domain.common.Constant;
import com.github.tomoorefr.api_catalog_pricing.domain.common.PricingUtils;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class Product {

    private final int productId;
    private String label;
    private final Boolean imported;
    private final ProductType productType;
    private final BigDecimal priceExclTax;

    public Product(int productId, String label, Boolean imported, ProductType productType, BigDecimal priceExclTax) {
        validateInput(productId, imported, productType, priceExclTax);
        this.productId = productId;
        this.label = label;
        this.imported = imported;
        this.productType = productType;
        this.priceExclTax = priceExclTax;
    }

    public BigDecimal computePriceInclTax() {
        return priceExclTax.add(computeVAT(priceExclTax)).add(computeImportTax(priceExclTax));
    }

    public BigDecimal computeVAT(BigDecimal inputPrice) {
        if(inputPrice == null) throw new IllegalArgumentException("inputPrice cannot be null");
        var vat = inputPrice.multiply(productType.getVatRate());
        return PricingUtils.roundToNearestFiveCents(vat);
    }

    public BigDecimal computeImportTax(BigDecimal inputPrice) {
        if(inputPrice == null) throw new IllegalArgumentException("inputPrice cannot be null");
        if (!imported) {
            return BigDecimal.ZERO.setScale(2, RoundingMode.UNNECESSARY);
        }
        var tax = inputPrice.multiply(BigDecimal.valueOf(Constant.IMPORT_TAX));
        return PricingUtils.roundToNearestFiveCents(tax);
    }

    private static void validateInput(int productId, Boolean imported, ProductType productType, BigDecimal priceExclTax) {
        if (productId <= 0) {
            throw new IllegalArgumentException("Product ID cannot be equals to 0");
        }
        if (imported == null) {
            throw new IllegalArgumentException("Imported flag cannot be null");
        }
        if (productType == null) {
            throw new IllegalArgumentException("Product type cannot be null");
        }
        if (priceExclTax == null) {
            throw new IllegalArgumentException("Price (excl tax) cannot be null");
        }
        if (priceExclTax.scale() != 2) {
            throw new IllegalArgumentException("Price (excl tax) must have exactly 2 decimal places");
        }
    }

    public int getProductId() {
        return productId;
    }

    public String getLabel() {
        return label;
    }

    public Boolean getImported() {
        return imported;
    }

    public ProductType getProductType() {
        return productType;
    }

    public BigDecimal getPriceExclTax() {
        return priceExclTax;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;

        Product product = (Product) o;
        return productId == product.productId;
    }

    @Override
    public int hashCode() {
        return productId;
    }
}

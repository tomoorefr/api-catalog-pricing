package com.github.tomoorefr.api_catalog_pricing.domain.product.model;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import java.math.BigDecimal;
import java.math.RoundingMode;

import static org.junit.jupiter.api.Assertions.*;

class ProductTest {

    private static final int VALID_PRODUCT_ID = 1;
    private static final String VALID_LABEL = "Test Product";
    private static final Boolean VALID_IMPORTED = false;
    private static final ProductType VALID_PRODUCT_TYPE = ProductType.AUTRES;
    private static final BigDecimal VALID_PRICE = BigDecimal.valueOf(10).setScale(2, RoundingMode.UNNECESSARY);

    @Test
    void testConstructorValid() {
        var product = new Product(VALID_PRODUCT_ID, VALID_LABEL, VALID_IMPORTED, VALID_PRODUCT_TYPE, VALID_PRICE);

        assertEquals(VALID_PRODUCT_ID, product.getProductId());
        assertEquals(VALID_LABEL, product.getLabel());
        assertEquals(VALID_IMPORTED, product.getImported());
        assertEquals(VALID_PRODUCT_TYPE, product.getProductType());
        assertEquals(VALID_PRICE, product.getPriceExclTax());
    }

    @Test
    void testConstructorProductIdZero() {
        assertThrows(IllegalArgumentException.class, () ->
            new Product(0, VALID_LABEL, VALID_IMPORTED, VALID_PRODUCT_TYPE, VALID_PRICE)
        );
    }

    @Test
    void testConstructorImportedNull() {
        assertThrows(IllegalArgumentException.class, () ->
            new Product(VALID_PRODUCT_ID, VALID_LABEL, null, VALID_PRODUCT_TYPE, VALID_PRICE)
        );
    }

    @Test
    void testConstructorProductTypeNull() {
        assertThrows(IllegalArgumentException.class, () ->
            new Product(VALID_PRODUCT_ID, VALID_LABEL, VALID_IMPORTED, null, VALID_PRICE)
        );
    }

    @Test
    void testConstructorPriceNull() {
        assertThrows(IllegalArgumentException.class, () ->
            new Product(VALID_PRODUCT_ID, VALID_LABEL, VALID_IMPORTED, VALID_PRODUCT_TYPE, null)
        );
    }

    @ParameterizedTest
    @ValueSource(strings = {"10.0", "10.000", "10"})
    void testConstructorPriceInvalidScale(String price) {
        assertThrows(IllegalArgumentException.class, () ->
            new Product(VALID_PRODUCT_ID, VALID_LABEL, VALID_IMPORTED, VALID_PRODUCT_TYPE, new BigDecimal(price))
        );
    }

    @Test
    void testComputeVATNourritureZeroPercent() {
        var product = new Product(VALID_PRODUCT_ID, VALID_LABEL, VALID_IMPORTED, ProductType.NOURRITURE, BigDecimal.valueOf(10).setScale(2, RoundingMode.UNNECESSARY));
        var vat = product.computeVAT(BigDecimal.valueOf(10).setScale(2, RoundingMode.UNNECESSARY));
        assertEquals(BigDecimal.ZERO.setScale(2, RoundingMode.UNNECESSARY), vat);
    }

    @Test
    void testComputeVATLivresTenPercent() {
        var product = new Product(VALID_PRODUCT_ID, VALID_LABEL, VALID_IMPORTED, ProductType.LIVRES, BigDecimal.valueOf(10).setScale(2, RoundingMode.UNNECESSARY));
        var vat = product.computeVAT(BigDecimal.valueOf(10).setScale(2, RoundingMode.UNNECESSARY));
        assertEquals(BigDecimal.valueOf(1).setScale(2, RoundingMode.UNNECESSARY), vat);
    }

    @Test
    void testComputeVATAutresTwentyPercent() {
        var product = new Product(VALID_PRODUCT_ID, VALID_LABEL, VALID_IMPORTED, ProductType.AUTRES, BigDecimal.valueOf(10).setScale(2, RoundingMode.UNNECESSARY));
        var vat = product.computeVAT(BigDecimal.valueOf(10).setScale(2, RoundingMode.UNNECESSARY));
        assertEquals(BigDecimal.valueOf(2).setScale(2, RoundingMode.UNNECESSARY), vat);
    }

    @Test
    void testComputeVATNull() {
        var product = new Product(VALID_PRODUCT_ID, VALID_LABEL, VALID_IMPORTED, VALID_PRODUCT_TYPE, VALID_PRICE);
        assertThrows(IllegalArgumentException.class, () -> product.computeVAT(null));
    }

    @Test
    void testComputeImportTaxNotImported() {
        var product = new Product(VALID_PRODUCT_ID, VALID_LABEL, false, VALID_PRODUCT_TYPE, VALID_PRICE);
        var importTax = product.computeImportTax(BigDecimal.valueOf(10).setScale(2, RoundingMode.UNNECESSARY));
        assertEquals(BigDecimal.ZERO.setScale(2, RoundingMode.UNNECESSARY), importTax);
    }

    @Test
    void testComputeImportTaxImported() {
        var product = new Product(VALID_PRODUCT_ID, VALID_LABEL, true, VALID_PRODUCT_TYPE, VALID_PRICE);
        var importTax = product.computeImportTax(BigDecimal.valueOf(10).setScale(2, RoundingMode.UNNECESSARY));
        assertEquals(BigDecimal.valueOf(0.50).setScale(2, RoundingMode.UNNECESSARY), importTax);
    }

    @Test
    void testComputeImportTaxNull() {
        var product = new Product(VALID_PRODUCT_ID, VALID_LABEL, VALID_IMPORTED, VALID_PRODUCT_TYPE, VALID_PRICE);
        assertThrows(IllegalArgumentException.class, () -> product.computeImportTax(null));
    }

    @Test
    void testComputePriceInclTaxNotImportedNoVAT() {
        var product = new Product(VALID_PRODUCT_ID, VALID_LABEL, false, ProductType.NOURRITURE, BigDecimal.valueOf(10).setScale(2, RoundingMode.UNNECESSARY));
        var totalPrice = product.computePriceInclTax();
        assertEquals(BigDecimal.valueOf(10).setScale(2, RoundingMode.UNNECESSARY), totalPrice);
    }

    @Test
    void testComputePriceInclTaxNotImportedWithVAT() {
        var product = new Product(VALID_PRODUCT_ID, VALID_LABEL, false, ProductType.AUTRES, BigDecimal.valueOf(10).setScale(2, RoundingMode.UNNECESSARY));
        var totalPrice = product.computePriceInclTax();
        assertEquals(BigDecimal.valueOf(12).setScale(2, RoundingMode.UNNECESSARY), totalPrice);
    }

    @Test
    void testComputePriceInclTaxImportedNoVAT() {
        var product = new Product(VALID_PRODUCT_ID, VALID_LABEL, true, ProductType.NOURRITURE, BigDecimal.valueOf(10).setScale(2, RoundingMode.UNNECESSARY));
        var totalPrice = product.computePriceInclTax();
        assertEquals(BigDecimal.valueOf(10.5).setScale(2, RoundingMode.UNNECESSARY), totalPrice);
    }

    @Test
    void testComputePriceInclTaxImportedWithVAT() {
        var product = new Product(VALID_PRODUCT_ID, VALID_LABEL, true, ProductType.AUTRES, BigDecimal.valueOf(10).setScale(2, RoundingMode.UNNECESSARY));
        var totalPrice = product.computePriceInclTax();
        assertEquals(BigDecimal.valueOf(12.5).setScale(2, RoundingMode.UNNECESSARY), totalPrice);
    }

    @Test
    void testComputePriceInclTaxWithRounded() {
        var product = new Product(VALID_PRODUCT_ID, VALID_LABEL, true, ProductType.AUTRES, BigDecimal.valueOf(13.09).setScale(2, RoundingMode.UNNECESSARY));
        var totalPrice = product.computePriceInclTax();
        assertEquals(BigDecimal.valueOf(16.44).setScale(2, RoundingMode.UNNECESSARY), totalPrice);
    }

    @Test
    void testSetLabel() {
        var product = new Product(VALID_PRODUCT_ID, VALID_LABEL, VALID_IMPORTED, VALID_PRODUCT_TYPE, VALID_PRICE);
        var newLabel = "New Label";
        product.setLabel(newLabel);
        assertEquals(newLabel, product.getLabel());
    }

    @Test
    void testEqualsSameProductId() {
        var product1 = new Product(VALID_PRODUCT_ID, "Label1", VALID_IMPORTED, VALID_PRODUCT_TYPE, VALID_PRICE);
        var product2 = new Product(VALID_PRODUCT_ID, "Label2", VALID_IMPORTED, VALID_PRODUCT_TYPE, VALID_PRICE);
        assertEquals(product1, product2);
    }

    @Test
    void testEqualsDifferentProductId() {
        var product1 = new Product(1, VALID_LABEL, VALID_IMPORTED, VALID_PRODUCT_TYPE, VALID_PRICE);
        var product2 = new Product(2, VALID_LABEL, VALID_IMPORTED, VALID_PRODUCT_TYPE, VALID_PRICE);
        assertNotEquals(product1, product2);
    }

}
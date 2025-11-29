package com.github.tomoorefr.api_catalog_pricing.domain.product.model;

import org.junit.jupiter.api.Test;
import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class ProductTypeTest {

    @Test
    void testNourritureVatRate() {
        assertEquals(BigDecimal.valueOf(0.00), ProductType.NOURRITURE.getVatRate());
    }

    @Test
    void testMedicamentsVatRate() {
        assertEquals(BigDecimal.valueOf(0.00), ProductType.MEDICAMENTS.getVatRate());
    }

    @Test
    void testLivresVatRate() {
        assertEquals(BigDecimal.valueOf(0.10), ProductType.LIVRES.getVatRate());
    }

    @Test
    void testAutresVatRate() {
        assertEquals(BigDecimal.valueOf(0.20), ProductType.AUTRES.getVatRate());
    }

    @Test
    void testFromString() {
        assertEquals(ProductType.NOURRITURE, ProductType.fromString("NOURRITURE"));
        assertEquals(ProductType.MEDICAMENTS, ProductType.fromString("MEDICAMENTS"));
        assertEquals(ProductType.LIVRES, ProductType.fromString("LIVRES"));
        assertEquals(ProductType.AUTRES, ProductType.fromString("AUTRES"));
    }

    @Test
    void testFromStringInexistentValue() {
        assertThrows(IllegalArgumentException.class, () -> ProductType.fromString("INEXISTENT"));
    }

}
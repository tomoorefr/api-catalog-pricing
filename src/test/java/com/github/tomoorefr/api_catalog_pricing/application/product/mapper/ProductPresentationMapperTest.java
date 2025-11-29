package com.github.tomoorefr.api_catalog_pricing.application.product.mapper;

import com.github.tomoorefr.api_catalog_pricing.domain.product.model.Product;
import com.github.tomoorefr.api_catalog_pricing.domain.product.model.ProductType;
import org.junit.jupiter.api.Test;
import org.mapstruct.factory.Mappers;

import java.math.BigDecimal;
import java.math.RoundingMode;

import static org.junit.jupiter.api.Assertions.*;

class ProductPresentationMapperTest {

    private final ProductPresentationMapper mapper = Mappers.getMapper(ProductPresentationMapper.class);

    @Test
    void testToProductDtoWithNourritureProduct() {
        // Arrange
        var product = new Product(1, "Chocolat", false, ProductType.NOURRITURE,
                BigDecimal.valueOf(10.00).setScale(2, RoundingMode.UNNECESSARY));

        // Act
        var result = mapper.toProductDto(product);

        // Assert
        assertNotNull(result);
        assertEquals(1, result.productId());
        assertEquals("Chocolat", result.label());
        assertEquals(false, result.imported());
        assertEquals("NOURRITURE", result.productType());
        assertEquals(BigDecimal.valueOf(10.00).setScale(2, RoundingMode.UNNECESSARY), result.priceExclTax());
        assertEquals(BigDecimal.valueOf(10.00).setScale(2, RoundingMode.UNNECESSARY), result.priceInclTax());
    }

    @Test
    void testToProductDtoWithMedicamentsProduct() {
        // Arrange
        var product = new Product(2, "Doliprane", false, ProductType.MEDICAMENTS,
                BigDecimal.valueOf(5.50).setScale(2, RoundingMode.UNNECESSARY));

        // Act
        var result = mapper.toProductDto(product);

        // Assert
        assertNotNull(result);
        assertEquals(2, result.productId());
        assertEquals("Doliprane", result.label());
        assertEquals(false, result.imported());
        assertEquals("MEDICAMENTS", result.productType());
        assertEquals(BigDecimal.valueOf(5.50).setScale(2, RoundingMode.UNNECESSARY), result.priceExclTax());
        assertEquals(BigDecimal.valueOf(5.50).setScale(2, RoundingMode.UNNECESSARY), result.priceInclTax());
    }

    @Test
    void testToProductDtoWithLivresProduct() {
        // Arrange
        var product = new Product(3, "Le Rouge et le Noir", false, ProductType.LIVRES,
                BigDecimal.valueOf(12.90).setScale(2, RoundingMode.UNNECESSARY));

        // Act
        var result = mapper.toProductDto(product);

        // Assert
        assertNotNull(result);
        assertEquals(3, result.productId());
        assertEquals("Le Rouge et le Noir", result.label());
        assertEquals(false, result.imported());
        assertEquals("LIVRES", result.productType());
        assertEquals(BigDecimal.valueOf(12.90).setScale(2, RoundingMode.UNNECESSARY), result.priceExclTax());
        assertEquals(BigDecimal.valueOf(14.20).setScale(2, RoundingMode.UNNECESSARY), result.priceInclTax());
    }

    @Test
    void testToProductDtoWithAutresProduct() {
        // Arrange
        var product = new Product(4, "Stylo bleu", false, ProductType.AUTRES,
                BigDecimal.valueOf(0.50).setScale(2, RoundingMode.UNNECESSARY));

        // Act
        var result = mapper.toProductDto(product);

        // Assert
        assertNotNull(result);
        assertEquals(4, result.productId());
        assertEquals("Stylo bleu", result.label());
        assertEquals(false, result.imported());
        assertEquals("AUTRES", result.productType());
        assertEquals(BigDecimal.valueOf(0.50).setScale(2, RoundingMode.UNNECESSARY), result.priceExclTax());
        assertEquals(BigDecimal.valueOf(0.60).setScale(2, RoundingMode.UNNECESSARY), result.priceInclTax());
    }

    @Test
    void testToProductDtoWithImportedProduct() {
        // Arrange
        var product = new Product(5, "Jean", true, ProductType.AUTRES,
                BigDecimal.valueOf(79.90).setScale(2, RoundingMode.UNNECESSARY));

        // Act
        var result = mapper.toProductDto(product);

        // Assert
        assertNotNull(result);
        assertEquals(5, result.productId());
        assertEquals("Jean", result.label());
        assertEquals(true, result.imported());
        assertEquals("AUTRES", result.productType());
        assertEquals(BigDecimal.valueOf(79.90).setScale(2, RoundingMode.UNNECESSARY), result.priceExclTax());
        assertEquals(BigDecimal.valueOf(99.90).setScale(2, RoundingMode.UNNECESSARY), result.priceInclTax());
    }

}
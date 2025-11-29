package com.github.tomoorefr.api_catalog_pricing.application.product;

import com.github.tomoorefr.api_catalog_pricing.application.product.dto.ProductDto;
import com.github.tomoorefr.api_catalog_pricing.application.product.mapper.ProductPresentationMapper;
import com.github.tomoorefr.api_catalog_pricing.domain.product.model.Product;
import com.github.tomoorefr.api_catalog_pricing.domain.product.model.ProductType;
import com.github.tomoorefr.api_catalog_pricing.domain.product.repository.ProductRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ProductServiceTest {

    @Mock
    private ProductRepository productRepository;

    @Mock
    private ProductPresentationMapper productPresentationMapper;

    @InjectMocks
    private ProductService productService;

    private static final int PRODUCT_ID = 1;
    private static final BigDecimal PRICE_EXCL_TAX = BigDecimal.valueOf(10.00).setScale(2, RoundingMode.UNNECESSARY);

    @Test
    void testGetProductById() {
        // Arrange
        var mockProduct = new Product(PRODUCT_ID, "Test Product", false, ProductType.AUTRES, PRICE_EXCL_TAX);
        var mockProductDto = new ProductDto(PRODUCT_ID, "Test Product", false, "AUTRES",
                PRICE_EXCL_TAX, BigDecimal.valueOf(12.00).setScale(2, RoundingMode.UNNECESSARY));

        when(productRepository.fetchProductById(PRODUCT_ID)).thenReturn(mockProduct);
        when(productPresentationMapper.toProductDto(mockProduct)).thenReturn(mockProductDto);

        // Act
        var result = productService.getProductById(PRODUCT_ID);

        // Assert
        assertNotNull(result);
        assertEquals(mockProductDto, result);
        assertEquals(PRODUCT_ID, result.productId());
        assertEquals("Test Product", result.label());
        assertEquals(false, result.imported());
        assertEquals("AUTRES", result.productType());
        verify(productRepository).fetchProductById(PRODUCT_ID);
        verify(productPresentationMapper).toProductDto(mockProduct);
    }

    @Test
    void testGetDomainProductById() {
        // Arrange
        var mockProduct = new Product(PRODUCT_ID, "Test Product", false, ProductType.LIVRES, PRICE_EXCL_TAX);
        when(productRepository.fetchProductById(PRODUCT_ID)).thenReturn(mockProduct);

        // Act
        var result = productService.getDomainProductById(PRODUCT_ID);

        // Assert
        assertNotNull(result);
        assertEquals(mockProduct, result);
        assertEquals(PRODUCT_ID, result.getProductId());
        assertEquals("Test Product", result.getLabel());
        verify(productRepository).fetchProductById(PRODUCT_ID);
    }

    @Test
    void testGetProductsMultipleProducts() {
        // Arrange
        int page = 1;
        int pageSize = 5;
        var mockProduct1 = new Product(1, "Product 1", false, ProductType.NOURRITURE, PRICE_EXCL_TAX);
        var mockProduct2 = new Product(2, "Product 2", true, ProductType.LIVRES, PRICE_EXCL_TAX);
        var mockProductDto1 = new ProductDto(1, "Product 1", false, "NOURRITURE",
                PRICE_EXCL_TAX, PRICE_EXCL_TAX);
        var mockProductDto2 = new ProductDto(2, "Product 2", true, "LIVRES",
                PRICE_EXCL_TAX, BigDecimal.valueOf(11.00).setScale(2, RoundingMode.UNNECESSARY));

        var productList = List.of(mockProduct1, mockProduct2);
        when(productRepository.fetchProducts(page, pageSize)).thenReturn(productList);
        when(productPresentationMapper.toProductDto(mockProduct1)).thenReturn(mockProductDto1);
        when(productPresentationMapper.toProductDto(mockProduct2)).thenReturn(mockProductDto2);

        // Act
        var response = productService.getProducts(page, pageSize);

        // Assert
        assertNotNull(response);
        assertEquals(2, response.productList().size());
        assertEquals(mockProductDto1, response.productList().get(0));
        assertEquals(mockProductDto2, response.productList().get(1));
        verify(productRepository).fetchProducts(page, pageSize);
        verify(productPresentationMapper).toProductDto(mockProduct1);
        verify(productPresentationMapper).toProductDto(mockProduct2);
    }

}
package com.github.tomoorefr.api_catalog_pricing.application.cart;

import com.github.tomoorefr.api_catalog_pricing.application.cart.dto.CartLineDto;
import com.github.tomoorefr.api_catalog_pricing.application.cart.dto.CartRequest;
import com.github.tomoorefr.api_catalog_pricing.application.product.ProductService;
import com.github.tomoorefr.api_catalog_pricing.domain.product.model.Product;
import com.github.tomoorefr.api_catalog_pricing.domain.product.model.ProductType;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class CartServiceTest {

    @Mock
    private ProductService productService;

    @InjectMocks
    private CartService cartService;

    private static final BigDecimal PRICE_EXCL_TAX = BigDecimal.valueOf(10.00).setScale(2, RoundingMode.UNNECESSARY);

    @Test
    void testCalculateInvoiceWithSingleItem() {
        // Arrange
        int productId = 1;
        int quantity = 2;
        var cartLineDto = new CartLineDto(productId, quantity);
        var cartRequest = new CartRequest(List.of(cartLineDto));

        var mockProduct = new Product(productId, "Product 1", false, ProductType.AUTRES, PRICE_EXCL_TAX);
        when(productService.getDomainProductById(productId)).thenReturn(mockProduct);

        // Act
        var invoice = cartService.calculateInvoice(cartRequest);

        // Assert
        assertNotNull(invoice);
        assertEquals(1, invoice.items().size());
        assertEquals(BigDecimal.valueOf(20.00).setScale(2, RoundingMode.UNNECESSARY), invoice.totalExclTax());
        assertEquals(BigDecimal.valueOf(24.00).setScale(2, RoundingMode.UNNECESSARY), invoice.totalInclTax());
        assertEquals(BigDecimal.valueOf(4.00).setScale(2, RoundingMode.UNNECESSARY), invoice.totalTax());
    }

    @Test
    void testCalculateInvoiceWithMultipleItems() {
        // Arrange
        var cartLineDto1 = new CartLineDto(1, 2);
        var cartLineDto2 = new CartLineDto(2, 3);
        var cartRequest = new CartRequest(List.of(cartLineDto1, cartLineDto2));

        var mockProduct1 = new Product(1, "Product 1", false, ProductType.AUTRES, PRICE_EXCL_TAX);
        var mockProduct2 = new Product(2, "Product 2", true, ProductType.AUTRES, PRICE_EXCL_TAX);

        when(productService.getDomainProductById(1)).thenReturn(mockProduct1);
        when(productService.getDomainProductById(2)).thenReturn(mockProduct2);

        // Act
        var invoice = cartService.calculateInvoice(cartRequest);

        // Assert
        assertNotNull(invoice);
        assertEquals(2, invoice.items().size());
        assertEquals(BigDecimal.valueOf(50.00).setScale(2, RoundingMode.UNNECESSARY), invoice.totalExclTax());
        assertEquals(BigDecimal.valueOf(61.50).setScale(2, RoundingMode.UNNECESSARY), invoice.totalInclTax());
        assertEquals(BigDecimal.valueOf(11.50).setScale(2, RoundingMode.UNNECESSARY), invoice.totalTax());
    }

    @Test
    void testCalculateInvoiceWithProductNoVAT() {
        // Arrange
        var cartLineDto = new CartLineDto(1, 2);
        var cartRequest = new CartRequest(List.of(cartLineDto));

        var mockProduct = new Product(1, "Chocolat", false, ProductType.NOURRITURE, PRICE_EXCL_TAX);
        when(productService.getDomainProductById(1)).thenReturn(mockProduct);

        // Act
        var invoice = cartService.calculateInvoice(cartRequest);

        // Assert
        assertNotNull(invoice);
        assertEquals(BigDecimal.valueOf(20.00).setScale(2, RoundingMode.UNNECESSARY), invoice.totalExclTax());
        assertEquals(BigDecimal.valueOf(20.00).setScale(2, RoundingMode.UNNECESSARY), invoice.totalInclTax());
        assertEquals(BigDecimal.ZERO.setScale(2, RoundingMode.UNNECESSARY), invoice.totalTax());
    }

    @Test
    void testCalculateInvoiceInvoiceLineDtoStructure() {
        // Arrange
        var cartLineDto = new CartLineDto(1, 2);
        var cartRequest = new CartRequest(List.of(cartLineDto));

        var mockProduct = new Product(1, "Test Product", false, ProductType.LIVRES, PRICE_EXCL_TAX);
        when(productService.getDomainProductById(1)).thenReturn(mockProduct);

        // Act
        var invoice = cartService.calculateInvoice(cartRequest);

        // Assert
        assertNotNull(invoice);
        assertEquals(1, invoice.items().size());
        var invoiceLine = invoice.items().getFirst();
        assertEquals(1, invoiceLine.productId());
        assertEquals("Test Product", invoiceLine.productLabel());
        assertEquals(2, invoiceLine.quantity());
        assertEquals(BigDecimal.valueOf(10.00).setScale(2, RoundingMode.UNNECESSARY), invoiceLine.priceExclTaxPerUnit());
        assertEquals(BigDecimal.valueOf(11.00).setScale(2, RoundingMode.UNNECESSARY), invoiceLine.priceInclTaxPerUnit());
        assertEquals(BigDecimal.valueOf(20.00).setScale(2, RoundingMode.UNNECESSARY), invoiceLine.totalExclTax());
        assertEquals(BigDecimal.valueOf(22.00).setScale(2, RoundingMode.UNNECESSARY), invoiceLine.totalInclTax());
    }

}
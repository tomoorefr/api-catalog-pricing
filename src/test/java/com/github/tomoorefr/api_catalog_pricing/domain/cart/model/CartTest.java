package com.github.tomoorefr.api_catalog_pricing.domain.cart.model;

import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.math.RoundingMode;

import static org.junit.jupiter.api.Assertions.*;

class CartTest {

    private static final int PRODUCT_ID = 1;
    private static final int PRODUCT_ID_2 = 2;
    private static final Integer QUANTITY = 2;
    private static final BigDecimal PRICE_EXCL_TAX = BigDecimal.valueOf(10.00).setScale(2, RoundingMode.UNNECESSARY);
    private static final BigDecimal PRICE_INCL_TAX = BigDecimal.valueOf(12.00).setScale(2, RoundingMode.UNNECESSARY);

    @Test
    void testAddItemValid() {
        var cart = new Cart();
        var cartLine = new CartLine(PRODUCT_ID, QUANTITY, PRICE_EXCL_TAX, PRICE_INCL_TAX);

        cart.addItem(cartLine);

        assertEquals(1, cart.getItems().size());
        assertEquals(cartLine, cart.getItems().get(0));
    }

    @Test
    void testAddItemNull() {
        var cart = new Cart();
        assertThrows(IllegalArgumentException.class, () -> cart.addItem(null));
    }

    @Test
    void testAddMultipleItems() {
        var cart = new Cart();
        var cartLine1 = new CartLine(PRODUCT_ID, QUANTITY, PRICE_EXCL_TAX, PRICE_INCL_TAX);
        var cartLine2 = new CartLine(PRODUCT_ID_2, 3, PRICE_EXCL_TAX, PRICE_INCL_TAX);

        cart.addItem(cartLine1);
        cart.addItem(cartLine2);

        assertEquals(2, cart.getItems().size());
    }

    @Test
    void testGetTotalExclTaxSingleItem() {
        var cart = new Cart();
        var cartLine = new CartLine(PRODUCT_ID, QUANTITY, PRICE_EXCL_TAX, PRICE_INCL_TAX);
        cart.addItem(cartLine);

        var total = cart.getTotalExclTax();
        assertEquals(BigDecimal.valueOf(20.00).setScale(2, RoundingMode.UNNECESSARY), total);
    }

    @Test
    void testGetTotalExclTaxMultipleItems() {
        var cart = new Cart();
        var cartLine1 = new CartLine(PRODUCT_ID, 2, PRICE_EXCL_TAX, PRICE_INCL_TAX);
        var cartLine2 = new CartLine(PRODUCT_ID_2, 3, PRICE_EXCL_TAX, PRICE_INCL_TAX);
        cart.addItem(cartLine1);
        cart.addItem(cartLine2);

        var total = cart.getTotalExclTax();
        assertEquals(BigDecimal.valueOf(50.00).setScale(2, RoundingMode.UNNECESSARY), total);
    }

    @Test
    void testGetTotalInclTaxSingleItem() {
        var cart = new Cart();
        var cartLine = new CartLine(PRODUCT_ID, QUANTITY, PRICE_EXCL_TAX, PRICE_INCL_TAX);
        cart.addItem(cartLine);

        var total = cart.getTotalInclTax();
        assertEquals(BigDecimal.valueOf(24.00).setScale(2, RoundingMode.UNNECESSARY), total);
    }

    @Test
    void testGetTotalInclTaxMultipleItems() {
        var cart = new Cart();
        var cartLine1 = new CartLine(PRODUCT_ID, 2, PRICE_EXCL_TAX, PRICE_INCL_TAX);
        var cartLine2 = new CartLine(PRODUCT_ID_2, 3, PRICE_EXCL_TAX, PRICE_INCL_TAX);
        cart.addItem(cartLine1);
        cart.addItem(cartLine2);

        var total = cart.getTotalInclTax();
        assertEquals(BigDecimal.valueOf(60.00).setScale(2, RoundingMode.UNNECESSARY), total);
    }

    @Test
    void testGetItemsReturnsUnmodifiableList() {
        var cart = new Cart();
        var cartLine = new CartLine(PRODUCT_ID, QUANTITY, PRICE_EXCL_TAX, PRICE_INCL_TAX);
        cart.addItem(cartLine);

        var items = cart.getItems();
        assertThrows(UnsupportedOperationException.class, () -> items.add(cartLine));
    }

}
package com.github.tomoorefr.api_catalog_pricing.presentation.controller;

import com.github.tomoorefr.api_catalog_pricing.application.cart.CartService;
import com.github.tomoorefr.api_catalog_pricing.application.cart.dto.CartRequest;
import com.github.tomoorefr.api_catalog_pricing.application.cart.dto.InvoiceDto;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/cart")
public class CartController {

    private final CartService cartService;

    public CartController(CartService cartService) {
        this.cartService = cartService;
    }

    @PostMapping("/recap")
    public InvoiceDto calculateInvoice(@RequestBody @Valid CartRequest cartRequest) {
        return cartService.calculateInvoice(cartRequest);
    }

}


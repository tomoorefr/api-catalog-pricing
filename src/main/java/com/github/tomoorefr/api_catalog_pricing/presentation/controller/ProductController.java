package com.github.tomoorefr.api_catalog_pricing.presentation.controller;

import com.github.tomoorefr.api_catalog_pricing.application.product.ProductService;
import com.github.tomoorefr.api_catalog_pricing.application.product.dto.ProductDto;
import com.github.tomoorefr.api_catalog_pricing.application.product.dto.ProductsResponse;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/products")
@Validated
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping
    public ProductsResponse getProducts(@RequestParam(defaultValue = "0") @Min(value = 0, message = "page must be positive") int page,
                                        @RequestParam(defaultValue = "10") @Max(value = 50, message = "The maximum page size is 50 items") int pageSize) {
        return productService.getProducts(page, pageSize);
    }

    @GetMapping("/{product_id}")
    public ProductDto getProductById(@PathVariable("product_id") @Positive int productId) {
        return productService.getProductById(productId);
    }

}

package com.github.tomoorefr.api_catalog_pricing.mock;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.github.tomoorefr.api_catalog_pricing.infrastructure.external.exception.ApiErrorResponse;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.core.io.ClassPathResource;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;

@RestController
@RequestMapping("/api/mock-products")
public class MockApiProducts {

    private final ObjectMapper objectMapper;

    public MockApiProducts(ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
    }

    @GetMapping
    public MockProductsResponse getProducts(@RequestParam(defaultValue = "0") int page,
                                    @RequestParam(defaultValue = "10") int pageSize) {

        var productList = getProductsFromJson();

        int startIndex = page * pageSize;

        var filteredProductList = productList.stream()
                .skip(startIndex)
                .limit(pageSize)
                .toList();
        return new MockProductsResponse(filteredProductList);
    }

    @GetMapping("/{product_id}")
    public ResponseEntity<?> getProductById(@PathVariable("product_id") int productId, HttpServletRequest request) {
        var productList = getProductsFromJson();
        var product = productList.stream()
                .filter(mockProduct -> Objects.equals(mockProduct.productId(), productId))
                .findFirst();

        if (product.isPresent()) {
            return ResponseEntity.ok(product.get());
        } else {
            ApiErrorResponse error = new ApiErrorResponse(
                    null,
                    "Product not found with id: " + productId,
                    LocalDateTime.now(),
                    request.getRequestURI()
            );
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
        }
    }

    private List<MockProduct> getProductsFromJson() {
        var productsResource = new ClassPathResource("mock/products.json");
        try (var inputStream = productsResource.getInputStream()) {
            return objectMapper.readValue(
                    inputStream,
                    new TypeReference<>() {
                    }
            );
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

}

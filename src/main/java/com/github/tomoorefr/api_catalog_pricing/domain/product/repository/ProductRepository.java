package com.github.tomoorefr.api_catalog_pricing.domain.product.repository;

import com.github.tomoorefr.api_catalog_pricing.domain.product.model.Product;

import java.util.List;

public interface ProductRepository {

    Product fetchProductById(int productId);
    List<Product> fetchProducts(int page, int pageSize);

}

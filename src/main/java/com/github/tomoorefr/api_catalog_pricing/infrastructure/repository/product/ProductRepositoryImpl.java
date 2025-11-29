package com.github.tomoorefr.api_catalog_pricing.infrastructure.repository.product;

import com.github.tomoorefr.api_catalog_pricing.domain.product.exception.ProductNotFoundException;
import com.github.tomoorefr.api_catalog_pricing.domain.product.model.Product;
import com.github.tomoorefr.api_catalog_pricing.domain.product.repository.ProductRepository;
import com.github.tomoorefr.api_catalog_pricing.infrastructure.external.client.ApiProductsGateway;
import com.github.tomoorefr.api_catalog_pricing.infrastructure.external.exception.ApiException;
import com.github.tomoorefr.api_catalog_pricing.infrastructure.external.mapper.ProductExternalMapper;
import com.github.tomoorefr.api_catalog_pricing.mock.MockProduct;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.http.HttpStatus;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class ProductRepositoryImpl implements ProductRepository {

    private static final Logger logger = LoggerFactory.getLogger(ProductRepositoryImpl.class);

    private final ApiProductsGateway apiProductsGateway;
    private final ProductExternalMapper productExternalMapper;

    public ProductRepositoryImpl(ApiProductsGateway apiProductsGateway, ProductExternalMapper productExternalMapper) {
        this.apiProductsGateway = apiProductsGateway;
        this.productExternalMapper = productExternalMapper;
    }

    /*
    On part du principe que le référentiel de produits n'est pas dynamique et n'est mis à jour qu'une fois par jour
    Sinon, on enlève @Cacheable
     */
    @Override
    @Cacheable(value = "products", key = "#productId")
    public Product fetchProductById(int productId) {
        logger.info("Fetching product with id {} - cache miss", productId);
        MockProduct mockProduct;
        try {
            mockProduct = apiProductsGateway.getProductById(productId);
        } catch (ApiException e) {
            if(HttpStatus.NOT_FOUND.equals(e.getHttpStatus())) {
                logger.error("{} ({}): {}", e.getHttpStatus(), e.getErrorResponse().code() != null ? e.getErrorResponse().code() : "NO CODE", e.getErrorResponse().message(), e);
                throw new ProductNotFoundException(productId);
            } else {
                throw e;
            }
        }
        if(mockProduct == null) {
            throw new IllegalStateException("mockProduct should not be null here.");
        }
        return productExternalMapper.toDomainProduct(mockProduct);
    }

    @CacheEvict(value = "products", allEntries = true)
    @Scheduled(cron = "${app.cache.products.eviction-cron}")
    public void evictProductsCache() {
        logger.info("Evicting products cache at 1 AM");
    }

    @Override
    public List<Product> fetchProducts(int page, int pageSize) {
        var mockProductsResponse = apiProductsGateway.getProducts(page, pageSize);
        if(mockProductsResponse == null || mockProductsResponse.mockProductList() == null) {
            throw new IllegalStateException("mock product list should not be null here.");
        }
        return mockProductsResponse.mockProductList().stream()
                .map(productExternalMapper::toDomainProduct)
                .toList();
    }

}

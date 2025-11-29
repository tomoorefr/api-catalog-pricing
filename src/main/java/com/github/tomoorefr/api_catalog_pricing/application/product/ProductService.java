package com.github.tomoorefr.api_catalog_pricing.application.product;

import com.github.tomoorefr.api_catalog_pricing.application.product.dto.ProductDto;
import com.github.tomoorefr.api_catalog_pricing.application.product.dto.ProductsResponse;
import com.github.tomoorefr.api_catalog_pricing.application.product.mapper.ProductPresentationMapper;
import com.github.tomoorefr.api_catalog_pricing.domain.product.model.Product;
import com.github.tomoorefr.api_catalog_pricing.domain.product.repository.ProductRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class ProductService {

    private static final Logger logger = LoggerFactory.getLogger(ProductService.class);

    private final ProductRepository productRepository;
    private final ProductPresentationMapper productPresentationMapper;

    public ProductService(ProductRepository productRepository, ProductPresentationMapper productPresentationMapper) {
        this.productRepository = productRepository;
        this.productPresentationMapper = productPresentationMapper;
    }

    public ProductDto getProductById(int productId) {
        var product = getDomainProductById(productId);
        return productPresentationMapper.toProductDto(product);
    }

    public Product getDomainProductById(int productId) {
        logger.info("Retrieving product details for product ID {}", productId);
        return productRepository.fetchProductById(productId);
    }

    public ProductsResponse getProducts(int page, int pageSize) {
        logger.info("Retrieving products repository (Page: {}, Page size: {})", page, pageSize);
        var productList = productRepository.fetchProducts(page, pageSize);
        var productDtoList = productList.stream()
                .map(productPresentationMapper::toProductDto)
                .toList();
        return new ProductsResponse(productDtoList);
    }

}

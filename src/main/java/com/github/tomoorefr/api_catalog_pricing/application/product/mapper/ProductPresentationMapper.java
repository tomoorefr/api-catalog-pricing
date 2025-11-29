package com.github.tomoorefr.api_catalog_pricing.application.product.mapper;

import com.github.tomoorefr.api_catalog_pricing.application.product.dto.ProductDto;
import com.github.tomoorefr.api_catalog_pricing.domain.product.model.Product;
import com.github.tomoorefr.api_catalog_pricing.domain.product.model.ProductType;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

import java.math.BigDecimal;

@Mapper(componentModel = "spring")
public interface ProductPresentationMapper {

    @Mapping(source = "productType", target = "productType", qualifiedByName = "productTypeToString")
    @Mapping(target = "priceInclTax", source = ".", qualifiedByName = "computePriceInclTax")
    ProductDto toProductDto(Product product);

    @Named("productTypeToString")
    default String productTypeToString(ProductType productType) {
        return productType.toString();
    }

    @Named("computePriceInclTax")
    default BigDecimal computePriceInclTax(Product product) {
        return product.computePriceInclTax();
    }

}

package com.github.tomoorefr.api_catalog_pricing.infrastructure.external.mapper;

import com.github.tomoorefr.api_catalog_pricing.domain.product.model.Product;
import com.github.tomoorefr.api_catalog_pricing.domain.product.model.ProductType;
import com.github.tomoorefr.api_catalog_pricing.mock.MockProduct;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

@Mapper(componentModel = "spring")
public interface ProductExternalMapper {

    @Mapping(source = "productType", target = "productType", qualifiedByName = "stringToProductType")
    Product toDomainProduct(MockProduct mockProduct);

    @Named("stringToProductType")
    default ProductType stringToProductType(String productType) {
        return ProductType.fromString(productType);
    }

}

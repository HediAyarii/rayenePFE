package com.dev.crm.mapper;

import com.dev.crm.domain.provider.Product;
import com.dev.crm.model.request.product.CreateProductRequest;
import com.dev.crm.model.request.product.UpdateProductRequest;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.factory.Mappers;

@Mapper
public interface ProductMapper {

    ProductMapper INSTANCE = Mappers.getMapper(ProductMapper.class);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "subscriptions", ignore = true)
    @Mapping(target = "provider", ignore = true)
    Product createProductRequestToProduct(CreateProductRequest request);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "subscriptions", ignore = true)
    @Mapping(target = "provider", ignore = true)
    void updateProductRequestToProduct(UpdateProductRequest request, @MappingTarget Product product);

} 
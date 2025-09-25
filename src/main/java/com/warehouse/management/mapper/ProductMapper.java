package com.warehouse.management.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

import com.warehouse.management.DTO.ProductCreateRequest;
import com.warehouse.management.entity.Product;

@Mapper(componentModel = "spring",nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface ProductMapper {
    Product toEntity(ProductCreateRequest request);

    void updateProductFromDto(ProductCreateRequest request,@MappingTarget Product product);

}
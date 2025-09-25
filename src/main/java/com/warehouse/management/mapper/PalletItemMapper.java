package com.warehouse.management.mapper;

import org.mapstruct.Mapper;

import com.warehouse.management.DTO.PalletItemCreateRequest;
import com.warehouse.management.entity.PalletItem;

@Mapper(componentModel = "spring")
public interface PalletItemMapper {
    PalletItem toEntity(PalletItemCreateRequest request);
}

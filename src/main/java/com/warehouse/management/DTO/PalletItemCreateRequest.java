package com.warehouse.management.DTO;

import java.time.LocalDate;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PalletItemCreateRequest {
    @NotNull(message = "Product id must not be null")
    private Long productId;
    @NotNull(message = "Pallet id must not be null")
    private Long palletId;
    private Integer boxPerUnit;
    private Integer singleCount;
    private LocalDate experiationDate;
}

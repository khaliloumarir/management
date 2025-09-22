package com.warehouse.management.DTO;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PalletCreateRequest {
    private String barcode;
    private Long subrack;
}

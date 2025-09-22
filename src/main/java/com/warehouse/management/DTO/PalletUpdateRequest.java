package com.warehouse.management.DTO;


import com.warehouse.management.entity.Pallet.PalletStatus;

import lombok.Getter;
import lombok.Setter;


@Setter
@Getter
public class PalletUpdateRequest {
    private String barcode;
    private PalletStatus status;
    private Long subrack;
    
    
}

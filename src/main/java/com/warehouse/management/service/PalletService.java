package com.warehouse.management.service;

import java.util.List;

import com.warehouse.management.DTO.PalletCreateRequest;
import com.warehouse.management.DTO.PalletUpdateRequest;
import com.warehouse.management.entity.Pallet;

public interface PalletService {
    Pallet getPallet(Long id);
    List<Pallet> getAllPallets();
    Pallet createPallet(PalletCreateRequest request);
    Pallet updatePallet(Long PalletId, PalletUpdateRequest request);
    void deletePallet(Long id);
}

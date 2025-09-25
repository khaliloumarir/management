package com.warehouse.management.service;

import java.util.List;

import com.warehouse.management.DTO.PalletItemCreateRequest;
import com.warehouse.management.entity.PalletItem;

public interface PalletItemService {
    List<PalletItem> getPalletContents(Long palletId);
    List<PalletItem> getPalletFromProductId(Long ProductId);
    PalletItem addProductToPallet(PalletItemCreateRequest request);
    PalletItem updatePalletItem(Long palletItemId,PalletItemCreateRequest request);
    void deletePalletItem(Long productId,Long palletId);
}

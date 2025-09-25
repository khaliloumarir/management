package com.warehouse.management.repository;

import java.util.List;

import org.springframework.data.repository.CrudRepository;

import com.warehouse.management.entity.PalletItem;

import jakarta.transaction.Transactional;

public interface PalletItemRepository extends CrudRepository<PalletItem,Long> {
    List<PalletItem> findByPalletId(Long PalletId);
    List<PalletItem> findByProductId(Long productId);
    PalletItem findByPalletIdAndProductId(Long palletId,Long productId);
    @Transactional
    void deleteByProductIdAndPalletId(Long productId,Long palletId);
}

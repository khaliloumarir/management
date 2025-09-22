package com.warehouse.management.repository;

import org.springframework.data.repository.CrudRepository;

import com.warehouse.management.entity.Pallet;

public interface PalletRepository extends CrudRepository<Pallet,Long> {
    
}

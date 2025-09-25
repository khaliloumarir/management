package com.warehouse.management.repository;

import org.springframework.data.repository.CrudRepository;

import com.warehouse.management.entity.Product;

public interface ProductRepository extends CrudRepository<Product,Long> {
    
}

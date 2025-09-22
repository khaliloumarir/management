package com.warehouse.management.repository;

import org.springframework.data.repository.CrudRepository;

import com.warehouse.management.entity.Rack;

public interface RackRepository extends CrudRepository<Rack,Long>  {
    
}

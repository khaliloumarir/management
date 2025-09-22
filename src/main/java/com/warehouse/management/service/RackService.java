package com.warehouse.management.service;

import java.util.List;

import com.warehouse.management.DTO.RackUpdateRequest;
import com.warehouse.management.entity.Rack;
import com.warehouse.management.entity.SubRack;

public interface RackService {
    Rack getRack(Long id);
    List<Rack> getAllRacks();
    List<SubRack> getSubRacks(Long rackId);
    Rack createRack(String name);
    Rack updateRack(Long rackId, RackUpdateRequest request);
    void deleteRack(Long rackId);
}

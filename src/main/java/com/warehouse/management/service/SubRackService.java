package com.warehouse.management.service;

import java.util.List;

import com.warehouse.management.DTO.SubRackCreateRequest;
import com.warehouse.management.DTO.SubRackUpdateRequest;
import com.warehouse.management.entity.Pallet;
import com.warehouse.management.entity.SubRack;

public interface SubRackService {
    SubRack getSubRack(Long id);

    List<SubRack> getAllSubRacks();

    List<Pallet> getPallets(Long subrackId);

    SubRack createSubRack(SubRackCreateRequest request, Long rackId);

    SubRack updateSubRack(Long id, SubRackUpdateRequest request);

    void deleteSubRack(Long id);
}

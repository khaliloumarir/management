package com.warehouse.management.service;

import java.util.List;
import java.util.Optional;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;

import com.warehouse.management.DTO.SubRackCreateRequest;
import com.warehouse.management.DTO.SubRackUpdateRequest;
import com.warehouse.management.entity.Pallet;
import com.warehouse.management.entity.Rack;
import com.warehouse.management.entity.SubRack;
import com.warehouse.management.exception.SubRackNotFoundException;
import com.warehouse.management.repository.RackRepository;
import com.warehouse.management.repository.SubRackRepository;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class SubRackServiceImp implements SubRackService {

    SubRackRepository subRackRepository;
    RackRepository rackRepository;

    @Override
    public SubRack getSubRack(Long id) {
        Optional<SubRack> subrack = subRackRepository.findById(id);
        return unwrapSubRack(subrack, id);
    }

    @Override
    public List<SubRack> getAllSubRacks() {
        return (List<SubRack>) subRackRepository.findAll();
    }

    @Override
    public SubRack createSubRack(SubRackCreateRequest request, Long rackId) {
        // fetching rack first
        Rack rack = RackServiceImp.unwrapRack(rackRepository.findById(rackId), rackId);
        
        // creating subrack
        SubRack subRack = new SubRack(request.getPosition(), rack);
        if (request.getDescription() != null) {
            subRack.setDescription(request.getDescription());
        }

        return subRackRepository.save(subRack);
    }

    @Override
    public SubRack updateSubRack(Long id, SubRackUpdateRequest request) {
        SubRack subRack = unwrapSubRack(subRackRepository.findById(id), id);
        if (request.getDescription() != null) {
            subRack.setDescription(request.getDescription());
        }
        if (request.getPosition() != null) {
            subRack.setPosition(request.getPosition());
        }

        return subRackRepository.save(subRack);
    }

    @Override
    public void deleteSubRack(Long id) {
        subRackRepository.deleteById(id);
    }

    static SubRack unwrapSubRack(Optional<SubRack> entity, Long id) {
        if (entity.isPresent())
            return entity.get();
        else
            throw new SubRackNotFoundException(id);
    }

    @Override
    public List<Pallet> getPallets(Long subrackId) {
        SubRack subrack = unwrapSubRack(subRackRepository.findById(subrackId), subrackId);
        return subrack.getPallets();
    }

}

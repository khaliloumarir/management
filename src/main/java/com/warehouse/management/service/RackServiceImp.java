package com.warehouse.management.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.warehouse.management.DTO.RackUpdateRequest;
import com.warehouse.management.entity.Rack;
import com.warehouse.management.entity.SubRack;
import com.warehouse.management.exception.EntityNotFoundException;
import com.warehouse.management.repository.RackRepository;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class RackServiceImp implements RackService {
    RackRepository rackRepository;

    @Override
    public Rack getRack(Long id) {
        Optional<Rack> rack=rackRepository.findById(id);
        return unwrapRack(rack, id);
    }

    @Override
    public List<Rack> getAllRacks() {
        return (List<Rack>) rackRepository.findAll();
    }

    @Override
    public List<SubRack> getSubRacks(Long rackId){
        Rack rack = unwrapRack(rackRepository.findById(rackId), rackId);
        return rack.getSubRacks();
    }

    @Override
    public Rack createRack(String name) {
       Rack rack = new Rack(name);
       return rackRepository.save(rack);
    }

    @Override
    public Rack updateRack(Long rackId, RackUpdateRequest request) {
        Rack rack=unwrapRack(rackRepository.findById(rackId), rackId);
        if(request.getName() != null){
            rack.setName(request.getName());
        }
        if(request.getDescription() !=null){
            rack.setDescription(request.getDescription());
        }
        return rackRepository.save(rack);
    }

    @Override
    public void deleteRack(Long rackId) {
       rackRepository.deleteById(rackId);
    }

    static Rack unwrapRack(Optional<Rack> entity,Long id){
        if(entity.isPresent()) return entity.get();
        else throw new EntityNotFoundException(id,Rack.class);
    }
    

}

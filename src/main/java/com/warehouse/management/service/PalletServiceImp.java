package com.warehouse.management.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.warehouse.management.DTO.PalletCreateRequest;
import com.warehouse.management.DTO.PalletUpdateRequest;
import com.warehouse.management.entity.Pallet;
import com.warehouse.management.entity.SubRack;
import com.warehouse.management.entity.Pallet.PalletStatus;
import com.warehouse.management.exception.EntityNotFoundException;
import com.warehouse.management.repository.PalletRepository;
import com.warehouse.management.repository.SubRackRepository;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class PalletServiceImp implements PalletService {
    PalletRepository palletRepository;
    SubRackRepository subRackRepository;

    @Override
    public Pallet getPallet(Long id) {
        Optional<Pallet> pallet = palletRepository.findById(id);
        return unwrapPallet(pallet, id);
    }

    @Override
    public List<Pallet> getAllPallets() {
        return (List<Pallet>) palletRepository.findAll();
    }

    @Override
    public Pallet createPallet(PalletCreateRequest request) {
        Pallet pallet = new Pallet();
        if (request.getBarcode() != null) {
            pallet.setBarcode(request.getBarcode());
        }
        if (request.getSubrack() != null) {
            SubRack subRack = SubRackServiceImp.unwrapSubRack(subRackRepository.findById(request.getSubrack()),
                    request.getSubrack());
            // just in case let's check if pallet already exist and remove it if it does

            if (subRack.getPallets().contains(pallet)) {
                subRack.getPallets().remove(pallet);
            }

            // we update both to keep data in sync
            subRack.getPallets().add(pallet);
            pallet.setSubrack(subRack);
        }
        return palletRepository.save(pallet);
    }

    @Override
    public Pallet updatePallet(Long PalletId, PalletUpdateRequest request) {
        Pallet pallet = unwrapPallet(palletRepository.findById(PalletId), PalletId);
        if (request.getBarcode() != null) {
            pallet.setBarcode(request.getBarcode());
        }

        if (request.getStatus() != null) {
            pallet.changeStatus(request.getStatus());
        }

        if (request.getSubrack() != null) {
            // Get this subrack - if not found the subrack entity will throw an error
            SubRack subRack = SubRackServiceImp.unwrapSubRack(subRackRepository.findById(request.getSubrack()),
                    request.getSubrack());

            // get currentSubRack - allows us to do some verifications
            SubRack currentSubRack = pallet.getSubrack();

            // to keep things in sync we update the currentSubRack too
            // We check if pallet was in transit before (never assigned a subrack). If yes
            // directly assign it to subrack
            // We check if currentsubrack have pallets. If not directly assign

            if (currentSubRack == null || !currentSubRack.getId().equals(subRack.getId())) {
                if (currentSubRack != null) {
                    currentSubRack.getPallets().remove(pallet);
                }
                pallet.setSubrack(subRack);
                pallet.setStatus(PalletStatus.STORED);
                subRack.getPallets().add(pallet);
            }

        }

        return palletRepository.save(pallet);
    }

    @Override
    public void deletePallet(Long id) {
        palletRepository.deleteById(id);
    }

    static Pallet unwrapPallet(Optional<Pallet> entity, Long id) {
        if (entity.isPresent())
            return entity.get();
        else
            throw new EntityNotFoundException(id,Pallet.class);
    }

}

package com.warehouse.management.service;

import java.util.List;
import java.util.Optional;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;

import com.warehouse.management.DTO.PalletItemCreateRequest;
import com.warehouse.management.entity.Pallet;
import com.warehouse.management.entity.PalletItem;
import com.warehouse.management.entity.Product;
import com.warehouse.management.exception.EntityNotFoundException;
import com.warehouse.management.repository.PalletItemRepository;
import com.warehouse.management.repository.PalletRepository;
import com.warehouse.management.repository.ProductRepository;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class PalletItemServiceImp implements PalletItemService {
    
    PalletItemRepository palletItemRepository;
    PalletRepository palletRepository;
    ProductRepository productRepository;
    
    @Override
    public List<PalletItem> getPalletContents(Long palletId) {
       List<PalletItem> palletItemsList= palletItemRepository.findByPalletId(palletId);
        return palletItemsList;
    }
    

    //get the pallets where the product is in
    @Override
    public List<PalletItem> getPalletFromProductId(Long productId){
        List<PalletItem> palletItemsList = palletItemRepository.findByProductId(productId);

        return palletItemsList;
    }
    
    @Override
    public PalletItem addProductToPallet(PalletItemCreateRequest request){
        Pallet pallet = PalletServiceImp.unwrapPallet(palletRepository.findById(request.getPalletId()), request.getPalletId());

        Product product = ProductServiceImp.unwrapProduct(productRepository.findById(request.getProductId()),request.getProductId());

        
        PalletItem palletItem = new PalletItem();
        palletItem.setPallet(pallet);
        palletItem.setProduct(product);

        if(request.getExperiationDate() != null){
            palletItem.setExperiationDate(request.getExperiationDate());
        }

        return palletItemRepository.save(palletItem);

    }

    
    @Override
    public void deletePalletItem(Long productId,Long palletId){
        palletItemRepository.deleteByProductIdAndPalletId(productId,palletId);

    }

    @Override
    public PalletItem updatePalletItem(Long palletItemId,PalletItemCreateRequest request){
        PalletItem palletItem = unwrapPalletItem(palletItemRepository.findById(palletItemId), palletItemId);



        //changing a product from one pallet to the other

        if(request.getProductId() == null && request.getPalletId() == null){
            throw new DataIntegrityViolationException("Pallet id and Product id must be provided");
        }

        Product product = ProductServiceImp.unwrapProduct(productRepository.findById(request.getProductId()), request.getProductId());

        Pallet pallet = PalletServiceImp.unwrapPallet(palletRepository.findById(request.getPalletId()), request.getPalletId());

        palletItem.setPallet(pallet);
        palletItem.setProduct(product);



        if(request.getBoxPerUnit() != null){
            palletItem.setBoxPerUnit(request.getBoxPerUnit());
        }


        if(request.getSingleCount() != null){
            palletItem.setSingleCount(request.getSingleCount());
        }

        if(request.getExperiationDate() != null){
            palletItem.setExperiationDate(request.getExperiationDate());
        }

        return palletItemRepository.save(palletItem);

    }
   


    static PalletItem unwrapPalletItem(Optional<PalletItem> entity, Long id){
        if(entity.isPresent()) return entity.get();
        throw new EntityNotFoundException(id,PalletItem.class);
    }
    
}

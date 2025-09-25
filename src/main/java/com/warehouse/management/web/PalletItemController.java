package com.warehouse.management.web;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.warehouse.management.DTO.PalletItemCreateRequest;
import com.warehouse.management.entity.PalletItem;
import com.warehouse.management.service.PalletItemService;

import lombok.AllArgsConstructor;

@RestController
@AllArgsConstructor
@RequestMapping("/pallet-items")
public class PalletItemController {
    
    PalletItemService palletItemService;

    @GetMapping("/pallet-content/{palletId}")
    public ResponseEntity<List<PalletItem>> getPalletContents(@PathVariable Long palletId){
        return new ResponseEntity<>(palletItemService.getPalletContents(palletId),HttpStatus.OK);
    }

    @GetMapping("/products-pallets/{productId}")
    public ResponseEntity<List<PalletItem>> getPalletFromProduct(@PathVariable Long productId){
        return new ResponseEntity<>(palletItemService.getPalletFromProductId(productId),HttpStatus.OK);
    }

    @PostMapping("/add")
    public ResponseEntity<PalletItem> addProductToPallet(@RequestBody PalletItemCreateRequest request){
        return new ResponseEntity<>(palletItemService.addProductToPallet(request),HttpStatus.OK);
    }

    @DeleteMapping("/delete/product/{productId}/pallet/{palletId}")
    public ResponseEntity<HttpStatus> deletePalletItem(@PathVariable Long productId,@PathVariable Long palletId){
        palletItemService.deletePalletItem(productId, palletId);
        return new ResponseEntity<>(HttpStatus.OK);
    }

    @PutMapping("/edit/{productId}")
    public ResponseEntity<PalletItem> updatePalletItem(@PathVariable Long productId,@RequestBody PalletItemCreateRequest request){
        return new ResponseEntity<>(palletItemService.updatePalletItem(productId,request),HttpStatus.OK);
    }
    


}

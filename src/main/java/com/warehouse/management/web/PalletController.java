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

import com.warehouse.management.DTO.PalletCreateRequest;
import com.warehouse.management.DTO.PalletUpdateRequest;
import com.warehouse.management.entity.Pallet;
import com.warehouse.management.service.PalletService;

import lombok.AllArgsConstructor;


@AllArgsConstructor
@RestController
@RequestMapping("/pallet")
public class PalletController {
    
    PalletService palletService;

    @GetMapping("/{id}")
    public ResponseEntity<Pallet> getPallet(@PathVariable Long id){
        return new ResponseEntity<>(palletService.getPallet(id),HttpStatus.OK);
    }

    @GetMapping("/all")
    public ResponseEntity<List<Pallet>> getAllPallets(){
        return new ResponseEntity<>(palletService.getAllPallets(),HttpStatus.OK);
    }

    @PostMapping("/add")
    public ResponseEntity<Pallet> createPallet(@RequestBody PalletCreateRequest request){
        return new ResponseEntity<>(palletService.createPallet(request),HttpStatus.OK);
    }

    @PutMapping("/edit/{id}")
    public ResponseEntity<Pallet> updatePallet(@PathVariable Long id, @RequestBody PalletUpdateRequest request){
        return new ResponseEntity<>(palletService.updatePallet(id, request),HttpStatus.OK);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<HttpStatus> deletePallet(@PathVariable Long id){
        palletService.deletePallet(id);
        return new ResponseEntity<>(HttpStatus.OK);
    }

}

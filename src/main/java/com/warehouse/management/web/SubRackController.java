package com.warehouse.management.web;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.warehouse.management.DTO.SubRackCreateRequest;
import com.warehouse.management.DTO.SubRackUpdateRequest;
import com.warehouse.management.entity.Pallet;
import com.warehouse.management.entity.SubRack;
import com.warehouse.management.exception.SubRackNotFoundException;
import com.warehouse.management.service.SubRackService;

import lombok.AllArgsConstructor;

@RestController
@AllArgsConstructor
@RequestMapping("/subrack")
public class SubRackController {

    SubRackService subRackService;

    @GetMapping("/{id}")
    public ResponseEntity<SubRack> getSubRack(@PathVariable Long id) {
        return new ResponseEntity<>(subRackService.getSubRack(id), HttpStatus.OK);
    }

    @GetMapping("/all")
    public ResponseEntity<List<SubRack>> getAllSubRacks() {
        return new ResponseEntity<>(subRackService.getAllSubRacks(), HttpStatus.OK);
    }

    @GetMapping("/{id}/pallets")
    public ResponseEntity<List<Pallet>> getPalletsBySubRackId(@PathVariable Long id) {
        return new ResponseEntity<>(subRackService.getPallets(id), HttpStatus.OK);
    }

    @PostMapping("/add/{rackId}")
    public ResponseEntity<SubRack> createSubRack( @RequestBody SubRackCreateRequest request, @PathVariable Long rackId) {
        return new ResponseEntity<>(subRackService.createSubRack(request, rackId), HttpStatus.OK);
    }

    @PutMapping("/edit/{id}")
    public ResponseEntity<SubRack> updateRack(@PathVariable Long id, @RequestBody SubRackUpdateRequest request) {
        return new ResponseEntity<>(subRackService.updateSubRack(id, request), HttpStatus.OK);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<HttpStatus> deleteSubRack(@PathVariable Long id) {
        subRackService.deleteSubRack(id);
        return new ResponseEntity<>(HttpStatus.OK);
    }

    @ExceptionHandler(SubRackNotFoundException.class)
    public ResponseEntity<String> handleSubRackException(SubRackNotFoundException exception) {
        return new ResponseEntity<>(exception.getMessage(), HttpStatus.NOT_FOUND);
    }

}

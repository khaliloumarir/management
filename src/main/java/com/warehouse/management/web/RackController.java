package com.warehouse.management.web;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.warehouse.management.DTO.RackCreateRequest;
import com.warehouse.management.DTO.RackUpdateRequest;
import com.warehouse.management.entity.Rack;
import com.warehouse.management.entity.SubRack;
import com.warehouse.management.exception.EntityNotFoundException;
import com.warehouse.management.service.RackService;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;

@RestController
@RequestMapping("/racks")
@AllArgsConstructor
public class RackController {
    
    RackService rackService;

    @GetMapping("/{id}")
    public ResponseEntity<Rack> getRack(@PathVariable Long id){
        return new ResponseEntity<>(rackService.getRack(id),HttpStatus.OK);
    }


    @GetMapping("/{id}/subracks")
    public ResponseEntity<List<SubRack>> getAllSubRacksByRackId(@PathVariable Long id){
        return new ResponseEntity<>(rackService.getSubRacks(id),HttpStatus.OK);
    }

    @GetMapping("/all")
    public ResponseEntity<List<Rack>> getAllRacks(){
        return new ResponseEntity<>(rackService.getAllRacks(),HttpStatus.OK);
    }

    @PostMapping("/add")
    public ResponseEntity<Rack> createRack(@Valid @RequestBody RackCreateRequest request){
        return new ResponseEntity<>(rackService.createRack(request.getName()),HttpStatus.OK);
    }

    @PutMapping("/edit/{id}")
    public ResponseEntity<Rack> updateRack(@PathVariable Long id,@Valid @RequestBody RackUpdateRequest request){
        return new ResponseEntity<>(rackService.updateRack(id, request),HttpStatus.OK);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<HttpStatus> deleteRack(@PathVariable Long id){
        rackService.deleteRack(id);
        return new ResponseEntity<>(HttpStatus.OK);
    }

    @ExceptionHandler(EntityNotFoundException.class)
    public ResponseEntity<String> handleRackNotFound(EntityNotFoundException exception){
        return new ResponseEntity<>(exception.getMessage(),HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<String> handleValidationExceptions(MethodArgumentNotValidException exception){
        String errorMessage="Validation Failed. There is no binding Result";
        if(exception.getBindingResult().getFieldError() != null){
            errorMessage=exception.getBindingResult().getFieldError().getDefaultMessage();
        }
        
        return ResponseEntity.badRequest().body(errorMessage);
    }

 

}

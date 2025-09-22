package com.warehouse.management.DTO;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class RackCreateRequest {
    @NotBlank(message="Rack name must not be empty")
    @Size(min = 1,message="Rack name must be more than 1 characters")
    private String name;

    public String getName(){
        return name == null ? null : name.trim();
    }

    public void setName(String name){
        this.name=name.trim().toUpperCase();
    }

}

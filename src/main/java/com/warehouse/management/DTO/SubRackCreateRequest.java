package com.warehouse.management.DTO;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class SubRackCreateRequest {
    
    @NotBlank(message="Position must be supplied")
    private Long position;
    private String description; 
}

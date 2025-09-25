package com.warehouse.management.DTO;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ProductCreateRequest {
    @NotBlank(message="Name must not be blank")
    @NotNull(message="Name is required")
    private String name;
    
    @DecimalMin(value = "0.01", message = "Price must be greater than 0")
    private Float price;

    private String description;
    
    @Min(value = 1, message = "Units per box must be at least 1")
    private Integer unitsPerBox;

    @DecimalMin(value = "0.01", message = "Weight must be >= 0")
    private Float weight;
}

package com.warehouse.management.DTO;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class SubRackUpdateRequest {
    private Long position;
    private String description;
}

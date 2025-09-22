package com.warehouse.management.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.MappedSuperclass;
import jakarta.persistence.PrePersist;


@MappedSuperclass
public class BaseEntity {

    @Column(name="created_at",updatable = false)
    private LocalDateTime createdAt;

    @Column(name="updated_at",updatable = true)
    private LocalDateTime updatedAt;

    @PrePersist
    protected void onCreate(){
        this.createdAt=LocalDateTime.now();
    }

    public LocalDateTime getCreatedAt(){
        return createdAt;
    }
}

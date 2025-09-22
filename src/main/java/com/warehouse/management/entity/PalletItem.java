package com.warehouse.management.entity;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

@Entity
@Table(name="PalletItems")
@Getter
@Setter
@NoArgsConstructor
@RequiredArgsConstructor
public class PalletItem extends BaseEntity {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="id")
    private Long id;

    @NonNull
    @ManyToOne
    @JoinColumn(name="pallet_id",nullable=false)
    private Pallet pallet;

    @NonNull
    @ManyToOne
    @JoinColumn(name="product_id",nullable = false)
    private Product product;

    @Column(name="boxCount",nullable = true,updatable = true)
    private int boxPerUnit;

    @Column(name="singleCount",nullable = true,updatable = true)
    private int singleCount;

    @NonNull
    @Column(name="experirationDate",nullable = false,updatable = true)
    private LocalDate experirationDate;
    
}

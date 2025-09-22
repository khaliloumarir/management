package com.warehouse.management.entity;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.warehouse.management.validators.StringObject;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import lombok.Setter;



@Entity
@Getter
@Setter
@NoArgsConstructor
@RequiredArgsConstructor
@Table(name="racks")
public class Rack extends BaseEntity {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="id")
    private Long id;

    @NonNull
    @StringObject
    @Column(name="name",unique=true,length = 32,nullable = false)
    private String name;

    @Column(name="description",nullable = true)
    @StringObject
    private String description;


    @OneToMany(mappedBy = "rack",cascade = CascadeType.ALL)
    @JsonIgnore
    private List<SubRack> subRacks;


}

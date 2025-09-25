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
import jakarta.persistence.Table;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import lombok.Setter;


@Entity
@Table(name="products")
@Getter
@Setter
@NoArgsConstructor
@RequiredArgsConstructor
public class Product extends BaseEntity {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="id")
    private Long id;
    

    @NonNull
    @NotBlank(message = "Name must not be blank")
    @Size(min = 3,message = "Name must have at least 3 characters")
    @StringObject
    @Column(name="name",updatable = true,nullable = false,length=64)
    private String name;

    
    @Column(name="price",updatable = true,nullable = false)
    @Min(value = 1, message = "Price must be greater than 0")
    private float price;

    @Column(name="description",updatable = true,nullable = true)
    @StringObject
    private String description;

    
    @Column(name="units_per_box",updatable = true,nullable = false)
    @Min(value = 1, message = "Units per box must be at least 1")
    private int unitsPerBox=1;

    @Column(name="weight",updatable = true,nullable = false)
    @DecimalMin(value = "0.01", message = "Weight must be >= 0")
    private float weight;

    @OneToMany(mappedBy = "product",cascade = CascadeType.ALL)
    @JsonIgnore
    private List<PalletItem> palletItems;

    
}

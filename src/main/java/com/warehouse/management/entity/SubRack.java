package com.warehouse.management.entity;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import com.warehouse.management.validators.StringObject;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@RequiredArgsConstructor
@Entity
@Table(name = "subracks",
uniqueConstraints = {
    @UniqueConstraint(columnNames = {"rack_id","position"})
}
)
public class SubRack extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @NonNull
    @Column(name = "position", nullable = false)
    private Long position;

    @Column(name = "description", nullable = true)
    @StringObject
    private String description;

  
    @ManyToOne()
    @NonNull
    @JoinColumn(name = "rack_id", nullable = false)
    private Rack rack;

    
    @OneToMany(mappedBy = "subrack",cascade = CascadeType.ALL)
    @JsonIgnore
    private List<Pallet> pallets;

}

package com.warehouse.management.entity;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Table(name="pallets")
@Entity
@Getter
@Setter
@NoArgsConstructor
public class Pallet extends BaseEntity {
    
    public enum PalletStatus{
        STORED, 
        WIP, // Work in progress - someone is working on it
        TRANSIT // Just got delivered - Not yet stored
    }
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="id")
    private Long id;

    
    @Column(name="barcode",updatable = true,nullable = true)
    private String barcode;

    
    @Column(name="status",updatable = true,nullable = false)
    @Enumerated(EnumType.STRING)
    private PalletStatus status = PalletStatus.TRANSIT;

    @ManyToOne()
    @JoinColumn(name="subrack_id")
    private SubRack subrack;

    
    @OneToMany(mappedBy = "pallet",cascade = CascadeType.ALL)
    @JsonIgnore
    private List<PalletItem> palletItems;

    public void changeStatus(PalletStatus newStatus){
        if(newStatus==null){
            newStatus=PalletStatus.TRANSIT;
        }
        if(!this.status.equals(newStatus) || this.status==null){
            this.status=newStatus;
            if(this.status==PalletStatus.TRANSIT ||this.status == PalletStatus.WIP){
                this.subrack=null;
            }
        }
    }

}

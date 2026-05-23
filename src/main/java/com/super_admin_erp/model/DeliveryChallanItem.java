package com.super_admin_erp.model;

import com.fasterxml.jackson.annotation.JsonBackReference;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinColumns;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "delivery_challan_item")
public class DeliveryChallanItem {

	
	@Id
	@Column(name = "item_id",length = 10)
	private String itemId;
//  generating like //    DC1,DC2..
	
    @Column(name="description",columnDefinition = "text")
    private String description;
    
    @Column(name="hsn",length = 8)
    private String hsn;
    
    @Column(name = "qty_ordered")
    private Integer qtyOrdered;
    
    @Column(name="qty_supplied")
    private Integer qtySupplied;
    
    @Column(name="qty_to_be_supplied")
    private Integer qtyToBeSupplied;
    
    @Column(name="type",length = 10)
    private String type; // meter/pieces
    
    @Column(name = "box")
    private Integer box;
    
    @Column(name = "part_no",columnDefinition = "text")
    private String partNo;
    
    @Column(name = "serial_no",columnDefinition = "text")
    private String serialNo;
    
    @ManyToOne
   	@JoinColumn(name="item_id_vpo",referencedColumnName = "item_id")
   	private GeneratePoProduct itemIdGpo;
   
    @ManyToOne
    @JsonBackReference
    private DeliveryChallan challan;
    
    
    // 🔗 Foreign key to Stock (composite key)
    @ManyToOne
    @JoinColumns({
        @JoinColumn(name = "stock_id", referencedColumnName = "stock_id"),
        @JoinColumn(name = "po_number", referencedColumnName = "po_number")
    })
    private Stock stock;
}
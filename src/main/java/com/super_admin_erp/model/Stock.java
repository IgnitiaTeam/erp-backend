package com.super_admin_erp.model;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Stock {


	 @EmbeddedId
	    private StockId stockId;

//    @Column(name = "part_no",columnDefinition = "Text")
//    private String partNo;
    
    @ManyToOne
    @JoinColumn(name="oem_id",referencedColumnName = "oem_id")
    private Oem oem;
    
    @ManyToOne
    @JoinColumn(name = "vendor_id",referencedColumnName = "vendor_id")
    private Vendor vendor;
    
    
    @Column(name = "item_desciption",columnDefinition = "TEXT")
    private String itemDescription;
    
    @Column(name = "qty_ordered")
    private Integer qtyOrdered;
    
    @Column(name = "qty_received")
    private Integer qtyReceived;
    
    @Column(name = "qty_delivered")
    private Integer qtyDelivered;
    
    
    @Column(name = "item_type",length = 15)
    private String itemType;
    
    
    @ManyToOne
    @JoinColumn(name = "vendor_po_number",referencedColumnName = "vendor_po_number")
    private GeneratePo vendorPoNumber;  // referenceNumber
    
    @ManyToOne
	@JoinColumn(name="item_id_vpo",referencedColumnName = "item_id")
	private GeneratePoProduct itemIdGpo;

    @OneToMany(mappedBy = "stock", cascade = CascadeType.ALL)
    @JsonManagedReference
    private List<StockItems> items;
    
    @OneToMany(mappedBy = "stock", cascade = CascadeType.ALL)
    @JsonManagedReference
    private List<StockItemsService> serviceItems;
}
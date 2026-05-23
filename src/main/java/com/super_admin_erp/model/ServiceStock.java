package com.super_admin_erp.model;

import java.time.LocalDate;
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
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

//@Entity
//@Getter
//@Setter
//@NoArgsConstructor
//@AllArgsConstructor
//@Table(name = "service_stock")
public class ServiceStock {
 
//    @EmbeddedId
//    private ServiceStockId serviceStockId;
//
//    @Column(name = "start_date")
//    private LocalDate startDate;
//	@Column(name = "end_date")
//    private LocalDate endDate;
//
//    
//    @Column(name = "item_desciption",columnDefinition = "TEXT")
//    private String itemDescription;
//    
//       @Column(name = "qty_ordered")
//	    private Integer qtyOrdered;
//	    
//	    @Column(name = "qty_received")
//	    private Integer qtyReceived;
//	    
//	    @Column(name = "qty_delivered")
//	    private Integer qtyDelivered;
//	 
//	
//    
//
//    @ManyToOne
//    @JoinColumn(name="oem_id",referencedColumnName = "oem_id")
//    private Oem oem;
//    
//    @ManyToOne
//    @JoinColumn(name = "vendor_id",referencedColumnName = "vendor_id")
//    private Vendor vendor;
//    
//    @ManyToOne
//    @JoinColumn(name = "vendor_po_number",referencedColumnName = "vendor_po_number")
//    private GeneratePo vendorPoNumber;  // referenceNumber
//    
//  
//    
//    @ManyToOne
//	@JoinColumn(name="item_id_vpo",referencedColumnName = "item_id")
//	private GeneratePoProduct itemIdGpo;
//
//    @OneToMany(mappedBy = "serviceStock", cascade = CascadeType.ALL)
//    @JsonManagedReference
//    private List<StockItemsService> items;
}
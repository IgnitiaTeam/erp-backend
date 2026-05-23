package com.super_admin_erp.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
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
@Table(name = "analysis_po_product")
public class AnalysisPoProduct {
	
	 @Id
	 @Column(name = "item_id",length = 10)
	 private String itemId;

	    @Column(name = "sno", nullable = false)
	    private Integer sno;
	    
	    @Column(columnDefinition = "TEXT",name="description")
	    private String description;
	    
	    @Column(name = "part_no",  columnDefinition = "text")
	    private String partNo;
	    @Column(name = "model_no",  columnDefinition = "text")
	    private String modelNo;
	
	    @ManyToOne
	    @JoinColumn(name = "vendor_id",nullable = true, referencedColumnName = "vendor_id")
	    private Vendor vendor;
	    
	    @ManyToOne
	    @JoinColumn(name = "oem_id",nullable = true, referencedColumnName = "oem_id")
	    private Oem oem;
	    
	    @Column(name = "item_type",  length = 20)
	    private String itemType;
	    @Column(name = "qty")
	    private Integer qty;
	    @Column(name = "unit_price")
	    private Double unitPrice;
	    @Column(name = "total_price")
	    private Double totalPrice;
	    
	    @Column(name = "analysis_status",length = 10)
		private String AnalysisStatus;
		
		@Column(name = "gen_status",length = 10)
		private String genStatus;
		
//		==========new tax type
//		 @Column(name = "tax_type",length = 15)
//		    private String taxType;
//		    
		    @Column(name = "tax_per")
		    private Integer taxPer;
		    
		    @Column(name = "tax_value")
		    private double taxValue;
		    
		    @Column(name = "grand_total")
		    private Double grandTotal;
		    
//		    @Column(name = "tot_amt_with_tax")
//		    private double totAmtWithTax;
		
		
		
		
		
	    
	    @ManyToOne
	    @JoinColumn(name = "po_item_id",referencedColumnName = "po_item_id")
	    private PoItem poItem;
	   
	    
	  
	    
	    @ManyToOne
	    @JoinColumn(name = "analysis_id")
	    private AnalysisPo analysisPO;
	
}

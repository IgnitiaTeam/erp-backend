package com.super_admin_erp.model;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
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
@Table(name = "analysis_po_amc")
public class AnalysisPoAmc {
	  
		@Id
		@Column(name = "item_id",length = 10)
	    private String itemId;

	 	@Column(name = "sno", nullable = false, length = 3)
	 	private int sno;
	 	@Column(columnDefinition = "TEXT",name="description")
	    private String description;
		@Column(name = "start_date")
	    private LocalDate startDate;
		@Column(name = "end_date")
	    private LocalDate endDate;

		@Column(name = "is_own")
	    private boolean isOwn;
		
		@ManyToOne
	    @JoinColumn(name = "vendor_id",nullable = true, referencedColumnName = "vendor_id")
	    private Vendor distributor;
	    
		@ManyToOne
	    @JoinColumn(name = "oem_id",nullable = true, referencedColumnName = "oem_id")
	    private Oem oem;
	    
		@Column(name = "item_type",length = 15)
	    private String itemType;
		 @Column(name = "qty")
		    private Integer qty;
		
	    @Column(name = "unit_price", nullable = false)
	    private Double unitPrice;
	    
		@Column(name = "total_price")
	    private double totalPrice;
		
		@Column(name = "analysis_status",length = 10)
		private String AnalysisStatus;
		
		@Column(name = "gen_status",length = 10)
		private String genStatus;
		
		 @Column(name = "tax_per")
		    private Integer taxPer;
		    
		    @Column(name = "tax_value")
		    private double taxValue;
		    
		    @Column(name = "grand_total")
		    private double grandTotal;
//		    
//		    @Column(name = "tot_amt_with_tax")
//		    private double totAmtWithTax;
		
		
		@ManyToOne
		@JoinColumn(name="po_item_id",referencedColumnName = "po_item_id")
		private PoItemAmc poItemAmc;
		
	    @ManyToOne
	    @JoinColumn(name = "analysis_id")
	    private AnalysisPo analysisPO;
	       
}

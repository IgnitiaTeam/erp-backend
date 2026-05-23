package com.super_admin_erp.model;

import java.sql.Date;
import java.time.LocalDate;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;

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
@Table(name = "generate_po_amc")
public class GeneratePoAmc{

	@Id
	@Column(name = "item_id", length = 5)
	private String itemId;
//   GPS1,GPS2

	@Column(name = "description", columnDefinition = "TEXT")
	private String description;
	
	@Column(name = "qty")
	private Integer qty;
	
	@Column(name = "start_date")
	private LocalDate startDate;
	
	@Column(name = "end_date")
	private LocalDate endDate;

	@Column(name = "unit_price")
	private Double unitPrice;
	
	@Column(name = "total_price")
	private Double totalPrice;

	@ManyToOne
	@JoinColumn(name = "oem_id", referencedColumnName = "oem_id")
	private Oem oem;
	
	
	@Column(name = "item_type",  length = 25)
    private String itemType;
	
	
	
	@Column(name = "tax_per")
    private Integer taxPer;
    
    @Column(name = "tax_value")
    private double taxValue;
    
    @Column(name = "grand_total")
    private double grandTotal;
    
    
    

	@ManyToOne
	@JoinColumn(name="analysis_amc_item_id",referencedColumnName = "item_id")
	private AnalysisPoAmc  analysisAmcItemId;
	
	@ManyToOne
	@JoinColumn(name = "vendor_po_number", referencedColumnName = "vendor_po_number")
	@JsonBackReference
	private GeneratePo generatePoAmc;


}

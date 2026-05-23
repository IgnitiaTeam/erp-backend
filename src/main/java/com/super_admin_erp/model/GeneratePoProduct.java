package com.super_admin_erp.model;

import java.sql.Date;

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
@Table(name = "generate_po_product")
public class GeneratePoProduct {

	@Id
	@Column(name = "item_id", length = 5)
	private String itemId;
//   GP1,GP2

	@Column(name = "description", columnDefinition = "TEXT")
	private String description;
	
	@Column(name = "part_no", columnDefinition = "TEXT")
	private String partNo;
	
	@Column(name = "model_no",  length = 25)
    private String modelNo;

	@ManyToOne
	@JoinColumn(name = "oem_id", referencedColumnName = "oem_id")
	private Oem oem;
	
	@Column(name = "item_type",  length = 25)
    private String itemType;
	
	@Column(name = "qty")
	private Integer qty;

	@Column(name = "unit_price")
	private Double unitPrice;

	@Column(name = "total_price")
	private Double totalPrice;

	@Column(name = "add_date")
	private Date addDate;

	@Column(name = "edd_date")
	private Date eddDate;

	@Column(name = "edd_qty")
	private Integer eddQty;

	@Column(name = "add_qty")
	private Integer addQty;

	@Column(name = "add_qty_accepted")
	private Integer addQtyAccepted;
	
	@Column(name = "add_qty_rejected")
	private Integer addQtyRejected;
	
//	@Column(name = "inspected_qty")
//	private Integer inspectedQty;
	
	
	
	@Column(name = "tax_per")
    private Integer taxPer;
    
    @Column(name = "tax_value")
    private double taxValue;
    
    @Column(name = "grand_total")
    private double grandTotal;
    
    
//    [[[[[[[[[[[[[[[new column added on 04 feb 2026]]]]]]]]]]]]]]]
    
    @Column(name = "item_total")
    private double itemTotal;
    
    @Column(name = "discount_percentage")
    private double disountPer;
	
	@ManyToOne
	@JoinColumn(name="analysis_product_item_id",referencedColumnName = "item_id")
	private AnalysisPoProduct  analysisProductItemId;


	@ManyToOne
	@JoinColumn(name = "vendor_po_number", referencedColumnName = "vendor_po_number")
	@JsonBackReference
	private GeneratePo generatePoProduct;

}

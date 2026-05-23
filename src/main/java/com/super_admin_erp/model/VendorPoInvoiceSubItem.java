package com.super_admin_erp.model;

import java.sql.Date;

import com.fasterxml.jackson.annotation.JsonBackReference;

import groovyjarjarpicocli.CommandLine.Help.Ansi.Text;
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
@Table(name = "vendor_po_invoice_sub_item")
public class VendorPoInvoiceSubItem {

	
	@Id
	@Column(name="invoice_item_id",length = 10)
	private String invoiceItemId;
//	series INVI1,INVI2,INVI3
	
	@Column(name = "description",columnDefinition = "TEXT")
	private String description;
	
	@Column(name = "qty_ordered")
	private Integer qtyOrdered;
	@Column(name = "prev_qty")
	private Integer prevQty;
	@Column(name = "current_qty")
	private Integer currentQty;
	@Column(name="edd_date")
	private Date eddDate;
	@Column(name = "add_date")
	private Date addDate;
	
	@Column(name="item_serials",columnDefinition = "text")
	private String itemSerials;
	
	@Column(name = "part_no",columnDefinition = "text")
	private String partNo;
	
//	@Column(name = "item_id_gpo",length = 10)
//	private String itemIdGpo;
	
//	@ManyToOne
//	@JoinColumn(name="item_id_vpo",referencedColumnName = "item_id")
//	@Column(name="item_id_sub",referencedColumnName = "item_id")
//	private GeneratePoProduct itemIdGpo;
	
	@ManyToOne
	@JoinColumn(name = "vendor_po_invoice") // FK column in child table
	 @JsonBackReference   
	private VendorPoInvoice vendorPoInvoice;
}

package com.super_admin_erp.model;

import java.sql.Date;
import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonManagedReference;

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
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "billing_po")
public class BillingPo {

	@Id
	@Column(name = "voucher_no",length = 100)
	private String voucherNo;
	
	@Column(name = "payment_date")
	private Date paymentDate;
	
	@ManyToOne
	@JoinColumn(name = "customer_id",referencedColumnName = "customer_id")
	private CustomerMaster customerId;
	
	@ManyToOne
	@JoinColumn(name = "po_number",referencedColumnName = "po_number")
	private PurchaseOrder poNumber;
	
	@Column(name = "total_ordered_val")
	private Double totalOrderedVal;
	
	@Column(name = "total_balance_val")
	private Double totalBalanceVal;
	
	@Column(name = "particulars",length = 100)
	private String particulars;
	
	@Column(name = "invoice_date")
	private Date invoiceDate;
	
	
	@Column(name = "total_taxable_amt")
	private Double totalTaxableAmt;
	
	
	@Column(name = "total_tax")
	private Double totalTax;
	
	@Column(name = "total_amt_with_tax")
	private Double totalAmtWithTax;
	
	@Column(name = "total_igst")
	private Double totalIgst;
	
	@Column(name = "total_cgst")
	private Double totalCgst;

	@Column(name = "total_sgst")
	private Double totalSgst;
	
	@Column(name = "bill_path",columnDefinition ="text" )
	private String billPath;
	

	
	
	@OneToMany(mappedBy = "billingPo", cascade = CascadeType.ALL, orphanRemoval = true)
	@JsonManagedReference
	private List<BillingPoItem> items = new ArrayList<>();
}

package com.super_admin_erp.model;

import java.sql.Date;
import java.util.List;

import org.modelmapper.internal.bytebuddy.utility.nullability.MaybeNull;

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
import jakarta.persistence.UniqueConstraint;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "vendor_po_invoice"
//		  uniqueConstraints = {
//		    @UniqueConstraint(columnNames = "invoice"),
//		    @UniqueConstraint(columnNames = "eWayBillNo")
//		  }
)
public class VendorPoInvoice {

	@Id
	@Column(name = "invoice_id",length = 40)
	private String invoiceId;
//	series INV-1
//	series INV-2
	
	@Column(name = "invoice_no",length = 60)
	private String invoiceNo;
	@Column(name = "invoice_date")
	private Date invoiceDate;
	
	@Column(name = "invoice_received_date")
	private Date invoiceReceivedDate;
	
	@Column(name = "transporter",length = 60)
	private String transporter;
	
	@Column(name = "vehicle_no",length = 11)
	private String vehicleNo;
	
	@Column(name = "eway_bill_challan_no",length = 50)
	private String ewayBillChallanNo;
	
	@Column(name = "eway_bill_challan_date")
	private Date ewayBillChallanDate;
	
	@Column(name="status",length = 10)
	private String status;
	
	@ManyToOne
	@JoinColumn(name="vendor_id",referencedColumnName = "vendor_id")
	private Vendor vendor;
	
	@ManyToOne
	@JoinColumn(name = "po_number",referencedColumnName = "po_number")
	private PurchaseOrder poNumber;
	
	@ManyToOne
	@JoinColumn(name = "vendor_po_number",referencedColumnName = "vendor_po_number")
	private GeneratePo vendorPoNumber;
	
	
	@Column(name = "bill_path",columnDefinition ="text" )
	private String billPath;
	
	
	@Column(name = "invoice_path",columnDefinition = "text")
	private String InvoicePath;
	
	
	@Column(name = "fault_status",columnDefinition = "text")
	private String faultStatus;
	

	
	@OneToMany(mappedBy = "vendorPoInvoice", cascade = CascadeType.ALL)
	@JsonManagedReference       // ② marks the forward side
	private List<VendorPoInvoiceItem> items;
	
	@OneToMany(mappedBy = "vendorPoInvoice", cascade = CascadeType.ALL)
	@JsonManagedReference       // ② marks the forward side
	private List<VendorPoInvoiceSubItem> subItems;
	

//	 @Column(name = "invoice_no",  length = 10)
//	private String invoiceNo;
//	 
//	 @Column(name = "invoice_date",  length = 9)
//	private Date invoiceDate;
//	 
//	 @Column(name = "invoice_rec_date",  length = 9)
//	private Date invoiceRecDate;
//	 
////	 @Column(name = "transporter",  length = 9)
////	private String transporter;
////	private String vehicleNo;
//	
//	 @Column(name = "eway_challan",  length = 9)
//	private String eWayBillNo;
//	 
//	private Date eWayBillNoDate;
//	private String distributor;
//	private String recPo;
//	private String issuedPo;
//	private String poGeneratedDate;
//	private String delStartDate;
//	private String delEndDate;
//	
//	private String billPath;
//	private String InvoicePath;
//	private String faultStatus;
//	
//	@OneToMany(mappedBy = "issuedPoChallan", cascade = CascadeType.ALL)
//	@JsonManagedReference       // ② marks the forward side
//	private List<IssuedPoChallanItem> items;
//	
	
	
}

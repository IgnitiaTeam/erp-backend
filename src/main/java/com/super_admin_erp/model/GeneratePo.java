package com.super_admin_erp.model;

import java.sql.Date;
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
@Table(name = "generate_po")
public class GeneratePo {

		@Id
		@Column(name = "vendor_po_number",length=35)
		private String vendorPoNumber;
	
		@ManyToOne
		@JoinColumn(name = "vendor_id",referencedColumnName = "vendor_id")
	 	private Vendor vendor;
		

		@Column(name = "vendor_po_date")
		private Date vendorPoDate;
		
		@ManyToOne
		@JoinColumn(name="po_number",referencedColumnName = "po_number")
	    private PurchaseOrder poNumber;
		
		@Column(name = "po_type",length = 10)
		private String poType;
		
		
		@Column(name = "total")
	    private Double total;
		
//		@Column(name="gst")
//	    private Double gst;
	    
	    @Column(name = "gst_amount")
	    private Double gstAmount;
	    
	    @Column(name="grand_total")
	    private Double grandTotal;

	    @Column(name = "note",columnDefinition = "TEXT")
	    private String note;

	    @Column(name = "invoice_path",columnDefinition = "TEXT")
	    private String invoicePath;
	    
	    @Column(name = "bill_path",columnDefinition = "TEXT")
	    private String billPath;
	    
	    @Column(name = "multi_location_delivery_path",columnDefinition = "TEXT")
	    private String multiLocationDeliveryPath;
	    
	    @Column(name = "special_terms_path",columnDefinition = "TEXT")
	    private String specialTermsPath;
	    
	    @Column(name = "cover_letter_path",columnDefinition = "TEXT" )
	    private String coverLetterPath;
	    
	    @Column(name="status",length = 10)
	    private String status;
	    
	    @Column(name = "cancel_reason", columnDefinition = "text default ''")
	    private String cancelReason = "";
	    
	    @Column(name = "cancel_user_name", length = 50)
	    private String cancelUserName = "";
	    
	    @Column(name = "admin_remark", columnDefinition = "text default ''")
	    private String adminRemark= "";
	    
	    @ManyToOne
	    @JoinColumn(name = "fy_id",referencedColumnName = "fy_id")
	    private FinancialYear fyId;
	    
	    @OneToMany(mappedBy = "generatePoProduct", cascade = CascadeType.ALL)
	    @JsonManagedReference
	    private List<GeneratePoProduct> items;
	    
	    @OneToMany(mappedBy = "generatePoAmc", cascade = CascadeType.ALL)
	    @JsonManagedReference
	    private List<GeneratePoAmc> itemsAmc;

	    @OneToMany(mappedBy = "generateProductTerms", cascade = CascadeType.ALL)
	    @JsonManagedReference
	    private List<GenerateProductTerms> terms;
	    
	    @OneToMany(mappedBy = "generateAmcTerms",cascade = CascadeType.ALL)
	    @JsonManagedReference
	    private List<GenerateAmcTerms> termsAmc;

}

package com.super_admin_erp.model;

import java.sql.Date;
import java.util.ArrayList;
import java.util.List;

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
@Table(name = "inspection")
public class Inspection {

	@Id
	@Column(name = "inspection_id",length = 10)
	private String inspectionId;

	@ManyToOne
	@JoinColumn(name = "vendor_id", referencedColumnName = "vendor_id")
	private Vendor vendor;

	@ManyToOne
	@JoinColumn(name = "po_number", referencedColumnName = "po_number")
	private PurchaseOrder poNumber;

	@ManyToOne
	@JoinColumn(name = "vendor_po_number", referencedColumnName = "vendor_po_number")
	private GeneratePo vendorPoNumber;

	@Column(name = "invoice_no", length = 60)
	private String invoiceNo;

	@Column(name = "inspection_date")
	private Date inspectionDate;

	@Column(name = "inspection_pname", length = 60)
	private String inspectionPname;

	@Column(name = "inspection_type", length = 10)
	private String inspectionType;

	@Column(name = "new_inspection_pname", length = 60)
	private String newInspectionPname;

	@Column(name = "new_inspection_designation", length = 70)
	private String newInspectionDesignation;

	@Column(name = "new_inspection_agency", length = 70)
	private String newInspectionAgency;

	@Column(name = "general_remark", columnDefinition = "Text")
	private String generalRemark;

	@ManyToOne
	@JoinColumn(name = "vendor_invoice_id", referencedColumnName = "invoice_id")
	private VendorPoInvoice vendorInvoice;

	@Column(name = "status", length = 10)
	private String status;

	@OneToMany(mappedBy = "inspectionItems", cascade = CascadeType.ALL, orphanRemoval = true)
	private List<InspectionItems> items = new ArrayList<>();
	

	@OneToMany(mappedBy = "inspectionSubItems", cascade = CascadeType.ALL, orphanRemoval = true)
	private List<InspectionSubItems> subItems = new ArrayList<>();

}

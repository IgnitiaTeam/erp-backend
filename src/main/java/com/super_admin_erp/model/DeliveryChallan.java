package com.super_admin_erp.model;

import java.time.LocalDate;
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
@Table(name = "delivery_challan")
public class DeliveryChallan {

	@Id
    @Column(name = "challan_no",length = 20)
    private String challanNo;
//    make this primary key no id chaaln no 001,002,003 prmiary no
	
	
	@ManyToOne
	@JoinColumn(name = "vendor_id",referencedColumnName = "vendor_id")
	private Vendor vendor;
	
	@ManyToOne
	@JoinColumn(name = "po_number",referencedColumnName = "po_number")
	private PurchaseOrder poNumber;
    
    @Column(name="challan_date")
    private LocalDate challanDate;
//    make constraint back done from today date cnnot be selected
    
    @Column(name = "delivery_type",length = 15)
    private String deliveryType;
    	
    @Column(name = "ship_to",length = 25)
    private String shipTo;
    
//    @Column(name = "address1",columnDefinition = "text")
//    private String address1;
//    
//    @Column(name = "address2",columnDefinition = "text")
//    private String address2;
    
//private String address3;
    
//    @Column(name = "state",length = 50)    
//    private String state;
//    @Column(name = "district",length = 50)
//    private String district;
//    @Column(name = "pincode",length = 6)
//    private String pincode;
    
    
    @Column(name = "total_amount")
    private Double totalAmount;
    
    @Column(name="entered_amount")
    private Double enteredAmount;
    
    @Column(name="print_box",length = 3)
    private String printBox;
    
    
    @Column(name = "total_qty")
    private Integer totalQty;
    @Column(name = "total_meter")
    private Double totalMeter;
    @Column(name = "total_box")
    private Integer totalBox;
    
   


    @Column(name = "courier_name",length = 50)
    private String courierName;
    
    @Column(name = "courier_pod_no",length = 15)
    private String courierPodNo;
    
    @Column(name = "vehicle_no",length = 12)
    private String vehicleNo;

    
    @ManyToOne
    @JoinColumn(name = "fy_id",referencedColumnName = "fy_id")
    private FinancialYear fyId;
    
    
    @Column(name = "courier_pod_pdf",columnDefinition = "Text")
    private String courierPodPdf;
    
    @Column(name = "e_way_bill_pdf",columnDefinition = "text")
    private String ewayBillPdf;
    
    @Column(name = "vehicle_type",length = 12)
    private String vehicleType;
    
    @Column(name="rec_name",length = 70)
    private String recName;
    
    @Column(name="rec_designation",length = 40)
    private String recDesignation;
    
    @Column(name="rec_date")
    private LocalDate recDate;
    
    @Column(name = "rec_pdf",columnDefinition = "text")
    private String recPdf;
    
    @Column(name="rec_status",length = 10)
    private String recStatus;
    
    @Column(name="status",length = 10)
	private String status;
    
    @Column(name="notes",columnDefinition = "text")
    private String notes;
    

    
    @OneToMany(mappedBy = "challan", cascade = CascadeType.ALL)
    @JsonManagedReference
    private List<DeliveryChallanItem> items;
    
    
    @ManyToOne
    @JoinColumn(name = "customer_office_id", referencedColumnName = "customer_office_id")
    private CustomerOfficeMaster customerOffice;
  
   
    
}
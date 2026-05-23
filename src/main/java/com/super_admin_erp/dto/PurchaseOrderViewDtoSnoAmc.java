package com.super_admin_erp.dto;

import java.util.Date;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class PurchaseOrderViewDtoSnoAmc {

	// From PurchaseOrder
//	private String itemId;
    private String poNumber;
    private String poDate;
    private String organisationName;
    
    private String organisationType;
    private String organisationMinistry;
//    private String officeZone;
    
    
    private String buyerDesg;
    
    private String rfpNo;
    private String rfpFileUploadPath;
    private Date rfpDate;
    private String bidNo;
    private String bidFileUploadPath;
    private Date bidDate;

    
    
    private String buyerContact;

    // From PurchaseOrderItem
    private String serviceStartDate;
	private String serviceEndDate;
	private String totValWithoutAddOn;
    private String totAddOnValue;
    private String totValIncludingAddOn;
    private String description;
    private String quantity;
    private String unitPrice;
    
    private int sno;

	

//	public PurchaseOrderViewDtoSnoAmc() {
//		super();
//	}


	

	
    
    
    
    
}

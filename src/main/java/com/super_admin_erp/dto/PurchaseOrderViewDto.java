package com.super_admin_erp.dto;

import java.util.Date;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

public class PurchaseOrderViewDto {


    private String poNumber;
    private String poDate;
    private String orgName;
    
    private String orgType;
    private String orgMinistry;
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
 private String description;
    private String unit;
    private String quantity;
    private String unitPrice;
    private String totalPrice;

 
	

//	public PurchaseOrderViewDto() {
//		super();
//	}
//public PurchaseOrderViewDto(String poNumber, String poDate, String organisationName, String organisationType,
//		String organisationMinistry, String buyerDesg, String rfpNo, String rfpFileUploadPath, Date rfpDate,
//		String bidNo, String bidFileUploadPath, Date bidDate, String buyerContact, String productName, String brand,
//		String brandType, String catalogueStatus, String sellingAs, String model, String unit, String quantity,
//		String unitPrice, String totalPrice) {
//	super();
//	this.poNumber = poNumber;
//	this.poDate = poDate;
//	this.organisationName = organisationName;
//	this.organisationType = organisationType;
//	this.organisationMinistry = organisationMinistry;
//	this.buyerDesg = buyerDesg;
//	this.rfpNo = rfpNo;
//	this.rfpFileUploadPath = rfpFileUploadPath;
//	this.rfpDate = rfpDate;
//	this.bidNo = bidNo;
//	this.bidFileUploadPath = bidFileUploadPath;
//	this.bidDate = bidDate;
//	this.buyerContact = buyerContact;
//this.description=description;
//	this.unit = unit;
//	this.quantity = quantity;
//	this.unitPrice = unitPrice;
//	this.totalPrice = totalPrice;
//}

	
    
    
    
    
}

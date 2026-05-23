package com.super_admin_erp.dto;

import java.util.Date;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter

public class PurchaseOrderViewAmcDto {

	// From PurchaseOrder
//	private String id;
    private String poNumber;
    private String poDate;
    private String organisationName;
    
    private String organisationType;
    private String organisationMinistry;
//    private String officeZone;
    
    
    private String buyerDesg;
    
    

    
    
    private String buyerContact;

    // From PurchaseOrderItem
    
    
    private String description;
    private String quantity;
    private String serviceEndDate;
    private String serviceStartDate;
    
    
    
//	public PurchaseOrderViewDto(String poNumber, String poDate, String organisationName, String organisationType,
//			String organisationMinistry, String buyerDesg, String buyerContact, String productName, String brand,
//			String brandType, String catalogueStatus, String sellingAs, String model, String unit, String quantity,
//			String unitPrice, String totalPrice) {
//		super();
//		this.poNumber = poNumber;
//		this.poDate = poDate;
//		this.organisationName = organisationName;
//		this.organisationType = organisationType;
//		this.organisationMinistry = organisationMinistry;
//		this.buyerDesg = buyerDesg;
//		this.buyerContact = buyerContact;
//		this.productName = productName;
//		this.brand = brand;
//		this.brandType = brandType;
//		this.catalogueStatus = catalogueStatus;
//		this.sellingAs = sellingAs;
//		this.model = model;
//		this.unit = unit;
//		this.quantity = quantity;
//		this.unitPrice = unitPrice;
//		this.totalPrice = totalPrice;
//	}
    
    
    
 
	

	public PurchaseOrderViewAmcDto() {
		super();
	}
public PurchaseOrderViewAmcDto(String poNumber, String poDate, String organisationName, String organisationType,
		String organisationMinistry, String buyerDesg, String rfpNo, String rfpFileUploadPath, Date rfpDate,
		String bidNo, String bidFileUploadPath, Date bidDate, String buyerContact, String productName, String brand,
		String brandType, String catalogueStatus, String sellingAs, String model, String unit, String quantity,
		String unitPrice, String totalPrice) {
	super();
	this.poNumber = poNumber;
	this.poDate = poDate;
	this.organisationName = organisationName;
	this.organisationType = organisationType;
	this.organisationMinistry = organisationMinistry;
	this.buyerDesg = buyerDesg;
	
	
	this.buyerContact = buyerContact;
	
	this.quantity = quantity;
	
}

	
    
    
    
    
}

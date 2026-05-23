package com.super_admin_erp.dto;

import java.util.Date;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter

public class PurchaseOrderViewDtoSno {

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
    private String productName;
    private String brand;
    
    private String brandType;
    private String catalogueStatus;
    private String sellingAs;
    
    private String model;
    private String unit;
    private String quantity;
    private String unitPrice;
    private String totalPrice;
    private String description;
    
    private int sno;
    
    private Integer totItem;
    private Integer analyseItem;
    private Integer genItem;
    private String analyseItemCheck;
    private String genItemCheck;

	

	public PurchaseOrderViewDtoSno() {
		super();
	}



	public PurchaseOrderViewDtoSno(String poNumber, String poDate, String organisationName, String organisationType,
			String organisationMinistry, String buyerDesg, String rfpNo, String rfpFileUploadPath, Date rfpDate,
			String bidNo, String bidFileUploadPath, Date bidDate, String buyerContact, String productName, String brand,
			String brandType, String catalogueStatus, String sellingAs, String model, String unit, String quantity,
			String unitPrice, String totalPrice, String description, int sno, Integer totItem, Integer analyseItem,
			Integer genItem, String analyseItemCheck, String genItemCheck) {
		super();
		this.poNumber = poNumber;
		this.poDate = poDate;
		this.organisationName = organisationName;
		this.organisationType = organisationType;
		this.organisationMinistry = organisationMinistry;
		this.buyerDesg = buyerDesg;
		this.rfpNo = rfpNo;
		this.rfpFileUploadPath = rfpFileUploadPath;
		this.rfpDate = rfpDate;
		this.bidNo = bidNo;
		this.bidFileUploadPath = bidFileUploadPath;
		this.bidDate = bidDate;
		this.buyerContact = buyerContact;
		this.productName = productName;
		this.brand = brand;
		this.brandType = brandType;
		this.catalogueStatus = catalogueStatus;
		this.sellingAs = sellingAs;
		this.model = model;
		this.unit = unit;
		this.quantity = quantity;
		this.unitPrice = unitPrice;
		this.totalPrice = totalPrice;
		this.description = description;
		this.sno = sno;
		this.totItem = totItem;
		this.analyseItem = analyseItem;
		this.genItem = genItem;
		this.analyseItemCheck = analyseItemCheck;
		this.genItemCheck = genItemCheck;
	}



//	public PurchaseOrderViewDtoSno(String poNumber, String poDate, String organisationName, String organisationType,
//			String organisationMinistry, String buyerDesg, String rfpNo, String rfpFileUploadPath, Date rfpDate,
//			String bidNo, String bidFileUploadPath, Date bidDate, String buyerContact, String productName, String brand,
//			String brandType, String catalogueStatus, String sellingAs, String model, String unit, String quantity,
//			String unitPrice, String totalPrice, int sno, Integer totItem, Integer analyseItem, Integer genItem,
//			String analyseItemCheck, String genItemCheck) {
//		super();
//		this.poNumber = poNumber;
//		this.poDate = poDate;
//		this.organisationName = organisationName;
//		this.organisationType = organisationType;
//		this.organisationMinistry = organisationMinistry;
//		this.buyerDesg = buyerDesg;
//		this.rfpNo = rfpNo;
//		this.rfpFileUploadPath = rfpFileUploadPath;
//		this.rfpDate = rfpDate;
//		this.bidNo = bidNo;
//		this.bidFileUploadPath = bidFileUploadPath;
//		this.bidDate = bidDate;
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
//		this.sno = sno;
//		this.totItem = totItem;
//		this.analyseItem = analyseItem;
//		this.genItem = genItem;
//		this.analyseItemCheck = analyseItemCheck;
//		this.genItemCheck = genItemCheck;
//	}


	
	
    
    
    
    
}

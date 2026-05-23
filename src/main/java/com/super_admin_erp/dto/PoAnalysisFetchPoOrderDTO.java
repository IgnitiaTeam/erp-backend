package com.super_admin_erp.dto;

import java.util.Date;

import jakarta.persistence.Column;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
public class PoAnalysisFetchPoOrderDTO {

    private String poNumber;
    private Date  poDate;
   
    private String rfpNo;
    private String rfpFileUploadPath;
    private Date rfpDate;
    
    private String bidNo;
    private String bidFileUploadPath;
    private Date bidDate;
    
    private Date starDate;
    private Date endDate;
    
    private String customerName;
    private String customerType;
    
  
    private String description;
    private String poItemId;
    private String unit;
    private String quantity;
    private String unitPrice;
    private String totalPrice;
    private int sno;
    private Integer analyseItem;
    private Integer genItem;
    private String analyseItemCheck;
    private String genItemCheck;
    
    

    private String taxType;
    

    private Integer taxPer;

    private double taxValue;
    
    
    private double totAmtWithTax;


	public PoAnalysisFetchPoOrderDTO(String poNumber, Date poDate, String rfpNo, String rfpFileUploadPath, Date rfpDate,
			String bidNo, String bidFileUploadPath, Date bidDate, Date starDate, Date endDate, String customerName,
			String customerType, String description, String poItemId, String unit, String quantity, String unitPrice,
			String totalPrice, int sno, Integer analyseItem, Integer genItem, String analyseItemCheck,
			String genItemCheck, String taxType, Integer taxPer, double taxValue, double totAmtWithTax) {
		super();
		this.poNumber = poNumber;
		this.poDate = poDate;
		this.rfpNo = rfpNo;
		this.rfpFileUploadPath = rfpFileUploadPath;
		this.rfpDate = rfpDate;
		this.bidNo = bidNo;
		this.bidFileUploadPath = bidFileUploadPath;
		this.bidDate = bidDate;
		this.starDate = starDate;
		this.endDate = endDate;
		this.customerName = customerName;
		this.customerType = customerType;
		this.description = description;
		this.poItemId = poItemId;
		this.unit = unit;
		this.quantity = quantity;
		this.unitPrice = unitPrice;
		this.totalPrice = totalPrice;
		this.sno = sno;
		this.analyseItem = analyseItem;
		this.genItem = genItem;
		this.analyseItemCheck = analyseItemCheck;
		this.genItemCheck = genItemCheck;
		this.taxType = taxType;
		this.taxPer = taxPer;
		this.taxValue = taxValue;
		this.totAmtWithTax = totAmtWithTax;
	}
   
    
}

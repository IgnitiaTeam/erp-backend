package com.super_admin_erp.dto;

import java.util.Date;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
public class PoAnalysisFetchPoOrderAMCDTO {

    private String poNumber;
    private Date  poDate;
    private String rfpNo;
    private String rfpFileUploadPath;
    private Date rfpDate;
    private String bidNo;
    private String bidFileUploadPath;
    private Date bidDate;
    private Date serviceStartDate;
    private Date serviceEndDate;
    
    private String customerName;
    private String customerType;
    
    private String poItemId;
    private int sno;
	private String description;
	private  String quantity;
	private String unitPrice;
	private Double grandTotal;
	public PoAnalysisFetchPoOrderAMCDTO(String poNumber, Date poDate, String rfpNo, String rfpFileUploadPath,
			Date rfpDate, String bidNo, String bidFileUploadPath, Date bidDate, Date serviceStartDate,
			Date serviceEndDate, String customerName, String customerType, String poItemId, int sno, String description,
			String quantity, String unitPrice) {
		super();
		this.poNumber = poNumber;
		this.poDate = poDate;
		this.rfpNo = rfpNo;
		this.rfpFileUploadPath = rfpFileUploadPath;
		this.rfpDate = rfpDate;
		this.bidNo = bidNo;
		this.bidFileUploadPath = bidFileUploadPath;
		this.bidDate = bidDate;
		this.serviceStartDate = serviceStartDate;
		this.serviceEndDate = serviceEndDate;
		this.customerName = customerName;
		this.customerType = customerType;
		this.poItemId = poItemId;
		this.sno = sno;
		this.description = description;
		this.quantity = quantity;
		this.unitPrice = unitPrice;
	}
	public PoAnalysisFetchPoOrderAMCDTO(Double grandTotal) {
		super();
		this.grandTotal = grandTotal;
	}
	
	
	
    
}

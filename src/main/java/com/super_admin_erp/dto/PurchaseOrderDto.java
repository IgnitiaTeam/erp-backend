package com.super_admin_erp.dto;


import java.time.LocalDate;
//import java.util.Date;
import java.util.List;

import groovy.transform.ToString;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class PurchaseOrderDto {

//	/ HEADER
    private String poNumber;
    private LocalDate poDate;
    private String bidNumber;

  private String organisationName;
//customer Department
private String organisationDepartment;
//customer Ministry
private String organisationMinistry;
//customer Type
private String organisationType;
//customer contact
private String buyerContact;
//customer email
private String buyerEmail;
//customer Gstin
private String buyerGstin;
//customer address
private String buyerAddress;
//product+amc start date
private LocalDate startDate;
//product+amc end date
private LocalDate endDate;
    
private LocalDate serviceStartDate;
//product+amc end date
private LocalDate serviceEndDate;
    
//  RFP BID DOCUMENTS
  private String rfpNo;
  private LocalDate rfpDate;
  private String rfpFileUploadPath;
  
  private String bidNo;
  private LocalDate bidDate;
  private String bidFileUploadPath;
  private String poFileUploadPath;
  
  private String poType;
  private String total;
  
  
private String taxType;

  private String taxPer;
  private String taxValue;
  private String totAmtWithTax;
  

	public void setTotalAmount(double double1) {
		// TODO Auto-generated method stub
		
	}


	private List<ItemDetailDto> productDetails;
	private List<ItemDetailAmcDto> amcDetails;
	private List<PoJobWorkDto> jobWorkDetails;
	
	 private CustomerMasterDto customerDetails;
	 
//	 private PoConsignee poConsignee;
	 
	 private CustomerDto customer;
	 
	 private String customerOfficeId;
	 private String nodalId=null;
	 

	    private String singleMultiple; // values: "YES" or "NO"

	    private String consigneePdfPath;

	
}

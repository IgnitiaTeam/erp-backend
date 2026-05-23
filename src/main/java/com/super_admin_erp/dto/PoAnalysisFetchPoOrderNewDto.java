package com.super_admin_erp.dto;

import java.util.Date;

public interface PoAnalysisFetchPoOrderNewDto {

	  String getPoNumber();
	    Date getPoDate();
	    String getRfpNo();
	    String getRfpFileUploadPath();
	    Date getRfpDate();
	    String getBidNo();
	    String getBidFileUploadPath();
	    Date getBidDate();
	    Date getStartDate();
	    Date getEndDate();
	    String getCustomerName();
	    String getCustomerType();
	    String getDescription();
	    String getQuantity();
	    String getUnitPrice();
	    String getPoItemId();
	    String getSno();
	    String getTotalPrice();
	    String getTaxType();
	    Integer getTaxPer();
	    double getTaxValue();
	    double getTotAmtWithTax();
}

package com.super_admin_erp.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

public interface PurchaseOrderDTO_OverReport {
	
	   String getFinancialYear();
	    String getPoNumber();
	    LocalDate getPoDate();
	    String getCustomerName();
	    String getPoType();
	    String getTaxType();
	    BigDecimal getTotalAmount();
	    String getPoUploadPath();
	    String getBidUploadPath();

}


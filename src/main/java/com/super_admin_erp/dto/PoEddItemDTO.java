package com.super_admin_erp.dto;

import java.sql.Date;

public interface PoEddItemDTO {
	 String getReferenceNo();
	 String getPoNumber();
	    String getPartNo();
	    Date getEddDate();
	    Integer getQty();
	}
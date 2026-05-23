package com.super_admin_erp.dto;

import java.time.LocalDate;


public interface UnIssuedPoDTO_IF {
	
    String getPoNumber();
    LocalDate getPoDate();
    LocalDate getEndDate();
    String getCustomerName();
    String getCustomerDistrict();
    Long getPendingSince();
    String getViewPdf();

}
package com.super_admin_erp.dto;

import java.time.LocalDate;

public interface AnalysisPoReportDto {
	
	
    String getPoNumber();
    LocalDate getPoDate();
    String getCustomerName();
    String getCustomerDistrict();
    String getStatus();
    String getPoUploadPath();
    String getPoType();


}
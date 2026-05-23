package com.super_admin_erp.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.super_admin_erp.dto.PurchaseOrderReportRow;
import com.super_admin_erp.model.FinancialYear;
import com.super_admin_erp.repository.FinancialYearRepository;
import com.super_admin_erp.repository.PurchaseOrderRepository;

	@Service
	public class PurchaseOrderReportService {
	
		@Autowired
	    private  FinancialYearRepository financialYearRepository;
		@Autowired
	    private  PurchaseOrderRepository poRepository;
	
	    
	
	    public List<FinancialYear> getAllFinancialYears() {
	        return financialYearRepository.findAll();
	    }
	
//	    public List<PurchaseOrderReportRow> getByDateRange(LocalDate start, LocalDate end) {
//	        return poRepository.searchReport(start, end,
//	                null, null, null, null, null, null, null, null);
//	    }
	    public List<PurchaseOrderReportRow> getByDateRange(LocalDate start, LocalDate end) {
	        return poRepository.searchReport(start, end,
	                null, null, null, null, null, null, null);
	    }
	
//	    public List<PurchaseOrderReportRow> search(LocalDate start, LocalDate end,
//	                                               String poNumber,
//	                                               String customerName,
//	                                               String customerDepartment,
//	                                               String customerType,
//	                                               String poType,
//	                                               String itemDescription,
//	                                               String amcDescription,
//	                                               String consigneeName) {
//	        return poRepository.searchReport(start, end,
//	                emptyToNull(poNumber),
//	                emptyToNull(customerName),
//	                emptyToNull(customerDepartment),
//	                emptyToNull(customerType),
//	                emptyToNull(poType),
//	                emptyToNull(itemDescription),
//	                emptyToNull(amcDescription),
//	                emptyToNull(consigneeName));
//	    }
	    public List<PurchaseOrderReportRow> search(LocalDate start, LocalDate end,
                String poNumber,
                String customerName,
                String customerDepartment,
                String customerType,
                String poType,
                String itemDescription,
                String amcDescription
                ) {
return poRepository.searchReport(start, end,
emptyToNull(poNumber),
emptyToNull(customerName),
emptyToNull(customerDepartment),
emptyToNull(customerType),
emptyToNull(poType),
emptyToNull(itemDescription),
emptyToNull(amcDescription));
}
	
	    private String emptyToNull(String s) {
	        return (s == null || s.isBlank()) ? null : s;
	    }
	}
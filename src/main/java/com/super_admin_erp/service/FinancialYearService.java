package com.super_admin_erp.service;

import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.super_admin_erp.model.FinancialYear;
import com.super_admin_erp.repository.FinancialYearRepository;

import jakarta.transaction.Transactional;

@Service
public class FinancialYearService {

	@Autowired
    private  FinancialYearRepository financialYearRepository;

   
    public FinancialYear save(FinancialYear fy) {
    	
    	String lastId = financialYearRepository.findLastFyId();
	    int startId  = (lastId != null) ? Integer.parseInt(lastId.substring(2)) + 1 : 1;
	    AtomicInteger nextId = new AtomicInteger(startId);
	    String fYId="FY"+nextId.getAndIncrement();
	    fy.setFyId(fYId);
	    fy.setStartDate(fy.getStartDate());
	    fy.setEndDate(fy.getEndDate());
	    fy.setDisplayName(fy.getDisplayName());
	        	
        return financialYearRepository.save(fy);
    }

    public List<FinancialYear> getAll() {
        return financialYearRepository.findAll();
    }
    

    public FinancialYear getByDisplayName(String displayName) {

        return financialYearRepository.findByDisplayName(displayName)
                .orElseThrow(() -> new RuntimeException("Financial Year not found: " + displayName));
    }

    
}
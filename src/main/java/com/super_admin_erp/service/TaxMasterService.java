package com.super_admin_erp.service;

import java.util.concurrent.atomic.AtomicInteger;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.super_admin_erp.model.TaxMaster;
import com.super_admin_erp.repository.TaxMasterRepository;

@Service
public class TaxMasterService {

    @Autowired
    private TaxMasterRepository repo;

    public TaxMaster saveTax(TaxMaster tax) {
  
    	String lastId = repo.findLastTaxId();
	    int startId  = (lastId != null) ? Integer.parseInt(lastId.substring(1)) + 1 : 1;
	    AtomicInteger nextId = new AtomicInteger(startId);
	    String taxId="T"+nextId.getAndIncrement();
	    
	    tax.setTaxId(taxId);
	    
	    tax.setActive(tax.getActive());
	    tax.setTaxValue(tax.getTaxValue());

        return repo.save(tax);
    }
}
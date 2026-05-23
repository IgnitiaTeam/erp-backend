package com.super_admin_erp.service;

import java.util.concurrent.atomic.AtomicInteger;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.super_admin_erp.model.TaxMaster;
import com.super_admin_erp.model.UnitMaster;
import com.super_admin_erp.repository.TaxMasterRepository;
import com.super_admin_erp.repository.UnitMasterRepository;

@Service
public class UnitMasterService {

    @Autowired
    private UnitMasterRepository repo;

    public UnitMaster saveUnit(String unitValue) {
  
    	String lastId = repo.findLastUnitId();
	    int startId  = (lastId != null) ? Integer.parseInt(lastId.substring(1)) + 1 : 1;
	    AtomicInteger nextId = new AtomicInteger(startId);
	    String unitId="U"+nextId.getAndIncrement();
	    UnitMaster u=new UnitMaster();
	    u.setUnitId(unitId);
	    u.setUnitDescription(unitValue);

        return repo.save(u);
    }
}
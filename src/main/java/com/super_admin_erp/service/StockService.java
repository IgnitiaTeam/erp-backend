package com.super_admin_erp.service;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.super_admin_erp.repository.StockRepository;

@Service
public class StockService {
	
	@Autowired
	private StockRepository stockRepository;

	
	 public List<Map<String, Object>> getAllVendorsNamesWithIdForDeliveryChallan() {
   	  return stockRepository.findDistinctVendorsForDeliveryChallan();
   }
}

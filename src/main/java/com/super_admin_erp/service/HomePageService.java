package com.super_admin_erp.service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.super_admin_erp.model.GeneratePo;
import com.super_admin_erp.repository.DeliveryChallanRepository;
import com.super_admin_erp.repository.GeneratePoAmcRepository;
import com.super_admin_erp.repository.GeneratePoProductRepository;
import com.super_admin_erp.repository.GeneratePoRepository;
import com.super_admin_erp.repository.InspectionRepository;
import com.super_admin_erp.repository.ProductItemLineBifurcationRepository;
import com.super_admin_erp.repository.PurchaseOrderAmcRepository;
import com.super_admin_erp.repository.PurchaseOrderItemRepository;
import com.super_admin_erp.repository.PurchaseOrderRepository;
import com.super_admin_erp.repository.VendorPoInvoiceRepository;

@Service
public class HomePageService {

	 @Autowired
	    private PurchaseOrderRepository poRepository;
	    
//	    @Autowired
//	    private PurchaseOrderItemRepository poItemRepository;
//	    
//	    @Autowired
//	    private PurchaseOrderAmcRepository poItemAmcRepository;
	    
	    @Autowired
	    private GeneratePoRepository generatePoRepository;
	    
//	    @Autowired
//	    private GeneratePoProductRepository generatePoProductRepository;
//	    
//	    @Autowired
//	    private GeneratePoAmcRepository generatePoAmcRepository;
	    
	    @Autowired
	    private VendorPoInvoiceRepository vendorPoInvoiceRepository;
	    
	    @Autowired
	    private InspectionRepository inspectionRepository;
	    
	    @Autowired
	    private DeliveryChallanRepository deliveryChallanRepository;
	    
	    
	    public List<Map<String, Object>> getAllEddPendingPosData(String poNumber) {
	        List<Object[]> results = generatePoRepository.findAllEddPendingPosData(poNumber);

	        System.out.println("JSJSFLJHJSAFHASJFHASJFHASJFHALJSGFI");
	        List<Map<String, Object>> allEddPendingPosData = new ArrayList<>();

	        for (Object[] row : results) {
	            Map<String, Object> map = new HashMap<>();
	            map.put("vendorPoNumber", row[0]);
	            map.put("vendorPoDate", row[1]);
//	            map.put("oem", row[2]);

//	            map.put("vendor", row[4]);
	            map.put("vendor", row[2]);
//	            map.put("invoicePath", row[5]);
	            map.put("invoicePath", row[3]);
//	            map.put("status", row[6]);
	            map.put("status", row[4]);
	            map.put("poNumber", row[5]);
	            allEddPendingPosData.add(map);
	        }

	        return allEddPendingPosData;
	    }
	    
	    
	    
	    public List<Map<String, Object>> getAllAddPendingPosData(String poNumber,String vendorPoNumber) {
	        List<Object[]> results = generatePoRepository.findAllAddPendingPosData(poNumber,vendorPoNumber);

	        System.out.println("poNummbmererer"+poNumber);
	        System.out.println("vendorPnUmnererer"+vendorPoNumber);
	        List<Map<String, Object>> allVendorInvoicePendingPosData = new ArrayList<>();

	        for (Object[] row : results) {
	            Map<String, Object> map = new HashMap<>();
	            map.put("invoiceId", row[0]);
	            map.put("invoiceNo", row[1]);
	            map.put("billPath", row[2]);
	            map.put("status", row[3]);
	            map.put("invoiceDate", row[4]);
	            map.put("vendorPoNumber", row[5]);
	            
	           
	            allVendorInvoicePendingPosData.add(map);
	        }

	        return allVendorInvoicePendingPosData;
	    }
	    
	    
	    
	    
	    public List<Map<String, Object>> getAllInspectionPendingPosData(String vendorPoNumber,String invoiceNo) {
	        List<Object[]> results = generatePoRepository.findAllInspectionPendingPosData(vendorPoNumber,invoiceNo);

	        System.out.println("ljasflkasfksaf"+vendorPoNumber+"invon"+invoiceNo);
	        List<Map<String, Object>> allInspectionPendingPosData = new ArrayList<>();

	        for (Object[] row : results) {
	            Map<String, Object> map = new HashMap<>();
	            map.put("inspectionId", row[0]);
	            map.put("inspectionDate", row[1]);
	            map.put("inspectionPname", row[2]);
	            map.put("inspectionType", row[3]);
	            map.put("invoiceNo", row[4]);
	            map.put("status", row[5]);
	            allInspectionPendingPosData.add(map);
	        }

	        return allInspectionPendingPosData;
	    }
	    
	    
	    
	    
	    public List<Map<String, Object>> getAllDcPendingPosData(String poNumber) {

	    	
	    	
	    	
	    	List<Object[]> results = generatePoRepository.findAllDcPendingPosData(poNumber);

	        List<Map<String, Object>> allDeliveryChallanPendingPoList = new ArrayList<>();

	        for (Object[] row : results) {
	            Map<String, Object> map = new HashMap<>();
	            map.put("challanNo", row[0]);
	            map.put("challanDate", row[1]);
	            map.put("deliveryType", row[2]);
	            map.put("status", row[3]);
	            allDeliveryChallanPendingPoList.add(map);
	        }

	        return allDeliveryChallanPendingPoList;
	    }
	    
	    
	    
	    
//	    ====================================Completed=======================================
	    
	    
	    public List<Map<String, Object>> getAllEddCompletedPosData(String poNumber) {
	        List<Object[]> results = generatePoRepository.findAllEddCompletedPosData(poNumber);

	        List<Map<String, Object>> allAllEddCompletedPosData = new ArrayList<>();

	        for (Object[] row : results) {
	            Map<String, Object> map = new HashMap<>();
	            map.put("vendorPoNumber", row[0]);
	            map.put("vendorPoDate", row[1]);
//	            map.put("oem", row[2]);
//	            map.put("modelNo", row[3]);
	            map.put("modelNo", row[2]);
//	            map.put("vendor", row[4]);
	            map.put("vendor", row[3]);
//	            map.put("invoicePath", row[5]);
	            map.put("invoicePath", row[4]);
//	            map.put("status", row[6]);
	            map.put("status", row[5]);
	            allAllEddCompletedPosData.add(map);
	        }

	        return allAllEddCompletedPosData;
	    }
	    
	    public List<Map<String, Object>> getAllAddCompletedPosData(String poNumber,String vendorPoNumber) {
	        List<Object[]> results = generatePoRepository.findAllAddCompletedPosData(poNumber,vendorPoNumber);

	        List<Map<String, Object>> allAllVendorInvoiceCompletedPosData = new ArrayList<>();

	        for (Object[] row : results) {
	            Map<String, Object> map = new HashMap<>();
	            map.put("invoiceId", row[0]);
	            map.put("invoiceNo", row[1]);
	            map.put("billPath", row[2]);
	            map.put("status", row[3]);
	           
	            allAllVendorInvoiceCompletedPosData.add(map);
	        }

	        return allAllVendorInvoiceCompletedPosData;
	    }
	    
	    
	    public List<Map<String, Object>> getAllInspectionCompletedPosData(String poNumber,String invoiceNo) {
	        List<Object[]> results = generatePoRepository.findAllInspectionCompletedPosData(poNumber,invoiceNo);

	        List<Map<String, Object>> allInspectionCompletedPosData = new ArrayList<>();

	        for (Object[] row : results) {
	            Map<String, Object> map = new HashMap<>();
	            map.put("inspectionId", row[0]);
	            map.put("inspectionDate", row[1]);
	            map.put("inspectionType", row[2]);
	            map.put("invoiceNo", row[3]);
	            map.put("status", row[4]);
	            allInspectionCompletedPosData.add(map);
	        }

	        return allInspectionCompletedPosData;
	    }
	    
	    
	    
	    public List<Map<String, Object>> getAllDcCompletedPosData(String poNumber) {
	        List<Object[]> results = generatePoRepository.findAllDcCompletedPosData(poNumber);

	        List<Map<String, Object>> allAllDeliveryChallanCompletedPosData = new ArrayList<>();

	        for (Object[] row : results) {
	            Map<String, Object> map = new HashMap<>();
	            map.put("challanNo", row[0]);
	            map.put("challanDate", row[1]);
	            map.put("deliveryType", row[2]);
	            map.put("status", row[3]);
	            allAllDeliveryChallanCompletedPosData.add(map);
	        }

	        return allAllDeliveryChallanCompletedPosData;
	    }
	    
	    		
	    
	    
}

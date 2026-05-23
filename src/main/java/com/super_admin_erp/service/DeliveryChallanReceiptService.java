package com.super_admin_erp.service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.super_admin_erp.dto.DeliveryChallanDTO;
import com.super_admin_erp.dto.DeliveryChallanInfoDTO;
import com.super_admin_erp.dto.DeliveryChallanItemDTO;
import com.super_admin_erp.model.DeliveryChallan;
import com.super_admin_erp.model.DeliveryChallanItem;
import com.super_admin_erp.model.GeneratePoProduct;
import com.super_admin_erp.model.GeneratePo;
import com.super_admin_erp.model.PoItem;
import com.super_admin_erp.model.PurchaseOrder;
import com.super_admin_erp.model.Stock;
import com.super_admin_erp.model.StockItems;
import com.super_admin_erp.model.Vendor;
import com.super_admin_erp.repository.DeliveryChallanItemRepository;
import com.super_admin_erp.repository.DeliveryChallanRepository;
import com.super_admin_erp.repository.GeneratePoProductRepository;
import com.super_admin_erp.repository.GeneratePoRepository;
import com.super_admin_erp.repository.PurchaseOrderItemRepository;
import com.super_admin_erp.repository.PurchaseOrderRepository;
import com.super_admin_erp.repository.StockItemsRepository;
import com.super_admin_erp.repository.StockRepository;
import com.super_admin_erp.repository.VendorRepository;

@Service
public class DeliveryChallanReceiptService {
    @Autowired
	public DeliveryChallanRepository deliveryChallanRepo;
    
    @Autowired 
    private DeliveryChallanItemRepository deliveryChallanItemRepo;
    
    @Autowired 
    private GeneratePoProductRepository generatePoItemRepository;
    
    @Autowired
    private GeneratePoRepository generatePoRepository;
    
    @Autowired
    private PurchaseOrderRepository poOrderRepo;
    
    @Autowired
    public StockRepository stockRepository;
    
    @Autowired
    private VendorRepository vendorRepository;
    

    @Autowired
    private StockItemsRepository stockItemsRepository;
    
    @Autowired
    private PurchaseOrderItemRepository purchaseOrderItemRepository;


    public List<String> getAllChallanNos()
    {
    	return deliveryChallanRepo.getAllDeliveryChallanNos();
    }
    
    public List<String> getDeliveryChallanNosByPo(String po)
    {	
    	List<String> deliveryChallanNosByPoList= deliveryChallanRepo.getDeliveryChallanNosByPo(po);
    	
    	return deliveryChallanNosByPoList;
//          
    }
    public List<String> getAllPosNos()
    {
//    	PurchaseOrder po_number=poOrderRepo.findByPoNumber(po)
//          		.orElseThrow(()-> new RuntimeException("Purchase Order not found"+po));
    	
    	List<String> PosList= deliveryChallanRepo.getAllDistinctPos();
    	
    	return PosList;
//          
    }
    
    
    public List<String> getAllPosNosNotConfirmed()
    {

    	List<String> PosList= deliveryChallanRepo.getAllDistinctPosNotConfirmed();
    	
    	return PosList;
    }
    public Optional<DeliveryChallan> getDeliveryChallanDetails(String dcNo)
    {
    	
    	return deliveryChallanRepo.findById(dcNo);
    }
    
    
    
   
   
    public void updateDeliveryTypeDetails(Map<String, Object> payload) {
        String poNumber = (String) payload.get("poNumber");
        String deliveryChallanNo = (String) payload.get("deliveryChallanNo");

        Optional<DeliveryChallan> optionalChallan = deliveryChallanRepo.findById(deliveryChallanNo);

        if (optionalChallan.isPresent()) {
            DeliveryChallan challan = optionalChallan.get();

            // Set delivery type
            String deliveryType = (String) payload.get("deliveryType");
            challan.setDeliveryType(deliveryType);

            // Set other fields depending on delivery type
            if ("By-Courier".equalsIgnoreCase(deliveryType)) {
                challan.setCourierPodNo((String) payload.get("courierPodNo"));
                challan.setCourierPodPdf((String) payload.get("courierPodPdf"));
            } else if ("By-Transport".equalsIgnoreCase(deliveryType)) {
                challan.setEwayBillPdf((String) payload.get("eWayBillPdf"));
                challan.setVehicleNo((String) payload.get("vehicleNo"));
                challan.setVehicleType((String) payload.get("vehicleType"));
            }

            // Save updated entity
            deliveryChallanRepo.save(challan);
        } else {
            throw new RuntimeException("Delivery Challan not found with No: " + deliveryChallanNo);
        }
    }
    
    
    public void updateDeliveryReceviersDetails(Map<String, Object> payload) {
        String poNumber = (String) payload.get("poNumber");
        String deliveryChallanNo = (String) payload.get("deliveryChallanNo");

        Optional<DeliveryChallan> optionalChallan = deliveryChallanRepo.findById(deliveryChallanNo);

        if (optionalChallan.isPresent()) {
            DeliveryChallan challan = optionalChallan.get();

            // Set delivery type
            String recName = (String) payload.get("recName");
            challan.setRecName(recName);
            challan.setRecDesignation((String)payload.get("recDesignation"));
            
//            challan.setRecDate((LocalDate) payload.get("recDate"));
            String recDateStr = (String) payload.get("recDate");
            if (recDateStr != null && !recDateStr.isEmpty()) {
                LocalDate recDate = LocalDate.parse(recDateStr); // use formatter if needed
                challan.setRecDate(recDate);
            }
            
            challan.setRecPdf((String) payload.get("recPdf"));
            challan.setRecStatus("completed");

            

            // Save updated entity
            deliveryChallanRepo.save(challan);
        } else {
            throw new RuntimeException("Delivery Challan not found with No: " + deliveryChallanNo);
        }
    }
    
    
    public List<Map<String, Object>> getChallanNosAndDatesByPoNumber(String poNumber) {
        List<Object[]> results = deliveryChallanRepo.findChallanNosAndDatesByPoNumber(poNumber);

        List<Map<String, Object>> challanList = new ArrayList<>();

        for (Object[] row : results) {
            Map<String, Object> map = new HashMap<>();
            map.put("challanNo", row[0]);
            map.put("challanDate", row[1]);
            challanList.add(map);
        }

        return challanList;
    }

    public List<Map<String, Object>> getChallanNosAndDatesByPoNumberNotConfirmed(String poNumber) {
        List<Object[]> results = deliveryChallanRepo.findChallanNosAndDatesByPoNumberNotConfirmed(poNumber);

        List<Map<String, Object>> challanList = new ArrayList<>();

        for (Object[] row : results) {
            Map<String, Object> map = new HashMap<>();
            map.put("challanNo", row[0]);
            map.put("challanDate", row[1]);
            challanList.add(map);
        }

        return challanList;
    }
    
}
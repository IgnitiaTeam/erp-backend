package com.super_admin_erp.service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.super_admin_erp.dto.DeliveryChallanDTO;
import com.super_admin_erp.dto.DeliveryChallanInfoDTO;
import com.super_admin_erp.dto.DeliveryChallanItemDTO;
import com.super_admin_erp.model.CustomerMaster;
import com.super_admin_erp.model.CustomerOfficeMaster;
import com.super_admin_erp.model.DeliveryChallan;
import com.super_admin_erp.model.DeliveryChallanItem;
import com.super_admin_erp.model.FinancialYear;
import com.super_admin_erp.model.GeneratePoProduct;
import com.super_admin_erp.model.ItemLocation;
import com.super_admin_erp.model.ItemLocationId;
import com.super_admin_erp.model.PoItem;
import com.super_admin_erp.model.PurchaseOrder;
import com.super_admin_erp.model.StockItemsService;
import com.super_admin_erp.model.Stock;
import com.super_admin_erp.model.StockId;
import com.super_admin_erp.model.StockItems;
import com.super_admin_erp.repository.CustomerOfficeMasterRepository;
import com.super_admin_erp.repository.DeliveryChallanItemRepository;
import com.super_admin_erp.repository.DeliveryChallanRepository;
import com.super_admin_erp.repository.FinancialYearRepository;
import com.super_admin_erp.repository.GeneratePoProductRepository;
import com.super_admin_erp.repository.GeneratePoRepository;
import com.super_admin_erp.repository.ItemLocationRepository;
import com.super_admin_erp.repository.PurchaseOrderItemRepository;
import com.super_admin_erp.repository.PurchaseOrderRepository;
import com.super_admin_erp.repository.StockItemsServiceRepository;
import com.super_admin_erp.repository.StockItemsRepository;
import com.super_admin_erp.repository.StockRepository;
import com.super_admin_erp.repository.VendorRepository;

import jakarta.transaction.Transactional;

@Service
public class DeliveryChallanService {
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
    
    @Autowired 
    private StatusUpdatePoService statusUpdatePoService;
    
    @Autowired
    private FinancialYearRepository financialYearRepository;
    
    
    @Autowired
    private StockItemsServiceRepository stockItemsServiceRepository;
//    private ServiceStockItemsRepository serviceStockItemsRepository;

//    public String getNextChallanNo() {
////        int next = deliveryChallanRepo.findTopByOrderByIdDesc()
////                .map(c -> Integer.parseInt(c.getChallanNo()))
////                .orElse(0) + 1;
////        return String.format("%04d", next);
//    	
//    	String lastId = deliveryChallanRepo.findLastDeliveryChallanNo();
//    	
//    	// Start from 1 if table is empty
//    	int startId = (lastId != null) ? Integer.parseInt(lastId) + 1 : 1;
//    	
//    	AtomicInteger nextId = new AtomicInteger(startId);
//    	
//    	// Convert to zero-padded string like "001", "002", ..., "100"
//    	String newDeliveryChallanNo = String.format("%03d", nextId.getAndIncrement());
//    	
//    	return newDeliveryChallanNo;
//    }
//    
//    
    public String getNextDeliveryChallanNoWorking1(FinancialYear fy) {

        
    	String lastChallan = deliveryChallanRepo.findLastDeliveryChallanNumber(fy.getFyId());
        int nextNumber = 1;
        if (lastChallan != null) {
            // Extract the numeric part after last slash
            Pattern pattern = Pattern.compile(".*/(\\d{4})$");
            Matcher matcher = pattern.matcher(lastChallan);
            if (matcher.find()) {
                String lastNumberPart = matcher.group(1); // e.g. "0005"
                try {
                    nextNumber = Integer.parseInt(lastNumberPart) + 1;
                } catch (NumberFormatException e) {
                    nextNumber = 1;
                }
            }
        }
        
        System.out.println("Delviery cHdgsfdfgsdfgsfdgsdfgsfdgallan no next "+nextNumber);

        // Pad with leading zeros (0001, 0002, etc.)
        String newNumberStr = String.format("%04d", nextNumber);
     
        return fy.getDisplayName() + "/" + newNumberStr;
    }

    
    public String getNextDeliveryChallanNo(FinancialYear fy) {
        String lastChallan = deliveryChallanRepo.findLastDeliveryChallanNumber(fy.getFyId());
        int nextNumber = 1;

        if (lastChallan != null) {
            // Extract digits between the two slashes: AGR / 0001 / 2025-26
            Pattern pattern = Pattern.compile("^.*/(\\d{4})/.*$");
            Matcher matcher = pattern.matcher(lastChallan);
            if (matcher.find()) {
                String lastNumberPart = matcher.group(1); // e.g. "0001"
                try {
                    nextNumber = Integer.parseInt(lastNumberPart) + 1;
                } catch (NumberFormatException e) {
                    nextNumber = 1;
                }
            }
        }

        System.out.println("Next DeliveryChallan number for " + fy.getDisplayName() + " = " + nextNumber);

        String newNumberStr = String.format("%04d", nextNumber);

        // only return FY + number, prefix (AGR) added in frontend
        return fy.getDisplayName() + "/" + newNumberStr;
    }
    
   
//    public List<Map<String, Object>> getStockItemsWithOrderedQty(String po) {
//    	 PurchaseOrder po_number=poOrderRepo.findByPoNumber(po)
//         		.orElseThrow(()-> new RuntimeException("Purchase Order not found"+po));
//         
//       
//// 	    inspection.setPoNumber(po_number);
//
//        List<Stock> stocks = stockRepository.findByPoNumber(po_number);
//        Optional<GeneratePo> poProductOpt = Optional.ofNullable(generatePoItemRepo.findByGemPo(po));
////        GeneratedPoProduct poProductOpt = generatePoItemRepo.findByGemPo(po);
//
//        Map<String, Integer> orderedQtyMap = new HashMap<>();
//        if (poProductOpt.isPresent()) {
//            for (GeneratePoItem item : poProductOpt.get().getItems()) {
//                orderedQtyMap.put(item.getPartNo(), item.getQty());
//            }
//        }
//
//        List<Map<String, Object>> result = new ArrayList<>();
//        for (Stock stock : stocks) {
//            Map<String, Object> map = new HashMap<>();
//            map.put("partNo", stock.getPartNo());
//            map.put("itemDescription", stock.getItemDescription());
//            map.put("qtyFromStock", stock.getQty());
//            map.put("qtyOrdered", orderedQtyMap.getOrDefault(stock.getPartNo(), 0));
//            result.add(map);
//        }
//
//        return result;
//    }
    
    
//    public List<Map<String, Object>> getSerialsAndHsnByPo(String po) {
//        List<StockItems> stockItems = stockItemsRepository.findByStock_ReceivedPo(po);
//        List<PurchaseOrderItem> poItems = purchaseOrderItemRepository.findByPurchaseOrder_PoNumber(po);
//
//        Map<String, String> hsnMap = new HashMap<>();
//        for (PurchaseOrderItem item : poItems) {
//            hsnMap.put(item.getProductName(), item.getHsnCode());
//        }
//
//        List<Map<String, Object>> response = new ArrayList<>();
//        for (StockItems si : stockItems) {
//            String partNo = si.getPartNo();
//            String serialNo = si.getSerialNo();
//            String itemDesc = si.getStock().getItemDescription();
//            String hsn = hsnMap.getOrDefault(itemDesc, "");
//
//            response.add(Map.of(
//                "partNo", partNo,
//                "serialNo", serialNo,
//                "itemDescription", itemDesc,
//                "hsn", hsn
//            ));
//        }
//        return response;
//    }
    
    
    
    
   
    
//    public List<Map<String, Object>> getSerialsAndHsnByPo(String po) {
//        List<StockItems> stockItems = stockItemsRepository.findByStock_ReceivedPo(po);
//        List<PurchaseOrderItem> poItems = purchaseOrderItemRepository.findByPurchaseOrder_PoNumber(po);
//        List<GeneratePoItem> poItemQtyList = generatePoItemRepository.findByPoProduct_GemPo(po);
//
//        // Map for HSN codes by item description
//        Map<String, String> hsnMap = new HashMap<>();
//        for (PurchaseOrderItem item : poItems) {
//            hsnMap.put(item.getProductName(), item.getHsnCode());
//        }
//
//        // Map for ordered qty by part number
//        Map<String, Integer> qtyOrderedMap = new HashMap<>();
//        for (GeneratePoItem gpi : poItemQtyList) {
//            qtyOrderedMap.put(gpi.getPartNo(), gpi.getQty());
//        }
//
//        List<Map<String, Object>> response = new ArrayList<>();
//        for (StockItems si : stockItems) {
//            String partNo = si.getPartNo();
//            String serialNo = si.getSerialNo();
//            String itemDesc = si.getStock().getItemDescription();
//            String hsn = hsnMap.getOrDefault(itemDesc, "");
//            Integer qtyOrdered = qtyOrderedMap.getOrDefault(partNo, 0);
//
//            response.add(Map.of(
//                "partNo", partNo,
//                "serialNo", serialNo,
//                "itemDescription", itemDesc,
//                "hsn", hsn,
//                "qtyOrdered", qtyOrdered
//            ));
//        }
//
//        return response;
//    }
//    public List<Map<String, Object>> getSerialsAndHsnByPo(String po) {
//    	System.out.println("poNumber"+po);
//   	 PurchaseOrder po_number=poOrderRepo.findByPoNumber(po)
//      		.orElseThrow(()-> new RuntimeException("Purchase Order not found"+po));
//   	 String poDate=""+po_number.getPoDate();
//   	 String customerName=po_number.getCustomer().getCustomerName();
//      
////    	List<Stock> stock=stockRepository.findByPoNumber(po_number);
//    	List<Stock> stock=stockRepository.findByStockId_PoNumber(po_number.getPoNumber());
//        List<StockItems> stockItems = stockItemsRepository.findStockItemsByPoNumber(po_number.getPoNumber());
//        
//        stockItems.forEach(x->{System.out.println("x value");});
//        List<PoItem> poItems = purchaseOrderItemRepository.findByPurchaseOrder_PoNumber(po);
//        
//        List<GeneratePoProduct> poItemQtyList = generatePoItemRepository.findGeneratePoItemsByPoNumber(po_number);
////        List<GeneratePoProduct> poItemQtyList = generatePoItemRepository.findGeneratePoItemsByPoNumber(po);
//
//        System.out.println("Lsit of stocks"+stock);
//        System.out.println("List of stock items"+stockItems);
//        System.out.println("List of stock poItems"+poItems);
//        System.out.println("List of purchase order poItemQtyList "+poItemQtyList);
//        
//
//        Map<String, String> hsnMap = new HashMap<>();
//        for (Stock item : stock) {
//        	hsnMap.put(item.getItemDescription(),item.getPartNo());
//        }
//
//        // Map for ordered qty by part number
//        Map<String, Integer> qtyOrderedMap = new HashMap<>();
//        for (GeneratePoProduct gpi : poItemQtyList) {
//            qtyOrderedMap.put(gpi.getPartNo(), gpi.getQty());
//        }
//
//        List<Map<String, Object>> response = new ArrayList<>();
//        for (StockItems si : stockItems) {
//        	
//        	String stockItemId=si.getStockItemId();
//        	String gpoItemId=si.getStock().getItemIdGpo().getItemId();
//        	
//        	
//            String partNo = si.getPartNo();
//            String serialNo = si.getSerialNo();
////            String itemDesc = si.getStock().getItemDescription();
//            String itemDesc = si.getStock().getItemDescription();
////            String hsn = hsnMap.getOrDefault(itemDesc, "");
//            String hsn = "";
////            Integer qtyOrdered = qtyOrderedMap.getOrDefault(partNo, 0);
//            
//            Integer qtyFromStock=si.getStock().getQtyReceived();
//            Integer qtyOrdered=si.getStock().getQtyOrdered();
//            Integer qtyReceived=si.getStock().getQtyReceived();
//            Integer qtyDelivered=si.getStock().getQtyDelivered();
//    
////            response.add(Map.of(
////            	    "stockItemId", stockItemId != null ? stockItemId : "",
////            	    "gpoItemId", gpoItemId != null ? gpoItemId : "",
////            	    "partNo", partNo != null ? partNo : "",
////            	    "serialNo", serialNo != null ? serialNo : "",
////            	    "itemDescription", itemDesc != null ? itemDesc : "",
////            	    "hsn", hsn != null ? hsn : "",
////            	    "qtyOrdered", qtyOrdered != null ? qtyOrdered : 0,
////            	    "qtyFromStock", qtyFromStock != null ? qtyFromStock : 0,
////            	    "qtyReceived", qtyReceived != null ? qtyReceived : 0,
////            	    "qtyDelivered", qtyDelivered != null ? qtyDelivered : 0
////            	));
//            response.add(Map.ofEntries(
//            	    Map.entry("stockItemId", stockItemId != null ? stockItemId : ""),
//            	    Map.entry("gpoItemId", gpoItemId != null ? gpoItemId : ""),
//            	    Map.entry("partNo", partNo != null ? partNo : ""),
//            	    Map.entry("serialNo", serialNo != null ? serialNo : ""),
//            	    Map.entry("itemDescription", itemDesc != null ? itemDesc : ""),
//            	    Map.entry("hsn", hsn != null ? hsn : ""),
//            	    Map.entry("qtyOrdered", qtyOrdered != null ? qtyOrdered : 0),
//            	    Map.entry("qtyFromStock", qtyFromStock != null ? qtyFromStock : 0),
//            	    Map.entry("qtyReceived", qtyReceived != null ? qtyReceived : 0),
//            	    Map.entry("qtyDelivered", qtyDelivered != null ? qtyDelivered : 0),
//            	    Map.entry("poDate", poDate),
//            	    Map.entry("customerName", customerName)
//            	));
//            
//        }
//
//        return response;
//    }
    
//    ===========18 NOVEMBER 2025 NEW FUNCTION ABOVE IS 100% WORKING=================
//    
//    public List<Map<String, Object>> getSerialsAndHsnByPo(String po) {
//    	System.out.println("poNumber"+po);
//   	 PurchaseOrder po_number=poOrderRepo.findByPoNumber(po)
//      		.orElseThrow(()-> new RuntimeException("Purchase Order not found"+po));
//   	 String poDate=""+po_number.getPoDate();
//   	 String customerName=po_number.getCustomer().getCustomerName();
//      
////    	List<Stock> stock=stockRepository.findByPoNumber(po_number);
//    	List<Stock> stock=stockRepository.findByStockId_PoNumber(po_number.getPoNumber());
//        List<StockItems> stockItems = stockItemsRepository.findStockItemsByPoNumber(po_number.getPoNumber());
//        
//        stockItems.forEach(x->{System.out.println("x value");});
//        List<PoItem> poItems = purchaseOrderItemRepository.findByPurchaseOrder_PoNumber(po);
//        
//        List<GeneratePoProduct> poItemQtyList = generatePoItemRepository.findGeneratePoItemsByPoNumber(po_number);
////        List<GeneratePoProduct> poItemQtyList = generatePoItemRepository.findGeneratePoItemsByPoNumber(po);
//
//        System.out.println("Lsit of stocks"+stock);
//        System.out.println("List of stock items"+stockItems);
//        System.out.println("List of stock poItems"+poItems);
//        System.out.println("List of purchase order poItemQtyList "+poItemQtyList);
//        
//
//        Map<String, String> hsnMap = new HashMap<>();
//        for (Stock item : stock) {
//        	hsnMap.put(item.getItemDescription(),item.getPartNo());
//        }
//
//        // Map for ordered qty by part number
//        Map<String, Integer> qtyOrderedMap = new HashMap<>();
//        for (GeneratePoProduct gpi : poItemQtyList) {
//            qtyOrderedMap.put(gpi.getPartNo(), gpi.getQty());
//        }
//
//        List<Map<String, Object>> response = new ArrayList<>();
//        for (StockItems si : stockItems) {
//        	
//        	String stockItemId=si.getStockItemId();
//        	
//        	
//        	String gpoItemId="";
////        	if(si.getStock().getItemIdGpo()!=null||si.getStock().getItemIdGpo().getItemId()!=null)
//        		if(si.getStock().getItemIdGpo()!=null)
//        	{
//        		 gpoItemId=si.getStock().getItemIdGpo().getItemId();
//        	}
//        		else {
//        			 gpoItemId=si.getStock().getStockId().getStockId();
//				}
//        	
//            String partNo = si.getPartNo();
//            String serialNo = si.getSerialNo();
////            String itemDesc = si.getStock().getItemDescription();
//            String itemDesc = si.getStock().getItemDescription();
////            String hsn = hsnMap.getOrDefault(itemDesc, "");
//            String hsn = "";
////            Integer qtyOrdered = qtyOrderedMap.getOrDefault(partNo, 0);
//            
//            Integer qtyFromStock=si.getStock().getQtyReceived();
//            Integer qtyOrdered=si.getStock().getQtyOrdered();
//            Integer qtyReceived=si.getStock().getQtyReceived();
//            Integer qtyDelivered=si.getStock().getQtyDelivered();
//    
//            response.add(Map.ofEntries(
//            	    Map.entry("stockItemId", stockItemId != null ? stockItemId : ""),
//            	    Map.entry("gpoItemId", gpoItemId != null ? gpoItemId : ""),
//            	    Map.entry("partNo", partNo != null ? partNo : ""),
//            	    Map.entry("serialNo", serialNo != null ? serialNo : ""),
//            	    Map.entry("itemDescription", itemDesc != null ? itemDesc : ""),
//            	    Map.entry("hsn", hsn != null ? hsn : ""),
//            	    Map.entry("qtyOrdered", qtyOrdered != null ? qtyOrdered : 0),
//            	    Map.entry("qtyFromStock", qtyFromStock != null ? qtyFromStock : 0),
//            	    Map.entry("qtyReceived", qtyReceived != null ? qtyReceived : 0),
//            	    Map.entry("qtyDelivered", qtyDelivered != null ? qtyDelivered : 0),
//            	    Map.entry("poDate", poDate),
//            	    Map.entry("customerName", customerName)
//            	));
//            
//        }
//
//        return response;
//    }
    
    
    
//  [[[[[[[[[[[[[[[[Nikhil new code]]]]]]]]]]]]]]]]
  
//  @Transactional
//  public List<Map<String, Object>> getSerialsAndHsnByPo(String po) {
//
//      System.out.println("poNumber: " + po);
//
//      // 1️⃣ Fetch PO
//      PurchaseOrder po_number = poOrderRepo.findByPoNumber(po)
//              .orElseThrow(() -> new RuntimeException("Purchase Order not found " + po));
//
//      // 2️⃣ Extract PO date
//      String poDate = "" + po_number.getPoDate();
//
//      // 3️⃣ Extract Customer ID (STRING)
//      String customerId = po_number.getCustomer().getCustomerID();
//      System.out.println("Customer ID From PO: " + customerId);
//
//      // 4️⃣ Fetch stock and items
//      List<Stock> stock = stockRepository.findByStockId_PoNumber(po_number.getPoNumber());
//      List<StockItems> stockItems = stockItemsRepository.findStockItemsByPoNumber(po_number.getPoNumber());
//      List<PoItem> poItems = purchaseOrderItemRepository.findByPurchaseOrder_PoNumber(po);
//      List<GeneratePoProduct> poItemQtyList = generatePoItemRepository.findGeneratePoItemsByPoNumber(po_number);
//
//      System.out.println("List of stocks: " + stock);
//      System.out.println("List of stock items: " + stockItems);
//      System.out.println("List of purchase order items: " + poItems);
//      System.out.println("List of generate PO items: " + poItemQtyList);
//
//      Map<String, String> hsnMap = new HashMap<>();
//      for (Stock item : stock) {
//          hsnMap.put(item.getItemDescription(), item.getPartNo());
//      }
//
//      Map<String, Integer> qtyOrderedMap = new HashMap<>();
//      for (GeneratePoProduct gpi : poItemQtyList) {
//          qtyOrderedMap.put(gpi.getPartNo(), gpi.getQty());
//      }
//
//      List<Map<String, Object>> response = new ArrayList<>();
//
//      for (StockItems si : stockItems) {
//
//          String stockItemId = si.getStockItemId();
////          String gpoItemId = si.getStock().getItemIdGpo().getItemId();
//
//          String partNo = si.getPartNo();
//          String serialNo = si.getSerialNo();
//          String itemDesc = si.getStock().getItemDescription();
//          String hsn = ""; // You can fill this if available
//
//          Integer qtyOrdered = si.getStock().getQtyOrdered();
//          Integer qtyFromStock = si.getStock().getQtyReceived();
//          Integer qtyReceived = si.getStock().getQtyReceived();
//          Integer qtyDelivered = si.getStock().getQtyDelivered();
//
//          response.add(Map.ofEntries(
//                  Map.entry("stockItemId", stockItemId != null ? stockItemId : ""),
////                  Map.entry("gpoItemId", gpoItemId != null ? gpoItemId : ""),
//                  Map.entry("partNo", partNo != null ? partNo : ""),
//                  Map.entry("serialNo", serialNo != null ? serialNo : ""),
//                  Map.entry("itemDescription", itemDesc != null ? itemDesc : ""),
//                  Map.entry("hsn", hsn),
//                  Map.entry("qtyOrdered", qtyOrdered != null ? qtyOrdered : 0),
//                  Map.entry("qtyFromStock", qtyFromStock != null ? qtyFromStock : 0),
//                  Map.entry("qtyReceived", qtyReceived != null ? qtyReceived : 0),
//                  Map.entry("qtyDelivered", qtyDelivered != null ? qtyDelivered : 0),
//                  Map.entry("poDate", poDate),
//
//                  // 🔥 THE IMPORTANT LINE
//                  Map.entry("customerId", customerId)
//          ));
//      }
//
//      return response;
//  }
  
//  ====================above code was working fine with same stock table data geting from the stock table 
  
  
//  =========now new data is coming from combined stock and service stock id 
  
  
  @Transactional
  public List<Map<String, Object>> getSerialsAndHsnByPo(String po) {

      System.out.println("poNumber: " + po);

      // 1️⃣ Fetch PO
      PurchaseOrder po_number = poOrderRepo.findByPoNumber(po)
              .orElseThrow(() -> new RuntimeException("Purchase Order not found " + po));

      // 2️⃣ Extract PO date
      String poDate = "" + po_number.getPoDate();

      // 3️⃣ Extract Customer ID (STRING)
      String customerId = po_number.getCustomer().getCustomerID();
      System.out.println("Customer ID From PO: " + customerId);

      // 4️⃣ Fetch stock and items
      List<Stock> stock = stockRepository.findByStockId_PoNumber(po_number.getPoNumber());
      List<StockItems> stockItems = stockItemsRepository.findStockItemsByPoNumber(po_number.getPoNumber());
      List<PoItem> poItems = purchaseOrderItemRepository.findByPurchaseOrder_PoNumber(po);
      List<GeneratePoProduct> poItemQtyList = generatePoItemRepository.findGeneratePoItemsByPoNumber(po_number);

      System.out.println("List of stocks: " + stock);
      System.out.println("List of stock items: " + stockItems);
      System.out.println("List of purchase order items: " + poItems);
      System.out.println("List of generate PO items: " + poItemQtyList);

//      Map<String, String> hsnMap = new HashMap<>();
//      for (Stock item : stock) {
//          hsnMap.put(item.getItemDescription(), item.getPartNo());
//      }

      Map<String, Integer> qtyOrderedMap = new HashMap<>();
      for (GeneratePoProduct gpi : poItemQtyList) {
          qtyOrderedMap.put(gpi.getPartNo(), gpi.getQty());
      }

      List<Map<String, Object>> response = new ArrayList<>();

      for (StockItems si : stockItems) {

          String stockItemId = si.getStockItemId();
//          String gpoItemId = si.getStock().getItemIdGpo().getItemId();

          String partNo = si.getPartNo();
          String serialNo = si.getSerialNo();
          String itemDesc = si.getStock().getItemDescription();
          String hsn = ""; // You can fill this if available

          Integer qtyOrdered = si.getStock().getQtyOrdered();
          Integer qtyFromStock = si.getStock().getQtyReceived();
          Integer qtyReceived = si.getStock().getQtyReceived();
          Integer qtyDelivered = si.getStock().getQtyDelivered();

          response.add(Map.ofEntries(
                  Map.entry("stockItemId", stockItemId != null ? stockItemId : ""),
//                  Map.entry("gpoItemId", gpoItemId != null ? gpoItemId : ""),
                  Map.entry("partNo", partNo != null ? partNo : ""),
                  Map.entry("serialNo", serialNo != null ? serialNo : ""),
                  Map.entry("itemDescription", itemDesc != null ? itemDesc : ""),
                  Map.entry("hsn", hsn),
                  Map.entry("qtyOrdered", qtyOrdered != null ? qtyOrdered : 0),
                  Map.entry("qtyFromStock", qtyFromStock != null ? qtyFromStock : 0),
                  Map.entry("qtyReceived", qtyReceived != null ? qtyReceived : 0),
                  Map.entry("qtyDelivered", qtyDelivered != null ? qtyDelivered : 0),
                  Map.entry("poDate", poDate),

                  // 🔥 THE IMPORTANT LINE
                  Map.entry("customerId", customerId)
          ));
      }
      
      List<StockItemsService> serviceStockItems = stockItemsServiceRepository.findServiceStockItemsByPoNumber(po_number.getPoNumber());
	for (StockItemsService si : serviceStockItems) {

          String stockItemId = si.getServiceStockItemId();
//          String gpoItemId = si.getStock().getItemIdGpo().getItemId();

          String partNo = si.getPartNo();
          String serialNo = si.getLicenseNo();
          String itemDesc = si.getStock().getItemDescription();
          String hsn = ""; // You can fill this if available

          Integer qtyOrdered = si.getStock().getQtyOrdered();
          Integer qtyFromStock = si.getStock().getQtyReceived();
          Integer qtyReceived = si.getStock().getQtyReceived();
          Integer qtyDelivered = si.getStock().getQtyDelivered();

          response.add(Map.ofEntries(
                  Map.entry("stockItemId", stockItemId != null ? stockItemId : ""),
//                  Map.entry("gpoItemId", gpoItemId != null ? gpoItemId : ""),
                  Map.entry("partNo", partNo != null ? partNo : ""),
                  Map.entry("serialNo", serialNo != null ? serialNo : ""),
                  Map.entry("itemDescription", itemDesc != null ? itemDesc : ""),
                  Map.entry("hsn", hsn),
                  Map.entry("qtyOrdered", qtyOrdered != null ? qtyOrdered : 0),
                  Map.entry("qtyFromStock", qtyFromStock != null ? qtyFromStock : 0),
                  Map.entry("qtyReceived", qtyReceived != null ? qtyReceived : 0),
                  Map.entry("qtyDelivered", qtyDelivered != null ? qtyDelivered : 0),
                  Map.entry("poDate", poDate),

                  // 🔥 THE IMPORTANT LINE
                  Map.entry("customerId", customerId)
          ));
      }

      return response;
  }
    
    
    
    public List<CustomerOfficeMaster> getCustomerOfficesByCustomerId(String customerId) {
        if (customerId == null) {
            throw new RuntimeException("Customer ID cannot be null");
        }
        return poOrderRepo.findCustomerOffices(customerId);
    }

    public String getCustomerIdByPoNumber(String poNumber) {
        return poOrderRepo.findCustomerIdByPoNumber(poNumber);
    }

    public List<CustomerOfficeMaster> getCustomerOfficesByPoNumber(String poNumber) {
        String customerId = getCustomerIdByPoNumber(poNumber);
        return getCustomerOfficesByCustomerId(customerId);
    }
    
//    		===========ENDS 18 NOVEMBER 2025 NEW FUNCTION ABOVE IS 100% WORKING ENDS=================
    
    
//    public List<Map<String, Object>> getSerialsHsnQtyByPo(String poNumber) {
//        List<Map<String, Object>> result = new ArrayList<>();
//
//        // Get Stock Items and their Serial Numbers
//        List<Stock> stockList = stockRepository.findByReceivedPo(poNumber);
//        Map<String, Integer> qtySuppliedMap = new HashMap<>();
//        Map<String, List<String>> serialMap = new HashMap<>();
//
//        for (Stock stock : stockList) {
//            String partNo = stock.getPartNo();
//            qtySuppliedMap.put(partNo, stock.getQty());
//
//            List<String> serials = stock.getItems().stream()
//                .map(StockItems::getSerialNo)
//                .toList();
//
//            serialMap.put(partNo, serials);
//        }

        // Get GeneratePoItems (for qtyOrdered)
//        List<GeneratePoItem> poItems = generatePoItemRepository.findByPoProduct_GemPo(poNumber);
//        Map<String, Integer> qtyOrderedMap = poItems.stream()
//            .collect(Collectors.toMap(GeneratePoItem::getPartNo, GeneratePoItem::getQty));
//
//        // Get HSN code from PurchaseOrderItem
//        List<PoItem> poHsnItems = purchaseOrderItemRepository.findByPurchaseOrderPoNumber(poNumber);
////        Map<String, String> hsnMap = poHsnItems.stream()
////            .collect(Collectors.toMap(PurchaseOrderItem::getProductName, PurchaseOrderItem::getHsnCode));
//
//        // Build result
//        for (String partNo : qtySuppliedMap.keySet()) {
//            Map<String, Object> map = new HashMap<>();
//            map.put("partNo", partNo);
//            map.put("qtySupplied", qtySuppliedMap.get(partNo));
//            map.put("qtyOrdered", qtyOrderedMap.getOrDefault(partNo, 0));
////            shubham 13-08-2025
//            //            map.put("hsnCode", hsnMap.getOrDefault(partNo, ""));
//            map.put("serialNumbers", serialMap.getOrDefault(partNo, List.of()));
//            result.add(map);
//        }
//
//        return result;
//    }
    
    
    
    @Autowired
    private DeliveryChallanReportService reportService;
    
//    public byte[] saveChallanAndGenerateReport(DeliveryChallanDTO dto) throws Exception {
//        DeliveryChallan challan = new DeliveryChallan();
//        challan.setChallanNo(dto.getChallanNo());
//        challan.setChallanDate(dto.getChallanDate());
//        challan.setDeliveryType(dto.getDeliveryType());
//        challan.setShipTo(dto.getShipTo());
//        challan.setCourierName(dto.getCourierName());
//        challan.setCourierPOD(dto.getCourierPOD());
//        challan.setVehicleNo(dto.getVehicleNo());
//        challan.setReceivedPo(dto.getReceivedPo());
//        challan.setIssuedPo(dto.getIssuedPo());
//        challan.setAddress1(dto.getAddress1());
//        challan.setAddress2(dto.getAddress2());
////        challan.setAddress3(dto.getAddress3());
//        
//        challan.setDistrict(dto.getDistrict());
//        challan.setState(dto.getState());
//        challan.setPincode(dto.getPincode());
//        
//        challan.setTotalQty(dto.getTotalQty());
//        challan.setTotalMeter(dto.getTotalMeter());
//        challan.setTotalBox(dto.getTotalBox());
//
//        List<DeliveryChallanItem> items = new ArrayList<>();
//        int totalQty = 0, totalBox = 0;
//        double totalMeter = 0;
//
//        for (DeliveryChallanItemDTO itemDto : dto.getItems()) {
//            DeliveryChallanItem item = new DeliveryChallanItem();
//            item.setDescription(itemDto.getDescription());
//            item.setHsn(itemDto.getHsn());
//            item.setQtyOrdered(itemDto.getQtyOrdered());
//            item.setQtySupplied(itemDto.getQtySupplied());
//            item.setQtyToBeSupplied(itemDto.getQtyToBeSupplied());
//            item.setType(itemDto.getType());
//            item.setBox(itemDto.getBox());
//            item.setPartNo(itemDto.getPartNo());
//            item.setSerialNo(itemDto.getSerialNo());
//            item.setChallan(challan);
//            items.add(item);
//
//            totalQty += itemDto.getQtySupplied();
//            totalBox += itemDto.getBox();
//            if ("meter".equalsIgnoreCase(itemDto.getType())) {
//                totalMeter += itemDto.getQtySupplied();
//            }
//        }
//
//        challan.setTotalQty(totalQty);
//        challan.setTotalBox(totalBox);
//        challan.setTotalMeter(totalMeter);
//        challan.setTotalAmount(dto.getTotalAmount());
//        challan.setItems(items);
//
//        DeliveryChallan saved = deliveryChallanRepo.save(challan);
//
//        // 👇 Generate Jasper Report PDF
////        return reportService.generateChallanReport(saved.getId());
//        try {
//            return reportService.generateChallanReport(saved.getId());
//        } catch (Exception e) {
//            e.printStackTrace(); // Log FULL stacktrace
//            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "Report generation failed", e);
//        }
//    }
    
    
//    @Transactional
//    public String saveChallan(DeliveryChallanDTO dto) {
//
//    	 DeliveryChallan challan = new DeliveryChallan();
//         challan.setChallanNo(dto.getChallanNo());
//         challan.setChallanDate(dto.getChallanDate());
//         challan.setDeliveryType(dto.getDeliveryType());
//         challan.setShipTo(dto.getShipTo());
//         challan.setCourierName(dto.getCourierName());
//         challan.setCourierPodNo(dto.getCourierPodNo());
//         challan.setVehicleNo(dto.getVehicleNo());
//         PurchaseOrder po_number=poOrderRepo.findByPoNumber(dto.getPoNumber())
//         		.orElseThrow(()-> new RuntimeException("Purchase Order not found"+dto.getPoNumber()));
//
//         challan.setPoNumber(po_number);
////         Vendor vendor = vendorRepository.findById(dto.getVendorId())
////                 .orElseThrow(() -> new RuntimeException("Vendor not found with id: " + dto.getVendorId()));
//
//         
//         challan.setVendor(null);
//
//         FinancialYear fy= financialYearRepository.findById(dto.getSelectedYearId()).orElse(null);
//         challan.setFyId(fy);
//
//         challan.setAddress1(dto.getAddress1());
//         challan.setAddress2(dto.getAddress2());
//         
//         challan.setDistrict(dto.getDistrict());
//         challan.setState(dto.getState());
//         challan.setPincode(dto.getPincode());
//         
//         challan.setTotalQty(dto.getTotalQty());
//         challan.setTotalMeter(dto.getTotalMeter());
//         challan.setTotalBox(dto.getTotalBox());
//         challan.setEnteredAmount(dto.getEnteredAmount());
//         challan.setPrintBox(dto.getPrintBox());;
//         
//         challan.setRecStatus("start");
//
//         List<DeliveryChallanItem> items = new ArrayList<>();
//         int totalQty = 0; 
////        		 totalBox = 0;
//         double totalMeter = 0;
//
//         String lastDeliveryChallanItemId = deliveryChallanItemRepo.findLastDeliveryChallanItemId();
//		    int startDeliveryChallanItemId  = (lastDeliveryChallanItemId != null) ? Integer.parseInt(lastDeliveryChallanItemId.substring(2)) + 1 : 1;
//		    AtomicInteger nextDeliveryChallanItemId = new AtomicInteger(startDeliveryChallanItemId);
//
//         for (DeliveryChallanItemDTO itemDto : dto.getItems()) {
//             DeliveryChallanItem item = new DeliveryChallanItem();
//             String newDeliveryChallanItemId = "DC" + nextDeliveryChallanItemId.getAndIncrement();
//
//
////           
//		        
//		        stockItemsRepository.findById(itemDto.getStockItemId()).ifPresent(stocksItem -> {
//	                Integer customerOrderedQty = stocksItem.getStock().getQtyReceived();
//	                Integer customerDeliveredQty=stocksItem.getStock().getQtyDelivered();
//	                if(customerDeliveredQty==null)
//	                {
//	                	customerDeliveredQty=0;
//	                }
//	                
//	                Integer qtyToBeSupplied=0;
//	                if(itemDto.getQtyToBeSupplied()==null)
//	                {
//	                	qtyToBeSupplied=0;
//	                	
//	                }
//	                else {
//	                	{
//	                		qtyToBeSupplied=(Integer)itemDto.getQtyToBeSupplied();
//	                	}
//					}
//	                Integer newCustomerDeliveredQty=customerDeliveredQty+qtyToBeSupplied;
//	                
//	                stocksItem.getStock().setQtyDelivered(newCustomerDeliveredQty);
//
//	                
//	            });
//		        
//             item.setItemId(newDeliveryChallanItemId);
//             item.setDescription(itemDto.getDescription());
//             item.setHsn(itemDto.getHsn());
//             item.setQtyOrdered(itemDto.getQtyOrdered());
//             item.setQtySupplied(itemDto.getQtySupplied());
//             item.setQtyToBeSupplied(itemDto.getQtyToBeSupplied());
//             item.setType(itemDto.getType());
//             
//           
//            
//             
//             GeneratePoProduct gpo = null;
//            
//             if (itemDto.getItemIdGpo() != null) {
//                 gpo = generatePoItemRepository.findById(itemDto.getItemIdGpo()).orElse(null);
//             }
//             
//             item.setItemIdGpo(gpo);
//             
//             if((itemDto.getBox())==null)
//             {
//            	 item.setBox(0);
//             }
//             else {
//            	 item.setBox(itemDto.getBox());
//			}
//             
//             item.setPartNo(itemDto.getPartNo());
//             item.setSerialNo(itemDto.getSerialNo());
//             item.setChallan(challan);
//             items.add(item);
//
////             totalQty += itemDto.getQtySupplied();
//             
//             totalQty += safeInt(itemDto.getQtyToBeSupplied());
////           
////             totalBox += safeInt(itemDto.getBox());
//             
//             
//             if ("meter".equalsIgnoreCase(itemDto.getType())) {
////                 totalMeter += itemDto.getQtySupplied();
//                 totalMeter += safeInt(itemDto.getQtySupplied());
//             }
//         }
//
//         challan.setTotalQty(totalQty);
////         challan.setTotalBox(totalBox);
//         challan.setTotalMeter(totalMeter);
//         challan.setTotalAmount(dto.getTotalAmount());
//         challan.setItems(items);
//        DeliveryChallan saved   = deliveryChallanRepo.save(challan);
//        String savedDeliveryChallanId=saved.getChallanNo();
//
//     // 🔹 After saving everything above now check for values,
//     
//        
//        
//     // 2. Get all stock rows for this challan's PO number
//        List<Stock> stockList = stockRepository.findByPoNumber(po_number);
//        
//     // 3. Determine status
//        boolean allDelivered = stockList.stream()
//                .allMatch(s -> Optional.ofNullable(s.getQtyOrdered()).orElse(0)
//                        .equals(Optional.ofNullable(s.getQtyDelivered()).orElse(0)));
//    
//		 
//        if (allDelivered) {
//        	challan.setStatus("DC");
//        } else {
//        	challan.setStatus("DS");
//        }
//        // 4. Save challan again with updated status
////       deliveryChallanRepo.save(challan);
//        
//        
//        
//        deliveryChallanRepo.save(challan);
//        
//        statusUpdatePoService.updatePurchaseOrderStatus(po_number);
//        
//        return savedDeliveryChallanId;
//        
//    }
    
// =============[[[[[{{{{[   UPDATE CHALLAN    }}}}}]]]]]]=======================
    
//    @Transactional
//    public String updateChallan(DeliveryChallanDTO dto) {
//
//    	
////    	 DeliveryChallan challan = new DeliveryChallan();
//    	 DeliveryChallan challan = deliveryChallanRepo.findByChallanNo(dto.getChallanNo());
//    	 System.out.println(dto.getChallanNo());
//    	 System.out.println(challan);
//    	 if(challan!=null)
//    	 {
//    		 System.out.println("challan fpound something");
//    	 }
//    	 else {
//			System.out.println("challan not fopund");
//		}
//    	
////         challan.setChallanNo(dto.getChallanNo());
//         challan.setChallanDate(dto.getChallanDate());
//         challan.setDeliveryType(dto.getDeliveryType());
//         challan.setShipTo(dto.getShipTo());
//         challan.setCourierName(dto.getCourierName());
//         
//         System.out.println("dto.getCourierName()"+dto.getCourierName());
//         System.out.println("dto.getCourierPodNo()"+dto.getCourierPodNo());
//         challan.setCourierPodNo(dto.getCourierPodNo());
//         challan.setVehicleNo(dto.getVehicleNo());
//         PurchaseOrder po_number=poOrderRepo.findByPoNumber(dto.getPoNumber())
//         		.orElseThrow(()-> new RuntimeException("Purchase Order not found"+dto.getPoNumber()));
//
//         challan.setPoNumber(po_number);
////         Vendor vendor = vendorRepository.findById(dto.getVendorId())
////                 .orElseThrow(() -> new RuntimeException("Vendor not found with id: " + dto.getVendorId()));
//
//         
//         challan.setVendor(null);
//
//         FinancialYear fy= financialYearRepository.findById(dto.getSelectedYearId()).orElse(null);
//         challan.setFyId(fy);
//
////         challan.setAddress1(dto.getAddress1());
////         challan.setAddress2(dto.getAddress2());
////         
////         challan.setDistrict(dto.getDistrict());
////         challan.setState(dto.getState());
////         challan.setPincode(dto.getPincode());
//         
//         challan.setTotalQty(dto.getTotalQty());
//         challan.setTotalMeter(dto.getTotalMeter());
//         challan.setTotalBox(dto.getTotalBox());
//         challan.setEnteredAmount(dto.getEnteredAmount());
//         challan.setPrintBox(dto.getPrintBox());
//         
//         challan.setRecStatus("start");
//
////         [[[[[[[[[[[[[[[[[[[[[[[[[[[[[[[[[]]]]]]]]]]]]]]]]]]]]]]]]]]]]]]]]]
//         
//         // --- Update existing challan items ---
//         if (dto.getItems() != null && !dto.getItems().isEmpty()) {
//                	 
////        	 DeliveryChallanItem dcItem=deliveryChallanItemRepo.findBy
//
//             // Create a map for quick lookup from DTO items by itemIdGpo
//             Map<String, DeliveryChallanItemDTO> dtoItemMap = dto.getItems().stream()
//                     .collect(Collectors.toMap(DeliveryChallanItemDTO::getItemIdGpo, item -> item));
//
//             for (DeliveryChallanItem existingItem : challan.getItems()) {
//            	 
//            	 System.out.println("existingItem.getItemIdGpo()"+existingItem.getItemIdGpo().getItemId());
//                 DeliveryChallanItemDTO itemDTO = dtoItemMap.get(existingItem.getItemIdGpo().getItemId());
//
//                 if (itemDTO != null) {
//                	 System.out.println("gettting exitsitn item id ITEM ID GPO "+existingItem.getItemIdGpo());
//                     // Update only the fields that are editable
//                  
//                     
//                     
//                     existingItem.setDescription(itemDTO.getDescription());
//                     existingItem.setHsn(itemDTO.getHsn());
//                     existingItem.setQtyOrdered(itemDTO.getQtyOrdered());
//                     existingItem.setQtySupplied(itemDTO.getQtySupplied());
//                     existingItem.setQtyToBeSupplied(itemDTO.getQtyToBeSupplied());
//                     existingItem.setType(itemDTO.getType());
//                     
//                   
//                    
//                     
//                     GeneratePoProduct gpo = null;
//                    
//                     if (itemDTO.getItemIdGpo() != null) {
//                         gpo = generatePoItemRepository.findById(itemDTO.getItemIdGpo()).orElse(null);
//                     }
//                     
//                     existingItem.setItemIdGpo(gpo);
//                     
//                     if((itemDTO.getBox())==null)
//                     {
//                    	 existingItem.setBox(0);
//                     }
//                     else {
//                    	 existingItem.setBox(itemDTO.getBox());
//        			}
//                     
//                     existingItem.setPartNo(itemDTO.getPartNo());
//                     existingItem.setSerialNo(itemDTO.getSerialNo());
//                   
//                     // Add any other modifiable fields here
//                 }
//                 else {
//					System.out.println("Getiting item id gpo is null in the bakcend");
//				}
//                
//             }
//         }
//         
//                  deliveryChallanRepo.save(challan);
////         return "Delivery Challan updated successfully.";
//         
//         
////       [[[[[[[[[[[[[[[[[[[[[[[[[[[[[[[[[[]]]]]]]]]]]]]]]]]]]]]]]]]]]]]]]]]]
//        		 
//         
//         
//         
//         
////         
////         
////         
////         List<DeliveryChallanItem> items = new ArrayList<>();
////         int totalQty = 0; 
//////        		 totalBox = 0;
////         double totalMeter = 0;
////
////         String lastDeliveryChallanItemId = deliveryChallanItemRepo.findLastDeliveryChallanItemId();
////		    int startDeliveryChallanItemId  = (lastDeliveryChallanItemId != null) ? Integer.parseInt(lastDeliveryChallanItemId.substring(2)) + 1 : 1;
////		    AtomicInteger nextDeliveryChallanItemId = new AtomicInteger(startDeliveryChallanItemId);
////
////         for (DeliveryChallanItemDTO itemDto : dto.getItems()) {
////             DeliveryChallanItem item = new DeliveryChallanItem();
//////             String newDeliveryChallanItemId = "DC" + nextDeliveryChallanItemId.getAndIncrement();
////
////
//////           
////		     Stock stockTable=stockRepository.findByItemIdGpo(item.getItemIdGpo()).orElse(null);
////		     String stockId=stockTable.getStockId();
////             
//////		        stockItemsRepository.findById(itemDto.getStockItemId()).ifPresent(stocksItem -> {
////		        	stockItemsRepository.findById(stockId).ifPresent(stocksItem -> {
////	                Integer customerOrderedQty = stocksItem.getStock().getQtyReceived();
////	                Integer customerDeliveredQty=stocksItem.getStock().getQtyDelivered();
////	                if(customerDeliveredQty==null)
////	                {
////	                	customerDeliveredQty=0;
////	                }
////	                
////	                Integer qtyToBeSupplied=0;
////	                if(itemDto.getQtyToBeSupplied()==null)
////	                {
////	                	qtyToBeSupplied=0;
////	                	
////	                }
////	                else {
////	                	{
////	                		qtyToBeSupplied=(Integer)itemDto.getQtyToBeSupplied();
////	                	}
////					}
////	                Integer newCustomerDeliveredQty=customerDeliveredQty+qtyToBeSupplied;
////	                
////	                stocksItem.getStock().setQtyDelivered(newCustomerDeliveredQty);
////
////	                
////	            });
////		        
////             item.setItemId(newDeliveryChallanItemId);
////             item.setDescription(itemDto.getDescription());
////             item.setHsn(itemDto.getHsn());
////             item.setQtyOrdered(itemDto.getQtyOrdered());
////             item.setQtySupplied(itemDto.getQtySupplied());
////             item.setQtyToBeSupplied(itemDto.getQtyToBeSupplied());
////             item.setType(itemDto.getType());
////             
////           
////            
////             
////             GeneratePoProduct gpo = null;
////            
////             if (itemDto.getItemIdGpo() != null) {
////                 gpo = generatePoItemRepository.findById(itemDto.getItemIdGpo()).orElse(null);
////             }
////             
////             item.setItemIdGpo(gpo);
////             
////             if((itemDto.getBox())==null)
////             {
////            	 item.setBox(0);
////             }
////             else {
////            	 item.setBox(itemDto.getBox());
////			}
////             
////             item.setPartNo(itemDto.getPartNo());
////             item.setSerialNo(itemDto.getSerialNo());
////             item.setChallan(challan);
////             items.add(item);
////
//////             totalQty += itemDto.getQtySupplied();
////             
////             totalQty += safeInt(itemDto.getQtyToBeSupplied());
//////           
//////             totalBox += safeInt(itemDto.getBox());
////             
////             
////             if ("meter".equalsIgnoreCase(itemDto.getType())) {
//////                 totalMeter += itemDto.getQtySupplied();
////                 totalMeter += safeInt(itemDto.getQtySupplied());
////             }
////         }
////
////         challan.setTotalQty(totalQty);
//////         challan.setTotalBox(totalBox);
////         challan.setTotalMeter(totalMeter);
////         challan.setTotalAmount(dto.getTotalAmount());
////         challan.setItems(items);
////        DeliveryChallan saved   = deliveryChallanRepo.save(challan);
////        String savedDeliveryChallanId=saved.getChallanNo();
//
//     // 🔹 After saving everything above now check for values,
//     
//        
//        
//     // 2. Get all stock rows for this challan's PO number
////        List<Stock> stockList = stockRepository.findByPoNumber(po_number);
//        List<Stock> stockList = stockRepository.findByStockId_PoNumber(po_number.getPoNumber());
//        
//     // 3. Determine status
//        boolean allDelivered = stockList.stream()
//                .allMatch(s -> Optional.ofNullable(s.getQtyOrdered()).orElse(0)
//                        .equals(Optional.ofNullable(s.getQtyDelivered()).orElse(0)));
//    
//		 
//        if (allDelivered) {
//        	challan.setStatus("DC");
//        } else {
//        	challan.setStatus("DS");
//        }
//        // 4. Save challan again with updated status
////       deliveryChallanRepo.save(challan);
//        
//        
//        
//        deliveryChallanRepo.save(challan);
//        
//        statusUpdatePoService.updatePurchaseOrderStatus(po_number);
//        
////        return savedDeliveryChallanId;
//        return "Updated Delivery Challan";
//        
//    }
    
    
    
//    24 nov new code
    @Transactional
    public String updateChallan(DeliveryChallanDTO dto) {

        // 1️⃣ Fetch existing challan
        DeliveryChallan challan = deliveryChallanRepo.findByChallanNo(dto.getChallanNo());
        if (challan == null) {
            throw new RuntimeException("Delivery Challan not found: " + dto.getChallanNo());
        }

        // 2️⃣ Update header fields
        challan.setChallanDate(dto.getChallanDate());
        challan.setDeliveryType(dto.getDeliveryType());
        challan.setShipTo(dto.getShipTo());
        challan.setCourierName(dto.getCourierName());
        challan.setCourierPodNo(dto.getCourierPodNo());
        challan.setVehicleNo(dto.getVehicleNo());
        challan.setNotes(dto.getNotes());

        // ---- PO & FY ----
        PurchaseOrder po_number = poOrderRepo.findByPoNumber(dto.getPoNumber())
                .orElseThrow(() -> new RuntimeException("Purchase Order not found: " + dto.getPoNumber()));

        challan.setPoNumber(po_number);
        challan.setVendor(null);

        FinancialYear fy = financialYearRepository.findById(dto.getSelectedYearId()).orElse(null);
        challan.setFyId(fy);

        // ---- Address fields ----
//        challan.setAddress1(dto.getAddress1());
//        challan.setAddress2(dto.getAddress2());
//        challan.setDistrict(dto.getDistrict());
//        challan.setState(dto.getState());
//        challan.setPincode(dto.getPincode());
        challan.setEnteredAmount(dto.getEnteredAmount());
        challan.setPrintBox(dto.getPrintBox());
        challan.setRecStatus("start");

        // 3️⃣ Customer Office logic (same as saveChallan)
        CustomerOfficeMaster selectedOffice = null;

        // Priority 1: If DTO sends a customerOfficeId → use it
        if (dto.getCustomerOfficeId() != null && !dto.getCustomerOfficeId().isEmpty()) {
            selectedOffice = customerOfficeMasterRepository
                    .findById(dto.getCustomerOfficeId())
                    .orElse(null);
        }

        // Priority 2: fallback to PO default if still null
        if (selectedOffice == null) {
            selectedOffice = po_number.getCustomerOfficeId();
        }

        challan.setCustomerOffice(selectedOffice);

        // 4️⃣ Update items (MATCH BY itemId)
        if (dto.getItems() != null && !dto.getItems().isEmpty() && challan.getItems() != null) {

            // Build map: itemId → ItemDTO
            Map<String, DeliveryChallanDTO.ItemDTO> dtoItemMap = dto.getItems().stream()
                    .filter(i -> i.getItemId() != null && !i.getItemId().isEmpty())
                    .collect(Collectors.toMap(DeliveryChallanDTO.ItemDTO::getItemId, i -> i));

            for (DeliveryChallanItem existingItem : challan.getItems()) {

                DeliveryChallanDTO.ItemDTO itemDTO = dtoItemMap.get(existingItem.getItemId());
                if (itemDTO == null) {
                    // No matching DTO for this itemId → skip
                    continue;
                }

                // 👉 If you want to adjust stock.qtyDelivered here based on qty change,
                // you could compute delta = newQtyToBeSupplied - oldQtyToBeSupplied and apply on Stock.

                // Update editable fields
                existingItem.setDescription(itemDTO.getDescription());
                existingItem.setHsn(itemDTO.getHsn());
                existingItem.setQtyOrdered(itemDTO.getQtyOrdered());
                existingItem.setQtySupplied(itemDTO.getQtySupplied());
                existingItem.setQtyToBeSupplied(itemDTO.getQtyToBeSupplied());
                existingItem.setType(itemDTO.getType());

                // GPO
                if (itemDTO.getItemIdGpo() != null) {
                    GeneratePoProduct gpo = generatePoItemRepository
                            .findById(itemDTO.getItemIdGpo())
                            .orElse(null);
                    existingItem.setItemIdGpo(gpo);
                } else {
                    existingItem.setItemIdGpo(null);
                }

                // Box, part, serial
                existingItem.setBox(itemDTO.getBox() != null ? itemDTO.getBox() : 0);
                existingItem.setPartNo(itemDTO.getPartNo());
                existingItem.setSerialNo(itemDTO.getSerialNo());

                // (Optional) If later you want to update Stock link:
                // if (itemDTO.getStockId() != null && itemDTO.getStockPoNumber() != null) { ... }
            }
        }

        // 5️⃣ Recalculate totals from updated items
        int totalQty = 0;
        int totalBox = 0;
        double totalMeter = 0.0;

        if (challan.getItems() != null) {
            for (DeliveryChallanItem it : challan.getItems()) {
                totalQty += safeInt(it.getQtyToBeSupplied());
                totalBox += safeInt(it.getBox());
                if ("meter".equalsIgnoreCase(it.getType())) {
                    totalMeter += safeInt(it.getQtySupplied());
                }
            }
        }

        challan.setTotalQty(totalQty);
        challan.setTotalBox(totalBox);
        challan.setTotalMeter(totalMeter);
        challan.setTotalAmount(dto.getTotalAmount());

        // 6️⃣ Save challan
        deliveryChallanRepo.save(challan);

        // 7️⃣ Re-evaluate DC/DS status based on Stock
        List<Stock> stockList = stockRepository.findByStockId_PoNumber(po_number.getPoNumber());

        boolean allDelivered = stockList.stream()
                .allMatch(s -> safeInt(s.getQtyOrdered()) == safeInt(s.getQtyDelivered()));

        challan.setStatus(allDelivered ? "DC" : "DS");
        deliveryChallanRepo.save(challan);

        // Update PO status too
        statusUpdatePoService.updatePurchaseOrderStatus(po_number);

        return "Updated Delivery Challan";
    }
    
    
    
    
    
    
    
    
//    @Transactional
//    public String saveChallan(DeliveryChallanDTO dto) {
//
//    	 DeliveryChallan challan = new DeliveryChallan();
//         challan.setChallanNo(dto.getChallanNo());
//         challan.setChallanDate(dto.getChallanDate());
//         challan.setDeliveryType(dto.getDeliveryType());
//         challan.setShipTo(dto.getShipTo());
//         challan.setCourierName(dto.getCourierName());
//         challan.setCourierPodNo(dto.getCourierPodNo());
//         challan.setVehicleNo(dto.getVehicleNo());
//         PurchaseOrder po_number=poOrderRepo.findByPoNumber(dto.getPoNumber())
//         		.orElseThrow(()-> new RuntimeException("Purchase Order not found"+dto.getPoNumber()));
//
//         challan.setPoNumber(po_number);
//         Vendor vendor = vendorRepository.findById(dto.getVendorId())
//                 .orElseThrow(() -> new RuntimeException("Vendor not found with id: " + dto.getVendorId()));
//
//         challan.setVendor(vendor);
//
//         challan.setAddress1(dto.getAddress1());
//         challan.setAddress2(dto.getAddress2());
//         
//         challan.setDistrict(dto.getDistrict());
//         challan.setState(dto.getState());
//         challan.setPincode(dto.getPincode());
//         
//         challan.setTotalQty(dto.getTotalQty());
//         challan.setTotalMeter(dto.getTotalMeter());
//         challan.setTotalBox(dto.getTotalBox());
//         
//         challan.setRecStatus("start");
//
//         List<DeliveryChallanItem> items = new ArrayList<>();
//         int totalQty = 0, totalBox = 0;
//         double totalMeter = 0;
//
//         String lastDeliveryChallanItemId = deliveryChallanItemRepo.findLastDeliveryChallanItemId();
//		    int startDeliveryChallanItemId  = (lastDeliveryChallanItemId != null) ? Integer.parseInt(lastDeliveryChallanItemId.substring(2)) + 1 : 1;
//		    AtomicInteger nextDeliveryChallanItemId = new AtomicInteger(startDeliveryChallanItemId);
//
//         for (DeliveryChallanItemDTO itemDto : dto.getItems()) {
//             DeliveryChallanItem item = new DeliveryChallanItem();
//             String newDeliveryChallanItemId = "DC" + nextDeliveryChallanItemId.getAndIncrement();
//
//
////           
//		        
//		        stockItemsRepository.findById(itemDto.getStockItemId()).ifPresent(stocksItem -> {
//	                Integer customerOrderedQty = stocksItem.getStock().getQty();
//	                Integer customerDeliveredQty=stocksItem.getStock().getQtyDelivered();
//	                if(customerDeliveredQty==null)
//	                {
//	                	customerDeliveredQty=0;
//	                }
//	                
//	                Integer qtyToBeSupplied=0;
//	                if(itemDto.getQtyToBeSupplied()==null)
//	                {
//	                	qtyToBeSupplied=0;
//	                	
//	                }
//	                else {
//	                	{
//	                		qtyToBeSupplied=(Integer)itemDto.getQtyToBeSupplied();
//	                	}
//					}
//	                Integer newCustomerDeliveredQty=customerDeliveredQty+qtyToBeSupplied;
//	                
//	                stocksItem.getStock().setQtyDelivered(newCustomerDeliveredQty);
//
//	                
//	            });
//		        
//             item.setItemId(newDeliveryChallanItemId);
//             item.setDescription(itemDto.getDescription());
//             item.setHsn(itemDto.getHsn());
//             item.setQtyOrdered(itemDto.getQtyOrdered());
//             item.setQtySupplied(itemDto.getQtySupplied());
//             item.setQtyToBeSupplied(itemDto.getQtyToBeSupplied());
//             item.setType(itemDto.getType());
//             
//             GeneratePoProduct gpo = null;
//             if (itemDto.getItemIdGpo() != null) {
//                 gpo = generatePoItemRepository.findById(itemDto.getItemIdGpo()).orElse(null);
//             }
//             
//             item.setItemIdGpo(gpo);
//             
//             if((itemDto.getBox())==null)
//             {
//            	 item.setBox(0);
//             }
//             else {
//            	 item.setBox(itemDto.getBox());
//			}
//             
//             item.setPartNo(itemDto.getPartNo());
//             item.setSerialNo(itemDto.getSerialNo());
//             item.setChallan(challan);
//             items.add(item);
//
////             totalQty += itemDto.getQtySupplied();
//             
//             totalQty += safeInt(itemDto.getQtyToBeSupplied());
////           
////             totalBox += safeInt(itemDto.getBox());
//             
//             
//             if ("meter".equalsIgnoreCase(itemDto.getType())) {
////                 totalMeter += itemDto.getQtySupplied();
//                 totalMeter += safeInt(itemDto.getQtySupplied());
//             }
//         }
//
//         challan.setTotalQty(totalQty);
//         challan.setTotalBox(totalBox);
//         challan.setTotalMeter(totalMeter);
//         challan.setTotalAmount(dto.getTotalAmount());
//         challan.setItems(items);
//        DeliveryChallan saved   = deliveryChallanRepo.save(challan);
//        
//        
//        DeliveryChallan savedDeliveryChallan = deliveryChallanRepo.save(challan);
//
//     // 🔹 After saving challan → update GeneratePo delivery status
//     if (savedDeliveryChallan.getItems() != null && !savedDeliveryChallan.getItems().isEmpty()) {
//         GeneratePo generatePo = null;
//
//         boolean allDelivered = true;
//         boolean anyDelivered = false;
//
//         for (DeliveryChallanItem item : savedDeliveryChallan.getItems()) {
//             GeneratePoProduct gpo = item.getItemIdGpo();
//             if (gpo != null) {
//                 generatePo = gpo.getGeneratePoProduct(); // parent GeneratePo
//
//                 Integer ordered = item.getQtyOrdered() != null ? item.getQtyOrdered() : 0;
//                 Integer supplied = item.getQtySupplied() != null ? item.getQtySupplied() : 0;
//
//                 if (!ordered.equals(supplied)) {
//                     allDelivered = false;  // at least one pending
//                 }
//                 if (supplied > 0) {
//                     anyDelivered = true;
//                 }
//             }
//         }
//
//         if (generatePo != null) {
//             if (allDelivered) {
//                 generatePo.setStatus("DEL C"); // Delivery Completed
//             } else if (anyDelivered) {
//                 generatePo.setStatus("DEL S"); // Delivery Started / Partial
//             } else {
//                 generatePo.setStatus("DEL N"); // Not delivered
//             }
//             generatePoRepository.save(generatePo);
//         }
//     }
//     return saved.getChallanNo();
//        
//    }
    private int safeInt(Integer value) {
        return value != null ? value : 0;
    }
    
    /** PRINT ONLY – takes id, returns PDF bytes */
    public byte[] generateChallanPdf(String id) throws Exception {
        return reportService.generateChallanReport(id);
    }
    
    
    

    // NIkhil Start
    
//    public List<Map<String, Object>> getAllChallansForView() {
//        List<DeliveryChallan> challans = deliveryChallanRepo.findAll();
//        List<Map<String, Object>> result = new ArrayList<>();
//
//        for (DeliveryChallan c : challans) {
//            Map<String, Object> map = new HashMap<>();
////            map.put("id", c.getId());
////            map.put("distributor", c.getReceivedPo());   // assuming receivedPo represents distributor info
//            map.put("receivedPo", c.getReceivedPo());
//            map.put("deliverytype", c.getDeliveryType());
//            map.put("challanNo", c.getChallanNo());
//            map.put("challanDate", c.getChallanDate());
//            map.put("shipTo", c.getShipTo());
//            map.put("address1", c.getAddress1());
//            map.put("address2", c.getAddress2());
////            map.put("address3", c.getAddress3());
//            map.put("state", c.getState());
//            map.put("district", c.getDistrict());
//            map.put("pincode", c.getPincode());
//            result.add(map);
//        }
//
//        return result;
//    }

    
    
 // ✅ Fetch all Challans
    public List<DeliveryChallan> getAllChallans() {
        return deliveryChallanRepo.findAll();
    }

    // ✅ Fetch Challan by ID (with items)
    public DeliveryChallan getChallanById(String id) {
        return deliveryChallanRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Challan not found with id: " + id));
    }

 // Update challan
//    public DeliveryChallan updateChallan(String id, DeliveryChallan challanData) {
//        DeliveryChallan existing = getChallanById(id);
//
//        // ✅ update metadata
//        existing.setChallanNo(challanData.getChallanNo());
//        existing.setChallanDate(challanData.getChallanDate());
////        existing.setDistributor(challanData.getDistributor());
//        existing.setReceivedPo(challanData.getReceivedPo());
//        existing.setIssuedPo(challanData.getIssuedPo());
////        existing.setInvoiceNo(challanData.getInvoiceNo());
//
//        // ✅ clear old items and add new ones
//        deliveryChallanItemRepo.deleteAll(existing.getItems());
//        for (DeliveryChallanItem item : challanData.getItems()) {
//            item.setChallan(existing); // maintain relationship
//        }
//        existing.setItems(challanData.getItems());
//
//        return deliveryChallanRepo.save(existing);
//    }
    
    // ✅ Save / Update Challan with Items
    public DeliveryChallan saveOrUpdateChallan(DeliveryChallan challan) {
        // save challan first
        DeliveryChallan saved = deliveryChallanRepo.save(challan);

        // save items (link back to challan)
        if (challan.getItems() != null) {
            for (DeliveryChallanItem item : challan.getItems()) {
                item.setChallan(saved); // maintain relation
                deliveryChallanItemRepo.save(item);
            }
        }

        return saved;
    }

    // ✅ Delete Challan by ID
    public void deleteChallan(String id) {
        deliveryChallanRepo.deleteById(id);
    }

    // ✅ Get distinct Received POs
    public List<String> getAllReceivedPoNumbers() {
        return deliveryChallanRepo.findAllReceivedPoNumbers();
    }
    
   
    
    
    public List<DeliveryChallan> findByReceivedPo(String poNumber) {
//        return deliveryChallanRepo.findByReceivedPo(poNumber);
    	 PurchaseOrder po_number=poOrderRepo.findByPoNumber(poNumber)
         		.orElseThrow(()-> new RuntimeException("Purchase Order not found"+poNumber));
         
       

    	
        return deliveryChallanRepo.findByPoNumber(po_number);
//        return null;
    }
    
//    public List<DeliveryChallanInfoDTO> getChallanItemsWithDistrict(String challanNo) {
//
//        DeliveryChallan challan = deliveryChallanRepo.findByChallanNo(challanNo);
//
//        String district = challan.getDistrict();
//
//    
//        List<DeliveryChallanItem> items = challan.getItems();
//
//        // 3. Map to DTO
//        List<DeliveryChallanInfoDTO> result = new ArrayList<>();
//        for (DeliveryChallanItem item : items) {
//            DeliveryChallanInfoDTO dto = new DeliveryChallanInfoDTO();
//            dto.setDescription(item.getDescription());
////            dto.setSerialno(item.getSerialNo());
//            dto.setSerialno(item.getItemIdGpo()
//            dto.setDistrict(district);
//            result.add(dto);
//        }
//
//        
//        return result;
//    }
    
    public List<DeliveryChallanInfoDTO> getChallanItemsWithDistrict(String challanNo) {
        // 1. Find DeliveryChallan
        DeliveryChallan challan = deliveryChallanRepo.findByChallanNo(challanNo);
        if (challan == null) {
            return new ArrayList<>();
        }

        
        String address1="";
        String address2="";
        String state="";
        String district = "";
        String pincode = "";
        String other_address="";
        String customer_or_office_address="";
        String customerOfficeId="";
        String customerId="";
        String stockId="";
        if(challan.getDeliveryType().equalsIgnoreCase("Other Address"))
        {
//        	address1=challan.getAddress1();
//        	address2=challan.getAddress2();
//        	state=challan.getState();
//        	pincode=challan.getPincode();
//        	
//        	district=challan.getDistrict();
        	other_address="yes";
        	
        }
        else {
        	if(challan.getPoNumber().getCustomerOfficeId()!=null)
        	{
        		district=challan.getPoNumber().getCustomerOfficeId().getOfficeDistrict();
    			address1=challan.getPoNumber().getCustomerOfficeId().getOfficeAddress1();
            	address2=challan.getPoNumber().getCustomerOfficeId().getOfficeAddress2();
            	state=challan.getPoNumber().getCustomerOfficeId().getOfficeState();
            	pincode=""+challan.getPoNumber().getCustomerOfficeId().getOfficePincode();
            	other_address="no";
            	customerOfficeId=challan.getPoNumber().getCustomerOfficeId().getCustomerOfficeId();
            	customerId=challan.getPoNumber().getCustomer().getCustomerID();
            	customer_or_office_address="office";
        	}
        	else {
        		district=challan.getPoNumber().getCustomer().getCustomerDistrict();
    			address1=challan.getPoNumber().getCustomer().getCustomerAddress1();
            	address2=challan.getPoNumber().getCustomer().getCustomerAddress2();
            	state=challan.getPoNumber().getCustomer().getCustomerState();
            	pincode=""+challan.getPoNumber().getCustomer().getCustomerPincode();
            	other_address="no";
            	customerOfficeId="";
            	customerId=challan.getPoNumber().getCustomer().getCustomerID();
            	customer_or_office_address="customer";
			}
			
		}

        
        
        // 2. Get items from challan
        List<DeliveryChallanItem> items = challan.getItems();

        List<DeliveryChallanInfoDTO> result = new ArrayList<>();

        // 3. Iterate over challan items
        for (DeliveryChallanItem item : items) {
            DeliveryChallanInfoDTO dto = new DeliveryChallanInfoDTO();
            dto.setDescription(item.getDescription());
            dto.setDistrict(district);
            
            dto.setAddress1(address1);
            dto.setAddress2(address2);
            dto.setState(state);
            dto.setPincode(pincode);
            dto.setOtherAddress(other_address);
            dto.setCustomerOrOfficeAddress(customer_or_office_address);
            dto.setCustomerOfficeId(customerOfficeId);
            dto.setCustomerId(customerId);
            
            
            dto.setItemIdGpo(item.getItemIdGpo().getItemId());

            String itemIdGpoDc=item.getItemIdGpo().getItemId();
            GeneratePoProduct gpoProduct = item.getItemIdGpo();
            Stock stck=stockRepository.findByItemIdGpo(gpoProduct).orElse(null);
            String serialNumbers = stck.getItems()
                    .stream()
                    .map(StockItems::getSerialNo)
                    .filter(Objects::nonNull)
                    .collect(Collectors.joining(", "));

            dto.setSerialno(serialNumbers);
//            dto.setStockId(stck.getStockId());
            dto.setStockId(stck.getStockId().getStockId());
            // 4. Get GeneratePoProduct reference
         
            result.add(dto);
        }

        return result;
    }
    
//    public List<DeliveryChallanDTO> getAllDeliveryChallan() {
//        List<DeliveryChallan> allDeliveryChallan= deliveryChallanRepo.findAll();
//
//        return allDeliveryChallan.stream().map(order -> {
//        	DeliveryChallanDTO dto = new DeliveryChallanDTO();
//
//            // Top-level PO details
//        	
//        	
//        	dto.setChallanNo(order.getChallanNo());
//        	
//        	dto.setChallanDate(order.getChallanDate());
////        	dto.setVendorId(order.getVendor().getVendorId());
//        	dto.setPoNumber(order.getPoNumber().getPoNumber());
//        	dto.setCustomerName(order.getPoNumber().getCustomer().getCustomerName());
//        	
//        	dto.setDeliveryType(order.getDeliveryType());
//        	dto.setShipTo(order.getShipTo());
//        	dto.setCourierName(order.getCourierName());
//        	dto.setCourierPodNo(order.getCourierPodNo());
//        	dto.setVehicleNo(order.getVehicleNo());
//        	
//        	dto.setTotalQty(order.getTotalQty());
//        	dto.setTotalAmount(order.getTotalAmount());
//        	dto.setTotalMeter(order.getTotalMeter());
//        	dto.setTotalBox(order.getTotalBox());
//        	dto.setSelectedYearId(order.getFyId().getFyId());
//        	
//        	dto.setEnteredAmount(order.getEnteredAmount());
//        	
////        	dto.setAddress1(order.getAddress1());
////        	dto.setAddress2(order.getAddress2());
////        	dto.setState(order.getState());
////        	dto.setDistrict(order.getDistrict());
////        	dto.setPincode(order.getPincode());
//        	
//        	
//        	
//        	
//            // 📦 Product Items
//            List<DeliveryChallanItemDTO> itemDTOs = Optional.ofNullable(order.getItems()).orElse(null).stream()
//                .map(item -> {
//                	DeliveryChallanItemDTO itemDto = new DeliveryChallanItemDTO();
//                    itemDto.setBox(item.getBox());
//                    itemDto.setDescription(item.getDescription());
////                    itemDto.setGpoItemId(item.getItemIdGpo().getItemId());
//                    itemDto.setHsn(item.getHsn());
//                    itemDto.setPartNo(item.getPartNo());
//                    itemDto.setQtyOrdered(item.getQtyOrdered());
//                    itemDto.setQtySupplied(item.getQtyToBeSupplied());
////                    itemDto.setStockItemId(item.getS
//                    itemDto.setType(item.getType());
//                    itemDto.setSerialNo(item.getSerialNo());
//                    
//                    return itemDto;
//                })
//                .collect(Collectors.toList());
//            dto.setItems(itemDTOs);
//
//
//            return dto;
//        }).collect(Collectors.toList());
//    }
    
    
    public List<DeliveryChallanDTO> getAllDeliveryChallan() {

        List<DeliveryChallan> all = deliveryChallanRepo.findAll();

        return all.stream().map(order -> {

            DeliveryChallanDTO dto = new DeliveryChallanDTO();

            // -----------------------------------
            // BASIC DELIVERY CHALLAN FIELDS
            // -----------------------------------
            dto.setChallanNo(order.getChallanNo());
            dto.setChallanDate(order.getChallanDate());

            dto.setPoNumber(order.getPoNumber().getPoNumber());
            dto.setCustomerName(order.getPoNumber().getCustomer().getCustomerName());

            dto.setDeliveryType(order.getDeliveryType());
            dto.setShipTo(order.getShipTo());
            dto.setCourierName(order.getCourierName());
            dto.setCourierPodNo(order.getCourierPodNo());
            dto.setVehicleNo(order.getVehicleNo());

            dto.setTotalQty(order.getTotalQty());
            dto.setTotalAmount(order.getTotalAmount());
            dto.setTotalMeter(order.getTotalMeter());
            dto.setTotalBox(order.getTotalBox());

            dto.setSelectedYearId(order.getFyId().getFyId());
            dto.setEnteredAmount(order.getEnteredAmount());

//            dto.setAddress1(order.getAddress1());
//            dto.setAddress2(order.getAddress2());
//            dto.setState(order.getState());
//            dto.setDistrict(order.getDistrict());
//            dto.setPincode(order.getPincode());

            dto.setNotes(order.getNotes());
            dto.setPrintBox(order.getPrintBox());

            // ⭐ CUSTOMER OFFICE ID
            dto.setCustomerOfficeId(
                    order.getCustomerOffice() != null
                            ? order.getCustomerOffice().getCustomerOfficeId()
                            : null
            );

            // -----------------------------------
            // ITEMS (MAPPED TO INNER ItemDTO)
            // -----------------------------------
            List<DeliveryChallanDTO.ItemDTO> itemDTOs =
                    Optional.ofNullable(order.getItems()).orElse(List.of())
                            .stream()
                            .map(item -> {

                                DeliveryChallanDTO.ItemDTO i = new DeliveryChallanDTO.ItemDTO();

                                i.setItemId(item.getItemId());
                                i.setBox(item.getBox());
                                i.setDescription(item.getDescription());
                                i.setHsn(item.getHsn());

                                i.setPartNo(item.getPartNo());
                                i.setQtyOrdered(item.getQtyOrdered());
                                i.setQtySupplied(item.getQtySupplied());
                                i.setQtyToBeSupplied(item.getQtyToBeSupplied());
                                i.setSerialNo(item.getSerialNo());
                                i.setType(item.getType());

                                // ⭐ GPO Item ID
                                if (item.getItemIdGpo() != null) {
                                    i.setItemIdGpo(item.getItemIdGpo().getItemId());
                                }

                                // ⭐ STOCK (split composite key)
                                if (item.getStock() != null &&
                                        item.getStock().getStockId() != null) {

                                    i.setStockId(item.getStock().getStockId().getStockId());
                                    i.setStockPoNumber(item.getStock().getStockId().getPoNumber());
                                }

                                return i;
                            })
                            .collect(Collectors.toList());

            dto.setItems(itemDTOs);

            return dto;
        }).collect(Collectors.toList());
    }
    
    
    
//    public DeliveryChallanDTO getSingleDeliveryChallan(String challanNo) {
//        DeliveryChallan order= deliveryChallanRepo.findById(challanNo).orElse(null);
//
//        if (order == null) {
//            return null; // or throw exception if you prefer
//        }
//
//        DeliveryChallanDTO dto = new DeliveryChallanDTO();
//
//        
////        return allDeliveryChallan.stream().map(order -> {
////        	DeliveryChallanDTO dto = new DeliveryChallanDTO();
//
//            // Top-level PO details
//        	
//        	
//        	dto.setChallanNo(order.getChallanNo());
//        	
//        	dto.setChallanDate(order.getChallanDate());
////        	dto.setVendorId(order.getVendor().getVendorId());
//        	dto.setPoNumber(order.getPoNumber().getPoNumber());
//        	dto.setCustomerName(order.getPoNumber().getCustomer().getCustomerName());
//        	
//        	dto.setDeliveryType(order.getDeliveryType());
//        	dto.setShipTo(order.getShipTo());
//        	dto.setCourierName(order.getCourierName());
//        	dto.setCourierPodNo(order.getCourierPodNo());
//        	dto.setVehicleNo(order.getVehicleNo());
//        	
//        	dto.setTotalQty(order.getTotalQty());
//        	dto.setTotalAmount(order.getTotalAmount());
//        	dto.setTotalMeter(order.getTotalMeter());
//        	dto.setTotalBox(order.getTotalBox());
//        	dto.setSelectedYearId(order.getFyId().getFyId());
//        	dto.setFinancialYear(order.getFyId());
//        	
//        	dto.setEnteredAmount(order.getEnteredAmount());
//        	
////        	dto.setAddress1(order.getAddress1());
////        	dto.setAddress2(order.getAddress2());
////        	dto.setState(order.getState());
////        	dto.setDistrict(order.getDistrict());
////        	dto.setPincode(order.getPincode());
//        	
//        	
//        	
//        	
//            // 📦 Product Items
//            List<DeliveryChallanItemDTO> itemDTOs = Optional.ofNullable(order.getItems()).orElse(null).stream()
//                .map(item -> {
//                	DeliveryChallanItemDTO itemDto = new DeliveryChallanItemDTO();
//                    itemDto.setBox(item.getBox());
//                    itemDto.setDescription(item.getDescription());
////                    itemDto.setGpoItemId(item.getItemIdGpo().getItemId());
//                    itemDto.setHsn(item.getHsn());
//                    itemDto.setPartNo(item.getPartNo());
//                    itemDto.setQtyOrdered(item.getQtyOrdered());
//                    itemDto.setQtySupplied(item.getQtySupplied());
//                    itemDto.setQtyToBeSupplied(item.getQtyToBeSupplied());
////                    itemDto.setStockItemId(item.getS
//                    itemDto.setType(item.getType());
//                    itemDto.setSerialNo(item.getSerialNo());
//                    
//                    itemDto.setItemIdGpo(item.getItemIdGpo().getItemId());
//                    
//                    return itemDto;
//                })
//                .collect(Collectors.toList());
//            dto.setItems(itemDTOs);
//
//
//            return dto;
////        }).collect(Collectors.toList());
//    }
    
    
    
    
    public DeliveryChallanDTO getSingleDeliveryChallan(String challanNo) {

        DeliveryChallan order = deliveryChallanRepo.findById(challanNo).orElse(null);
        if (order == null) return null;

        DeliveryChallanDTO dto = new DeliveryChallanDTO();

        // -----------------------------
        // BASIC DETAILS
        // -----------------------------
        dto.setChallanNo(order.getChallanNo());
        dto.setChallanDate(order.getChallanDate());

        dto.setPoNumber(order.getPoNumber().getPoNumber());
        dto.setCustomerName(order.getPoNumber().getCustomer().getCustomerName());

        dto.setDeliveryType(order.getDeliveryType());
        dto.setShipTo(order.getShipTo());
        dto.setCourierName(order.getCourierName());
        dto.setCourierPodNo(order.getCourierPodNo());
        dto.setVehicleNo(order.getVehicleNo());

        dto.setTotalQty(order.getTotalQty());
        dto.setTotalAmount(order.getTotalAmount());
        dto.setTotalMeter(order.getTotalMeter());
        dto.setTotalBox(order.getTotalBox());

        dto.setSelectedYearId(order.getFyId().getFyId());
        dto.setFinancialYear(order.getFyId());

        dto.setEnteredAmount(order.getEnteredAmount());

//        dto.setAddress1(order.getAddress1());
//        dto.setAddress2(order.getAddress2());
//        dto.setState(order.getState());
//        dto.setDistrict(order.getDistrict());
//        dto.setPincode(order.getPincode());

        dto.setNotes(order.getNotes());
        dto.setPrintBox(order.getPrintBox());

        // ⭐ CUSTOMER OFFICE ID
        dto.setCustomerOfficeId(
                order.getCustomerOffice() != null ? order.getCustomerOffice().getCustomerOfficeId() : null
        );

        // -----------------------------
        // ITEMS MAPPING (now using inner ItemDTO)
        // -----------------------------
        List<DeliveryChallanDTO.ItemDTO> itemDTOs =
                Optional.ofNullable(order.getItems()).orElse(List.of())
                        .stream()
                        .map(item -> {

                            DeliveryChallanDTO.ItemDTO i = new DeliveryChallanDTO.ItemDTO();

                            i.setItemId(item.getItemId());
                            i.setBox(item.getBox());
                            i.setDescription(item.getDescription());
                            i.setHsn(item.getHsn());

                            i.setPartNo(item.getPartNo());
                            i.setQtyOrdered(item.getQtyOrdered());
                            i.setQtySupplied(item.getQtySupplied());
                            i.setQtyToBeSupplied(item.getQtyToBeSupplied());
                            i.setSerialNo(item.getSerialNo());
                            i.setType(item.getType());

                            // GPO item
                            if (item.getItemIdGpo() != null) {
                                i.setItemIdGpo(item.getItemIdGpo().getItemId());
                            }

                            // ⭐ STOCK (split into two fields)
                            if (item.getStock() != null) {
                                i.setStockId(item.getStock().getStockId().getStockId());
                                i.setStockPoNumber(item.getStock().getStockId().getPoNumber());
                            }

                            return i;
                        })
                        .collect(Collectors.toList());

        dto.setItems(itemDTOs);

        return dto;
    }

    
    public void deleteByChallanNo(String challanNo) {
        // Step 1: Fetch the challan and its items
        DeliveryChallan dc = deliveryChallanRepo.findByChallanNo(challanNo);
//        if (dc == null) {
//            throw new EntityNotFoundException("Delivery Challan not found: " + challanNo);
//        }

        // Step 2: For each item, reduce qtyDelivered in Stock
        for (DeliveryChallanItem item : dc.getItems()) {
            String partNo = item.getPartNo();
            Integer qtySupplied = item.getQtyToBeSupplied();

//            if (partNo == null || qtySupplied == null) continue;

            // Find stock entry by part number and PO (optional: include vendorPoNumber if needed)
            Stock stock = stockRepository.findByItemIdGpo_ItemId(item.getItemIdGpo().getItemId());
            if (stock != null && stock.getQtyDelivered() != null) {
                int updatedQty = stock.getQtyDelivered() - qtySupplied;
                stock.setQtyDelivered(Math.max(updatedQty, 0)); // Prevent negative
                stockRepository.save(stock);
            }
        }

        // Step 3: Delete the challan
        deliveryChallanRepo.delete(dc);
    }
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
//    [[[[[[[[[[[[[[[[]]]]]]]]]]]]]]]]
    
//  [[[[[[[[[[[[[[[[[[[[[new code]]]]]]]]]]]]]]]]]]]]]
  
  @Autowired
  private ItemLocationRepository itemLocationRepository;
  
  @Transactional
  private void createInitialItemLocationRecords(DeliveryChallan challan) {
      if (challan == null || challan.getItems() == null || challan.getItems().isEmpty()) {
          return; 
      }

      // --- 1. DETERMINE FINAL LOCATION/CUSTOMER DETAILS ---
      String poId = challan.getPoNumber().getPoNumber();
      String challanId = challan.getChallanNo();

      String address1 = null;
      String address2 = null;
      String state = null;
      String district = null;
      String pinCode = null;
      Long contact = null;
      
      CustomerOfficeMaster customerOfficeMaster = null; 
      
      // Logic to determine address and customerOfficeMaster entity
      if (challan.getDeliveryType().equalsIgnoreCase("Other Address")) {
          // Case 1: Other Address
//          address1 = challan.getAddress1();
//          address2 = challan.getAddress2();
//          state = challan.getState();
//          district = challan.getDistrict();
//          pinCode = challan.getPincode(); 
          
      } else {
          // Case 2/3: Customer Office or Customer Master address
          
          if (challan.getPoNumber().getCustomerOfficeId() != null) {
              // Case 2: Customer Office Address
              customerOfficeMaster = challan.getPoNumber().getCustomerOfficeId();
              
              district = customerOfficeMaster.getOfficeDistrict();
              address1 = customerOfficeMaster.getOfficeAddress1();
              address2 = customerOfficeMaster.getOfficeAddress2();
              state = customerOfficeMaster.getOfficeState();
              pinCode = String.valueOf(customerOfficeMaster.getOfficePincode()); 
              contact = customerOfficeMaster.getOfficerContact();
              
          } else {
              // Case 3: Customer Master Address
              CustomerMaster customer = challan.getPoNumber().getCustomer();
              
              district = customer.getCustomerDistrict();
              address1 = customer.getCustomerAddress1();
              address2 = customer.getCustomerAddress2();
              state = customer.getCustomerState();
              pinCode = String.valueOf(customer.getCustomerPincode());
              contact = customer.getCustomerContact();
          }
      }
      
      // --- 2. ITERATE ITEMS, SPLIT SERIALS, AND SAVE INDIVIDUAL ItemLocation RECORDS ---
      List<ItemLocation> entitiesToSave = new ArrayList<>();
      
      // Set to track unique combinations of (Stock ID + Serial No.) to prevent duplicate primary keys
      Set<String> processedSerials = new HashSet<>(); 

      for (DeliveryChallanItem dcItem : challan.getItems()) {
          
          // Ensure we have a GPO product ID and Serial Numbers to proceed
          if (dcItem.getItemIdGpo() == null || dcItem.getSerialNo() == null || dcItem.getSerialNo().trim().isEmpty()) {
              continue;
          }

          // Fetch the Stock entity to get the Stock ID for the composite key
          Stock stock = stockRepository.findByItemIdGpo(dcItem.getItemIdGpo()).orElse(null);
          if (stock == null) continue;
//          String stockId = stock.getStockId();
          String stockId = stock.getStockId().getStockId();
          
          // CRITICAL FIX: Split the aggregated serial number string from the Challan Item
          // Splits by comma, followed by zero or more spaces.
          String[] serialArray = dcItem.getSerialNo().split(",\\s*");

//          for (String serial : serialArray) {
//              String trimmedSerial = serial.trim();
//              if (trimmedSerial.isEmpty()) continue; 
//              
//              // Create a unique key for tracking duplicates
//              String uniqueKey = stockId + "-" + trimmedSerial;
//              
//              // 🎯 Check for duplicates before attempting to save
//              if (processedSerials.contains(uniqueKey)) {
//                  // Log/handle the duplicate if necessary and skip to the next serial
//                  continue; 
//              }
//              
//              // Mark this combination as processed
//              processedSerials.add(uniqueKey);
//              
//              // Create the composite key for ItemLocation (PO ID, Stock ID, Challan ID, Serial No.)
//              ItemLocationId id = new ItemLocationId(
//                  poId,
//                  stockId, // This repeats for all serials under this DC item
//                  challanId, // This repeats for all serials under this DC item
//                  trimmedSerial // This is the unique identifier
//              );
//              
//              ItemLocation location = new ItemLocation();
//              location.setId(id);
//              
//              // Map Core Item Details
//              location.setItemDescription(dcItem.getDescription());
//              
//              // Map Location Details (These will repeat for all split rows)
//              location.setAddressLine1(address1);
//              location.setAddressLine2(address2);
//              location.setState(state);
//              location.setDistrict(district);
//              location.setPinCode(pinCode); 
//              location.setContact(contact);
//              
//              // Map Customer Office FK (This will repeat for all split rows)
//              location.setCustomerOfficeMaster(customerOfficeMaster);
//              
//              // Map Status Flags
//              location.setSaved(false);       
//              location.setAllocated(false);  
//              
//              entitiesToSave.add(location);
//          }
      }
      
      // --- 3. Save all new ItemLocation entities in bulk ---
      itemLocationRepository.saveAll(entitiesToSave);
  }
// Inside DeliveryChallanService class

//  @Transactional
//  public String saveChallan(DeliveryChallanDTO dto) {
//
//      DeliveryChallan challan = new DeliveryChallan();
//      challan.setChallanNo(dto.getChallanNo());
//      challan.setChallanDate(dto.getChallanDate());
//      challan.setDeliveryType(dto.getDeliveryType());
//      challan.setShipTo(dto.getShipTo());
//      challan.setCourierName(dto.getCourierName());
//      challan.setCourierPodNo(dto.getCourierPodNo());
//      challan.setVehicleNo(dto.getVehicleNo());
//
//      PurchaseOrder po_number = poOrderRepo.findByPoNumber(dto.getPoNumber())
//              .orElseThrow(() -> new RuntimeException("Purchase Order not found" + dto.getPoNumber()));
//
//      challan.setPoNumber(po_number);
//      challan.setVendor(null);
//
//      FinancialYear fy = financialYearRepository.findById(dto.getSelectedYearId()).orElse(null);
//      challan.setFyId(fy);
//
//      challan.setAddress1(dto.getAddress1());
//      challan.setAddress2(dto.getAddress2());
//      
//      challan.setDistrict(dto.getDistrict());
//      challan.setState(dto.getState());
//      challan.setPincode(dto.getPincode());
//      
//      challan.setTotalQty(dto.getTotalQty());
//      challan.setTotalMeter(dto.getTotalMeter());
//      challan.setTotalBox(dto.getTotalBox());
//      challan.setEnteredAmount(dto.getEnteredAmount());
//      challan.setPrintBox(dto.getPrintBox());
//      
//      challan.setRecStatus("start");
//
//      List<DeliveryChallanItem> items = new ArrayList<>();
//      int totalQty = 0; 
//      double totalMeter = 0;
//
//      String lastDeliveryChallanItemId = deliveryChallanItemRepo.findLastDeliveryChallanItemId();
//      int startDeliveryChallanItemId  = (lastDeliveryChallanItemId != null) ? Integer.parseInt(lastDeliveryChallanItemId.substring(2)) + 1 : 1;
//      AtomicInteger nextDeliveryChallanItemId = new AtomicInteger(startDeliveryChallanItemId);
//
//      for (DeliveryChallanItemDTO itemDto : dto.getItems()) {
//          DeliveryChallanItem item = new DeliveryChallanItem();
//          String newDeliveryChallanItemId = "DC" + nextDeliveryChallanItemId.getAndIncrement();
//
//          // Update StockItems (QtyDelivered logic)
//          stockItemsRepository.findById(itemDto.getStockItemId()).ifPresent(stocksItem -> {
//              Integer customerDeliveredQty = safeInt(stocksItem.getStock().getQtyDelivered());
//              Integer qtyToBeSupplied = safeInt(itemDto.getQtyToBeSupplied());
//              Integer newCustomerDeliveredQty = customerDeliveredQty + qtyToBeSupplied;
//              stocksItem.getStock().setQtyDelivered(newCustomerDeliveredQty);
//          });
//
//          item.setItemId(newDeliveryChallanItemId);
//          item.setDescription(itemDto.getDescription());
//          item.setHsn(itemDto.getHsn());
//          item.setQtyOrdered(itemDto.getQtyOrdered());
//          item.setQtySupplied(itemDto.getQtySupplied());
//          item.setQtyToBeSupplied(itemDto.getQtyToBeSupplied());
//          item.setType(itemDto.getType());
//          
//          GeneratePoProduct gpo = null;
//          
//          if (itemDto.getItemIdGpo() != null) {
//              gpo = generatePoItemRepository.findById(itemDto.getItemIdGpo()).orElse(null);
//          }
//          
//          item.setItemIdGpo(gpo);
//          
//          item.setBox(safeInt(itemDto.getBox()));
//          
//          item.setPartNo(itemDto.getPartNo());
//          item.setSerialNo(itemDto.getSerialNo());
////          item.setStock();
//          item.setChallan(challan);
//          items.add(item);
//
//          totalQty += safeInt(itemDto.getQtyToBeSupplied());
//          
//          if ("meter".equalsIgnoreCase(itemDto.getType())) {
//              totalMeter += safeInt(itemDto.getQtySupplied());
//          }
//      }
//
//      challan.setTotalQty(totalQty);
//      challan.setTotalMeter(totalMeter);
//      challan.setTotalAmount(dto.getTotalAmount());
//      challan.setItems(items);
//      
//      
//      // --- 1. Initial Save ---
//      DeliveryChallan saved = deliveryChallanRepo.save(challan);
//      String savedDeliveryChallanId = saved.getChallanNo();
//
//      // 🎯 NEW INTEGRATION: Create the initial ItemLocation records based on the saved Challan.
////      createInitialItemLocationRecords(saved);
//
//      // --- 2. Update Status ---
////      List<Stock> stockList = stockRepository.findByPoNumber(po_number);
//      List<Stock> stockList = stockRepository.findByStockId_PoNumber(po_number.getPoNumber());
//      
//      boolean allDelivered = stockList.stream()
//      	    .allMatch(s -> safeInt(s.getQtyOrdered()) == safeInt(s.getQtyDelivered()));
//
//      if (allDelivered) {
//          challan.setStatus("DC");
//      } else {
//          challan.setStatus("DS");
//      }
//      
//      // --- 3. Final Save of Challan (with updated status) ---
//      deliveryChallanRepo.save(challan);
//      
//      statusUpdatePoService.updatePurchaseOrderStatus(po_number);
//      
//      return savedDeliveryChallanId;
//  }
  
    
    
  

  @Autowired
  private CustomerOfficeMasterRepository customerOfficeMasterRepository;
//
//@Transactional
//public String saveChallan(DeliveryChallanDTO dto) {
//
//    DeliveryChallan challan = new DeliveryChallan();
//    challan.setChallanNo(dto.getChallanNo());
//    challan.setChallanDate(dto.getChallanDate());
//    challan.setDeliveryType(dto.getDeliveryType());
//    challan.setShipTo(dto.getShipTo());
//    challan.setCourierName(dto.getCourierName());
//    challan.setCourierPodNo(dto.getCourierPodNo());
//    challan.setVehicleNo(dto.getVehicleNo());
////    challan.setNotes(dto.getNotes());
//
//    // -----------------------
//    //  FETCH PURCHASE ORDER
//    // -----------------------
//    PurchaseOrder po_number = poOrderRepo.findByPoNumber(dto.getPoNumber())
//            .orElseThrow(() -> new RuntimeException("Purchase Order not found " + dto.getPoNumber()));
//
//    challan.setPoNumber(po_number);
//    challan.setVendor(null);
//
//    // -----------------------
//    //  FINANCIAL YEAR
//    // -----------------------
//    FinancialYear fy = financialYearRepository.findById(dto.getSelectedYearId()).orElse(null);
//    challan.setFyId(fy);
//
//    // -----------------------
//    //  ADDRESS FIELDS
//    // -----------------------
////    challan.setAddress1(dto.getAddress1());
////    challan.setAddress2(dto.getAddress2());
////    challan.setState(dto.getState());
////    challan.setDistrict(dto.getDistrict());
////    challan.setPincode(dto.getPincode());
//
//    challan.setTotalQty(dto.getTotalQty());
//    challan.setTotalMeter(dto.getTotalMeter());
//    challan.setTotalBox(dto.getTotalBox());
//    challan.setEnteredAmount(dto.getEnteredAmount());
//    challan.setPrintBox(dto.getPrintBox());
//    challan.setRecStatus("start");
//
//    // -------------------------------------------------
//    // ⭐ CUSTOMER OFFICE SELECTION (CORE NEW LOGIC)
//    // -------------------------------------------------
//    CustomerOfficeMaster selectedOffice = null;
//
//    if ("Same as Consignee Address".equalsIgnoreCase(dto.getShipTo())) {
//
//        // ⭐ CASE 1: Use PurchaseOrder's customer office
//        CustomerOfficeMaster defaultOffice = po_number.getCustomerOfficeId();
//        if (defaultOffice != null) {
//            selectedOffice = defaultOffice;
//        }
//
//    } else if ("Other Address".equalsIgnoreCase(dto.getShipTo())) {
//
//        // ⭐ CASE 2: Use selected office sent by frontend
//        if (dto.getCustomerOfficeId() != null && !dto.getCustomerOfficeId().isEmpty()) {
//            selectedOffice = customerOfficeMasterRepository
//                    .findById(dto.getCustomerOfficeId())
//                    .orElse(null);
//        }
//    }
//
//    challan.setCustomerOffice(selectedOffice);
//
//    // -----------------------
//    //  ITEMS LOOP
//    // -----------------------
//    List<DeliveryChallanItem> items = new ArrayList<>();
//    int totalQty = 0;
//    double totalMeter = 0;
//
//    String lastDeliveryChallanItemId = deliveryChallanItemRepo.findLastDeliveryChallanItemId();
//    int startDeliveryChallanItemId =
//            (lastDeliveryChallanItemId != null)
//                    ? Integer.parseInt(lastDeliveryChallanItemId.substring(2)) + 1
//                    : 1;
//
//    AtomicInteger nextDeliveryChallanItemId = new AtomicInteger(startDeliveryChallanItemId);
//
//    for (DeliveryChallanItemDTO itemDto : dto.getItems()) {
//        DeliveryChallanItem item = new DeliveryChallanItem();
//        String newDeliveryChallanItemId = "DC" + nextDeliveryChallanItemId.getAndIncrement();
//
//        // Update StockItems QtyDelivered
//        stockItemsRepository.findById(itemDto.getStockItemId()).ifPresent(stocksItem -> {
//            Integer delivered = safeInt(stocksItem.getStock().getQtyDelivered());
//            Integer supply = safeInt(itemDto.getQtyToBeSupplied());
//            stocksItem.getStock().setQtyDelivered(delivered + supply);
//        });
//
//        item.setItemId(newDeliveryChallanItemId);
//        item.setDescription(itemDto.getDescription());
//        item.setHsn(itemDto.getHsn());
//        item.setQtyOrdered(itemDto.getQtyOrdered());
//        item.setQtySupplied(itemDto.getQtySupplied());
//        item.setQtyToBeSupplied(itemDto.getQtyToBeSupplied());
//        item.setType(itemDto.getType());
//
//        GeneratePoProduct gpo = null;
//        if (itemDto.getItemIdGpo() != null) {
//            gpo = generatePoItemRepository.findById(itemDto.getItemIdGpo()).orElse(null);
//        }
//        item.setItemIdGpo(gpo);
//
//        item.setBox(safeInt(itemDto.getBox()));
//        item.setPartNo(itemDto.getPartNo());
//        item.setSerialNo(itemDto.getSerialNo());
//        item.setChallan(challan);
//
//        items.add(item);
//
//        totalQty += safeInt(itemDto.getQtyToBeSupplied());
//        if ("meter".equalsIgnoreCase(itemDto.getType())) {
//            totalMeter += safeInt(itemDto.getQtySupplied());
//        }
//    }
//
//    challan.setTotalQty(totalQty);
//    challan.setTotalMeter(totalMeter);
//    challan.setTotalAmount(dto.getTotalAmount());
//    challan.setItems(items);
//
//    // -----------------------
//    // INITIAL SAVE
//    // -----------------------
//    DeliveryChallan saved = deliveryChallanRepo.save(challan);
//    String savedDeliveryChallanId = saved.getChallanNo();
//
//    // -----------------------
//    // STATUS UPDATE
//    // -----------------------
//    List<Stock> stockList = stockRepository.findByStockId_PoNumber(po_number.getPoNumber());
//
//    boolean allDelivered = stockList.stream()
//            .allMatch(s -> safeInt(s.getQtyOrdered()) == safeInt(s.getQtyDelivered()));
//
//    challan.setStatus(allDelivered ? "DC" : "DS");
//
//    deliveryChallanRepo.save(challan);
//    statusUpdatePoService.updatePurchaseOrderStatus(po_number);
//
//    return savedDeliveryChallanId;
//}
  
  
  @Transactional
  public String saveChallan(DeliveryChallanDTO dto) {

      DeliveryChallan challan = new DeliveryChallan();
      challan.setChallanNo(dto.getChallanNo());
      challan.setChallanDate(dto.getChallanDate());
      challan.setDeliveryType(dto.getDeliveryType());
      challan.setShipTo(dto.getShipTo());
      challan.setCourierName(dto.getCourierName());
      challan.setCourierPodNo(dto.getCourierPodNo());
      challan.setVehicleNo(dto.getVehicleNo());
      challan.setNotes(dto.getNotes());

      // -------------------------------------------------
      // FETCH PURCHASE ORDER
      // -------------------------------------------------
      PurchaseOrder po = poOrderRepo.findByPoNumber(dto.getPoNumber())
              .orElseThrow(() -> new RuntimeException("Purchase Order not found: " + dto.getPoNumber()));
      challan.setPoNumber(po);
      challan.setVendor(null);

      // -------------------------------------------------
      // FINANCIAL YEAR
      // -------------------------------------------------
      FinancialYear fy = financialYearRepository.findById(dto.getSelectedYearId()).orElse(null);
      challan.setFyId(fy);

      // -------------------------------------------------
      // ADDRESS
      // -------------------------------------------------
//      challan.setAddress1(dto.getAddress1());
//      challan.setAddress2(dto.getAddress2());
//      challan.setState(dto.getState());
//      challan.setDistrict(dto.getDistrict());
//      challan.setPincode(dto.getPincode());

      challan.setTotalQty(dto.getTotalQty());
      challan.setTotalMeter(dto.getTotalMeter());
      challan.setTotalBox(dto.getTotalBox());
      challan.setEnteredAmount(dto.getEnteredAmount());
      challan.setPrintBox(dto.getPrintBox());
      challan.setRecStatus("start");

      // -------------------------------------------------
      // ⭐ FINAL CUSTOMER OFFICE LOGIC (workable fixed)
      // -------------------------------------------------
      CustomerOfficeMaster selectedOffice = null;

      // PRIORITY 1 — Always prefer frontend value if present
      if (dto.getCustomerOfficeId() != null && !dto.getCustomerOfficeId().isEmpty()) {
          selectedOffice = customerOfficeMasterRepository
                  .findById(dto.getCustomerOfficeId())
                  .orElse(null);
      }

      // PRIORITY 2 — Fallback to PO default if still null
      if (selectedOffice == null) {
          selectedOffice = po.getCustomerOfficeId();
      }

      challan.setCustomerOffice(selectedOffice);

      // -------------------------------------------------
      // ITEMS LOOP
      // -------------------------------------------------
      List<DeliveryChallanItem> items = new ArrayList<>();
      int totalQty = 0;
      double totalMeter = 0;

      String lastId = deliveryChallanItemRepo.findLastDeliveryChallanItemId();
      int startId = (lastId != null) ? Integer.parseInt(lastId.substring(2)) + 1 : 1;
      AtomicInteger nextId = new AtomicInteger(startId);

      for (DeliveryChallanDTO.ItemDTO itemDto : dto.getItems()) {

          DeliveryChallanItem item = new DeliveryChallanItem();
          item.setItemId("DC" + nextId.getAndIncrement());

          // -------------------------------------------------
          // ⭐ STOCK: FIXED (correctly split stockId + poNumber)
          // -------------------------------------------------
          if (itemDto.getStockId() != null && itemDto.getStockPoNumber() != null) {
              StockId stockKey = new StockId(
                      itemDto.getStockId(),
                      itemDto.getStockPoNumber()
              );

              Stock stock = stockRepository.findById(stockKey).orElse(null);
              item.setStock(stock);

              // Update delivered qty
              if (stock != null) {
                  int delivered = safeInt(stock.getQtyDelivered());
                  int supply = safeInt(itemDto.getQtyToBeSupplied());
                  stock.setQtyDelivered(delivered + supply);
              }
          }

          item.setDescription(itemDto.getDescription());
          item.setHsn(itemDto.getHsn());
          item.setQtyOrdered(itemDto.getQtyOrdered());
          item.setQtySupplied(itemDto.getQtySupplied());
          item.setQtyToBeSupplied(itemDto.getQtyToBeSupplied());
          item.setType(itemDto.getType());
          item.setBox(safeInt(itemDto.getBox()));
          item.setPartNo(itemDto.getPartNo());
          item.setSerialNo(itemDto.getSerialNo());

          // GPO mapping
          if (itemDto.getItemIdGpo() != null) {
              GeneratePoProduct gpo = generatePoItemRepository
                      .findById(itemDto.getItemIdGpo())
                      .orElse(null);
              item.setItemIdGpo(gpo);
          }

          item.setChallan(challan);
          items.add(item);

          // totals
          totalQty += safeInt(itemDto.getQtyToBeSupplied());
          if ("meter".equalsIgnoreCase(itemDto.getType())) {
              totalMeter += safeInt(itemDto.getQtySupplied());
          }
      }

      challan.setTotalQty(totalQty);
      challan.setTotalMeter(totalMeter);
      challan.setTotalAmount(dto.getTotalAmount());
      challan.setItems(items);

      // -------------------------------------------------
      // FIRST SAVE
      // -------------------------------------------------
      DeliveryChallan saved = deliveryChallanRepo.save(challan);

      // -------------------------------------------------
      // STATUS UPDATE
      // -------------------------------------------------
      List<Stock> stockList = stockRepository.findByStockId_PoNumber(po.getPoNumber());

      boolean allDelivered = stockList.stream()
              .allMatch(s -> safeInt(s.getQtyOrdered()) == safeInt(s.getQtyDelivered()));

      challan.setStatus(allDelivered ? "DC" : "DS");
      deliveryChallanRepo.save(challan);

      statusUpdatePoService.updatePurchaseOrderStatus(po);

      return saved.getChallanNo();
  }
  
  
    
    
    
    
    
    
}
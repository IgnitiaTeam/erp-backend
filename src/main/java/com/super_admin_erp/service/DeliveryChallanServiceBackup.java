//package com.super_admin_erp.service;
//
//import java.util.ArrayList;
//import java.util.HashMap;
//import java.util.List;
//import java.util.Map;
//import java.util.Optional;
//import java.util.concurrent.atomic.AtomicInteger;
//import java.util.stream.Collectors;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.HttpStatus;
//import org.springframework.stereotype.Service;
//import org.springframework.web.server.ResponseStatusException;
//
//import com.super_admin_erp.dto.DeliveryChallanDTO;
//import com.super_admin_erp.dto.DeliveryChallanInfoDTO;
//import com.super_admin_erp.dto.DeliveryChallanItemDTO;
//import com.super_admin_erp.model.DeliveryChallan;
//import com.super_admin_erp.model.DeliveryChallanItem;
//import com.super_admin_erp.model.GeneratePoProduct;
//import com.super_admin_erp.model.GeneratePo;
//import com.super_admin_erp.model.PoItem;
//import com.super_admin_erp.model.PurchaseOrder;
//import com.super_admin_erp.model.Stock;
//import com.super_admin_erp.model.StockItems;
//import com.super_admin_erp.model.Vendor;
//import com.super_admin_erp.repository.DeliveryChallanItemRepository;
//import com.super_admin_erp.repository.DeliveryChallanRepository;
//import com.super_admin_erp.repository.GeneratePoProductRepository;
//import com.super_admin_erp.repository.GeneratePoRepository;
//import com.super_admin_erp.repository.PurchaseOrderItemRepository;
//import com.super_admin_erp.repository.PurchaseOrderRepository;
//import com.super_admin_erp.repository.StockItemsRepository;
//import com.super_admin_erp.repository.StockRepository;
//import com.super_admin_erp.repository.VendorRepository;
//
//@Service
//public class DeliveryChallanServiceBackup {
//    @Autowired
//	public DeliveryChallanRepository deliveryChallanRepo;
//    
//    @Autowired 
//    private DeliveryChallanItemRepository deliveryChallanItemRepo;
//    
//    @Autowired 
//    private GeneratePoProductRepository generatePoItemRepository;
//    
//    @Autowired
//    private GeneratePoRepository generatePoRepository;
//    
//    @Autowired
//    private PurchaseOrderRepository poOrderRepo;
//    
//    @Autowired
//    public StockRepository stockRepository;
//    
//    @Autowired
//    private VendorRepository vendorRepository;
//    
//    @Autowired
//    private StockItemsRepository stockItemsRepository;
//    
//    @Autowired
//    private PurchaseOrderItemRepository purchaseOrderItemRepository;
//
//    public String getNextChallanNo() {
////        int next = deliveryChallanRepo.findTopByOrderByIdDesc()
////                .map(c -> Integer.parseInt(c.getChallanNo()))
////                .orElse(0) + 1;
////        return String.format("%04d", next);
//        
//        String lastId = deliveryChallanRepo.findLastDeliveryChallanNo();
//
//     // Start from 1 if table is empty
//     int startId = (lastId != null) ? Integer.parseInt(lastId) + 1 : 1;
//
//     AtomicInteger nextId = new AtomicInteger(startId);
//
//     // Convert to zero-padded string like "001", "002", ..., "100"
//     String newDeliveryChallanNo = String.format("%03d", nextId.getAndIncrement());
//     
//     return newDeliveryChallanNo;
//    }
//
//    
//   
////    public List<Map<String, Object>> getStockItemsWithOrderedQty(String po) {
////    	 PurchaseOrder po_number=poOrderRepo.findByPoNumber(po)
////         		.orElseThrow(()-> new RuntimeException("Purchase Order not found"+po));
////         
////       
////// 	    inspection.setPoNumber(po_number);
////
////        List<Stock> stocks = stockRepository.findByPoNumber(po_number);
////        Optional<GeneratePo> poProductOpt = Optional.ofNullable(generatePoItemRepo.findByGemPo(po));
//////        GeneratedPoProduct poProductOpt = generatePoItemRepo.findByGemPo(po);
////
////        Map<String, Integer> orderedQtyMap = new HashMap<>();
////        if (poProductOpt.isPresent()) {
////            for (GeneratePoItem item : poProductOpt.get().getItems()) {
////                orderedQtyMap.put(item.getPartNo(), item.getQty());
////            }
////        }
////
////        List<Map<String, Object>> result = new ArrayList<>();
////        for (Stock stock : stocks) {
////            Map<String, Object> map = new HashMap<>();
////            map.put("partNo", stock.getPartNo());
////            map.put("itemDescription", stock.getItemDescription());
////            map.put("qtyFromStock", stock.getQty());
////            map.put("qtyOrdered", orderedQtyMap.getOrDefault(stock.getPartNo(), 0));
////            result.add(map);
////        }
////
////        return result;
////    }
//    
//    
////    public List<Map<String, Object>> getSerialsAndHsnByPo(String po) {
////        List<StockItems> stockItems = stockItemsRepository.findByStock_ReceivedPo(po);
////        List<PurchaseOrderItem> poItems = purchaseOrderItemRepository.findByPurchaseOrder_PoNumber(po);
////
////        Map<String, String> hsnMap = new HashMap<>();
////        for (PurchaseOrderItem item : poItems) {
////            hsnMap.put(item.getProductName(), item.getHsnCode());
////        }
////
////        List<Map<String, Object>> response = new ArrayList<>();
////        for (StockItems si : stockItems) {
////            String partNo = si.getPartNo();
////            String serialNo = si.getSerialNo();
////            String itemDesc = si.getStock().getItemDescription();
////            String hsn = hsnMap.getOrDefault(itemDesc, "");
////
////            response.add(Map.of(
////                "partNo", partNo,
////                "serialNo", serialNo,
////                "itemDescription", itemDesc,
////                "hsn", hsn
////            ));
////        }
////        return response;
////    }
//    
//    
//    
//    
//   
//    
////    public List<Map<String, Object>> getSerialsAndHsnByPo(String po) {
////        List<StockItems> stockItems = stockItemsRepository.findByStock_ReceivedPo(po);
////        List<PurchaseOrderItem> poItems = purchaseOrderItemRepository.findByPurchaseOrder_PoNumber(po);
////        List<GeneratePoItem> poItemQtyList = generatePoItemRepository.findByPoProduct_GemPo(po);
////
////        // Map for HSN codes by item description
////        Map<String, String> hsnMap = new HashMap<>();
////        for (PurchaseOrderItem item : poItems) {
////            hsnMap.put(item.getProductName(), item.getHsnCode());
////        }
////
////        // Map for ordered qty by part number
////        Map<String, Integer> qtyOrderedMap = new HashMap<>();
////        for (GeneratePoItem gpi : poItemQtyList) {
////            qtyOrderedMap.put(gpi.getPartNo(), gpi.getQty());
////        }
////
////        List<Map<String, Object>> response = new ArrayList<>();
////        for (StockItems si : stockItems) {
////            String partNo = si.getPartNo();
////            String serialNo = si.getSerialNo();
////            String itemDesc = si.getStock().getItemDescription();
////            String hsn = hsnMap.getOrDefault(itemDesc, "");
////            Integer qtyOrdered = qtyOrderedMap.getOrDefault(partNo, 0);
////
////            response.add(Map.of(
////                "partNo", partNo,
////                "serialNo", serialNo,
////                "itemDescription", itemDesc,
////                "hsn", hsn,
////                "qtyOrdered", qtyOrdered
////            ));
////        }
////
////        return response;
////    }
//    public List<Map<String, Object>> getSerialsAndHsnByPo(String po) {
//    	
//   	 PurchaseOrder po_number=poOrderRepo.findByPoNumber(po)
//      		.orElseThrow(()-> new RuntimeException("Purchase Order not found"+po));
//      
//    	List<Stock> stock=stockRepository.findByPoNumber(po_number);
//        List<StockItems> stockItems = stockItemsRepository.findStockItemsByPoNumber(po_number);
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
//        // Map for HSN codes by item description
////        Map<String, String> hsnMap = new HashMap<>();
////        for (PurchaseOrderItem item : poItems) {
////            hsnMap.put(item.getProductName(), item.getHsnCode());
////        }
////        above is working below is new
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
//            Integer qtyOrdered = qtyOrderedMap.getOrDefault(partNo, 0);
//            Integer qtyFromStock=si.getStock().getQty();
//            
//            
//            
//            response.add(Map.of(
//            		"stockItemId",stockItemId,
//            		"gpoItemId",gpoItemId,
//                "partNo", partNo,
//                "serialNo", serialNo,
//                "itemDescription", itemDesc,
//                "hsn", hsn,
//                "qtyOrdered", qtyOrdered,
//                "qtyFromStock",qtyFromStock
//            ));
//        }
//
//        return response;
//    }
//    
//    
////    public List<Map<String, Object>> getSerialsHsnQtyByPo(String poNumber) {
////        List<Map<String, Object>> result = new ArrayList<>();
////
////        // Get Stock Items and their Serial Numbers
////        List<Stock> stockList = stockRepository.findByReceivedPo(poNumber);
////        Map<String, Integer> qtySuppliedMap = new HashMap<>();
////        Map<String, List<String>> serialMap = new HashMap<>();
////
////        for (Stock stock : stockList) {
////            String partNo = stock.getPartNo();
////            qtySuppliedMap.put(partNo, stock.getQty());
////
////            List<String> serials = stock.getItems().stream()
////                .map(StockItems::getSerialNo)
////                .toList();
////
////            serialMap.put(partNo, serials);
////        }
//
//        // Get GeneratePoItems (for qtyOrdered)
////        List<GeneratePoItem> poItems = generatePoItemRepository.findByPoProduct_GemPo(poNumber);
////        Map<String, Integer> qtyOrderedMap = poItems.stream()
////            .collect(Collectors.toMap(GeneratePoItem::getPartNo, GeneratePoItem::getQty));
////
////        // Get HSN code from PurchaseOrderItem
////        List<PoItem> poHsnItems = purchaseOrderItemRepository.findByPurchaseOrderPoNumber(poNumber);
//////        Map<String, String> hsnMap = poHsnItems.stream()
//////            .collect(Collectors.toMap(PurchaseOrderItem::getProductName, PurchaseOrderItem::getHsnCode));
////
////        // Build result
////        for (String partNo : qtySuppliedMap.keySet()) {
////            Map<String, Object> map = new HashMap<>();
////            map.put("partNo", partNo);
////            map.put("qtySupplied", qtySuppliedMap.get(partNo));
////            map.put("qtyOrdered", qtyOrderedMap.getOrDefault(partNo, 0));
//////            shubham 13-08-2025
////            //            map.put("hsnCode", hsnMap.getOrDefault(partNo, ""));
////            map.put("serialNumbers", serialMap.getOrDefault(partNo, List.of()));
////            result.add(map);
////        }
////
////        return result;
////    }
//    
//    
//    
//    @Autowired
//    private DeliveryChallanReportService reportService;
//    
////    public byte[] saveChallanAndGenerateReport(DeliveryChallanDTO dto) throws Exception {
////        DeliveryChallan challan = new DeliveryChallan();
////        challan.setChallanNo(dto.getChallanNo());
////        challan.setChallanDate(dto.getChallanDate());
////        challan.setDeliveryType(dto.getDeliveryType());
////        challan.setShipTo(dto.getShipTo());
////        challan.setCourierName(dto.getCourierName());
////        challan.setCourierPOD(dto.getCourierPOD());
////        challan.setVehicleNo(dto.getVehicleNo());
////        challan.setReceivedPo(dto.getReceivedPo());
////        challan.setIssuedPo(dto.getIssuedPo());
////        challan.setAddress1(dto.getAddress1());
////        challan.setAddress2(dto.getAddress2());
//////        challan.setAddress3(dto.getAddress3());
////        
////        challan.setDistrict(dto.getDistrict());
////        challan.setState(dto.getState());
////        challan.setPincode(dto.getPincode());
////        
////        challan.setTotalQty(dto.getTotalQty());
////        challan.setTotalMeter(dto.getTotalMeter());
////        challan.setTotalBox(dto.getTotalBox());
////
////        List<DeliveryChallanItem> items = new ArrayList<>();
////        int totalQty = 0, totalBox = 0;
////        double totalMeter = 0;
////
////        for (DeliveryChallanItemDTO itemDto : dto.getItems()) {
////            DeliveryChallanItem item = new DeliveryChallanItem();
////            item.setDescription(itemDto.getDescription());
////            item.setHsn(itemDto.getHsn());
////            item.setQtyOrdered(itemDto.getQtyOrdered());
////            item.setQtySupplied(itemDto.getQtySupplied());
////            item.setQtyToBeSupplied(itemDto.getQtyToBeSupplied());
////            item.setType(itemDto.getType());
////            item.setBox(itemDto.getBox());
////            item.setPartNo(itemDto.getPartNo());
////            item.setSerialNo(itemDto.getSerialNo());
////            item.setChallan(challan);
////            items.add(item);
////
////            totalQty += itemDto.getQtySupplied();
////            totalBox += itemDto.getBox();
////            if ("meter".equalsIgnoreCase(itemDto.getType())) {
////                totalMeter += itemDto.getQtySupplied();
////            }
////        }
////
////        challan.setTotalQty(totalQty);
////        challan.setTotalBox(totalBox);
////        challan.setTotalMeter(totalMeter);
////        challan.setTotalAmount(dto.getTotalAmount());
////        challan.setItems(items);
////
////        DeliveryChallan saved = deliveryChallanRepo.save(challan);
////
////        // 👇 Generate Jasper Report PDF
//////        return reportService.generateChallanReport(saved.getId());
////        try {
////            return reportService.generateChallanReport(saved.getId());
////        } catch (Exception e) {
////            e.printStackTrace(); // Log FULL stacktrace
////            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "Report generation failed", e);
////        }
////    }
//    
//    
//    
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
////         challan.setIssuedPo(dto.getIssuedPo());
//         challan.setAddress1(dto.getAddress1());
//         challan.setAddress2(dto.getAddress2());
////         challan.setAddress3(dto.getAddress3());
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
////		    DeliveryChallanItem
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
////	                Integer newCustomerDeliveredQty=customerDeliveredQty+((Integer)itemDto.getQtyToBeSupplied());
//	                Integer newCustomerDeliveredQty=customerDeliveredQty+qtyToBeSupplied;
//	                
//	                stocksItem.getStock().setQtyDelivered(newCustomerDeliveredQty);
//	                
////	                partNoList.put(dto.getItemIdGpo(),gpi.getPartNo());
//
////	                if (customerOrderedQty != null && customerOrderedQty >= 0 && customerDeliveredQty != null && customerDeliveredQty >=0) {
//////	                    gpi.setAddQty(currentQty - acceptedQty);
////	                	stocksItem.setA(currentQty - rejectedQty);
////	                }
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
//        return saved.getChallanNo();
//    }
//    
//    private int safeInt(Integer value) {
//        return value != null ? value : 0;
//    }
//    
//    /** PRINT ONLY – takes id, returns PDF bytes */
//    public byte[] generateChallanPdf(Long id) throws Exception {
//        return reportService.generateChallanReport(id);
//    }
//    
//    
//    
//
//    // NIkhil Start
//    
////    public List<Map<String, Object>> getAllChallansForView() {
////        List<DeliveryChallan> challans = deliveryChallanRepo.findAll();
////        List<Map<String, Object>> result = new ArrayList<>();
////
////        for (DeliveryChallan c : challans) {
////            Map<String, Object> map = new HashMap<>();
//////            map.put("id", c.getId());
//////            map.put("distributor", c.getReceivedPo());   // assuming receivedPo represents distributor info
////            map.put("receivedPo", c.getReceivedPo());
////            map.put("deliverytype", c.getDeliveryType());
////            map.put("challanNo", c.getChallanNo());
////            map.put("challanDate", c.getChallanDate());
////            map.put("shipTo", c.getShipTo());
////            map.put("address1", c.getAddress1());
////            map.put("address2", c.getAddress2());
//////            map.put("address3", c.getAddress3());
////            map.put("state", c.getState());
////            map.put("district", c.getDistrict());
////            map.put("pincode", c.getPincode());
////            result.add(map);
////        }
////
////        return result;
////    }
//
//    
//    
// // ✅ Fetch all Challans
//    public List<DeliveryChallan> getAllChallans() {
//        return deliveryChallanRepo.findAll();
//    }
//
//    // ✅ Fetch Challan by ID (with items)
//    public DeliveryChallan getChallanById(String id) {
//        return deliveryChallanRepo.findById(id)
//                .orElseThrow(() -> new RuntimeException("Challan not found with id: " + id));
//    }
//
// // Update challan
////    public DeliveryChallan updateChallan(String id, DeliveryChallan challanData) {
////        DeliveryChallan existing = getChallanById(id);
////
////        // ✅ update metadata
////        existing.setChallanNo(challanData.getChallanNo());
////        existing.setChallanDate(challanData.getChallanDate());
//////        existing.setDistributor(challanData.getDistributor());
////        existing.setReceivedPo(challanData.getReceivedPo());
////        existing.setIssuedPo(challanData.getIssuedPo());
//////        existing.setInvoiceNo(challanData.getInvoiceNo());
////
////        // ✅ clear old items and add new ones
////        deliveryChallanItemRepo.deleteAll(existing.getItems());
////        for (DeliveryChallanItem item : challanData.getItems()) {
////            item.setChallan(existing); // maintain relationship
////        }
////        existing.setItems(challanData.getItems());
////
////        return deliveryChallanRepo.save(existing);
////    }
//    
//    // ✅ Save / Update Challan with Items
//    public DeliveryChallan saveOrUpdateChallan(DeliveryChallan challan) {
//        // save challan first
//        DeliveryChallan saved = deliveryChallanRepo.save(challan);
//
//        // save items (link back to challan)
//        if (challan.getItems() != null) {
//            for (DeliveryChallanItem item : challan.getItems()) {
//                item.setChallan(saved); // maintain relation
//                deliveryChallanItemRepo.save(item);
//            }
//        }
//
//        return saved;
//    }
//
//    // ✅ Delete Challan by ID
//    public void deleteChallan(String id) {
//        deliveryChallanRepo.deleteById(id);
//    }
//
//    // ✅ Get distinct Received POs
////    public List<String> getAllReceivedPoNumbers() {
////        return deliveryChallanRepo.findAllReceivedPoNumbers();
////    }
//    
//    
//    public List<DeliveryChallan> findByReceivedPo(String receivedPo) {
////        return deliveryChallanRepo.findByReceivedPo(receivedPo);
//        return null;
//    }
//    
//    public List<DeliveryChallanInfoDTO> getChallanItemsWithDistrict(String challanNo) {
//        // 1. Find DeliveryChallan by challanNo
//        List<DeliveryChallan> challanList = deliveryChallanRepo.findByChallanNo(challanNo);
//        if (challanList.isEmpty()) {
//            return new ArrayList<>();
//        }
//
//        DeliveryChallan challan = challanList.get(0); // assuming challanNo is unique
//        String district = challan.getDistrict();
//
//        // 2. Get items from DeliveryChallanItem table
//        List<DeliveryChallanItem> items = deliveryChallanItemRepo.findByChallan_ChallanNo(challanNo);
//
//        // 3. Map to DTO
//        List<DeliveryChallanInfoDTO> result = new ArrayList<>();
//        for (DeliveryChallanItem item : items) {
//            DeliveryChallanInfoDTO dto = new DeliveryChallanInfoDTO();
//            dto.setDescription(item.getDescription());
//            dto.setSerialno(item.getSerialNo());
//            dto.setDistrict(district);
//            result.add(dto);
//        }
//
//        return result;
//    }
//    
//}
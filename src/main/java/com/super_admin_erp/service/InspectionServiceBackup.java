//package com.super_admin_erp.service;
//
//import java.io.File;
//import java.io.FileInputStream;
//import java.io.IOException;
//import java.io.InputStream;
//import java.nio.file.Files;
//import java.nio.file.Path;
//import java.nio.file.Paths;
//import java.sql.Date;
//import java.util.ArrayList;
////import java.util.Date;
//import java.util.HashMap;
//import java.util.List;
//import java.util.Map;
//import java.util.Optional;
//import java.util.Set;
//import java.util.concurrent.atomic.AtomicInteger;
//import java.util.stream.Collectors;
//
//import org.hibernate.internal.build.AllowSysOut;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.core.io.ClassPathResource;
//import org.springframework.stereotype.Service;
//import org.springframework.web.multipart.MultipartFile;
//
//import com.fasterxml.jackson.core.type.TypeReference;
//import com.fasterxml.jackson.databind.ObjectMapper;
//import com.super_admin_erp.dto.AfterGeneratePoItemViewDTO;
//import com.super_admin_erp.dto.AfterGeneratePoProductViewDTO;
//import com.super_admin_erp.dto.GeneratePoItemViewDTO;
//import com.super_admin_erp.dto.GeneratePoProductViewDTO;
//import com.super_admin_erp.dto.GeneratePoRequestDto;
//import com.super_admin_erp.dto.GeneratePoTermViewDTO;
//import com.super_admin_erp.dto.InspectionRequestDto;
//import com.super_admin_erp.dto.InspectionRequestDto.InspectionItemDTO;
//import com.super_admin_erp.model.GeneratePoProduct;
//import com.super_admin_erp.model.GenerateProductTerms;
//import com.super_admin_erp.model.GeneratePo;
//import com.super_admin_erp.model.Inspection;
//import com.super_admin_erp.model.InspectionItems;
//import com.super_admin_erp.model.Oem;
//import com.super_admin_erp.model.PoAnalysis;
//import com.super_admin_erp.model.PurchaseOrder;
//import com.super_admin_erp.model.Stock;
//import com.super_admin_erp.model.StockItems;
//import com.super_admin_erp.model.Vendor;
//import com.super_admin_erp.repository.GeneratePoProductRepository;
//import com.super_admin_erp.repository.GeneratePoRepository;
//import com.super_admin_erp.repository.GenerateProductTermRepository;
//import com.super_admin_erp.repository.InspectionItemsRepository;
//import com.super_admin_erp.repository.InspectionRepository;
//import com.super_admin_erp.repository.OemRepository;
//import com.super_admin_erp.repository.VendorPoInvoiceRepository;
//import com.super_admin_erp.repository.VendorRepository;
//import com.super_admin_erp.repository.ProductItemLineBifurcationRepository;
//import com.super_admin_erp.repository.PurchaseOrderRepository;
//import com.super_admin_erp.repository.StockItemsRepository;
//import com.super_admin_erp.repository.StockRepository;
//
//import net.sf.jasperreports.engine.JRDataSource;
//import net.sf.jasperreports.engine.JREmptyDataSource;
//import net.sf.jasperreports.engine.JasperCompileManager;
//import net.sf.jasperreports.engine.JasperExportManager;
//import net.sf.jasperreports.engine.JasperFillManager;
//import net.sf.jasperreports.engine.JasperPrint;
//import net.sf.jasperreports.engine.JasperReport;
//import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;
//import net.sf.jasperreports.engine.util.JRLoader;
//
//@Service
//public class InspectionServiceBackup {
//
//    @Autowired
//    private InspectionRepository inspectionRepository;
//    
//    @Autowired
//    private GeneratePoRepository generatePoRepository;
//    
//    @Autowired
//    private GeneratePoProductRepository generatePoItemRepository;
//    
//    @Autowired
//    private InspectionItemsRepository inspectionItemsRepository;
//    
//    
//    @Autowired
//    private ProductItemLineBifurcationRepository bifurcationRepository;
//
//    @Autowired
//    private StockRepository stockRepository;
//
//    @Autowired
//    private StockItemsRepository stockItemsRepository;
//    
//    @Autowired
//    private VendorPoInvoiceRepository vendorPoInvoiceRepository;
//    
//    @Autowired
//    private PurchaseOrderRepository poOrderRepo;
//    
//    @Autowired
//    private VendorRepository vendorRepo;
//    
//    @Autowired
//    private OemRepository oemRepo;
//
//    
//   
////    public Optional<Inspection> getInspectionByGemPoAndReferenceNumber(String gemPo, String referenceNumber) {
////        return inspectionRepository.findByGemPoAndReferenceNumber(gemPo, referenceNumber);
////    }
//    
//    
//    public List<Map<String, Object>> getAllVendorsNamesWithIdForInspection() {
//    	  return inspectionRepository.findDistinctVendorsForInspection();
//    }
//    
//    
//    
////    public Inspection saveInspection(InspectionRequestDto request) {
//    	public void saveInspection(InspectionRequestDto request) {
// 
//        Inspection inspection = new Inspection();
////        inspection.setDistributor(request.getDistributorName());
////        inspection.setGemPo(request.getGemPo());
//        
//        System.out.println("Getting vendorPoNumber no. is"+request.getVendorPoNumber());
//        String lastInspectionId = inspectionRepository.findLastInspectionId();
//	    int startInspectionId  = (lastInspectionId != null) ? Integer.parseInt(lastInspectionId.substring(1)) + 1 : 1;
//	    AtomicInteger nextInspectionId = new AtomicInteger(startInspectionId);
//	    String newInspectionId = "I" + nextInspectionId.getAndIncrement();
//	    inspection.setInspectionId(newInspectionId);
//	    
//	    Vendor vendor = vendorRepo.findById(request.getVendorId())
//                .orElseThrow(() -> new RuntimeException("Vendor not found with id: " + request.getVendorId()));
//
//	    inspection.setVendor(vendor);
//	    
//	    PurchaseOrder po_number=poOrderRepo.findByPoNumber(request.getPoNumber())
//        		.orElseThrow(()-> new RuntimeException("Purchase Order not found"+request.getPoNumber()));
//        
//      
//	    inspection.setPoNumber(po_number);
//	    GeneratePo generatePo=generatePoRepository.findByVendorPoNumber(request.getVendorPoNumber());
//       
//	    inspection.setVendorPoNumber(generatePo);
//	    
//	    inspection.setInvoiceNo(request.getInvoiceNo());
//	    
//
//        
////        inspection.setReferenceNumber(request.getReferenceNumber());
//        inspection.setInspectionPname(request.getInspectionPname());
//        inspection.setInspectionType(request.getInspectionType());
//        inspection.setNewInspectionPname(request.getNewInspectionPname());
//        inspection.setNewInspectionDesignation(request.getNewInspectionDesignation());
//        inspection.setNewInspectionAgency(request.getNewInspectionAgency());
//        inspection.setGeneralRemark(request.getGeneralRemark());
//        inspection.setInspectionDate(request.getInspectionDate());
//        inspection.setFaultStatus(request.getFaultStatus());
//
// 
//        ArrayList<Integer> rejQty=new ArrayList<Integer>();
//        ArrayList<Integer> accQty=new ArrayList<Integer>();
//        ArrayList<String> accpetedSerialList=new ArrayList<String>();
//        ArrayList<String> rejectedSerialList=new ArrayList<String>();
////        ArrayList<String> partNoList=new ArrayList<String>();
//      
//        List<InspectionItems> items = new ArrayList<>();
//        String lastInspectionItemId = inspectionItemsRepository.findLastInspectionItemId();
//	    int startInspectionItemId  = (lastInspectionItemId != null) ? Integer.parseInt(lastInspectionItemId.substring(2)) + 1 : 1;
//	    AtomicInteger nextInspectionItemId = new AtomicInteger(startInspectionItemId);
//        for (InspectionRequestDto.InspectionItemDTO dto : request.getItems()) {
//            InspectionItems item = new InspectionItems();
//            String newInspectionItemId = "IT" + nextInspectionItemId.getAndIncrement();
//            item.setInspectionItemId(newInspectionItemId);
//            item.setDescription(dto.getDescription());
//            item.setQty(dto.getQty());
//            item.setAcceptedQty(dto.getAcceptedQty());
//            item.setRejectedQty(dto.getRejectedQty());
//            item.setInvoiceQty(dto.getInvoiceQty());
//
////            itemAcceptedQtyMap.put(dto.getItemIdGpo(),dto.getGetAcceptedQty());
////            itemrejectedQtyMap.put(dto.getItemIdGpo(), dto.getGetRejectedQty());
//            
//            System.out.println("Getting rejected Qty"+dto.getRejectedQty());
//            rejQty.add(dto.getRejectedQty());
//            accQty.add(dto.getRejectedQty());
//            
//            accpetedSerialList.add(dto.getAcceptedSerials());
//            rejectedSerialList.add(dto.getRejectedSerials());
//            
//            
//            
////            item.setVerified(dto.isVerified());
//            item.setVerified(true);
//            item.setRemarks(dto.getRemarks());
//            item.setAcceptedSerials(dto.getAcceptedSerials());
//            item.setRejectedSerials(dto.getRejectedSerials());
//            item.setItemIdGpo(dto.getItemIdGpo());
////            item.setSerialNo(dto.getSerialNo());
//            item.setInspectionItems(inspection);
//            items.add(item);
//        }
//
//        inspection.getItems().clear();
//        inspection.getItems().addAll(items);
//        
//        
//        inspectionRepository.save(inspection);
//
////        vendorPoInvoiceRepository.findByChallanNo(request.getChallanNo()).ifPresent(challan -> {
////        	vendorPoInvoiceRepository.findByInvoiceNo(request.getInvoiceno()).ifPresent(challan -> {
////            challan.setFaultStatus(request.getFaultStatus()); // Example column
////            vendorPoInvoiceRepository.save(challan);
////        });
//   
//        
//        GeneratePo generatePoData = generatePoRepository.findByVendorPoNumber(request.getVendorPoNumber());
//        if (generatePoData != null)
//        {
//        	generatePoData.setInspectionStatus(request.isFullVerification() ? "All" : "Partial");	
//        }
//       
//        
//        List<GeneratePoProduct> gpi=generatePoData.getItems();
//        
//        gpi.forEach(p->System.out.println(p.getEddQty()));
//        int k=0;
//        for (GeneratePoProduct item : gpi) {
//        	
//            Integer currentAddQty = Optional.ofNullable(item.getAddQty()).orElse(0);
//
//            item.setAddQty(currentAddQty -( rejQty.get(k)));
//            
//            
//            String GPIpartNo=item.getPartNo();
//            
////            commented on 5:11 PM 9-5-2025
//            Oem GPIoem=item.getOem();
//            Vendor GPIdistributor=item.getGeneratePoProduct().getVendor();
////          commented on 5:11 PM 9-5-2025 till here
//            
////            String itemIdGpoString=""+item.getId();
//            String itemIdGpoString=item.getItemId();
//            String partNo=item.getPartNo();
//            
////            Stock existingStock = stockRepository.findByPartNoAndOemAndDistributor(GPIpartNo, GPIoem, GPIdistributor);
//            Stock existingStock = stockRepository.findByItemIdGpo(itemIdGpoString).orElse(null);
//            Stock stock;
//            if (existingStock != null) {
////              existingStock.setQty(existingStock.getQty() + ( accQty.get(k)-rejQty.get(k)));
//              existingStock.setQty(existingStock.getQty() + ( accQty.get(k)));
//              
//              List<StockItems> existingStockItems= existingStock.getItems();
//              for (StockItems stockitems : existingStockItems) {
//            	  stockitems.setPartNo(partNo);
//            	  stockitems.setSerialNo(accpetedSerialList.get(k));
//              }
//              stock = stockRepository.save(existingStock);
//              
//          } else {
//              stock = new Stock();
//              
//              String lastStockId = stockRepository.findLastStockId();
//			    int startStockId  = (lastStockId != null) ? Integer.parseInt(lastStockId.substring(1)) + 1 : 1;
//			    AtomicInteger nextStockId = new AtomicInteger(startStockId);
//
//			    String newStockId = "S" + nextStockId.getAndIncrement();
//			    stock.setStockId(newStockId);
//
//
//              stock.setPartNo(GPIpartNo);
////              stock.setOem(GPIoem);
//              
////              Oem oemRegister = oemRepo.findById(item.getOemId())
////                      .orElseThrow(() -> new RuntimeException("OEM not found with id: " + dto.getOemId()));
//
//              stock.setOem(item.getOem());
////              stock.setOem("");
////              stock.setDistributor(GPIdistributor);
//              stock.setVendor(item.getGeneratePoProduct().getVendor());
//              stock.setItemDescription(item.getDescription());
//              stock.setQty(accQty.get(k));
//              stock.setVendorPoNumber(generatePoData);
//              
////              stock.setIssuedPo(request.getVendorPoNumber());  // from frontend
//              stock.setPoNumber(po_number);
//              
////              stock.setItemIdGpo(itemIdGpoString);
//              
//              stock.setItems(null);
//              
//              String lastStockItemId = stockItemsRepository.findLastStockItemId();
//			    int startStockItemId  = (lastStockItemId != null) ? Integer.parseInt(lastStockItemId.substring(2)) + 1 : 1;
//			    AtomicInteger nextStockItemId = new AtomicInteger(startStockItemId);
//
//              
//              List<StockItems> newStockItems= new ArrayList<>();
// 
//              
//              StockItems stockItem = new StockItems();
//              String newStockItemId = "SI" + nextStockItemId.getAndIncrement();
//              stockItem.setStockItemId(newStockItemId);
//
//              stockItem.setPartNo(GPIpartNo);
//              stockItem.setSerialNo(accpetedSerialList.get(k));
//              stockItem.setStock(stock); // associate with parent
//              newStockItems.add(stockItem);
//              stock.setItems(newStockItems);
//
//              stock = stockRepository.save(stock);
//          }
//            
//        
//            
//      
//            k++;
//            }
//            
//        generatePoRepository.save(generatePoData);
//        
//		for (InspectionRequestDto.InspectionItemDTO dto : request.getItems()) {
//
////			Long itemIdGpo = Long.parseLong(dto.getItemIdGpo());
//			String itemId = dto.getItemIdGpo();
//			Optional<Stock> optionalStock = stockRepository.findByItemIdGpo(dto.getItemIdGpo());
//			Optional<GeneratePoProduct> optionalPoItem = generatePoItemRepository.findByItemId(itemId);
//
//			if (optionalStock.isPresent() && optionalPoItem.isPresent()) {
//				Stock stock = optionalStock.get();
//				GeneratePoProduct poItem = optionalPoItem.get();
//
//				int addQty = poItem.getAddQty();
//				stock.setQty(addQty);
//
//				stockRepository.save(stock); // ✅ save the updated Stock, not 'challan'
//			}
//		}
//       
//    }
//    
//}

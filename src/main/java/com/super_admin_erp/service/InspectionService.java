package com.super_admin_erp.service;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.sql.Date;
import java.util.ArrayList;
//import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

import org.apache.poi.hssf.record.EndSubRecord;
import org.hibernate.internal.build.AllowSysOut;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.github.junrar.unpack.ppm.SubAllocator;
import com.super_admin_erp.dto.AfterGeneratePoItemViewDTO;
import com.super_admin_erp.dto.AfterGeneratePoProductViewDTO;
import com.super_admin_erp.dto.GeneratePoItemViewDTO;
import com.super_admin_erp.dto.GeneratePoProductViewDTO;
import com.super_admin_erp.dto.GeneratePoRequestDto;
import com.super_admin_erp.dto.GeneratePoTermViewDTO;
import com.super_admin_erp.dto.InspectionRequestDto;
import com.super_admin_erp.dto.InspectionRequestDto.InspectionItemDTO;
import com.super_admin_erp.model.GeneratePoProduct;
import com.super_admin_erp.model.GenerateProductTerms;
import com.super_admin_erp.model.GeneratePo;
import com.super_admin_erp.model.Inspection;
import com.super_admin_erp.model.InspectionItems;
import com.super_admin_erp.model.InspectionSubItems;
import com.super_admin_erp.model.Oem;

import com.super_admin_erp.model.PurchaseOrder;
import com.super_admin_erp.model.ServiceStock;
import com.super_admin_erp.model.ServiceStockId;
import com.super_admin_erp.model.StockItemsService;
import com.super_admin_erp.model.Stock;
import com.super_admin_erp.model.StockId;
import com.super_admin_erp.model.StockItems;
import com.super_admin_erp.model.Vendor;
import com.super_admin_erp.model.VendorPoInvoice;
import com.super_admin_erp.model.VendorPoInvoiceItem;
import com.super_admin_erp.model.VendorPoInvoiceSubItem;
import com.super_admin_erp.repository.AnalysisPoAmcRepository;
import com.super_admin_erp.repository.AnalysisPoProductRepository;
import com.super_admin_erp.repository.AnalysisPoRepository;
import com.super_admin_erp.repository.GeneratePoProductRepository;
import com.super_admin_erp.repository.GeneratePoRepository;
import com.super_admin_erp.repository.GenerateProductTermRepository;
import com.super_admin_erp.repository.InspectionItemsRepository;
import com.super_admin_erp.repository.InspectionRepository;
import com.super_admin_erp.repository.OemRepository;
import com.super_admin_erp.repository.VendorPoInvoiceRepository;
import com.super_admin_erp.repository.VendorPoInvoiceSubItemRepository;
import com.super_admin_erp.repository.VendorRepository;

import jakarta.transaction.Transactional;

import com.super_admin_erp.repository.ProductItemLineBifurcationRepository;
import com.super_admin_erp.repository.PurchaseOrderRepository;
import com.super_admin_erp.repository.StockItemsServiceRepository;

import com.super_admin_erp.repository.StockItemsRepository;
import com.super_admin_erp.repository.StockRepository;

import net.sf.jasperreports.engine.JRDataSource;
import net.sf.jasperreports.engine.JREmptyDataSource;
import net.sf.jasperreports.engine.JasperCompileManager;
import net.sf.jasperreports.engine.JasperExportManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;
import net.sf.jasperreports.engine.util.JRLoader;

@Service
public class InspectionService {

    @Autowired
    private InspectionRepository inspectionRepository;
    
    @Autowired
    private GeneratePoRepository generatePoRepository;
    
    @Autowired
    private GeneratePoProductRepository generatePoProductRepository;
    
    @Autowired
    private InspectionItemsRepository inspectionItemsRepository;
    
    
    @Autowired
    private ProductItemLineBifurcationRepository bifurcationRepository;

    @Autowired
    private StockRepository stockRepository;

    @Autowired
    private StockItemsRepository stockItemsRepository;
    
    
    
//    @Autowired
//    private ServiceStockRepository serviceStockRepository; 
//
    @Autowired
    private StockItemsServiceRepository serviceStockItemsRepository;
    
    @Autowired
    private VendorPoInvoiceRepository vendorPoInvoiceRepository;
    
    @Autowired
    private PurchaseOrderRepository poOrderRepo;
    
    @Autowired
    private VendorRepository vendorRepo;
    
    @Autowired
    private OemRepository oemRepo;

    @Autowired 
    private StatusUpdatePoService statusUpdatePoService;
    
    @Autowired
	 private AnalysisPoProductRepository analysisPoProductRepository;
	 @Autowired
	 private AnalysisPoAmcRepository analysisPoAmcRepository;
	 
	 @Autowired
	 private AnalysisPoRepository analysisPoRepository;
	 
	 
	 
	 @Autowired
	 private VendorPoInvoiceSubItemRepository vendorPoInvoiceSubItemRepository;

    
    public List<Map<String, Object>> getAllVendorsNamesWithIdForInspection() {
    	  return inspectionRepository.findDistinctVendorsForInspection();
    }

//    @Transactional
//    public void saveInspection(InspectionRequestDto request) {
// 
//        Inspection inspection = new Inspection();
//        System.out.println("Getting vendorPoNumber no. is"+request.getVendorPoNumber());
// 
//        String lastInspectionId = inspectionRepository.findLastInspectionId();
//	    int startInspectionId  = (lastInspectionId != null) ? Integer.parseInt(lastInspectionId.substring(1)) + 1 : 1;
//	    AtomicInteger nextInspectionId = new AtomicInteger(startInspectionId);
//	    String newInspectionId = "I" + nextInspectionId.getAndIncrement();
//	    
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
//	    GeneratePo gpo=generatePoRepository.findByVendorPoNumber(request.getVendorPoNumber());
//       
//	    inspection.setVendorPoNumber(gpo);
//	    
//	    inspection.setInvoiceNo(request.getInvoiceNo());
//	    
//
//        inspection.setInspectionPname(request.getInspectionPname());
//        inspection.setInspectionType(request.getInspectionType());
//        inspection.setNewInspectionPname(request.getNewInspectionPname());
//        inspection.setNewInspectionDesignation(request.getNewInspectionDesignation());
//        inspection.setNewInspectionAgency(request.getNewInspectionAgency());
//        inspection.setGeneralRemark(request.getGeneralRemark());
//        inspection.setInspectionDate(request.getInspectionDate());
////        inspection.setFaultStatus(request.getFaultStatus());
//
//
//        Map<String,Integer> qtyList=new HashMap<String, Integer>();
////        Map<String,Integer> acceptedQtyList=new HashMap<String, Integer>();
////        Map<String,Integer> rejectedQtyList=new HashMap<String,Integer>();
//        Map<String,String> partNoList=new HashMap<String,String>();
//      
//        
//        Map<String,String> accpetedSerialList=new HashMap<String, String>();
//        Map<String,String> rejectedSerialList=new HashMap<String,String>();
//        
//      
//        List<InspectionItems> items = new ArrayList<>();
//        
//        String lastInspectionItemId = inspectionItemsRepository.findLastInspectionItemId();
//	    int startInspectionItemId  = (lastInspectionItemId != null) ? Integer.parseInt(lastInspectionItemId.substring(2)) + 1 : 1;
//	    AtomicInteger nextInspectionItemId = new AtomicInteger(startInspectionItemId);
//
//	    GeneratePoProduct gpoProductForUpdatingAddQty = null;
//	    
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
//
//            qtyList.put(dto.getItemIdGpo(), dto.getQty());
////            acceptedQtyList.put(dto.getItemIdGpo(), dto.getAcceptedQty());
////            rejectedQtyList.put(dto.getItemIdGpo(), dto.getRejectedQty());
//            
//            accpetedSerialList.put(dto.getItemIdGpo(),dto.getAcceptedSerials());
//            rejectedSerialList.put(dto.getItemIdGpo(),dto.getRejectedSerials());
// 
//            item.setVerified(true);
//            item.setRemarks(dto.getRemarks());
//            
//            item.setItemType(dto.getItemType());            
//            item.setAcceptedSerials(dto.getAcceptedSerials());
//            item.setRejectedSerials(dto.getRejectedSerials());
//
//            
//                        if (dto.getItemIdGpo() != null) {
//                        	gpoProductForUpdatingAddQty = generatePoProductRepository.findById(dto.getItemIdGpo()).orElse(null);
//                        }
//                       
//            item.setItemIdGpo(gpoProductForUpdatingAddQty);
//            
////            generatePoProductRepository.findById(dto.getItemIdGpo()).ifPresent(gpi -> {
//            if(gpoProductForUpdatingAddQty!=null) {
////                Integer currentQty = gpi.getAddQty();
//                Integer currentQty = gpoProductForUpdatingAddQty.getAddQty();
//                
//                Integer acceptedQty = dto.getAcceptedQty();
//                Integer rejectedQty= dto.getRejectedQty();
//                
//                int finalQuantityToUpdate=currentQty-rejectedQty;
////                partNoList.put(dto.getItemIdGpo(),gpi.getPartNo());
//                partNoList.put(dto.getItemIdGpo(),gpoProductForUpdatingAddQty.getPartNo());
//
//                if (currentQty != null && currentQty > 0 && acceptedQty != null && acceptedQty >0) {
////                    gpi.setAddQty(currentQty - acceptedQty);
////                    gpi.setAddQty(currentQty - rejectedQty);
////                	gpoProduct.setAddQty(currentQty - rejectedQty);
//                	gpoProductForUpdatingAddQty.setAddQty(finalQuantityToUpdate);
//                }
//            }
////            });
//            
//
//            item.setInspectionItems(inspection);
//            items.add(item);
//        }
//
//        inspection.getItems().clear();
//        inspection.getItems().addAll(items);
//        
//        generatePoProductRepository.save(gpoProductForUpdatingAddQty);
//        inspectionRepository.save(inspection);
////        int startStockId = 1;
//		for (InspectionRequestDto.InspectionItemDTO dto : request.getItems()) 
//		{
//			
//			System.out.println("dto.getItemIdGpo()"+dto.getItemIdGpo());
//			GeneratePoProduct gPoProduct = null;
//            if (dto.getItemIdGpo() != null) {
//            	gPoProduct = generatePoProductRepository.findById(dto.getItemIdGpo()).orElse(null);
//            }
//
//			Stock stock = stockRepository.findByItemIdGpo(gPoProduct).orElse(null);
//			
//			System.out.println("STOCK GETTING"+stock);
//			 int startStockItemId = 1;
//		    if (stock != null) {
//		        // Update existing stock quantity
////		        Integer acceptedQty = acceptedQtyList.get(dto.getItemIdGpo());
//		        Integer acceptedQty = gPoProduct.getAddQty();
//		        if (acceptedQty != null) {
////		            stock.setQty(stock.getQty() + acceptedQty);
//		        	stock.setQtyReceived(acceptedQty);
//		        	
//		        }
//
//		        // Update existing stock items
//		        List<StockItems> existingStockItems = stock.getItems();
//		        for (StockItems stockItem : existingStockItems) {
//		            stockItem.setPartNo(partNoList.get(dto.getItemIdGpo()));
//		            stockItem.setSerialNo(stockItem.getSerialNo() + "," + accpetedSerialList.get(dto.getItemIdGpo()));
//		        }
//
//		        stockRepository.save(stock);
//
//		    } else {
//		        // Create new stock
//		        stock = new Stock();
//
////		        String lastStockId = stockRepository.findLastStockId();
////		        int startStockId = (lastStockId != null) ? Integer.parseInt(lastStockId.substring(1)) + 1 : 1;
//
//		        
//		        
////		        String newStockId = "S" + startStockId++;
////		        stock.setStockId(newStockId);
//		        
//		     // Create composite key
////		        StockId stockId = new StockId(newStockId, po_number.getPoNumber());
//		        StockId stockId = new StockId(dto.getItemIdGpo(), po_number.getPoNumber());
//		     // Assign composite key
//		        stock.setStockId(stockId);
//
//		        // Set additional stock info
//		        stock.setVendorPoNumber(gpo);
////		        stock.setPoNumber(po_number);
//		        
//
//                GeneratePoProduct gpoP1 = null;
//                if (dto.getItemIdGpo() != null) {
//                	gpoP1 = generatePoProductRepository.findById(dto.getItemIdGpo()).orElse(null);
//                }
//		        stock.setItemIdGpo(gpoP1);
//
//		        // Create new StockItem
////		        String lastStockItemId = stockItemsRepository.findLastStockItemId();
////		        int startStockItemId = (lastStockItemId != null) ? Integer.parseInt(lastStockItemId.substring(2)) + 1 : 1;
//		       
////		        String newStockItemId = "SI" + startStockItemId;
//
//		        StockItems stockItem = new StockItems();
////		        stockItem.setStockItemId(newStockItemId);
//		        stockItem.setStockItemId(dto.getItemIdGpo()+"-"+po_number.getPoNumber()+"-"+startStockItemId++);
//		        stockItem.setSerialNo(accpetedSerialList.get(dto.getItemIdGpo()));
//		        stockItem.setStock(stock); // associate with parent
//
//		        // Set details from gpi
//		        Optional<GeneratePoProduct> gpiOpt = generatePoProductRepository.findById(dto.getItemIdGpo());
//		        if (gpiOpt.isPresent()) {
//		            GeneratePoProduct gpi = gpiOpt.get();
//		            stock.setPartNo(gpi.getPartNo());
//		            stock.setOem(gpi.getOem());
//		            stock.setVendor(gpi.getGeneratePoProduct().getVendor());
//		            stock.setItemDescription(gpi.getDescription());
//		            stock.setQtyOrdered(gpi.getQty());
//		            stock.setQtyReceived(gpi.getAddQty());
//		            
//		            stockItem.setPartNo(gpi.getPartNo());
//		        }
//
//		        List<StockItems> newStockItems = new ArrayList<>();
//		        newStockItems.add(stockItem);
//		        stock.setItems(newStockItems);
//		        stockRepository.save(stock);
//		    }
//		}
//		generatePoRepository.save(gpo);
//		
//		
//		
//	
//		List<GeneratePoProduct> gpos = generatePoProductRepository.findGeneratePoItemsByPoNumber(po_number);
//		
//		boolean allItemsCompleted = true;
//		
//		 Long totalAnalysisQty = analysisPoProductRepository.getTotalAnalysisQty(request.getPoNumber());
//		    Long totalGenerateAddQty = stockRepository.getTotalInspectedQty(request.getPoNumber());
//		    
//		    if(totalAnalysisQty==totalGenerateAddQty)
//		    {
//		    	allItemsCompleted=true;
//		    	
//		    }
//		    else {
//		    	allItemsCompleted=false;
//			}
//
////		for (GeneratePoProduct gpoProduct : gpos)
////		{
////		    int current_itemRow_addQty = Optional.ofNullable(gpoProduct.getAddQty()).orElse(0);
////		    int current_itemRow_realQty = gpoProduct.getQty();
////
////		    if (current_itemRow_addQty != current_itemRow_realQty) {
////		        allItemsCompleted = false;
////		        break; // no need to check further, one mismatch is enough
////		    }
////		}
//		// 🔹 Update Inspection status
//				if (allItemsCompleted){ 
//				    inspection.setStatus("IC");
//				}else{
//				    inspection.setStatus("IS");
//				} 
//
//				
//		inspectionRepository.save(inspection);
////		======================================================================================
////		updating status in inspection table done
////		now updating status in generatePo table 
////		=====================================================================================
//		String gpoStatus=gpo.getStatus();
//        
//        if (allItemsCompleted) {
//
////        	new starts
//        
////        	if(gpoStatus.equalsIgnoreCase("ECAC"))
////             {
////             	gpo.setStatus("ECACIC");
//////             	po_number.setStatus("EC"); 	
////             }
////       
////             else if(gpoStatus.equalsIgnoreCase("ECACIS"))
////             {	
////             	gpo.setStatus("ECACIC");
////
////             }
//        	
//        	gpo.setStatus("ECACIC");
//        	
////        	new ends	               
//        }
//
//        else {
//        	
//        	gpo.setStatus("ESASIS");
//        	
////        	
////             if(gpoStatus.equalsIgnoreCase("ESAS"))
////              {
////             	 gpo.setStatus("ESASIS");
////
////              }
////             else if(gpoStatus.equalsIgnoreCase("ECAC"))
////             {
////            	 gpo.setStatus("ECASIS");
////             }
////             else if(gpoStatus.equalsIgnoreCase("ECAC"))
////             {
////            	 gpo.setStatus("ECASIS");
////             }
////             
////             else if(gpoStatus.equalsIgnoreCase("ECAS"))
////             {
////            	 gpo.setStatus("ECASIS");
////             }
////             else if(gpoStatus.equalsIgnoreCase("ECAC"))
////             {
////             	 gpo.setStatus("ECACIS"); 
////             }
//
//        	  
//		}
//		
//		generatePoRepository.save(gpo);
//				 
//		poOrderRepo.save(po_number);
//		  statusUpdatePoService.updatePurchaseOrderStatus(po_number);
//
//    }
    
    
//    ===================18 NOVEMBER 2025============================
    
//    @Transactional
//    public void saveInspection(InspectionRequestDto request) {
//    	
//    	 try {
//    	        ObjectMapper mapper = new ObjectMapper();
//    	        mapper.enable(SerializationFeature.INDENT_OUTPUT);
//
//    	        String json = mapper.writeValueAsString(request);
//    	        System.out.println("===== INSPECTION REQUEST DTO =====");
//    	        System.out.println(json);
//    	        System.out.println("===================================");
//
//    	    } catch (Exception e) {
//    	        e.printStackTrace();
//    	    }
// 
//        Inspection inspection = new Inspection();
//        System.out.println("Getting vendorPoNumber no. is"+request.getVendorPoNumber());
// 
//        String lastInspectionId = inspectionRepository.findLastInspectionId();
//	    int startInspectionId  = (lastInspectionId != null) ? Integer.parseInt(lastInspectionId.substring(1)) + 1 : 1;
//	    AtomicInteger nextInspectionId = new AtomicInteger(startInspectionId);
//	    String newInspectionId = "I" + nextInspectionId.getAndIncrement();
//	    
//	    inspection.setInspectionId(newInspectionId);
//	    
//	    System.out.println("request.getVendorPoNumber()"+request.getVendorPoNumber());
//	    System.out.println("request.INVOICE()"+request.getInvoiceNo());
//	    VendorPoInvoice invoice = vendorPoInvoiceRepository.findById(request.getInvoiceNo()).orElse(null);
////	            .orElseThrow(() -> new RuntimeException("Invoice not found"));
//
//	    invoice.setStatus("IC");
//	    vendorPoInvoiceRepository.save(invoice);
//	    
//	    
////	    Vendor vendor = vendorRepo.findById(request.getVendorId())
////                .orElseThrow(() -> new RuntimeException("Vendor not found with id: " + request.getVendorId()));
//
//GeneratePo gp=generatePoRepository.findById(request.getVendorPoNumber()).orElseGet(null);
//        
//       
//        
//        
//        String vendorId=gp.getVendor().getVendorId();
//        Vendor vendor1 = vendorRepo.findById(vendorId)
//                .orElseThrow(() -> new RuntimeException("Vendor not found with id: " + vendorId));
//       
//	    
//	    inspection.setVendor(vendor1);
//	    
//	    PurchaseOrder po_number=poOrderRepo.findByPoNumber(request.getPoNumber())
//        		.orElseThrow(()-> new RuntimeException("Purchase Order not found"+request.getPoNumber()));
//        
//      
//	    inspection.setPoNumber(po_number);
//	    GeneratePo gpo=generatePoRepository.findByVendorPoNumber(request.getVendorPoNumber());
//       
//	    inspection.setVendorPoNumber(gpo);
//	    
//	    inspection.setInvoiceNo(request.getInvoiceNo());
//	    
//
//        inspection.setInspectionPname(request.getInspectionPname());
//        inspection.setInspectionType(request.getInspectionType());
//        inspection.setNewInspectionPname(request.getNewInspectionPname());
//        inspection.setNewInspectionDesignation(request.getNewInspectionDesignation());
//        inspection.setNewInspectionAgency(request.getNewInspectionAgency());
//        inspection.setGeneralRemark(request.getGeneralRemark());
//        inspection.setInspectionDate(request.getInspectionDate());
////        inspection.setFaultStatus(request.getFaultStatus());
//
//
//        Map<String,Integer> qtyList=new HashMap<String, Integer>();
////        Map<String,Integer> acceptedQtyList=new HashMap<String, Integer>();
////        Map<String,Integer> rejectedQtyList=new HashMap<String,Integer>();
//        Map<String,String> partNoList=new HashMap<String,String>();
//      
//        
//        Map<String,String> accpetedSerialList=new HashMap<String, String>();
//        Map<String,String> rejectedSerialList=new HashMap<String,String>();
//        
//      
//        List<InspectionItems> items = new ArrayList<>();
//        List<InspectionSubItems> subItems = new ArrayList<>();
//        
//        
//        String lastInspectionItemId = inspectionItemsRepository.findLastInspectionItemId();
//	    int startInspectionItemId  = (lastInspectionItemId != null) ? Integer.parseInt(lastInspectionItemId.substring(2)) + 1 : 1;
//	    AtomicInteger nextInspectionItemId = new AtomicInteger(startInspectionItemId);
//
//	    GeneratePoProduct gpoProductForUpdatingAddQty = null;
//	    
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
//
//            qtyList.put(dto.getItemIdGpo(), dto.getQty());
////            acceptedQtyList.put(dto.getItemIdGpo(), dto.getAcceptedQty());
////            rejectedQtyList.put(dto.getItemIdGpo(), dto.getRejectedQty());
//            
//            accpetedSerialList.put(dto.getItemIdGpo(),dto.getAcceptedSerials());
//            rejectedSerialList.put(dto.getItemIdGpo(),dto.getRejectedSerials());
// 
//            item.setVerified(true);
//            item.setRemarks(dto.getRemarks());
//            
//            item.setItemType(dto.getItemType());            
//            item.setAcceptedSerials(dto.getAcceptedSerials());
//            item.setRejectedSerials(dto.getRejectedSerials());
//
//            
//                        if (dto.getItemIdGpo() != null) {
//                        	gpoProductForUpdatingAddQty = generatePoProductRepository.findById(dto.getItemIdGpo()).orElse(null);
//                        	System.out.println("FOUND "+dto.getItemIdGpo());
//                        }
//                       
//            item.setItemIdGpo(gpoProductForUpdatingAddQty);
//            
////            generatePoProductRepository.findById(dto.getItemIdGpo()).ifPresent(gpi -> {
//            if(gpoProductForUpdatingAddQty!=null) {
////                Integer currentQty = gpi.getAddQty();
//                Integer currentQty = gpoProductForUpdatingAddQty.getAddQty();
//                
//                Integer acceptedQty = dto.getAcceptedQty();
//                Integer rejectedQty= dto.getRejectedQty();
//                
//                int finalQuantityToUpdate=currentQty-rejectedQty;
////                partNoList.put(dto.getItemIdGpo(),gpi.getPartNo());
//                partNoList.put(dto.getItemIdGpo(),gpoProductForUpdatingAddQty.getPartNo());
//
//                if (currentQty != null && currentQty > 0 && acceptedQty != null && acceptedQty >0) {
////                    gpi.setAddQty(currentQty - acceptedQty);
////                    gpi.setAddQty(currentQty - rejectedQty);
////                	gpoProduct.setAddQty(currentQty - rejectedQty);
//                	gpoProductForUpdatingAddQty.setAddQty(finalQuantityToUpdate);
//                }
//            }
////            });
//            
//
//            item.setInspectionItems(inspection);
//            items.add(item);
//        }
//        
//        
//        
////============SUB ITEMS SAVING LOGIC===================
//        
//        for (InspectionRequestDto.InspectionSubItemDTO dto : request.getSubItems()) {
//            InspectionSubItems item = new InspectionSubItems();
//            String newInspectionItemId = "IT" + nextInspectionItemId.getAndIncrement();
//            item.setInspectionItemId(newInspectionItemId);
//            item.setDescription(dto.getDescription());
//            item.setQty(dto.getQty());
//            item.setAcceptedQty(dto.getAcceptedQty());
//            item.setRejectedQty(dto.getRejectedQty());
//            item.setInvoiceQty(dto.getInvoiceQty());
//           
//
//            qtyList.put(dto.getParentId(), dto.getQty());
//            
//            accpetedSerialList.put(dto.getParentId(),dto.getAcceptedSerials());
//            rejectedSerialList.put(dto.getParentId(),dto.getRejectedSerials());
// 
//            item.setVerified(true);
//            item.setRemarks(dto.getRemarks());
//            
//            item.setItemType(dto.getItemType());            
//            item.setAcceptedSerials(dto.getAcceptedSerials());
//            item.setRejectedSerials(dto.getRejectedSerials());
//         
//
//            item.setInspectionSubItems(inspection);
//            subItems.add(item);
//        }
////============SUB ITEMS SAVING LOGIC EndS HERE==================
//
//        inspection.getItems().clear();
//        inspection.getItems().addAll(items);
//        
//        generatePoProductRepository.save(gpoProductForUpdatingAddQty);
//        inspectionRepository.save(inspection);
////        int startStockId = 1;
//		for (InspectionRequestDto.InspectionItemDTO dto : request.getItems()) 
//		{
//			
//			System.out.println("dto.getItemIdGpo()"+dto.getItemIdGpo());
//			GeneratePoProduct gPoProduct = null;
//            if (dto.getItemIdGpo() != null) {
//            	gPoProduct = generatePoProductRepository.findById(dto.getItemIdGpo()).orElse(null);
//            }
//
//			Stock stock = stockRepository.findByItemIdGpo(gPoProduct).orElse(null);
//			
//			System.out.println("STOCK GETTING"+stock);
//			 int startStockItemId = 1;
//		    if (stock != null) {
//		        // Update existing stock quantity
////		        Integer acceptedQty = acceptedQtyList.get(dto.getItemIdGpo());
//		        Integer acceptedQty = gPoProduct.getAddQty();
//		        if (acceptedQty != null) {
////		            stock.setQty(stock.getQty() + acceptedQty);
//		        	stock.setQtyReceived(acceptedQty);
//		        	
//		        }
//
//		        // Update existing stock items
//		        List<StockItems> existingStockItems = stock.getItems();
//		        for (StockItems stockItem : existingStockItems) {
//		            stockItem.setPartNo(partNoList.get(dto.getItemIdGpo()));
//		            stockItem.setSerialNo(stockItem.getSerialNo() + "," + accpetedSerialList.get(dto.getItemIdGpo()));
//		        }
//
//		        stockRepository.save(stock);
//
//		    } else {
//		        // Create new stock
//		        stock = new Stock();
//
////		        String lastStockId = stockRepository.findLastStockId();
////		        int startStockId = (lastStockId != null) ? Integer.parseInt(lastStockId.substring(1)) + 1 : 1;
//
//		        
//		        
////		        String newStockId = "S" + startStockId++;
////		        stock.setStockId(newStockId);
//		        
//		     // Create composite key
////		        StockId stockId = new StockId(newStockId, po_number.getPoNumber());
//		        StockId stockId = new StockId(dto.getItemIdGpo(), po_number.getPoNumber());
//		     // Assign composite key
//		        stock.setStockId(stockId);
//
//		        // Set additional stock info
//		        stock.setVendorPoNumber(gpo);
////		        stock.setPoNumber(po_number);
//		        
//
//                GeneratePoProduct gpoP1 = null;
//                if (dto.getItemIdGpo() != null) {
//                	gpoP1 = generatePoProductRepository.findById(dto.getItemIdGpo()).orElse(null);
//                }
//		        stock.setItemIdGpo(gpoP1);
//
//		        // Create new StockItem
////		        String lastStockItemId = stockItemsRepository.findLastStockItemId();
////		        int startStockItemId = (lastStockItemId != null) ? Integer.parseInt(lastStockItemId.substring(2)) + 1 : 1;
//		       
////		        String newStockItemId = "SI" + startStockItemId;
//
//		        StockItems stockItem = new StockItems();
////		        stockItem.setStockItemId(newStockItemId);
//		        stockItem.setStockItemId(dto.getItemIdGpo()+"-"+po_number.getPoNumber()+"-"+startStockItemId++);
//		        stockItem.setSerialNo(accpetedSerialList.get(dto.getItemIdGpo()));
//		        stockItem.setStock(stock); // associate with parent
//
//		        // Set details from gpi
//		        Optional<GeneratePoProduct> gpiOpt = generatePoProductRepository.findById(dto.getItemIdGpo());
//		        if (gpiOpt.isPresent()) {
//		            GeneratePoProduct gpi = gpiOpt.get();
//		            stock.setPartNo(gpi.getPartNo());
//		            stock.setOem(gpi.getOem());
//		            stock.setVendor(gpi.getGeneratePoProduct().getVendor());
//		            stock.setItemDescription(gpi.getDescription());
//		            stock.setQtyOrdered(gpi.getQty());
//		            stock.setQtyReceived(gpi.getAddQty());
//		            
//		            stockItem.setPartNo(gpi.getPartNo());
//		        }
//
//		        List<StockItems> newStockItems = new ArrayList<>();
//		        newStockItems.add(stockItem);
//		        stock.setItems(newStockItems);
//		        stockRepository.save(stock);
//		    }
//		}
//		generatePoRepository.save(gpo);
//		
//		
//		
//		
////		[[[[[[[[[[[[stocksaving new logic for saving sub items ]]]]]]]]]]]]
//		
//		for (InspectionRequestDto.InspectionSubItemDTO dto : request.getSubItems()) 
//		{
//			
//			
////			
//            
//            VendorPoInvoiceSubItem vPoInvoiceSubItem=null;
//            if (dto.getParentId() != null) {
//            	vPoInvoiceSubItem = vendorPoInvoiceSubItemRepository.findById(dto.getParentId()).orElse(null);
//            }
//            
//			Stock stock = stockRepository.findByStockIdStockId(vPoInvoiceSubItem.getInvoiceItemId()).orElse(null);
//			
//			System.out.println("STOCK GETTING"+stock);
//			 int startStockItemId = 1;
//		    if (stock != null) {
//		        // Update existing stock quantity
////		        Integer acceptedQty = acceptedQtyList.get(dto.getItemIdGpo());
//		        Integer acceptedQty = dto.getInvoiceQty();
//		        if (acceptedQty != null) {
////		            stock.setQty(stock.getQty() + acceptedQty);
//		        	stock.setQtyReceived(acceptedQty);
//		        	
//		        }
//
//		        // Update existing stock items
//		        List<StockItems> existingStockItems = stock.getItems();
//		        for (StockItems stockItem : existingStockItems) {
////		            stockItem.setPartNo(partNoList.get(dto.getItemIdGpo()));
//		            stockItem.setPartNo(partNoList.get(dto.getParentId()));
//		            stockItem.setSerialNo(stockItem.getSerialNo() + "," + accpetedSerialList.get(dto.getParentId()));
//		        }
//
//		        stockRepository.save(stock);
//
//		    } else {
//		        // Create new stock
//		        stock = new Stock();
//
//		        StockId stockId = new StockId(dto.getParentId(), po_number.getPoNumber());
//		     // Assign composite key
//		        stock.setStockId(stockId);
//
//		        stock.setVendorPoNumber(gpo);
//
//		        VendorPoInvoiceSubItem vPoInvoiceSubItem1=null;
//	            if (dto.getParentId() != null) {
//	            	vPoInvoiceSubItem1 = vendorPoInvoiceSubItemRepository.findById(dto.getParentId()).orElse(null);
//	            }
//
//
//		        StockItems stockItem = new StockItems();
////		        stockItem.setStockItemId(newStockItemId);
//		        stockItem.setStockItemId(dto.getParentId()+"-"+po_number.getPoNumber()+"-"+startStockItemId++);
//		        stockItem.setSerialNo(accpetedSerialList.get(dto.getParentId()));
//		        stockItem.setStock(stock); // associate with parent
//
//		        // Set details from gpi
//		        Optional<GeneratePoProduct> gpiOpt = generatePoProductRepository.findById(dto.getParentId());
////		        if (gpiOpt.isPresent()) {
////		            GeneratePoProduct gpi = gpiOpt.get();
////		            stock.setPartNo(gpi.getPartNo());
////		            stock.setOem(gpi.getOem());
////		            stock.setVendor(gpi.getGeneratePoProduct().getVendor());
//		            stock.setItemDescription(dto.getDescription());
//		            stock.setQtyOrdered(dto.getAcceptedQty());
//		            stock.setQtyReceived(dto.getRejectedQty());
//		            
////		            stockItem.setPartNo(gpi.getPartNo());
////		        }
//
//		        List<StockItems> newStockItems = new ArrayList<>();
//		        newStockItems.add(stockItem);
//		        stock.setItems(newStockItems);
//		        stockRepository.save(stock);
//		    }
//		}
//		
//		
////				[[[[[[[[[[[[()()(EndSubRecord HERER new logic for saving sub items ]]]]]]]]]]]]
//		
//	
//		List<GeneratePoProduct> gpos = generatePoProductRepository.findGeneratePoItemsByPoNumber(po_number);
//		
//		boolean allItemsCompleted = true;
//		
//		 Long totalAnalysisQty = analysisPoProductRepository.getTotalAnalysisQty(request.getPoNumber());
//		    Long totalGenerateAddQty = stockRepository.getTotalInspectedQty(request.getPoNumber());
//		    
//		    if(totalAnalysisQty==totalGenerateAddQty)
//		    {
//		    	allItemsCompleted=true;
//		    	
//		    }
//		    else {
//		    	allItemsCompleted=false;
//			}
//
////		for (GeneratePoProduct gpoProduct : gpos)
////		{
////		    int current_itemRow_addQty = Optional.ofNullable(gpoProduct.getAddQty()).orElse(0);
////		    int current_itemRow_realQty = gpoProduct.getQty();
////
////		    if (current_itemRow_addQty != current_itemRow_realQty) {
////		        allItemsCompleted = false;
////		        break; // no need to check further, one mismatch is enough
////		    }
////		}
//		// 🔹 Update Inspection status
//				if (allItemsCompleted){ 
//				    inspection.setStatus("IC");
//				}else{
//				    inspection.setStatus("IS");
//				} 
//
//				
//		inspectionRepository.save(inspection);
////		======================================================================================
////		updating status in inspection table done
////		now updating status in generatePo table 
////		=====================================================================================
//		String gpoStatus=gpo.getStatus();
//        
//        if (allItemsCompleted) {
//
////        	new starts
//        
////        	if(gpoStatus.equalsIgnoreCase("ECAC"))
////             {
////             	gpo.setStatus("ECACIC");
//////             	po_number.setStatus("EC"); 	
////             }
////       
////             else if(gpoStatus.equalsIgnoreCase("ECACIS"))
////             {	
////             	gpo.setStatus("ECACIC");
////
////             }
//        	
//        	gpo.setStatus("ECACIC");
//        	
////        	new ends	               
//        }
//
//        else {
//        	
//        	gpo.setStatus("ESASIS");
//        	
////        	
////             if(gpoStatus.equalsIgnoreCase("ESAS"))
////              {
////             	 gpo.setStatus("ESASIS");
////
////              }
////             else if(gpoStatus.equalsIgnoreCase("ECAC"))
////             {
////            	 gpo.setStatus("ECASIS");
////             }
////             else if(gpoStatus.equalsIgnoreCase("ECAC"))
////             {
////            	 gpo.setStatus("ECASIS");
////             }
////             
////             else if(gpoStatus.equalsIgnoreCase("ECAS"))
////             {
////            	 gpo.setStatus("ECASIS");
////             }
////             else if(gpoStatus.equalsIgnoreCase("ECAC"))
////             {
////             	 gpo.setStatus("ECACIS"); 
////             }
//
//        	  
//		}
//		
//		generatePoRepository.save(gpo);
//				 
//		poOrderRepo.save(po_number);
//		  statusUpdatePoService.updatePurchaseOrderStatus(po_number);
//
//    }
    
//    ===================18 NOVEMBER 2025 NEW SAVE METHOD ENDS HERE============
    
    
//    	======================25 November 2025 New save Method with service stock ====================
//    
//    @Transactional
//    public void saveInspection(InspectionRequestDto request) {
//    	
//    	 try {
//    	        ObjectMapper mapper = new ObjectMapper();
//    	        mapper.enable(SerializationFeature.INDENT_OUTPUT);
//
//    	        String json = mapper.writeValueAsString(request);
//    	        System.out.println("===== INSPECTION REQUEST DTO =====");
//    	        System.out.println(json);
//    	        System.out.println("===================================");
//
//    	    } catch (Exception e) {
//    	        e.printStackTrace();
//    	    }
// 
//        Inspection inspection = new Inspection();
//        System.out.println("Getting vendorPoNumber no. is"+request.getVendorPoNumber());
// 
//        String lastInspectionId = inspectionRepository.findLastInspectionId();
//	    int startInspectionId  = (lastInspectionId != null) ? Integer.parseInt(lastInspectionId.substring(1)) + 1 : 1;
//	    AtomicInteger nextInspectionId = new AtomicInteger(startInspectionId);
//	    String newInspectionId = "I" + nextInspectionId.getAndIncrement();
//	    
//	    inspection.setInspectionId(newInspectionId);
//	    
//	    System.out.println("request.getVendorPoNumber()"+request.getVendorPoNumber());
//	    System.out.println("request.INVOICE()"+request.getInvoiceNo());
//	    VendorPoInvoice invoice = vendorPoInvoiceRepository.findById(request.getInvoiceNo()).orElse(null);
////	            .orElseThrow(() -> new RuntimeException("Invoice not found"));
//
//	    invoice.setStatus("IC");
//	    vendorPoInvoiceRepository.save(invoice);
//	    
//	    
////	    Vendor vendor = vendorRepo.findById(request.getVendorId())
////                .orElseThrow(() -> new RuntimeException("Vendor not found with id: " + request.getVendorId()));
//
//GeneratePo gp=generatePoRepository.findById(request.getVendorPoNumber()).orElseGet(null);
//        
//       
//        
//        
//        String vendorId=gp.getVendor().getVendorId();
//        Vendor vendor1 = vendorRepo.findById(vendorId)
//                .orElseThrow(() -> new RuntimeException("Vendor not found with id: " + vendorId));
//       
//	    
//	    inspection.setVendor(vendor1);
//	    
//	    PurchaseOrder po_number=poOrderRepo.findByPoNumber(request.getPoNumber())
//        		.orElseThrow(()-> new RuntimeException("Purchase Order not found"+request.getPoNumber()));
//        
//      
//	    inspection.setPoNumber(po_number);
//	    GeneratePo gpo=generatePoRepository.findByVendorPoNumber(request.getVendorPoNumber());
//       
//	    inspection.setVendorPoNumber(gpo);
//	    
//	    inspection.setInvoiceNo(request.getInvoiceNo());
//	    
//
//        inspection.setInspectionPname(request.getInspectionPname());
//        inspection.setInspectionType(request.getInspectionType());
//        inspection.setNewInspectionPname(request.getNewInspectionPname());
//        inspection.setNewInspectionDesignation(request.getNewInspectionDesignation());
//        inspection.setNewInspectionAgency(request.getNewInspectionAgency());
//        inspection.setGeneralRemark(request.getGeneralRemark());
//        inspection.setInspectionDate(request.getInspectionDate());
////        inspection.setFaultStatus(request.getFaultStatus());
//
//
//        Map<String,Integer> qtyList=new HashMap<String, Integer>();
////        Map<String,Integer> acceptedQtyList=new HashMap<String, Integer>();
////        Map<String,Integer> rejectedQtyList=new HashMap<String,Integer>();
//        Map<String,String> partNoList=new HashMap<String,String>();
//      
//        
//        Map<String,String> accpetedSerialList=new HashMap<String, String>();
//        Map<String,String> rejectedSerialList=new HashMap<String,String>();
//        
//      
//        List<InspectionItems> items = new ArrayList<>();
//        List<InspectionSubItems> subItems = new ArrayList<>();
//        
//        
//        String lastInspectionItemId = inspectionItemsRepository.findLastInspectionItemId();
//	    int startInspectionItemId  = (lastInspectionItemId != null) ? Integer.parseInt(lastInspectionItemId.substring(2)) + 1 : 1;
//	    AtomicInteger nextInspectionItemId = new AtomicInteger(startInspectionItemId);
//
//	    GeneratePoProduct gpoProductForUpdatingAddQty = null;
//	    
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
//
//            qtyList.put(dto.getItemIdGpo(), dto.getQty());
////            acceptedQtyList.put(dto.getItemIdGpo(), dto.getAcceptedQty());
////            rejectedQtyList.put(dto.getItemIdGpo(), dto.getRejectedQty());
//            
//            accpetedSerialList.put(dto.getItemIdGpo(),dto.getAcceptedSerials());
//            rejectedSerialList.put(dto.getItemIdGpo(),dto.getRejectedSerials());
// 
//            item.setVerified(true);
//            item.setRemarks(dto.getRemarks());
//            
//            item.setItemType(dto.getItemType());            
//            item.setAcceptedSerials(dto.getAcceptedSerials());
//            item.setRejectedSerials(dto.getRejectedSerials());
//
//            
//                        if (dto.getItemIdGpo() != null) {
//                        	gpoProductForUpdatingAddQty = generatePoProductRepository.findById(dto.getItemIdGpo()).orElse(null);
//                        	System.out.println("FOUND "+dto.getItemIdGpo());
//                        }
//                       
//            item.setItemIdGpo(gpoProductForUpdatingAddQty);
//            
////            generatePoProductRepository.findById(dto.getItemIdGpo()).ifPresent(gpi -> {
//            if(gpoProductForUpdatingAddQty!=null) {
////                Integer currentQty = gpi.getAddQty();
//                Integer currentQty = gpoProductForUpdatingAddQty.getAddQty();
//                
//                Integer acceptedQty = dto.getAcceptedQty();
//                Integer rejectedQty= dto.getRejectedQty();
//                
//                int finalQuantityToUpdate=currentQty-rejectedQty;
////                partNoList.put(dto.getItemIdGpo(),gpi.getPartNo());
//                partNoList.put(dto.getItemIdGpo(),gpoProductForUpdatingAddQty.getPartNo());
//
//                if (currentQty != null && currentQty > 0 && acceptedQty != null && acceptedQty >0) {
////                    gpi.setAddQty(currentQty - acceptedQty);
////                    gpi.setAddQty(currentQty - rejectedQty);
////                	gpoProduct.setAddQty(currentQty - rejectedQty);
//                	gpoProductForUpdatingAddQty.setAddQty(finalQuantityToUpdate);
//                }
//            }
////            });
//            
//
//            item.setInspectionItems(inspection);
//            items.add(item);
//        }
//        
//        
//        
////============SUB ITEMS SAVING LOGIC===================
//        
//        for (InspectionRequestDto.InspectionSubItemDTO dto : request.getSubItems()) {
//            InspectionSubItems item = new InspectionSubItems();
//            String newInspectionItemId = "IT" + nextInspectionItemId.getAndIncrement();
//            item.setInspectionItemId(newInspectionItemId);
//            item.setDescription(dto.getDescription());
//            item.setQty(dto.getQty());
//            item.setAcceptedQty(dto.getAcceptedQty());
//            item.setRejectedQty(dto.getRejectedQty());
//            item.setInvoiceQty(dto.getInvoiceQty());
//           
//
//            qtyList.put(dto.getParentId(), dto.getQty());
//            
//            accpetedSerialList.put(dto.getParentId(),dto.getAcceptedSerials());
//            rejectedSerialList.put(dto.getParentId(),dto.getRejectedSerials());
// 
//            item.setVerified(true);
//            item.setRemarks(dto.getRemarks());
//            
//            item.setItemType(dto.getItemType());            
//            item.setAcceptedSerials(dto.getAcceptedSerials());
//            item.setRejectedSerials(dto.getRejectedSerials());
//         
//
//            item.setInspectionSubItems(inspection);
//            subItems.add(item);
//        }
////============SUB ITEMS SAVING LOGIC EndS HERE==================
//
//        inspection.getItems().clear();
//        inspection.getItems().addAll(items);
//        
//        generatePoProductRepository.save(gpoProductForUpdatingAddQty);
//        inspectionRepository.save(inspection);
////        int startStockId = 1;
//		for (InspectionRequestDto.InspectionItemDTO dto : request.getItems()) 
//		{
//			
//			System.out.println("dto.getItemIdGpo()"+dto.getItemIdGpo());
//			GeneratePoProduct gPoProduct = null;
//            if (dto.getItemIdGpo() != null) {
//            	gPoProduct = generatePoProductRepository.findById(dto.getItemIdGpo()).orElse(null);
//            }
//
//			Stock stock = stockRepository.findByItemIdGpo(gPoProduct).orElse(null);
//			
//			System.out.println("STOCK GETTING"+stock);
//			 int startStockItemId = 1;
//		    if (stock != null) {
//		        // Update existing stock quantity
////		        Integer acceptedQty = acceptedQtyList.get(dto.getItemIdGpo());
//		        Integer acceptedQty = gPoProduct.getAddQty();
//		        if (acceptedQty != null) {
////		            stock.setQty(stock.getQty() + acceptedQty);
//		        	stock.setQtyReceived(acceptedQty);
//		        	
//		        }
//
//		        // Update existing stock items
//		        List<StockItems> existingStockItems = stock.getItems();
//		        for (StockItems stockItem : existingStockItems) {
//		            stockItem.setPartNo(partNoList.get(dto.getItemIdGpo()));
//		            stockItem.setSerialNo(stockItem.getSerialNo() + "," + accpetedSerialList.get(dto.getItemIdGpo()));
//		        }
//
//		        stockRepository.save(stock);
//
//		    } else {
//		        // Create new stock
//		        stock = new Stock();
//
////		        String lastStockId = stockRepository.findLastStockId();
////		        int startStockId = (lastStockId != null) ? Integer.parseInt(lastStockId.substring(1)) + 1 : 1;
//
//		        
//		        
////		        String newStockId = "S" + startStockId++;
////		        stock.setStockId(newStockId);
//		        
//		     // Create composite key
////		        StockId stockId = new StockId(newStockId, po_number.getPoNumber());
//		        StockId stockId = new StockId(dto.getItemIdGpo(), po_number.getPoNumber());
//		     // Assign composite key
//		        stock.setStockId(stockId);
//
//		        // Set additional stock info
//		        stock.setVendorPoNumber(gpo);
////		        stock.setPoNumber(po_number);
//		        
//
//                GeneratePoProduct gpoP1 = null;
//                if (dto.getItemIdGpo() != null) {
//                	gpoP1 = generatePoProductRepository.findById(dto.getItemIdGpo()).orElse(null);
//                }
//		        stock.setItemIdGpo(gpoP1);
//
//		        // Create new StockItem
////		        String lastStockItemId = stockItemsRepository.findLastStockItemId();
////		        int startStockItemId = (lastStockItemId != null) ? Integer.parseInt(lastStockItemId.substring(2)) + 1 : 1;
//		       
////		        String newStockItemId = "SI" + startStockItemId;
//
//		        StockItems stockItem = new StockItems();
////		        stockItem.setStockItemId(newStockItemId);
//		        stockItem.setStockItemId(dto.getItemIdGpo()+"-"+po_number.getPoNumber()+"-"+startStockItemId++);
//		        stockItem.setSerialNo(accpetedSerialList.get(dto.getItemIdGpo()));
//		        stockItem.setStock(stock); // associate with parent
//
//		        // Set details from gpi
//		        Optional<GeneratePoProduct> gpiOpt = generatePoProductRepository.findById(dto.getItemIdGpo());
//		        if (gpiOpt.isPresent()) {
//		            GeneratePoProduct gpi = gpiOpt.get();
////		            stock.setPartNo(gpi.getPartNo());
//		            stock.setOem(gpi.getOem());
//		            stock.setVendor(gpi.getGeneratePoProduct().getVendor());
//		            stock.setItemDescription(gpi.getDescription());
//		            stock.setQtyOrdered(gpi.getQty());
//		            stock.setQtyReceived(gpi.getAddQty());
//		            
//		            stockItem.setPartNo(gpi.getPartNo());
//		        }
//
//		        List<StockItems> newStockItems = new ArrayList<>();
//		        newStockItems.add(stockItem);
//		        stock.setItems(newStockItems);
//		        stockRepository.save(stock);
//		    }
//		}
//		generatePoRepository.save(gpo);
//		
//		
//		
//		
////		[[[[[[[[[[[[stocksaving new logic for saving sub items ]]]]]]]]]]]]
//		
//		for (InspectionRequestDto.InspectionSubItemDTO dto : request.getSubItems()) 
//		{
//			
//			
//			String descriptionType="";
//			descriptionType=dto.getItemType();
//			VendorPoInvoiceSubItem vPoInvoiceSubItem=null;
//            if (dto.getParentId() != null) {
//            	vPoInvoiceSubItem = vendorPoInvoiceSubItemRepository.findById(dto.getParentId()).orElse(null);
//            }
//			Stock stock = stockRepository.findByStockIdStockId(vPoInvoiceSubItem.getInvoiceItemId()).orElse(null);
//			
//			if(descriptionType.equalsIgnoreCase("Active")||descriptionType.equalsIgnoreCase("Passive"))
//			{
//				
////				VendorPoInvoiceSubItem vPoInvoiceSubItem=null;
////	            if (dto.getParentId() != null) {
////	            	vPoInvoiceSubItem = vendorPoInvoiceSubItemRepository.findById(dto.getParentId()).orElse(null);
////	            }
////				Stock stock = stockRepository.findByStockIdStockId(vPoInvoiceSubItem.getInvoiceItemId()).orElse(null);
//				System.out.println("STOCK GETTING"+stock);
//				
//				 int startStockItemId = 1;
//				 
//
//				    if (stock != null) {
//				        // Update existing stock quantity
////				        Integer acceptedQty = acceptedQtyList.get(dto.getItemIdGpo());
//				        Integer acceptedQty = dto.getInvoiceQty();
//				        if (acceptedQty != null) {
////				            stock.setQty(stock.getQty() + acceptedQty);
//				        	stock.setQtyReceived(acceptedQty);
//				        	
//				        }
//
//				        // Update existing stock items
//				        List<StockItems> existingStockItems = stock.getItems();
//				        for (StockItems stockItem : existingStockItems) {
////				            stockItem.setPartNo(partNoList.get(dto.getItemIdGpo()));
//				            stockItem.setPartNo(partNoList.get(dto.getParentId()));
//				            stockItem.setSerialNo(stockItem.getSerialNo() + "," + accpetedSerialList.get(dto.getParentId()));
//				        }
//
//				        stockRepository.save(stock);
//
//				    } // updating old stock value  
//				    else
//				    {
//				        // Create new stock
//				        stock = new Stock();
//
//				        StockId stockId = new StockId(dto.getParentId(), po_number.getPoNumber());
//				     // Assign composite key
//				        stock.setStockId(stockId);
//
//				        stock.setVendorPoNumber(gpo);
//
//				        VendorPoInvoiceSubItem vPoInvoiceSubItem1=null;
//			            if (dto.getParentId() != null) {
//			            	vPoInvoiceSubItem1 = vendorPoInvoiceSubItemRepository.findById(dto.getParentId()).orElse(null);
//			            }
//
//
//				        StockItems stockItem = new StockItems();
////				        stockItem.setStockItemId(newStockItemId);
//				        stockItem.setStockItemId(dto.getParentId()+"-"+po_number.getPoNumber()+"-"+startStockItemId++);
//				        stockItem.setSerialNo(accpetedSerialList.get(dto.getParentId()));
//				        stockItem.setStock(stock); // associate with parent
//
//				        // Set details from gpi
//				        Optional<GeneratePoProduct> gpiOpt = generatePoProductRepository.findById(dto.getParentId());
////				        if (gpiOpt.isPresent()) {
////				            GeneratePoProduct gpi = gpiOpt.get();
////				            stock.setPartNo(gpi.getPartNo());
////				            stock.setOem(gpi.getOem());
////				            stock.setVendor(gpi.getGeneratePoProduct().getVendor());
//				            stock.setItemDescription(dto.getDescription());
//				            stock.setQtyOrdered(dto.getAcceptedQty());
//				            stock.setQtyReceived(dto.getRejectedQty());
//				            
////				            stockItem.setPartNo(gpi.getPartNo());
////				        }
//
//				        List<StockItems> newStockItems = new ArrayList<>();
//				        newStockItems.add(stockItem);
//				        stock.setItems(newStockItems);
//				        stockRepository.save(stock);
//				    }
//				
//			}
//			else if(descriptionType.equalsIgnoreCase("Software")||descriptionType.equalsIgnoreCase("Subscription"))
//			{
//				
//				
////				VendorPoInvoiceSubItem vPoInvoiceSubItem=null;
////	            if (dto.getParentId() != null) {
////	            	vPoInvoiceSubItem = vendorPoInvoiceSubItemRepository.findById(dto.getParentId()).orElse(null);
////	            }
//				
////				ServiceStock serviceStock = serviceStockRepository.findByServiceStockIdStockId(vPoInvoiceSubItem.getInvoiceItemId()).orElse(null);
//				
//				
//				
////				 int startStockItemId = 1;
////				 
////
////				    if (serviceStock != null) {
////				        // Update existing stock quantity
//////				        Integer acceptedQty = acceptedQtyList.get(dto.getItemIdGpo());
////				        Integer acceptedQty = dto.getInvoiceQty();
////				        if (acceptedQty != null) {
//////				            stock.setQty(stock.getQty() + acceptedQty);
////				        	serviceStock.setQtyReceived(acceptedQty);
////				        	
////				        }
////
////				        // Update existing stock items
//////				        List<StockItems> existingStockItems = serviceStock.getItems();
////				        List<StockItemsService> existingServiceStockItems = serviceStock.getItems();
////				        for (StockItemsService serviceStockItem : existingServiceStockItems) {
//////				            stockItem.setPartNo(partNoList.get(dto.getItemIdGpo()));
//////				        	serviceStockItem.setPartNo(partNoList.get(dto.getParentId()));
////				        	serviceStockItem.setLicenseNo(serviceStockItem.getLicenseNo() + "," + accpetedSerialList.get(dto.getParentId()));
////				        }
////
////				        serviceStockRepository.save(serviceStock);
////
////				    } // updating old stock value  
////				    else
////				    {
////				        // Create new stock
////				    	serviceStock = new ServiceStock();
////
//////				        StockId stockId = new StockId(dto.getParentId(), po_number.getPoNumber());
////				        ServiceStockId stockId = new ServiceStockId(dto.getParentId(), po_number.getPoNumber());
////				     // Assign composite key
////				        serviceStock.setServiceStockId(stockId);
////				       
////
////				        serviceStock.setVendorPoNumber(gpo);
////
////				        VendorPoInvoiceSubItem vPoInvoiceSubItem1=null;
////			            if (dto.getParentId() != null) {
////			            	vPoInvoiceSubItem1 = vendorPoInvoiceSubItemRepository.findById(dto.getParentId()).orElse(null);
////			            }
////
////
////				        StockItemsService serviceStockItem = new StockItemsService();
//////				        stockItem.setStockItemId(newStockItemId);
////				        serviceStockItem.setServiceStockItemId(dto.getParentId()+"-"+po_number.getPoNumber()+"-"+startStockItemId++);
////				        serviceStockItem.setLicenseNo(accpetedSerialList.get(dto.getParentId()));
////				        serviceStockItem.setServiceStock(serviceStock); // associate with parent
//////				        serviceStockItem.setStock(stock); // associate with parent
////
////				        // Set details from gpi
////				        Optional<GeneratePoProduct> gpiOpt = generatePoProductRepository.findById(dto.getParentId());
//////				        if (gpiOpt.isPresent()) {
//////				            GeneratePoProduct gpi = gpiOpt.get();
//////				            stock.setPartNo(gpi.getPartNo());
//////				            stock.setOem(gpi.getOem());
//////				            stock.setVendor(gpi.getGeneratePoProduct().getVendor());
////				        serviceStock.setItemDescription(dto.getDescription());
////				        serviceStock.setQtyOrdered(dto.getAcceptedQty());
////				        serviceStock.setQtyReceived(dto.getRejectedQty());
////				            
//////				            stockItem.setPartNo(gpi.getPartNo());
//////				        }
////
////				        List<StockItemsService> newServiceStockItems = new ArrayList<>();
////				        newServiceStockItems.add(serviceStockItem);
////				        serviceStock.setItems(newServiceStockItems);
////				        serviceStockRepository.save(serviceStock);
////				    }
//			}
//			
//			
//			
//			 
//		    
//		}
//		
//		
////				[[[[[[[[[[[[()()(EndSubRecord HERER new logic for saving sub items ]]]]]]]]]]]]
//		
//	
//		List<GeneratePoProduct> gpos = generatePoProductRepository.findGeneratePoItemsByPoNumber(po_number);
//		
//		boolean allItemsCompleted = true;
//		
//		 Long totalAnalysisQty = analysisPoProductRepository.getTotalAnalysisQty(request.getPoNumber());
//		    Long totalGenerateAddQty = stockRepository.getTotalInspectedQty(request.getPoNumber());
//		    
//		    if(totalAnalysisQty==totalGenerateAddQty)
//		    {
//		    	allItemsCompleted=true;
//		    	
//		    }
//		    else {
//		    	allItemsCompleted=false;
//			}
//
//
//		// 🔹 Update Inspection status
//				if (allItemsCompleted){ 
//				    inspection.setStatus("IC");
//				}else{
//				    inspection.setStatus("IS");
//				} 
//
//				
//		inspectionRepository.save(inspection);
////		======================================================================================
////		updating status in inspection table done
////		now updating status in generatePo table 
////		=====================================================================================
//		String gpoStatus=gpo.getStatus();
//        
//        if (allItemsCompleted) {
//        	gpo.setStatus("ECACIC");
//        }
//
//        else {
//        	
//        	gpo.setStatus("ESASIS");
//        	  
//		}
//		
//		generatePoRepository.save(gpo);
//				 
//		poOrderRepo.save(po_number);
//		  statusUpdatePoService.updatePurchaseOrderStatus(po_number);
//
//    }
    
    
//    ========================= 25 November 2025 new save method with service stock ends here=========
    
    
//    ============================26 November 2025 new save method with service in child table here======
    
    
//    @Transactional
//    public void saveInspection(InspectionRequestDto request) {
//    	
//    	 try {
//    	        ObjectMapper mapper = new ObjectMapper();
//    	        mapper.enable(SerializationFeature.INDENT_OUTPUT);
//
//    	        String json = mapper.writeValueAsString(request);
//    	        System.out.println("===== INSPECTION REQUEST DTO =====");
//    	        System.out.println(json);
//    	        System.out.println("===================================");
//
//    	    } catch (Exception e) {
//    	        e.printStackTrace();
//    	    }
// 
//        Inspection inspection = new Inspection();
//        System.out.println("Getting vendorPoNumber no. is"+request.getVendorPoNumber());
// 
//        String lastInspectionId = inspectionRepository.findLastInspectionId();
//	    int startInspectionId  = (lastInspectionId != null) ? Integer.parseInt(lastInspectionId.substring(1)) + 1 : 1;
//	    AtomicInteger nextInspectionId = new AtomicInteger(startInspectionId);
//	    String newInspectionId = "I" + nextInspectionId.getAndIncrement();
//	    
//	    inspection.setInspectionId(newInspectionId);
//	    
//	    System.out.println("request.getVendorPoNumber()"+request.getVendorPoNumber());
//	    System.out.println("request.INVOICE()"+request.getInvoiceNo());
//	    VendorPoInvoice invoice = vendorPoInvoiceRepository.findById(request.getInvoiceNo()).orElse(null);
////	            .orElseThrow(() -> new RuntimeException("Invoice not found"));
//
//	    invoice.setStatus("IC");
//	    vendorPoInvoiceRepository.save(invoice);
//	    
//	    
////	    Vendor vendor = vendorRepo.findById(request.getVendorId())
////                .orElseThrow(() -> new RuntimeException("Vendor not found with id: " + request.getVendorId()));
//
//GeneratePo gp=generatePoRepository.findById(request.getVendorPoNumber()).orElseGet(null);
//        
//       
//        String vendorId=gp.getVendor().getVendorId();
//        Vendor vendor1 = vendorRepo.findById(vendorId)
//                .orElseThrow(() -> new RuntimeException("Vendor not found with id: " + vendorId));
//       
//	    
//	    inspection.setVendor(vendor1);
//	    
//	    PurchaseOrder po_number=poOrderRepo.findByPoNumber(request.getPoNumber())
//        		.orElseThrow(()-> new RuntimeException("Purchase Order not found"+request.getPoNumber()));
//        
//      
//	    inspection.setPoNumber(po_number);
//	    GeneratePo gpo=generatePoRepository.findByVendorPoNumber(request.getVendorPoNumber());
//       
//	    inspection.setVendorPoNumber(gpo);
//	    
//	    inspection.setInvoiceNo(request.getInvoiceNo());
//	    
//
//        inspection.setInspectionPname(request.getInspectionPname());
//        inspection.setInspectionType(request.getInspectionType());
//        inspection.setNewInspectionPname(request.getNewInspectionPname());
//        inspection.setNewInspectionDesignation(request.getNewInspectionDesignation());
//        inspection.setNewInspectionAgency(request.getNewInspectionAgency());
//        inspection.setGeneralRemark(request.getGeneralRemark());
//        inspection.setInspectionDate(request.getInspectionDate());
////        inspection.setFaultStatus(request.getFaultStatus());
//
//
//        Map<String,Integer> qtyList=new HashMap<String, Integer>();
////        Map<String,Integer> acceptedQtyList=new HashMap<String, Integer>();
////        Map<String,Integer> rejectedQtyList=new HashMap<String,Integer>();
//        Map<String,String> partNoList=new HashMap<String,String>();
//      
//        
//        Map<String,String> accpetedSerialList=new HashMap<String, String>();
//        Map<String,String> rejectedSerialList=new HashMap<String,String>();
//        
//      
//        List<InspectionItems> items = new ArrayList<>();
//        List<InspectionSubItems> subItems = new ArrayList<>();
//        
//        
//        String lastInspectionItemId = inspectionItemsRepository.findLastInspectionItemId();
//	    int startInspectionItemId  = (lastInspectionItemId != null) ? Integer.parseInt(lastInspectionItemId.substring(2)) + 1 : 1;
//	    AtomicInteger nextInspectionItemId = new AtomicInteger(startInspectionItemId);
//
//	    GeneratePoProduct gpoProductForUpdatingAddQty = null;
//	    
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
//
//            qtyList.put(dto.getItemIdGpo(), dto.getQty());
////            acceptedQtyList.put(dto.getItemIdGpo(), dto.getAcceptedQty());
////            rejectedQtyList.put(dto.getItemIdGpo(), dto.getRejectedQty());
//            
//            accpetedSerialList.put(dto.getItemIdGpo(),dto.getAcceptedSerials());
//            rejectedSerialList.put(dto.getItemIdGpo(),dto.getRejectedSerials());
// 
//            item.setVerified(true);
//            item.setRemarks(dto.getRemarks());
//            
//            item.setItemType(dto.getItemType());            
//            item.setAcceptedSerials(dto.getAcceptedSerials());
//            item.setRejectedSerials(dto.getRejectedSerials());
//
//            
//                        if (dto.getItemIdGpo() != null) {
//                        	gpoProductForUpdatingAddQty = generatePoProductRepository.findById(dto.getItemIdGpo()).orElse(null);
//                        	System.out.println("FOUND "+dto.getItemIdGpo());
//                        }
//                       
//            item.setItemIdGpo(gpoProductForUpdatingAddQty);
//            
////            generatePoProductRepository.findById(dto.getItemIdGpo()).ifPresent(gpi -> {
//            if(gpoProductForUpdatingAddQty!=null) {
////                Integer currentQty = gpi.getAddQty();
//                Integer currentQty = gpoProductForUpdatingAddQty.getAddQty();
//                
//                Integer acceptedQty = dto.getAcceptedQty();
//                Integer rejectedQty= dto.getRejectedQty();
//                
//                int finalQuantityToUpdate=currentQty-rejectedQty;
////                partNoList.put(dto.getItemIdGpo(),gpi.getPartNo());
//                partNoList.put(dto.getItemIdGpo(),gpoProductForUpdatingAddQty.getPartNo());
//
//                if (currentQty != null && currentQty > 0 && acceptedQty != null && acceptedQty >0) {
////                    gpi.setAddQty(currentQty - acceptedQty);
////                    gpi.setAddQty(currentQty - rejectedQty);
////                	gpoProduct.setAddQty(currentQty - rejectedQty);
//                	gpoProductForUpdatingAddQty.setAddQty(finalQuantityToUpdate);
//                }
//            }
////            });
//            
//
//            item.setInspectionItems(inspection);
//            items.add(item);
//        }
//        
//        
//        
////============SUB ITEMS SAVING LOGIC===================
//        
//        for (InspectionRequestDto.InspectionSubItemDTO dto : request.getSubItems()) {
//            InspectionSubItems item = new InspectionSubItems();
//            String newInspectionItemId = "IT" + nextInspectionItemId.getAndIncrement();
//            item.setInspectionItemId(newInspectionItemId);
//            item.setDescription(dto.getDescription());
//            item.setQty(dto.getQty());
//            item.setAcceptedQty(dto.getAcceptedQty());
//            item.setRejectedQty(dto.getRejectedQty());
//            item.setInvoiceQty(dto.getInvoiceQty());
//           
//
//            qtyList.put(dto.getParentId(), dto.getQty());
//            
//            accpetedSerialList.put(dto.getParentId(),dto.getAcceptedSerials());
//            rejectedSerialList.put(dto.getParentId(),dto.getRejectedSerials());
// 
//            item.setVerified(true);
//            item.setRemarks(dto.getRemarks());
//            
//            item.setItemType(dto.getItemType());            
//            item.setAcceptedSerials(dto.getAcceptedSerials());
//            item.setRejectedSerials(dto.getRejectedSerials());
//         
//
//            item.setInspectionSubItems(inspection);
//            subItems.add(item);
//        }
////============SUB ITEMS SAVING LOGIC EndS HERE==================
//
//        inspection.getItems().clear();
//        inspection.getItems().addAll(items);
//        inspection.getSubItems().addAll(subItems);
//        
////        ====================================================
//        
//        generatePoProductRepository.save(gpoProductForUpdatingAddQty);
//        inspectionRepository.save(inspection);
////        int startStockId = 1;
//		for (InspectionRequestDto.InspectionItemDTO dto : request.getItems()) 
//		{
//			
//			System.out.println("dto.getItemIdGpo()"+dto.getItemIdGpo());
//			GeneratePoProduct gPoProduct = null;
//            if (dto.getItemIdGpo() != null) {
//            	gPoProduct = generatePoProductRepository.findById(dto.getItemIdGpo()).orElse(null);
//            }
//
//			Stock stock = stockRepository.findByItemIdGpo(gPoProduct).orElse(null);
//			
//			System.out.println("STOCK GETTING"+stock);
//			 int startStockItemId = 1;
////		    if (stock != null) {
////		        // Update existing stock quantity
//////		        Integer acceptedQty = acceptedQtyList.get(dto.getItemIdGpo());
////		        Integer acceptedQty = gPoProduct.getAddQty();
////		        if (acceptedQty != null) {
//////		            stock.setQty(stock.getQty() + acceptedQty);
////		        	stock.setQtyReceived(acceptedQty);
////		        	
////		        }
////
////		        // Update existing stock items
////		        List<StockItems> existingStockItems = stock.getItems();
////		        for (StockItems stockItem : existingStockItems) {
////		            stockItem.setPartNo(partNoList.get(dto.getItemIdGpo()));
////		            stockItem.setSerialNo(stockItem.getSerialNo() + "," + accpetedSerialList.get(dto.getItemIdGpo()));
////		        }
////
////		        stockRepository.save(stock);
////
////		    } else {
////		        // Create new stock
////		        stock = new Stock();
////
//////		        String lastStockId = stockRepository.findLastStockId();
//////		        int startStockId = (lastStockId != null) ? Integer.parseInt(lastStockId.substring(1)) + 1 : 1;
////
////		        
////		        
//////		        String newStockId = "S" + startStockId++;
//////		        stock.setStockId(newStockId);
////		        
////		     // Create composite key
//////		        StockId stockId = new StockId(newStockId, po_number.getPoNumber());
////		        StockId stockId = new StockId(dto.getItemIdGpo(), po_number.getPoNumber());
////		     // Assign composite key
////		        stock.setStockId(stockId);
////
////		        // Set additional stock info
////		        stock.setVendorPoNumber(gpo);
//////		        stock.setPoNumber(po_number);
////		        
////
////                GeneratePoProduct gpoP1 = null;
////                if (dto.getItemIdGpo() != null) {
////                	gpoP1 = generatePoProductRepository.findById(dto.getItemIdGpo()).orElse(null);
////                }
////		        stock.setItemIdGpo(gpoP1);
////
////		        // Create new StockItem
//////		        String lastStockItemId = stockItemsRepository.findLastStockItemId();
//////		        int startStockItemId = (lastStockItemId != null) ? Integer.parseInt(lastStockItemId.substring(2)) + 1 : 1;
////		       
//////		        String newStockItemId = "SI" + startStockItemId;
////
////		        StockItems stockItem = new StockItems();
//////		        stockItem.setStockItemId(newStockItemId);
////		        stockItem.setStockItemId(dto.getItemIdGpo()+"-"+po_number.getPoNumber()+"-"+startStockItemId++);
////		        stockItem.setSerialNo(accpetedSerialList.get(dto.getItemIdGpo()));
////		        stockItem.setStock(stock); // associate with parent
////
////		        // Set details from gpi
////		        Optional<GeneratePoProduct> gpiOpt = generatePoProductRepository.findById(dto.getItemIdGpo());
////		        if (gpiOpt.isPresent()) {
////		            GeneratePoProduct gpi = gpiOpt.get();
//////		            stock.setPartNo(gpi.getPartNo());
////		            stock.setOem(gpi.getOem());
////		            stock.setVendor(gpi.getGeneratePoProduct().getVendor());
////		            stock.setItemDescription(gpi.getDescription());
////		            stock.setQtyOrdered(gpi.getQty());
////		            stock.setQtyReceived(gpi.getAddQty());
////		            
////		            stockItem.setPartNo(gpi.getPartNo());
////		        }
////
////		        List<StockItems> newStockItems = new ArrayList<>();
////		        newStockItems.add(stockItem);
////		        stock.setItems(newStockItems);
////		        stockRepository.save(stock);
////		    }
//		    
//		    
//		    
//		    String descriptionType="";
//			descriptionType=dto.getItemType();
////			VendorPoInvoiceSubItem vPoInvoiceSubItem=null;
////            if (dto.getParentId() != null) {
////            	vPoInvoiceSubItem = vendorPoInvoiceSubItemRepository.findById(dto.getParentId()).orElse(null);
////            }
////			Stock stock = stockRepository.findByStockIdStockId(vPoInvoiceSubItem.getInvoiceItemId()).orElse(null);
//			
//			if(descriptionType.equalsIgnoreCase("Active")||descriptionType.equalsIgnoreCase("Passive"))
//			{
//				
////				VendorPoInvoiceSubItem vPoInvoiceSubItem=null;
////	            if (dto.getParentId() != null) {
////	            	vPoInvoiceSubItem = vendorPoInvoiceSubItemRepository.findById(dto.getParentId()).orElse(null);
////	            }
////				Stock stock = stockRepository.findByStockIdStockId(vPoInvoiceSubItem.getInvoiceItemId()).orElse(null);
//				System.out.println("STOCK GETTING"+stock);
//				
////				 int startStockItemId = 1;
//				 
//
//				    if (stock != null) {
//				        // Update existing stock quantity
////				        Integer acceptedQty = acceptedQtyList.get(dto.getItemIdGpo());
//				        Integer acceptedQty = dto.getInvoiceQty();
//				        if (acceptedQty != null) {
////				            stock.setQty(stock.getQty() + acceptedQty);
//				        	stock.setQtyReceived(acceptedQty);
//				        	
//				        }
//
//				        // Update existing stock items
//				        List<StockItems> existingStockItems = stock.getItems();
//				        for (StockItems stockItem : existingStockItems) {
//				            stockItem.setPartNo(partNoList.get(dto.getItemIdGpo()));
////				            stockItem.setPartNo(partNoList.get(dto.getParentId()));
//				            stockItem.setSerialNo(stockItem.getSerialNo() + "," + accpetedSerialList.get(dto.getItemIdGpo()));
//				        }
//
//				        stockRepository.save(stock);
//
//				    } // updating old stock value  
//				    else
//				    {
//				        // Create new stock
//				        stock = new Stock();
//
//				        StockId stockId = new StockId(dto.getItemIdGpo(), po_number.getPoNumber());
//				     // Assign composite key
//				        stock.setStockId(stockId);
//
//				        stock.setVendorPoNumber(gpo);
//
//				        VendorPoInvoiceSubItem vPoInvoiceSubItem1=null;
//			            if (dto.getItemIdGpo() != null) {
//			            	vPoInvoiceSubItem1 = vendorPoInvoiceSubItemRepository.findById(dto.getItemIdGpo()).orElse(null);
//			            }
//
//
//				        StockItems stockItem = new StockItems();
////				        stockItem.setStockItemId(newStockItemId);
//				        stockItem.setStockItemId(dto.getItemIdGpo()+"-"+po_number.getPoNumber()+"-"+startStockItemId++);
//				        stockItem.setSerialNo(accpetedSerialList.get(dto.getItemIdGpo()));
//				        stockItem.setStock(stock); // associate with parent
//
//				        // Set details from gpi
//				        Optional<GeneratePoProduct> gpiOpt = generatePoProductRepository.findById(dto.getItemIdGpo());
////				        if (gpiOpt.isPresent()) {
////				            GeneratePoProduct gpi = gpiOpt.get();
////				            stock.setPartNo(gpi.getPartNo());
////				            stock.setOem(gpi.getOem());
////				            stock.setVendor(gpi.getGeneratePoProduct().getVendor());
//				            stock.setItemDescription(dto.getDescription());
//				            stock.setQtyOrdered(dto.getAcceptedQty());
//				            stock.setQtyReceived(dto.getRejectedQty());
//				            
////				            stockItem.setPartNo(gpi.getPartNo());
////				        }
//
//				        List<StockItems> newStockItems = new ArrayList<>();
//				        newStockItems.add(stockItem);
//				        stock.setItems(newStockItems);
//				        stockRepository.save(stock);
//				    }
//				
//			}
//			else if(descriptionType.equalsIgnoreCase("Software")||descriptionType.equalsIgnoreCase("Subscription"))
//			{
//				
////				 	int startStockItemId = 1;
//				    if(stock != null) {
//				        Integer acceptedQty = dto.getInvoiceQty();
//				        if (acceptedQty != null) {
//				        	stock.setQtyReceived(acceptedQty);
//				        }
//
//				      
//				        List<StockItemsService> existingServiceStockItems = stock.getServiceItems();
//				        for (StockItemsService serviceStockItem : existingServiceStockItems) {
////				            stockItem.setPartNo(partNoList.get(dto.getItemIdGpo()));
////				        	serviceStockItem.setPartNo(partNoList.get(dto.getParentId()));
//				        	serviceStockItem.setLicenseNo(serviceStockItem.getLicenseNo() + "," + accpetedSerialList.get(dto.getItemIdGpo()));
//				        }
//
//				        stockRepository.save(stock);
//
//				    } // updating old stock value  
//				    else
//				    {
//				        // Create new stock
//				    	stock = new Stock();
//
//				        StockId stockId = new StockId(dto.getItemIdGpo(), po_number.getPoNumber());
////				        ServiceStockId stockId = new ServiceStockId(dto.getParentId(), po_number.getPoNumber());
//				     // Assign composite key
//				        stock.setStockId(stockId);
//				       
//
//				        stock.setVendorPoNumber(gpo);
//
//				        VendorPoInvoiceSubItem vPoInvoiceSubItem1=null;
//			            if (dto.getItemIdGpo() != null) {
//			            	vPoInvoiceSubItem1 = vendorPoInvoiceSubItemRepository.findById(dto.getItemIdGpo()).orElse(null);
//			            }
//
//
//				        StockItemsService serviceStockItem = new StockItemsService();
////				        stockItem.setStockItemId(newStockItemId);
//				        serviceStockItem.setServiceStockItemId(dto.getItemIdGpo()+"-"+po_number.getPoNumber()+"-"+startStockItemId++);
//				        serviceStockItem.setLicenseNo(accpetedSerialList.get(dto.getItemIdGpo()));
//				        serviceStockItem.setStock(stock); // associate with parent
////				        serviceStockItem.setStock(stock); // associate with parent
//
//				        // Set details from gpi
//				        Optional<GeneratePoProduct> gpiOpt = generatePoProductRepository.findById(dto.getItemIdGpo());
////				        if (gpiOpt.isPresent()) {
////				            GeneratePoProduct gpi = gpiOpt.get();
////				            stock.setPartNo(gpi.getPartNo());
////				            stock.setOem(gpi.getOem());
////				            stock.setVendor(gpi.getGeneratePoProduct().getVendor());
//				        stock.setItemDescription(dto.getDescription());
//				        stock.setQtyOrdered(dto.getAcceptedQty());
//				        stock.setQtyReceived(dto.getRejectedQty());
//				            
////				            stockItem.setPartNo(gpi.getPartNo());
////				        }
//
//				        List<StockItemsService> newServiceStockItems = new ArrayList<>();
//				        newServiceStockItems.add(serviceStockItem);
//				        stock.setServiceItems(newServiceStockItems);
//				        stockRepository.save(stock);
//				    }
//			}
//		    
//		    
//		    
//		    
//		    
//		}
//		generatePoRepository.save(gpo);
//		
//	
////		[[[[[[[[[[[[stocksaving new logic for saving sub items ]]]]]]]]]]]]
//		
//		for (InspectionRequestDto.InspectionSubItemDTO dto : request.getSubItems()) 
//		{
//			
//			
//			String descriptionType="";
//			descriptionType=dto.getItemType();
//			VendorPoInvoiceSubItem vPoInvoiceSubItem=null;
//            if (dto.getParentId() != null) {
//            	vPoInvoiceSubItem = vendorPoInvoiceSubItemRepository.findById(dto.getParentId()).orElse(null);
//            }
//			Stock stock = stockRepository.findByStockIdStockId(vPoInvoiceSubItem.getInvoiceItemId()).orElse(null);
//			
//			if(descriptionType.equalsIgnoreCase("Active")||descriptionType.equalsIgnoreCase("Passive"))
//			{
//				
////				VendorPoInvoiceSubItem vPoInvoiceSubItem=null;
////	            if (dto.getParentId() != null) {
////	            	vPoInvoiceSubItem = vendorPoInvoiceSubItemRepository.findById(dto.getParentId()).orElse(null);
////	            }
////				Stock stock = stockRepository.findByStockIdStockId(vPoInvoiceSubItem.getInvoiceItemId()).orElse(null);
//				System.out.println("STOCK GETTING"+stock);
//				
//				 int startStockItemId = 1;
//				 
//
//				    if (stock != null) {
//				        // Update existing stock quantity
////				        Integer acceptedQty = acceptedQtyList.get(dto.getItemIdGpo());
//				        Integer acceptedQty = dto.getInvoiceQty();
//				        if (acceptedQty != null) {
////				            stock.setQty(stock.getQty() + acceptedQty);
//				        	stock.setQtyReceived(acceptedQty);
//				        	
//				        }
//
//				        // Update existing stock items
//				        List<StockItems> existingStockItems = stock.getItems();
//				        for (StockItems stockItem : existingStockItems) {
////				            stockItem.setPartNo(partNoList.get(dto.getItemIdGpo()));
//				            stockItem.setPartNo(partNoList.get(dto.getParentId()));
//				            stockItem.setSerialNo(stockItem.getSerialNo() + "," + accpetedSerialList.get(dto.getParentId()));
//				        }
//
//				        stockRepository.save(stock);
//
//				    } // updating old stock value  
//				    else
//				    {
//				        // Create new stock
//				        stock = new Stock();
//
//				        StockId stockId = new StockId(dto.getParentId(), po_number.getPoNumber());
//				     // Assign composite key
//				        stock.setStockId(stockId);
//
//				        stock.setVendorPoNumber(gpo);
//
//				        VendorPoInvoiceSubItem vPoInvoiceSubItem1=null;
//			            if (dto.getParentId() != null) {
//			            	vPoInvoiceSubItem1 = vendorPoInvoiceSubItemRepository.findById(dto.getParentId()).orElse(null);
//			            }
//
//
//				        StockItems stockItem = new StockItems();
////				        stockItem.setStockItemId(newStockItemId);
//				        stockItem.setStockItemId(dto.getParentId()+"-"+po_number.getPoNumber()+"-"+startStockItemId++);
//				        stockItem.setSerialNo(accpetedSerialList.get(dto.getParentId()));
//				        stockItem.setStock(stock); // associate with parent
//
//				        // Set details from gpi
//				        Optional<GeneratePoProduct> gpiOpt = generatePoProductRepository.findById(dto.getParentId());
////				        if (gpiOpt.isPresent()) {
////				            GeneratePoProduct gpi = gpiOpt.get();
////				            stock.setPartNo(gpi.getPartNo());
////				            stock.setOem(gpi.getOem());
////				            stock.setVendor(gpi.getGeneratePoProduct().getVendor());
//				            stock.setItemDescription(dto.getDescription());
//				            stock.setQtyOrdered(dto.getAcceptedQty());
//				            stock.setQtyReceived(dto.getRejectedQty());
//				            
////				            stockItem.setPartNo(gpi.getPartNo());
////				        }
//
//				        List<StockItems> newStockItems = new ArrayList<>();
//				        newStockItems.add(stockItem);
//				        stock.setItems(newStockItems);
//				        stockRepository.save(stock);
//				    }
//				
//			}
//			else if(descriptionType.equalsIgnoreCase("Software")||descriptionType.equalsIgnoreCase("Subscription"))
//			{
//				
//				 	int startStockItemId = 1;
//				    if(stock != null) {
//				        Integer acceptedQty = dto.getInvoiceQty();
//				        if (acceptedQty != null) {
//				        	stock.setQtyReceived(acceptedQty);
//				        }
//
//				      
//				        List<StockItemsService> existingServiceStockItems = stock.getServiceItems();
//				        for (StockItemsService serviceStockItem : existingServiceStockItems) {
////				            stockItem.setPartNo(partNoList.get(dto.getItemIdGpo()));
////				        	serviceStockItem.setPartNo(partNoList.get(dto.getParentId()));
//				        	serviceStockItem.setLicenseNo(serviceStockItem.getLicenseNo() + "," + accpetedSerialList.get(dto.getParentId()));
//				        }
//
//				        stockRepository.save(stock);
//
//				    } // updating old stock value  
//				    else
//				    {
//				        // Create new stock
//				    	stock = new Stock();
//
//				        StockId stockId = new StockId(dto.getParentId(), po_number.getPoNumber());
////				        ServiceStockId stockId = new ServiceStockId(dto.getParentId(), po_number.getPoNumber());
//				     // Assign composite key
//				        stock.setStockId(stockId);
//				       
//
//				        stock.setVendorPoNumber(gpo);
//
//				        VendorPoInvoiceSubItem vPoInvoiceSubItem1=null;
//			            if (dto.getParentId() != null) {
//			            	vPoInvoiceSubItem1 = vendorPoInvoiceSubItemRepository.findById(dto.getParentId()).orElse(null);
//			            }
//
//
//				        StockItemsService serviceStockItem = new StockItemsService();
////				        stockItem.setStockItemId(newStockItemId);
//				        serviceStockItem.setServiceStockItemId(dto.getParentId()+"-"+po_number.getPoNumber()+"-"+startStockItemId++);
//				        serviceStockItem.setLicenseNo(accpetedSerialList.get(dto.getParentId()));
//				        serviceStockItem.setStock(stock); // associate with parent
////				        serviceStockItem.setStock(stock); // associate with parent
//
//				        // Set details from gpi
//				        Optional<GeneratePoProduct> gpiOpt = generatePoProductRepository.findById(dto.getParentId());
////				        if (gpiOpt.isPresent()) {
////				            GeneratePoProduct gpi = gpiOpt.get();
////				            stock.setPartNo(gpi.getPartNo());
////				            stock.setOem(gpi.getOem());
////				            stock.setVendor(gpi.getGeneratePoProduct().getVendor());
//				        stock.setItemDescription(dto.getDescription());
//				        stock.setQtyOrdered(dto.getAcceptedQty());
//				        stock.setQtyReceived(dto.getRejectedQty());
//				            
////				            stockItem.setPartNo(gpi.getPartNo());
////				        }
//
//				        List<StockItemsService> newServiceStockItems = new ArrayList<>();
//				        newServiceStockItems.add(serviceStockItem);
//				        stock.setServiceItems(newServiceStockItems);
//				        stockRepository.save(stock);
//				    }
//			}
//			
//			
//			
//			 
//		    
//		}
//		
//		
////				[[[[[[[[[[[[()()(EndSubRecord HERER new logic for saving sub items ]]]]]]]]]]]]
//		
//	
//		List<GeneratePoProduct> gpos = generatePoProductRepository.findGeneratePoItemsByPoNumber(po_number);
//		
//		boolean allItemsCompleted = true;
//		
//		 Long totalAnalysisQty = analysisPoProductRepository.getTotalAnalysisQty(request.getPoNumber());
//		    Long totalGenerateAddQty = stockRepository.getTotalInspectedQty(request.getPoNumber());
//		    
//		    if(totalAnalysisQty==totalGenerateAddQty)
//		    {
//		    	allItemsCompleted=true;
//		    	
//		    }
//		    else {
//		    	allItemsCompleted=false;
//			}
//
//
//		// 🔹 Update Inspection status
//				if (allItemsCompleted){ 
//				    inspection.setStatus("IC");
//				}else{
//				    inspection.setStatus("IS");
//				} 
//
//				
//		inspectionRepository.save(inspection);
////		======================================================================================
////		updating status in inspection table done
////		now updating status in generatePo table 
////		=====================================================================================
//		String gpoStatus=gpo.getStatus();
//        
//        if (allItemsCompleted) {
//        	gpo.setStatus("ECACIC");
//        }
//
//        else {
//        	
//        	gpo.setStatus("ESASIS");
//        	  
//		}
//		
//		generatePoRepository.save(gpo);
//				 
//		poOrderRepo.save(po_number);
//		  statusUpdatePoService.updatePurchaseOrderStatus(po_number);
//
//    }
    
@Transactional
public void saveInspection(InspectionRequestDto request) {
    try {

        // --- Pretty-print incoming request for debugging ---
        try {
            ObjectMapper mapper = new ObjectMapper();
            mapper.enable(SerializationFeature.INDENT_OUTPUT);
            String json = mapper.writeValueAsString(request);
            System.out.println("===== INSPECTION REQUEST DTO =====");
            System.out.println(json);
            System.out.println("===================================");
        } catch (Exception e) {
            e.printStackTrace();
        }

        // --- prepare basic objects / IDs ---
        Inspection inspection = new Inspection();

        // create inspection id
        String lastInspectionId = inspectionRepository.findLastInspectionId();
        int startInspectionId = (lastInspectionId != null && lastInspectionId.length() > 1)
                ? Integer.parseInt(lastInspectionId.substring(1)) + 1
                : 1;
        AtomicInteger nextInspectionId = new AtomicInteger(startInspectionId);
        String newInspectionId = "I" + nextInspectionId.getAndIncrement();
        inspection.setInspectionId(newInspectionId);

        // set invoice status to IC if invoice exists
        VendorPoInvoice invoice = vendorPoInvoiceRepository.findById(request.getInvoiceNo()).orElse(null);
        if (invoice != null) {
            invoice.setStatus("IC");
            vendorPoInvoiceRepository.save(invoice);
        }

        // find GeneratePo and vendor
        GeneratePo gpo = generatePoRepository.findById(request.getVendorPoNumber()).orElse(null);
        if (gpo == null) {
            throw new RuntimeException("GeneratePo not found: " + request.getVendorPoNumber());
        }

        Vendor vendor = Optional.ofNullable(gpo.getVendor()).orElse(null);
        if (vendor == null) {
            throw new RuntimeException("Vendor not found for GeneratePo: " + request.getVendorPoNumber());
        }

        inspection.setVendor(vendor);

        // find purchase order
        PurchaseOrder po_number = poOrderRepo.findByPoNumber(request.getPoNumber())
                .orElseThrow(() -> new RuntimeException("Purchase Order not found: " + request.getPoNumber()));
        inspection.setPoNumber(po_number);

        inspection.setVendorPoNumber(gpo);
        inspection.setInvoiceNo(request.getInvoiceNo());
        inspection.setInspectionPname(request.getInspectionPname());
        inspection.setInspectionType(request.getInspectionType());
        inspection.setNewInspectionPname(request.getNewInspectionPname());
        inspection.setNewInspectionDesignation(request.getNewInspectionDesignation());
        inspection.setNewInspectionAgency(request.getNewInspectionAgency());
        inspection.setGeneralRemark(request.getGeneralRemark());
        inspection.setInspectionDate(request.getInspectionDate());

        // prepare helper maps/lists
        Map<String, Integer> qtyMap = new HashMap<>();
        Map<String, String> partNoMap = new HashMap<>();
        Map<String, String> acceptedSerialsMap = new HashMap<>();
        Map<String, String> rejectedSerialsMap = new HashMap<>();

        List<InspectionItems> items = new ArrayList<>();
        List<InspectionSubItems> subItems = new ArrayList<>();

        // prepare inspection item id generator
        String lastInspectionItemId = inspectionItemsRepository.findLastInspectionItemId();
        int startInspectionItemId = (lastInspectionItemId != null && lastInspectionItemId.length() > 2)
                ? Integer.parseInt(lastInspectionItemId.substring(2)) + 1
                : 1;
        AtomicInteger nextInspectionItemId = new AtomicInteger(startInspectionItemId);

        Map<String, GeneratePoProduct> productsToUpdate = new HashMap<>();

        // --- Process main items ---
        for (InspectionRequestDto.InspectionItemDTO dto : request.getItems()) {

            InspectionItems item = new InspectionItems();
            String newInspectionItemId = "IT" + nextInspectionItemId.getAndIncrement();
            item.setInspectionItemId(newInspectionItemId);

            item.setDescription(dto.getDescription());
            item.setQty(dto.getQty());
            item.setAcceptedQty(dto.getAcceptedQty());
            item.setRejectedQty(dto.getRejectedQty());
            item.setInvoiceQty(dto.getInvoiceQty());

            qtyMap.put(dto.getItemIdGpo(), dto.getQty());
            acceptedSerialsMap.put(dto.getItemIdGpo(), dto.getAcceptedSerials());
            rejectedSerialsMap.put(dto.getItemIdGpo(), dto.getRejectedSerials());

            item.setVerified(true);
            item.setRemarks(dto.getRemarks());
            item.setItemType(dto.getItemType());
            item.setAcceptedSerials(dto.getAcceptedSerials());
            item.setRejectedSerials(dto.getRejectedSerials());

            GeneratePoProduct gpoProductForUpdating = null;
            if (dto.getItemIdGpo() != null) {
                gpoProductForUpdating = generatePoProductRepository.findById(dto.getItemIdGpo()).orElse(null);
            }

            if (gpoProductForUpdating != null) {
                partNoMap.put(dto.getItemIdGpo(), gpoProductForUpdating.getPartNo());

                Integer currentAddQty = gpoProductForUpdating.getAddQty() == null ? 0 : gpoProductForUpdating.getAddQty();
                Integer rejectedQty = dto.getRejectedQty() == null ? 0 : dto.getRejectedQty();
                int finalAddQty = currentAddQty - rejectedQty;

                gpoProductForUpdating.setAddQty(finalAddQty);
                productsToUpdate.put(dto.getItemIdGpo(), gpoProductForUpdating);
            }

            item.setItemIdGpo(gpoProductForUpdating);
            item.setInspectionItems(inspection);
            items.add(item);
        }

        // --- Process sub-items ---
        for (InspectionRequestDto.InspectionSubItemDTO dto : request.getSubItems()) {

            InspectionSubItems sItem = new InspectionSubItems();
            String newInspectionSubItemId = "IT" + nextInspectionItemId.getAndIncrement();
            sItem.setInspectionItemId(newInspectionSubItemId);

            sItem.setDescription(dto.getDescription());
            sItem.setQty(dto.getQty());
            sItem.setAcceptedQty(dto.getAcceptedQty());
            sItem.setRejectedQty(dto.getRejectedQty());
            sItem.setInvoiceQty(dto.getInvoiceQty());

            qtyMap.put(dto.getParentId(), dto.getQty());
            acceptedSerialsMap.put(dto.getParentId(), dto.getAcceptedSerials());
            rejectedSerialsMap.put(dto.getParentId(), dto.getRejectedSerials());

            sItem.setVerified(true);
            sItem.setRemarks(dto.getRemarks());
            sItem.setItemType(dto.getItemType());
            sItem.setAcceptedSerials(dto.getAcceptedSerials());
            sItem.setRejectedSerials(dto.getRejectedSerials());

            sItem.setInspectionSubItems(inspection);
            subItems.add(sItem);
        }

        // attach items to inspection
        inspection.getItems().clear();
        inspection.getItems().addAll(items);
        inspection.getSubItems().clear();
        inspection.getSubItems().addAll(subItems);

        // save updated GeneratePoProduct
        for (GeneratePoProduct prod : productsToUpdate.values()) {
            generatePoProductRepository.save(prod);
        }

        // save inspection
        inspectionRepository.save(inspection);

        // ------------ STOCK UPDATE (MAIN ITEMS) ----------
        for (InspectionRequestDto.InspectionItemDTO dto : request.getItems()) {

            GeneratePoProduct gpoProduct = null;
            if (dto.getItemIdGpo() != null) {
                gpoProduct = generatePoProductRepository.findById(dto.getItemIdGpo()).orElse(null);
            }

            String partNo = (gpoProduct != null) ? gpoProduct.getPartNo() : null;

            Stock stock = (gpoProduct != null)
                    ? stockRepository.findByItemIdGpo(gpoProduct).orElse(null)
                    : null;

            String type = dto.getItemType();
            int acceptedQty = dto.getAcceptedQty() == null ? 0 : dto.getAcceptedQty();
            String acceptedSerials = dto.getAcceptedSerials();

            if ("Active".equalsIgnoreCase(type) || "Passive".equalsIgnoreCase(type)) {

                if (stock != null) {
                    int prev = stock.getQtyReceived() == null ? 0 : stock.getQtyReceived();
                    stock.setQtyReceived(prev + acceptedQty);

                    if (acceptedSerials != null && !acceptedSerials.trim().isEmpty()) {
                        List<StockItems> existing = stock.getItems();
                        if (existing != null) {
                            for (StockItems si : existing) {
                                String ex = si.getSerialNo() == null ? "" : si.getSerialNo();
                                si.setSerialNo(ex.isEmpty() ? acceptedSerials : ex + "," + acceptedSerials);
                                if (partNo != null) si.setPartNo(partNo);
                            }
                        }
                    }

                    stockRepository.save(stock);

                } else {
                    Stock newStock = new Stock();
                    StockId sid = new StockId(dto.getItemIdGpo(), po_number.getPoNumber());
                    newStock.setStockId(sid);
                    newStock.setItemType(type);
                    newStock.setVendorPoNumber(gpo);
                    newStock.setVendor(Optional.ofNullable(gpoProduct).map(GeneratePoProduct::getGeneratePoProduct)
                            .map(GeneratePo::getVendor).orElse(null));
                    newStock.setOem(Optional.ofNullable(gpoProduct).map(GeneratePoProduct::getOem).orElse(null));
                    newStock.setItemIdGpo(gpoProduct);
                    newStock.setItemDescription(dto.getDescription());
                    newStock.setQtyOrdered(dto.getInvoiceQty());
                    newStock.setQtyReceived(acceptedQty);

                    StockItems stockItem = new StockItems();
                    stockItem.setStockItemId(dto.getItemIdGpo() + "-" + po_number.getPoNumber() + "-1");
                    stockItem.setSerialNo(acceptedSerials);
                    stockItem.setPartNo(partNo);
                    stockItem.setStock(newStock);

                    newStock.setItems(List.of(stockItem));
                    stockRepository.save(newStock);
                }

            } else if ("Software".equalsIgnoreCase(type) || "Subscription".equalsIgnoreCase(type)) {

                if (stock != null) {
                    int prev = stock.getQtyReceived() == null ? 0 : stock.getQtyReceived();
                    stock.setQtyReceived(prev + acceptedQty);

                    if (acceptedSerials != null && !acceptedSerials.trim().isEmpty()) {
                        List<StockItemsService> existing = stock.getServiceItems();
                        if (existing != null) {
                            for (StockItemsService ss : existing) {
                                String ex = ss.getLicenseNo() == null ? "" : ss.getLicenseNo();
                                ss.setLicenseNo(ex.isEmpty() ? acceptedSerials : ex + "," + acceptedSerials);
                                if (partNo != null) ss.setPartNo(partNo);
                            }
                        }
                    }

                    stockRepository.save(stock);

                } else {
                    Stock newStock = new Stock();
                    StockId sid = new StockId(dto.getItemIdGpo(), po_number.getPoNumber());
                    newStock.setStockId(sid);
                    newStock.setItemType(type);
                    newStock.setVendorPoNumber(gpo);
                    newStock.setVendor(Optional.ofNullable(gpoProduct).map(GeneratePoProduct::getGeneratePoProduct)
                            .map(GeneratePo::getVendor).orElse(null));
                    newStock.setOem(Optional.ofNullable(gpoProduct).map(GeneratePoProduct::getOem).orElse(null));
                    newStock.setItemIdGpo(gpoProduct);
                    newStock.setItemDescription(dto.getDescription());
                    newStock.setQtyOrdered(dto.getInvoiceQty());
                    newStock.setQtyReceived(acceptedQty);

                    StockItemsService serviceItem = new StockItemsService();
                    serviceItem.setServiceStockItemId(dto.getItemIdGpo() + "-" + po_number.getPoNumber() + "-1");
                    serviceItem.setLicenseNo(acceptedSerials);
                    serviceItem.setPartNo(partNo);
                    serviceItem.setStock(newStock);

                    newStock.setServiceItems(List.of(serviceItem));
                    stockRepository.save(newStock);
                }
            }
        }

        // ------------ STOCK UPDATE (SUB ITEMS) ----------
        for (InspectionRequestDto.InspectionSubItemDTO dto : request.getSubItems()) {

            VendorPoInvoiceSubItem vSub = dto.getParentId() != null
                    ? vendorPoInvoiceSubItemRepository.findById(dto.getParentId()).orElse(null)
                    : null;

            String partNoSub = (vSub != null) ? vSub.getPartNo() : null;

            Stock stock = stockRepository
                    .findByStockIdStockId(vSub != null ? vSub.getInvoiceItemId() : null)
                    .orElse(null);

            String type = dto.getItemType();
            int acceptedQty = dto.getAcceptedQty() == null ? 0 : dto.getAcceptedQty();
            String acceptedSerials = dto.getAcceptedSerials();

            if ("Active".equalsIgnoreCase(type) || "Passive".equalsIgnoreCase(type)) {

                if (stock != null) {
                    int prev = stock.getQtyReceived() == null ? 0 : stock.getQtyReceived();
                    stock.setQtyReceived(prev + acceptedQty);

                    if (acceptedSerials != null && !acceptedSerials.trim().isEmpty()) {
                        List<StockItems> existing = stock.getItems();
                        if (existing != null) {
                            for (StockItems si : existing) {
                                String ex = si.getSerialNo() == null ? "" : si.getSerialNo();
                                si.setSerialNo(ex.isEmpty() ? acceptedSerials : ex + "," + acceptedSerials);
                                if (partNoSub != null) si.setPartNo(partNoSub);
                            }
                        }
                    }

                    stockRepository.save(stock);

                } else {

                    Stock newStock = new Stock();
                    StockId sid = new StockId(dto.getParentId(), po_number.getPoNumber());
                    newStock.setStockId(sid);
                    newStock.setVendorPoNumber(gpo);
                    newStock.setItemType(type);
                    newStock.setItemDescription(dto.getDescription());
                    newStock.setQtyOrdered(dto.getInvoiceQty());
                    newStock.setQtyReceived(acceptedQty);

                    StockItems stockItem = new StockItems();
                    stockItem.setStockItemId(dto.getParentId() + "-" + po_number.getPoNumber() + "-1");
                    stockItem.setSerialNo(acceptedSerials);
                    stockItem.setPartNo(partNoSub);
                    stockItem.setStock(newStock);

                    newStock.setItems(List.of(stockItem));
                    stockRepository.save(newStock);
                }

            } else if ("Software".equalsIgnoreCase(type) || "Subscription".equalsIgnoreCase(type)) {

                if (stock != null) {
                    int prev = stock.getQtyReceived() == null ? 0 : stock.getQtyReceived();
                    stock.setQtyReceived(prev + acceptedQty);

                    if (acceptedSerials != null && !acceptedSerials.trim().isEmpty()) {
                        List<StockItemsService> existing = stock.getServiceItems();
                        if (existing != null) {
                            for (StockItemsService ss : existing) {
                                String ex = ss.getLicenseNo() == null ? "" : ss.getLicenseNo();
                                ss.setLicenseNo(ex.isEmpty() ? acceptedSerials : ex + "," + acceptedSerials);
                                if (partNoSub != null) ss.setPartNo(partNoSub);
                            }
                        }
                    }

                    stockRepository.save(stock);

                } else {

                    Stock newStock = new Stock();
                    StockId sid = new StockId(dto.getParentId(), po_number.getPoNumber());
                    newStock.setStockId(sid);
                    newStock.setVendorPoNumber(gpo);
                    newStock.setItemType(type);
                    newStock.setItemDescription(dto.getDescription());
                    newStock.setQtyOrdered(dto.getInvoiceQty());
                    newStock.setQtyReceived(acceptedQty);

                    StockItemsService serviceItem = new StockItemsService();
                    serviceItem.setServiceStockItemId(dto.getParentId() + "-" + po_number.getPoNumber() + "-1");
                    serviceItem.setLicenseNo(acceptedSerials);
                    serviceItem.setPartNo(partNoSub);
                    serviceItem.setStock(newStock);

                    newStock.setServiceItems(List.of(serviceItem));
                    stockRepository.save(newStock);
                }
            }
        }

        // ========================================================================
        // FINAL INSPECTION ACCEPTANCE CHECK
        // ========================================================================
        boolean allAccepted = true;

        for (InspectionItems ii : inspection.getItems()) {
            int accepted = ii.getAcceptedQty() == null ? 0 : ii.getAcceptedQty();
            int invoiceQty = ii.getInvoiceQty() == null ? 0 : ii.getInvoiceQty();
            if (accepted != invoiceQty) {
                allAccepted = false;
                break;
            }
        }

        if (allAccepted) {
            for (InspectionSubItems si : inspection.getSubItems()) {
                int accepted = si.getAcceptedQty() == null ? 0 : si.getAcceptedQty();
                int invoiceQty = si.getInvoiceQty() == null ? 0 : si.getInvoiceQty();
                if (accepted != invoiceQty) {
                    allAccepted = false;
                    break;
                }
            }
        }

        inspection.setStatus(allAccepted ? "IC" : "IS");
        inspectionRepository.save(inspection);


        // ========================================================================
        // STEP 1: Update Invoice Status (Always IC)
        // ========================================================================
        VendorPoInvoice invoiceEntity = vendorPoInvoiceRepository
                .findById(request.getInvoiceNo())
                .orElse(null);

        if (invoiceEntity != null) {
            invoiceEntity.setStatus("IC");
            vendorPoInvoiceRepository.save(invoiceEntity);
        }

        // ========================================================================
        // STEP 2: Update GeneratePo Status
        // ========================================================================
        List<VendorPoInvoice> invoicesForGpo =
                vendorPoInvoiceRepository.findByVendorPoNumber(gpo.getVendorPoNumber());

        boolean allInvoicesIC = invoicesForGpo != null && !invoicesForGpo.isEmpty()
                && invoicesForGpo.stream().allMatch(inv -> "IC".equalsIgnoreCase(inv.getStatus()));

        if (allInvoicesIC) {
            gpo.setStatus("ECACIC");
        } else {
            gpo.setStatus("ECACIS");
        }
        generatePoRepository.save(gpo);

        // ========================================================================
        // STEP 3: Update PurchaseOrder Status
        // ========================================================================
        List<GeneratePo> gposForPo =
                generatePoRepository.findByPoNumber(po_number.getPoNumber());

        long totalGpoCount = gposForPo.size();

        long completedGpoCount = gposForPo.stream()
                .filter(g -> "ECACIC".equalsIgnoreCase(g.getStatus()))
                .count();

        if (totalGpoCount > 0 && completedGpoCount == totalGpoCount) {
            // ✅ ALL generate POs completed
            po_number.setStatus("ECACIC");
        } else {
            // ✅ At least one generate PO pending
            po_number.setStatus("ECACIS");
        }

        poOrderRepo.save(po_number);

    } catch (Exception ex) {
        ex.printStackTrace();
        throw new RuntimeException("Failed to save inspection: " + ex.getMessage(), ex);
    }
}


    
//    		============================26 November 2025 new save END method with service in child table here======
    
    
    
    
    
    
//    =====================14-09-2025 6:00 PM=====================================
//    done some changes in add quantity management
//    @Transactional
//    public void saveInspection(InspectionRequestDto request) {
// 
//        Inspection inspection = new Inspection();
//        System.out.println("Getting vendorPoNumber no. is"+request.getVendorPoNumber());
// 
//        String lastInspectionId = inspectionRepository.findLastInspectionId();
//	    int startInspectionId  = (lastInspectionId != null) ? Integer.parseInt(lastInspectionId.substring(1)) + 1 : 1;
//	    AtomicInteger nextInspectionId = new AtomicInteger(startInspectionId);
//	    String newInspectionId = "I" + nextInspectionId.getAndIncrement();
//	    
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
//	    GeneratePo gpo=generatePoRepository.findByVendorPoNumber(request.getVendorPoNumber());
//       
//	    inspection.setVendorPoNumber(gpo);
//	    
//	    inspection.setInvoiceNo(request.getInvoiceNo());
//	    
//
//        inspection.setInspectionPname(request.getInspectionPname());
//        inspection.setInspectionType(request.getInspectionType());
//        inspection.setNewInspectionPname(request.getNewInspectionPname());
//        inspection.setNewInspectionDesignation(request.getNewInspectionDesignation());
//        inspection.setNewInspectionAgency(request.getNewInspectionAgency());
//        inspection.setGeneralRemark(request.getGeneralRemark());
//        inspection.setInspectionDate(request.getInspectionDate());
////        inspection.setFaultStatus(request.getFaultStatus());
//
//
//        Map<String,Integer> qtyList=new HashMap<String, Integer>();
//        Map<String,Integer> acceptedQtyList=new HashMap<String, Integer>();
//        Map<String,Integer> rejectedQtyList=new HashMap<String,Integer>();
//        Map<String,String> partNoList=new HashMap<String,String>();
//      
//        
//        Map<String,String> accpetedSerialList=new HashMap<String, String>();
//        Map<String,String> rejectedSerialList=new HashMap<String,String>();
//        
//      
//        List<InspectionItems> items = new ArrayList<>();
//        
//        String lastInspectionItemId = inspectionItemsRepository.findLastInspectionItemId();
//	    int startInspectionItemId  = (lastInspectionItemId != null) ? Integer.parseInt(lastInspectionItemId.substring(2)) + 1 : 1;
//	    AtomicInteger nextInspectionItemId = new AtomicInteger(startInspectionItemId);
//
//	    GeneratePoProduct gpoProduct = null;
//	    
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
//
//            qtyList.put(dto.getItemIdGpo(), dto.getQty());
//            acceptedQtyList.put(dto.getItemIdGpo(), dto.getAcceptedQty());
//            rejectedQtyList.put(dto.getItemIdGpo(), dto.getRejectedQty());
//            
//            accpetedSerialList.put(dto.getItemIdGpo(),dto.getAcceptedSerials());
//            rejectedSerialList.put(dto.getItemIdGpo(),dto.getRejectedSerials());
// 
//            item.setVerified(true);
//            item.setRemarks(dto.getRemarks());
//            item.setAcceptedSerials(dto.getAcceptedSerials());
//            item.setRejectedSerials(dto.getRejectedSerials());
//
//            
//                        if (dto.getItemIdGpo() != null) {
//                        	gpoProduct = generatePoProductRepository.findById(dto.getItemIdGpo()).orElse(null);
//                        }
//                       
//            item.setItemIdGpo(gpoProduct);
//            
////            generatePoProductRepository.findById(dto.getItemIdGpo()).ifPresent(gpi -> {
//            if(gpoProduct!=null) {
////                Integer currentQty = gpi.getAddQty();
//                Integer currentQty = gpoProduct.getAddQty();
//                
//                Integer acceptedQty = dto.getAcceptedQty();
//                Integer rejectedQty= dto.getRejectedQty();
//                
//                int finalQuantityToUpdate=currentQty-rejectedQty+acceptedQty;
////                partNoList.put(dto.getItemIdGpo(),gpi.getPartNo());
//                partNoList.put(dto.getItemIdGpo(),gpoProduct.getPartNo());
//
//                if (currentQty != null && currentQty > 0 && acceptedQty != null && acceptedQty >0) {
////                    gpi.setAddQty(currentQty - acceptedQty);
////                    gpi.setAddQty(currentQty - rejectedQty);
////                	gpoProduct.setAddQty(currentQty - rejectedQty);
//                	gpoProduct.setAddQty(finalQuantityToUpdate);
//                }
//            }
////            });
//            
//
//            item.setInspectionItems(inspection);
//            items.add(item);
//        }
//
//        inspection.getItems().clear();
//        inspection.getItems().addAll(items);
//        
//        generatePoProductRepository.save(gpoProduct);
//        inspectionRepository.save(inspection);
//
////        GeneratePo generatePoData = generatePoRepository.findByVendorPoNumber(request.getVendorPoNumber());
////        if (generatePoData != null)
////        {
////        	generatePoData.setInspectionStatus(request.isFullVerification() ? "All" : "Partial");	
////        }
////       
////        generatePoData.setInspectionStatus("S");        
//
//            
////        generatePoRepository.save(generatePoData);
//        
//		for (InspectionRequestDto.InspectionItemDTO dto : request.getItems()) 
//		{
//			GeneratePoProduct gPoProduct = null;
//            if (dto.getItemIdGpo() != null) {
//            	gPoProduct = generatePoProductRepository.findById(dto.getItemIdGpo()).orElse(null);
//            }
//
//			Stock stock = stockRepository.findByItemIdGpo(gPoProduct).orElse(null);
//
//		    if (stock != null) {
//		        // Update existing stock quantity
//		        Integer acceptedQty = acceptedQtyList.get(dto.getItemIdGpo());
//		        if (acceptedQty != null) {
//		            stock.setQty(stock.getQty() + acceptedQty);
//		        }
//
//		        // Update existing stock items
//		        List<StockItems> existingStockItems = stock.getItems();
//		        for (StockItems stockItem : existingStockItems) {
//		            stockItem.setPartNo(partNoList.get(dto.getItemIdGpo()));
//		            stockItem.setSerialNo(stockItem.getSerialNo() + "," + accpetedSerialList.get(dto.getItemIdGpo()));
//		        }
//
//		        stockRepository.save(stock);
//
//		    } else {
//		        // Create new stock
//		        stock = new Stock();
//
//		        String lastStockId = stockRepository.findLastStockId();
//		        int startStockId = (lastStockId != null) ? Integer.parseInt(lastStockId.substring(1)) + 1 : 1;
//		        String newStockId = "S" + startStockId;
//		        stock.setStockId(newStockId);
//
//		        // Set additional stock info
//		        stock.setVendorPoNumber(gpo);
//		        stock.setPoNumber(po_number);
//		        
//
//                GeneratePoProduct gpoP1 = null;
//                if (dto.getItemIdGpo() != null) {
//                	gpoP1 = generatePoProductRepository.findById(dto.getItemIdGpo()).orElse(null);
//                }
//		        stock.setItemIdGpo(gpoP1);
//
//		        // Create new StockItem
//		        String lastStockItemId = stockItemsRepository.findLastStockItemId();
//		        int startStockItemId = (lastStockItemId != null) ? Integer.parseInt(lastStockItemId.substring(2)) + 1 : 1;
//		        String newStockItemId = "SI" + startStockItemId;
//
//		        StockItems stockItem = new StockItems();
//		        stockItem.setStockItemId(newStockItemId);
//		        stockItem.setSerialNo(accpetedSerialList.get(dto.getItemIdGpo()));
//		        stockItem.setStock(stock); // associate with parent
//
//		        // Set details from gpi
//		        Optional<GeneratePoProduct> gpiOpt = generatePoProductRepository.findById(dto.getItemIdGpo());
//		        if (gpiOpt.isPresent()) {
//		            GeneratePoProduct gpi = gpiOpt.get();
//		            stock.setPartNo(gpi.getPartNo());
//		            stock.setOem(gpi.getOem());
//		            stock.setVendor(gpi.getGeneratePoProduct().getVendor());
//		            stock.setItemDescription(gpi.getDescription());
//		            stock.setQty(gpi.getAddQty());
//
//		            stockItem.setPartNo(gpi.getPartNo());
//		        }
//
//		        List<StockItems> newStockItems = new ArrayList<>();
//		        newStockItems.add(stockItem);
//		        stock.setItems(newStockItems);
//
//		        stockRepository.save(stock);
//		    }
//		}
//		generatePoRepository.save(gpo);
////		logic to update status column in GeneratePo
////		after saving all the things above now fresh data from table can be checked and status can be updated
//		
//		// So  After saving stock, check inspection completion by checking all quantity received, 
////		because if any item  quantity received is less than the ordered quantity then inspection is incomplete.
////		so  every inspected item is having generatePoProduct id , so check to that id  add_qty == qty , 
////		then that item is fully inspected, 
////		so like this if all the products present in that GeneratePo --> GeneratePoProduct(items),having add_qty==qty, 
////		for that particular GeneratePo , if its all items GeneratePoProduct are having add_qty==qty, then that GeneratePo status "Inspection Done", 
////		or else if any of the items still not having full qty means add_qty is not equal to qty in some item so set GeneratePo status "Inspection Pending"
//		List<InspectionItems> inspectionItemsList = inspectionItemsRepository.findInspectionItemsByPoNumber(po_number);
//		List<GeneratePoProduct> gpos = generatePoProductRepository.findGeneratePoItemsByPoNumber(po_number);
//		
//		boolean allItemsCompleted = true;
//
//		for (GeneratePoProduct gpoProduct : gpos)
//		{
//		    int current_itemRow_addQty = Optional.ofNullable(gpoProduct.getAddQty()).orElse(0);
//		    int current_itemRow_realQty = gpoProduct.getQty();
//
//		    if (current_itemRow_addQty != current_itemRow_realQty) {
//		        allItemsCompleted = false;
//		        break; // no need to check further, one mismatch is enough
//		    }
//		}
//		// 🔹 Update Inspection status
//				if (allItemsCompleted){ 
//				    inspection.setStatus("IC");
//				}else{
//				    inspection.setStatus("IS");
//				} 
//
//				
//		inspectionRepository.save(inspection);
////		======================================================================================
////		updating status in inspection table done
////		now updating status in generatePo table 
////		=====================================================================================
//		String gpoStatus=gpo.getStatus();
//        
//        if (allItemsCompleted) {
//
////        	new starts
//           if(gpoStatus.equalsIgnoreCase("ECAC"))
//             {
//             	gpo.setStatus("ECACIC");
////             	po_number.setStatus("EC"); 	
//             }
////           
//          
//             else if(gpoStatus.equalsIgnoreCase("ECACIS"))
//             {	
//             	gpo.setStatus("ECACIC");
////             	po_number.setStatus("ECACIC"); 
//             }
//             else if(gpoStatus.equalsIgnoreCase("ECACIC"))
//             {	
//             	gpo.setStatus("ECACIC");
////             	po_number.setStatus("ECACIC"); 
//             }
//           
//           
//             else if(gpoStatus.equalsIgnoreCase("ECACISDS"))
//             {
//             	gpo.setStatus("ECACICDS");
////             	po_number.setStatus("ECACICDC"); 
//             }
//             else if(gpoStatus.equalsIgnoreCase("ECACICDS"))
//             {
//             	gpo.setStatus("ECACICDS");
////             	po_number.setStatus("ECACICDC"); 
//             }
//             
//             
////        	new ends
//        	
//        	               
//        }
//
//        else {
//        	
//        	 
//             if(gpoStatus.equalsIgnoreCase("ESAS"))
//              {
//             	 gpo.setStatus("ESASIS");
////              	po_number.setStatus("ESAS"); 
//              }
//              else if(gpoStatus.equalsIgnoreCase("ECAS"))
//              {
//             	 gpo.setStatus("ECASIS");
////              	po_number.setStatus("ESAS"); 
//              }
//        	 
//              else if(gpoStatus.equalsIgnoreCase("ESASIS"))
//              {
//             	 gpo.setStatus("ESASIS");
////              	po_number.setStatus("ESAS"); 
//              }
//              else if(gpoStatus.equalsIgnoreCase("ESASISDS"))
//              {
//             	 gpo.setStatus("ESASISDS");
////              	po_number.setStatus("ESAS"); 
//              }
////        	 ===
//        			 else if(gpoStatus.equalsIgnoreCase("ECASIS"))
//                     {
//                    	 gpo.setStatus("ECASIS");
////                     	po_number.setStatus("ESAS"); 
//                     }
//                     else if(gpoStatus.equalsIgnoreCase("ECASISDS"))
//                     {
//                    	 gpo.setStatus("ECASISDS");
////                     	po_number.setStatus("ESAS"); 
//                     }
//
//        	 
//        	  
//		}
//				
//				
//		generatePoRepository.save(gpo);
//				 
//		poOrderRepo.save(po_number);
//		
//		
//		
//   
//    }
//    
    
//    =====================15-09-2025 6:00 PM=====================================
    
    
    
    
//    ==============14-09-2025 2:00 PM==============================================
//    this is full working code except status part(some status is working)
    
//    @Transactional
//    public void saveInspection(InspectionRequestDto request) {
// 
//        Inspection inspection = new Inspection();
//        System.out.println("Getting vendorPoNumber no. is"+request.getVendorPoNumber());
// 
//        String lastInspectionId = inspectionRepository.findLastInspectionId();
//	    int startInspectionId  = (lastInspectionId != null) ? Integer.parseInt(lastInspectionId.substring(1)) + 1 : 1;
//	    AtomicInteger nextInspectionId = new AtomicInteger(startInspectionId);
//	    String newInspectionId = "I" + nextInspectionId.getAndIncrement();
//	    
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
//	    GeneratePo gpo=generatePoRepository.findByVendorPoNumber(request.getVendorPoNumber());
//       
//	    inspection.setVendorPoNumber(gpo);
//	    
//	    inspection.setInvoiceNo(request.getInvoiceNo());
//	    
//
//        inspection.setInspectionPname(request.getInspectionPname());
//        inspection.setInspectionType(request.getInspectionType());
//        inspection.setNewInspectionPname(request.getNewInspectionPname());
//        inspection.setNewInspectionDesignation(request.getNewInspectionDesignation());
//        inspection.setNewInspectionAgency(request.getNewInspectionAgency());
//        inspection.setGeneralRemark(request.getGeneralRemark());
//        inspection.setInspectionDate(request.getInspectionDate());
////        inspection.setFaultStatus(request.getFaultStatus());
//
//
//        Map<String,Integer> qtyList=new HashMap<String, Integer>();
//        Map<String,Integer> acceptedQtyList=new HashMap<String, Integer>();
//        Map<String,Integer> rejectedQtyList=new HashMap<String,Integer>();
//        Map<String,String> partNoList=new HashMap<String,String>();
//      
//        
//        Map<String,String> accpetedSerialList=new HashMap<String, String>();
//        Map<String,String> rejectedSerialList=new HashMap<String,String>();
//        
//      
//        List<InspectionItems> items = new ArrayList<>();
//        
//        String lastInspectionItemId = inspectionItemsRepository.findLastInspectionItemId();
//	    int startInspectionItemId  = (lastInspectionItemId != null) ? Integer.parseInt(lastInspectionItemId.substring(2)) + 1 : 1;
//	    AtomicInteger nextInspectionItemId = new AtomicInteger(startInspectionItemId);
//	    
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
//
//            qtyList.put(dto.getItemIdGpo(), dto.getQty());
//            acceptedQtyList.put(dto.getItemIdGpo(), dto.getAcceptedQty());
//            rejectedQtyList.put(dto.getItemIdGpo(), dto.getRejectedQty());
//            
//            accpetedSerialList.put(dto.getItemIdGpo(),dto.getAcceptedSerials());
//            rejectedSerialList.put(dto.getItemIdGpo(),dto.getRejectedSerials());
// 
//            item.setVerified(true);
//            item.setRemarks(dto.getRemarks());
//            item.setAcceptedSerials(dto.getAcceptedSerials());
//            item.setRejectedSerials(dto.getRejectedSerials());
//
//GeneratePoProduct gpoProduct = null;
//                        if (dto.getItemIdGpo() != null) {
//                        	gpoProduct = generatePoProductRepository.findById(dto.getItemIdGpo()).orElse(null);
//                        }
//                       
//            item.setItemIdGpo(gpoProduct);
//            
//            generatePoProductRepository.findById(dto.getItemIdGpo()).ifPresent(gpi -> {
//                Integer currentQty = gpi.getAddQty();
//                Integer acceptedQty = dto.getAcceptedQty();
//                Integer rejectedQty= dto.getRejectedQty();
//                partNoList.put(dto.getItemIdGpo(),gpi.getPartNo());
//
//                if (currentQty != null && currentQty > 0 && acceptedQty != null && acceptedQty >0) {
////                    gpi.setAddQty(currentQty - acceptedQty);
//                    gpi.setAddQty(currentQty - rejectedQty);
//                }
//            });
//            
//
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
////        GeneratePo generatePoData = generatePoRepository.findByVendorPoNumber(request.getVendorPoNumber());
////        if (generatePoData != null)
////        {
////        	generatePoData.setInspectionStatus(request.isFullVerification() ? "All" : "Partial");	
////        }
////       
////        generatePoData.setInspectionStatus("S");        
//
//            
////        generatePoRepository.save(generatePoData);
//        
//		for (InspectionRequestDto.InspectionItemDTO dto : request.getItems()) 
//		{
//			GeneratePoProduct gPoProduct = null;
//            if (dto.getItemIdGpo() != null) {
//            	gPoProduct = generatePoProductRepository.findById(dto.getItemIdGpo()).orElse(null);
//            }
//
//			Stock stock = stockRepository.findByItemIdGpo(gPoProduct).orElse(null);
//
//		    if (stock != null) {
//		        // Update existing stock quantity
//		        Integer acceptedQty = acceptedQtyList.get(dto.getItemIdGpo());
//		        if (acceptedQty != null) {
//		            stock.setQty(stock.getQty() + acceptedQty);
//		        }
//
//		        // Update existing stock items
//		        List<StockItems> existingStockItems = stock.getItems();
//		        for (StockItems stockItem : existingStockItems) {
//		            stockItem.setPartNo(partNoList.get(dto.getItemIdGpo()));
//		            stockItem.setSerialNo(stockItem.getSerialNo() + "," + accpetedSerialList.get(dto.getItemIdGpo()));
//		        }
//
//		        stockRepository.save(stock);
//
//		    } else {
//		        // Create new stock
//		        stock = new Stock();
//
//		        String lastStockId = stockRepository.findLastStockId();
//		        int startStockId = (lastStockId != null) ? Integer.parseInt(lastStockId.substring(1)) + 1 : 1;
//		        String newStockId = "S" + startStockId;
//		        stock.setStockId(newStockId);
//
//		        // Set additional stock info
//		        stock.setVendorPoNumber(gpo);
//		        stock.setPoNumber(po_number);
//		        
//
//                GeneratePoProduct gpoP1 = null;
//                if (dto.getItemIdGpo() != null) {
//                	gpoP1 = generatePoProductRepository.findById(dto.getItemIdGpo()).orElse(null);
//                }
//		        stock.setItemIdGpo(gpoP1);
//
//		        // Create new StockItem
//		        String lastStockItemId = stockItemsRepository.findLastStockItemId();
//		        int startStockItemId = (lastStockItemId != null) ? Integer.parseInt(lastStockItemId.substring(2)) + 1 : 1;
//		        String newStockItemId = "SI" + startStockItemId;
//
//		        StockItems stockItem = new StockItems();
//		        stockItem.setStockItemId(newStockItemId);
//		        stockItem.setSerialNo(accpetedSerialList.get(dto.getItemIdGpo()));
//		        stockItem.setStock(stock); // associate with parent
//
//		        // Set details from gpi
//		        Optional<GeneratePoProduct> gpiOpt = generatePoProductRepository.findById(dto.getItemIdGpo());
//		        if (gpiOpt.isPresent()) {
//		            GeneratePoProduct gpi = gpiOpt.get();
//		            stock.setPartNo(gpi.getPartNo());
//		            stock.setOem(gpi.getOem());
//		            stock.setVendor(gpi.getGeneratePoProduct().getVendor());
//		            stock.setItemDescription(gpi.getDescription());
//		            stock.setQty(gpi.getAddQty());
//
//		            stockItem.setPartNo(gpi.getPartNo());
//		        }
//
//		        List<StockItems> newStockItems = new ArrayList<>();
//		        newStockItems.add(stockItem);
//		        stock.setItems(newStockItems);
//
//		        stockRepository.save(stock);
//		    }
//		}
////		logic to update status column in GeneratePo
////		after saving all the things above now fresh data from table can be checked and status can be updated
//		
//		// So  After saving stock, check inspection completion by checking all quantity received, 
////		because if any item  quantity received is less than the ordered quantity then inspection is incomplete.
////		so  every inspected item is having generatePoProduct id , so check to that id  add_qty == qty , 
////		then that item is fully inspected, 
////		so like this if all the products present in that GeneratePo --> GeneratePoProduct(items),having add_qty==qty, 
////		for that particular GeneratePo , if its all items GeneratePoProduct are having add_qty==qty, then that GeneratePo status "Inspection Done", 
////		or else if any of the items still not having full qty means add_qty is not equal to qty in some item so set GeneratePo status "Inspection Pending"
//		List<InspectionItems> inspectionItemsList = inspectionItemsRepository.findInspectionItemsByPoNumber(po_number);
//		List<GeneratePoProduct> gpos = generatePoProductRepository.findGeneratePoItemsByPoNumber(po_number);
//
//		boolean allItemsCompleted = true;
//		boolean anyItemAccepted = false;
//
//		for (GeneratePoProduct gpoProductList : gpos) {
//		    String gpoId = gpoProductList.getItemId();
//
//		    // Find inspection item matching this gpo
//		    Optional<InspectionItems> matchedItemOpt = inspectionItemsList.stream()
//		            .filter(ii -> ii.getItemIdGpo() != null && ii.getItemIdGpo().getItemId().equals(gpoId))
//		            .findFirst();
//
//		    if (matchedItemOpt.isPresent()) {
////		        InspectionItems inspectionItem = matchedItemOpt.get();
//
//		        
//
////		        int qty = Optional.ofNullable(qtyList.get(gpoId)).orElse(0);
////		        int acceptedQty = Optional.ofNullable(acceptedQtyList.get(gpoId)).orElse(0);
//		        
//		        if (acceptedQty < qty) {
//		            allItemsCompleted = false;  // Not fully verified
//		        }
//		        if (acceptedQty > 0) {
//		            anyItemAccepted = true;
//		        }
//		    } else {
//		        allItemsCompleted = false;  // No inspection item found = not completed
//		    }
//		}
//
//		// 🔹 Update Inspection status
//				if (allItemsCompleted) 
//				{
//				    inspection.setStatus("C");
//				    
//				} 
//
//				if (anyItemAccepted) {
//					
//				    inspection.setStatus("S");
//				} 
//
//		
//		inspectionRepository.save(inspection);
//		
//		 String gpoStatus=gpo.getStatus();
//		// 🔹 Update GeneratePo status
//				if (allItemsCompleted) 
//				{
////				    gpo.setInspectionStatus("C");  // Completed
//				    
//
//	                 
//	                 if(gpoStatus.equalsIgnoreCase("ECACIC"))
//	                 {	
//	                 	gpo.setStatus("ECACIC");
//	                 	po_number.setStatus("ECACIC"); 
//	                 }
//	                 if(gpoStatus.equalsIgnoreCase("ECACICDC"))
//	                 {
//	                 	gpo.setStatus("ECACICDC");
//	                 	po_number.setStatus("ECACICDC"); 
//	                 }
//	                 
//				    
//				    
//				   
//				}
////				else if (anyItemAccepted) {
//				if (anyItemAccepted)
//				{
////				    gpo.setInspectionStatus("S");  // Partial
//				    
//				   
//	                 if(gpoStatus.equalsIgnoreCase("ESASIS"))
//	                 {
//	                	 gpo.setStatus("ESASIS");
//	                 	po_number.setStatus("ESASIS"); 
//	                 }
//	                 if(gpoStatus.equalsIgnoreCase("ESASIC"))
//	                 {
//	                	 gpo.setStatus("ESASIC");
//	                 	po_number.setStatus("ESASIC"); 
//	                 }
//	                 if(gpoStatus.equalsIgnoreCase("ECASIS"))
//	                 {
//	                	 gpo.setStatus("ECASIS");
//	                 	po_number.setStatus("ECASIS"); 
//	                 }
//	                 if(gpoStatus.equalsIgnoreCase("ECASIC"))
//	                 {
//	                	 gpo.setStatus("ECASIC");
//	                 	po_number.setStatus("ECASIC"); 
//	                 }
//	                 
//	                 
//	                 
//	                 
//	                 
//	                 if(gpoStatus.equalsIgnoreCase("ESASISDS"))
//	                 {
//	                	 gpo.setStatus("ESASISDS");
//	                 	po_number.setStatus("ESASISDS"); 
//	                 }
//	                 if(gpoStatus.equalsIgnoreCase("ESASICDS"))
//	                 {
//	                	 gpo.setStatus("ESASICDS");
//	                 	po_number.setStatus("ESASICDS"); 
//	                 }
//	                 if(gpoStatus.equalsIgnoreCase("ECASISDS"))
//	                 {
//	                	 gpo.setStatus("ECASISDS");
//	                 	po_number.setStatus("ECASISDS"); 
//	                 }
//	                 if(gpoStatus.equalsIgnoreCase("ECASISDS"))
//	                 {
//	                	 gpo.setStatus("ECASISDS");
//	                	 po_number.setStatus("ECASISDS"); 
//	                 }
//	                 if(gpoStatus.equalsIgnoreCase("ECACISDS"))
//	                 {
//	                	 gpo.setStatus("ECACISDS");
//	                	 po_number.setStatus("ECACISDS"); 
//	                 }
//				    
//				    
//				} 
////				else {
////				    gpo.setInspectionStatus("S");  // Started
////				}
//				
//				
//				generatePoRepository.save(gpo);
//				 poOrderRepo.save(po_number);
//		
//		
//		
//    }
    
    
    
    
    
//    ==============14-09-2025 2:00 PM===============================================
    
    
    
    
    
    
    
    
    
    
    
    
//    public void saveInspection(InspectionRequestDto request) {
//    	 
//        Inspection inspection = new Inspection();
//        System.out.println("Getting vendorPoNumber no. is"+request.getVendorPoNumber());
// 
//        String lastInspectionId = inspectionRepository.findLastInspectionId();
//	    int startInspectionId  = (lastInspectionId != null) ? Integer.parseInt(lastInspectionId.substring(1)) + 1 : 1;
//	    AtomicInteger nextInspectionId = new AtomicInteger(startInspectionId);
//	    String newInspectionId = "I" + nextInspectionId.getAndIncrement();
//	    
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
//        Map<String,Integer> qtyList=new HashMap<String, Integer>();
//        Map<String,Integer> acceptedQtyList=new HashMap<String, Integer>();
//        Map<String,Integer> rejectedQtyList=new HashMap<String,Integer>();
//        Map<String,String> partNoList=new HashMap<String,String>();
//      
//        
//        Map<String,String> accpetedSerialList=new HashMap<String, String>();
//        Map<String,String> rejectedSerialList=new HashMap<String,String>();
//        
//      
//        List<InspectionItems> items = new ArrayList<>();
//        
//        String lastInspectionItemId = inspectionItemsRepository.findLastInspectionItemId();
//	    int startInspectionItemId  = (lastInspectionItemId != null) ? Integer.parseInt(lastInspectionItemId.substring(2)) + 1 : 1;
//	    AtomicInteger nextInspectionItemId = new AtomicInteger(startInspectionItemId);
//	    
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
//
//            qtyList.put(dto.getItemIdGpo(), dto.getQty());
//            acceptedQtyList.put(dto.getItemIdGpo(), dto.getAcceptedQty());
//            rejectedQtyList.put(dto.getItemIdGpo(), dto.getRejectedQty());
//            
//            accpetedSerialList.put(dto.getItemIdGpo(),dto.getAcceptedSerials());
//            rejectedSerialList.put(dto.getItemIdGpo(),dto.getRejectedSerials());
// 
//            item.setVerified(true);
//            item.setRemarks(dto.getRemarks());
//            item.setAcceptedSerials(dto.getAcceptedSerials());
//            item.setRejectedSerials(dto.getRejectedSerials());
//
//GeneratePoProduct gpo = null;
//                        if (dto.getItemIdGpo() != null) {
//                            gpo = generatePoProductRepository.findById(dto.getItemIdGpo()).orElse(null);
//                        }
//                       
//            item.setItemIdGpo(gpo);
//            
//            generatePoProductRepository.findById(dto.getItemIdGpo()).ifPresent(gpi -> {
//                Integer currentQty = gpi.getAddQty();
//                Integer acceptedQty = dto.getAcceptedQty();
//                Integer rejectedQty= dto.getRejectedQty();
//                partNoList.put(dto.getItemIdGpo(),gpi.getPartNo());
//
//                if (currentQty != null && currentQty > 0 && acceptedQty != null && acceptedQty >0) {
////                    gpi.setAddQty(currentQty - acceptedQty);
//                    gpi.setAddQty(currentQty - rejectedQty);
//                }
//            });
//            
//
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
//        GeneratePo generatePoData = generatePoRepository.findByVendorPoNumber(request.getVendorPoNumber());
//        if (generatePoData != null)
//        {
//        	generatePoData.setInspectionStatus(request.isFullVerification() ? "All" : "Partial");	
//        }
//       
//        generatePoData.setInspectionStatus("S");        
//
//            
//        generatePoRepository.save(generatePoData);
//        
//		for (InspectionRequestDto.InspectionItemDTO dto : request.getItems()) 
//		{
//			GeneratePoProduct gPoProduct = null;
//            if (dto.getItemIdGpo() != null) {
//            	gPoProduct = generatePoProductRepository.findById(dto.getItemIdGpo()).orElse(null);
//            }
//
//			Stock stock = stockRepository.findByItemIdGpo(gPoProduct).orElse(null);
//
//		    if (stock != null) {
//		        // Update existing stock quantity
//		        Integer acceptedQty = acceptedQtyList.get(dto.getItemIdGpo());
//		        if (acceptedQty != null) {
//		            stock.setQty(stock.getQty() + acceptedQty);
//		        }
//
//		        // Update existing stock items
//		        List<StockItems> existingStockItems = stock.getItems();
//		        for (StockItems stockItem : existingStockItems) {
//		            stockItem.setPartNo(partNoList.get(dto.getItemIdGpo()));
//		            stockItem.setSerialNo(stockItem.getSerialNo() + "," + accpetedSerialList.get(dto.getItemIdGpo()));
//		        }
//
//		        stockRepository.save(stock);
//
//		    } else {
//		        // Create new stock
//		        stock = new Stock();
//
//		        String lastStockId = stockRepository.findLastStockId();
//		        int startStockId = (lastStockId != null) ? Integer.parseInt(lastStockId.substring(1)) + 1 : 1;
//		        String newStockId = "S" + startStockId;
//		        stock.setStockId(newStockId);
//
//		        // Set additional stock info
//		        stock.setVendorPoNumber(generatePoData);
//		        stock.setPoNumber(po_number);
//		        
//
//                GeneratePoProduct gpo = null;
//                if (dto.getItemIdGpo() != null) {
//                    gpo = generatePoProductRepository.findById(dto.getItemIdGpo()).orElse(null);
//                }
//		        stock.setItemIdGpo(gpo);
//
//		        // Create new StockItem
//		        String lastStockItemId = stockItemsRepository.findLastStockItemId();
//		        int startStockItemId = (lastStockItemId != null) ? Integer.parseInt(lastStockItemId.substring(2)) + 1 : 1;
//		        String newStockItemId = "SI" + startStockItemId;
//
//		        StockItems stockItem = new StockItems();
//		        stockItem.setStockItemId(newStockItemId);
//		        stockItem.setSerialNo(accpetedSerialList.get(dto.getItemIdGpo()));
//		        stockItem.setStock(stock); // associate with parent
//
//		        // Set details from gpi
//		        Optional<GeneratePoProduct> gpiOpt = generatePoProductRepository.findById(dto.getItemIdGpo());
//		        if (gpiOpt.isPresent()) {
//		            GeneratePoProduct gpi = gpiOpt.get();
//		            stock.setPartNo(gpi.getPartNo());
//		            stock.setOem(gpi.getOem());
//		            stock.setVendor(gpi.getGeneratePoProduct().getVendor());
//		            stock.setItemDescription(gpi.getDescription());
//		            stock.setQty(gpi.getAddQty());
//
//		            stockItem.setPartNo(gpi.getPartNo());
//		        }
//
//		        List<StockItems> newStockItems = new ArrayList<>();
//		        newStockItems.add(stockItem);
//		        stock.setItems(newStockItems);
//
//		        stockRepository.save(stock);
//		    }
//		}
////		logic 
//		// 🔹 After saving stock, check inspection completion
//		List<InspectionItems> inspectionItemsList = inspectionItemsRepository.findInspectionItemsByPoNumber(po_number);
//		List<GeneratePoProduct> gpos = generatePoProductRepository.findGeneratePoItemsByPoNumber(po_number);
//
//		boolean allItemsCompleted = true;
//		boolean anyItemAccepted = false;
//
//		for (GeneratePoProduct gpo : gpos) {
//		    String gpoId = gpo.getItemId();
//
//		    // Find inspection item matching this gpo
//		    Optional<InspectionItems> matchedItemOpt = inspectionItemsList.stream()
//		            .filter(ii -> ii.getItemIdGpo() != null && ii.getItemIdGpo().getItemId().equals(gpoId))
//		            .findFirst();
//
//		    if (matchedItemOpt.isPresent()) {
//		        InspectionItems inspectionItem = matchedItemOpt.get();
//
//		        int qty = qtyList.getOrDefault(gpoId, 0);                  // Ordered Qty (from request map)
//		        int acceptedQty = acceptedQtyList.getOrDefault(gpoId, 0);  // Accepted Qty (from request map)
//
//		        if (acceptedQty < qty) {
//		            allItemsCompleted = false;  // Not fully verified
//		        }
//		        if (acceptedQty > 0) {
//		            anyItemAccepted = true;
//		        }
//		    } else {
//		        allItemsCompleted = false;  // No inspection item found = not completed
//		    }
//		}
//
//		// 🔹 Update Inspection status
//				if (allItemsCompleted) {
//				    inspection.setStatus("Complete");
//				} 
//				else if (anyItemAccepted) {
//				    inspection.setStatus("Start");
//				} 
//				else {
//				    inspection.setFaultStatus("Started");
//				}
//		
//
//		
//		inspectionRepository.save(inspection);
//		// 🔹 Update GeneratePo status
//				if (allItemsCompleted) {
//				    generatePo.setInspectionStatus("C");  // Completed
//				   
//				}
//				else if (anyItemAccepted) {
//				    generatePo.setInspectionStatus("P");  // Partial
//				} 
//				else {
//				    generatePo.setInspectionStatus("S");  // Started
//				}
//				generatePoRepository.save(generatePo);
//		
//		
//		
//		
//    }
    
}

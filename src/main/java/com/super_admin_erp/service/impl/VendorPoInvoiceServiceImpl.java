package com.super_admin_erp.service.impl;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.github.junrar.rarfile.NewSubHeaderType;
import com.super_admin_erp.config.FilePathConstants;
import com.super_admin_erp.dto.VendorPoInvoiceDTO;
import com.super_admin_erp.model.AnalysisPo;
import com.super_admin_erp.model.AnalysisPoProduct;
import com.super_admin_erp.model.FinancialYear;
import com.super_admin_erp.model.GeneratePo;
import com.super_admin_erp.model.GeneratePoProduct;
import com.super_admin_erp.model.PurchaseOrder;
import com.super_admin_erp.model.Vendor;
import com.super_admin_erp.model.VendorPoInvoice;
import com.super_admin_erp.model.VendorPoInvoiceItem;
import com.super_admin_erp.model.VendorPoInvoiceSubItem;
import com.super_admin_erp.repository.AnalysisPoAmcRepository;
import com.super_admin_erp.repository.AnalysisPoProductRepository;
import com.super_admin_erp.repository.AnalysisPoRepository;
import com.super_admin_erp.repository.FinancialYearRepository;
import com.super_admin_erp.repository.GeneratePoProductRepository;
import com.super_admin_erp.repository.GeneratePoRepository;
import com.super_admin_erp.repository.PurchaseOrderRepository;
import com.super_admin_erp.repository.VendorPoInvoiceItemRepository;
import com.super_admin_erp.repository.VendorPoInvoiceRepository;
import com.super_admin_erp.repository.VendorRepository;
import com.super_admin_erp.service.StatusUpdatePoService;
import com.super_admin_erp.service.VendorPoInvoiceService;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class VendorPoInvoiceServiceImpl implements VendorPoInvoiceService {

	@Autowired
    private  VendorPoInvoiceRepository vendorInvoiceRepo;
	@Autowired
	private VendorPoInvoiceItemRepository vendorInvoiceItemRepo;
	
    private final ObjectMapper mapper = new ObjectMapper();
    
    @Autowired
    private GeneratePoProductRepository generateitemRepo;

    @Autowired
    private GeneratePoRepository generatePoRepository;
    
    @Autowired
    private VendorRepository vendorRepo;
    
    @Autowired
    private PurchaseOrderRepository poOrderRepo;
    
    @Autowired 
    private StatusUpdatePoService statusUpdatePoService;
    
    @Autowired
    private FinancialYearRepository financialYearRepository;

    
    
    @Autowired
	 private AnalysisPoProductRepository analysisPoProductRepository;
	 @Autowired
	 private AnalysisPoAmcRepository analysisPoAmcRepository;
	 
	 @Autowired
	 private AnalysisPoRepository analysisPoRepository;
   
//    private final String UPLOAD_DIR = "/home/agray/Desktop/tempUploads/";

//    @Override
//    public VendorPoInvoice saveIssuedPoChallan(String jsonData,
//                                               MultipartFile invoiceFile,
//                                               MultipartFile billFile) throws IOException {
//
//        VendorPoInvoiceDTO dto = mapper.readValue(jsonData, VendorPoInvoiceDTO.class);
//System.out.println("dto from service implemetation"+dto);
//        VendorPoInvoice challan = new VendorPoInvoice();
//        
//        String lastVendorInvoiceId = vendorInvoiceRepo.findLastVendorInvoiceId();
//	    int startInvoiceId  = (lastVendorInvoiceId != null) ? Integer.parseInt(lastVendorInvoiceId.substring(3)) + 1 : 1;
//	    AtomicInteger nextInvoiceId = new AtomicInteger(startInvoiceId);
//	    String newPOAmcItemId = "INV" + nextInvoiceId.getAndIncrement();
//	    challan.setInvoiceId(newPOAmcItemId);
//	    
//        challan.setInvoiceNo(dto.getInvoiceNo());
//        challan.setInvoiceDate(dto.getInvoiceDate());
//        challan.setEwayBillChallanNo(dto.getEwayBillChallanNo());
//        challan.setEwayBillChallanDate(dto.getEwayBillChallanDate());
//        
//        challan.setInvoiceReceivedDate(dto.getInvoiceReceivedDate());
//        challan.setTransporter(dto.getTransporter());
//        challan.setVehicleNo(dto.getVehicleNo());
//        
//        Vendor vendor = vendorRepo.findById(dto.getVendorId())
//                .orElseThrow(() -> new RuntimeException("Vendor not found with id: " + dto.getVendorId()));
//
//        challan.setVendor(vendor);
//        
//        PurchaseOrder po_number=poOrderRepo.findByPoNumber(dto.getPoNumber())
//        		.orElseThrow(()-> new RuntimeException("Purchase Order not found"+dto.getPoNumber()));
//        
//        challan.setPoNumber(po_number);
//        
//        GeneratePo generatePo=generatePoRepository.findByVendorPoNumber(dto.getVendorPoNumber());
//        challan.setVendorPoNumber(generatePo);
//        
//        
//        
//        System.out.println("dto.getCallanNo");
//        System.out.println(dto.getInvoiceNo());
//        System.out.println(dto.getInvoiceDate());
//        System.out.println(dto.getEwayBillChallanNo());
//        System.out.println(dto.getTransporter());
//        System.out.println(dto.getVehicleNo());
//   
//        
//
//        if (invoiceFile != null && !invoiceFile.isEmpty()) {
//            challan.setInvoicePath(storeFile(invoiceFile, "invoices"));
//        }
//        if (billFile != null && !billFile.isEmpty()) {
//            challan.setBillPath(storeFile(billFile, "bills"));
//        }
//        
//        try {
//        	
//        	 String lastVendorInvoiceItemId = vendorInvoiceItemRepo.findLastVendorInvoiceItemId();
//			    int startVendorInvoiceitemId  = (lastVendorInvoiceItemId != null) ? Integer.parseInt(lastVendorInvoiceItemId.substring(2)) + 1 : 1;
//			    AtomicInteger nextVendorInvoiceItemId = new AtomicInteger(startVendorInvoiceitemId);
//
//        	List<VendorPoInvoiceItem> items = dto.getItems().stream()
//                    .map(i -> {
//                    	
//                    	
//                        VendorPoInvoiceItem it = new VendorPoInvoiceItem();
//                        String newVendorInvoiceItemId = "II" + nextVendorInvoiceItemId.getAndIncrement();
//                        it.setInvoiceItemId(newVendorInvoiceItemId);
//                        
//                        it.setDescription(i.getDescription());
//                       
//                        int qty_ordered_local=i.getQtyOrdered();
//                        
//                        it.setQtyOrdered(qty_ordered_local);
//
//                        int prev_qty_local=i.getPrevQty();
//                        it.setPrevQty(prev_qty_local);
//                        
//                        int current_qty_local=i.getCurrentQty();
//                        it.setCurrentQty(current_qty_local);
//                              
//                        it.setAddDate(i.getAddDate());
//                        GeneratePoProduct gpo = null;
//                        if (i.getItemIdGpo() != null) {
//                            gpo = generateitemRepo.findById(i.getItemIdGpo()).orElse(null);
//                        }
//                        it.setItemIdGpo(gpo); 
//                        it.setVendorPoInvoice(challan);
//                      
//                        String itemIdString =i.getItemIdGpo();
//                    
//                    	generateitemRepo.findById(itemIdString).ifPresent(generatepoItem -> {
//
//            	            // a) set add the received qty
//            	            int alreadyReceived = Optional.ofNullable(generatepoItem.getAddQty()).orElse(0);
//            	            generatepoItem.setAddQty(alreadyReceived + i.getCurrentQty());
//
//            	            // b) keeping the latest ADD date
//            	            generatepoItem.setAddDate(i.getAddDate());
//            	        });
//                        return it;
//                    }).collect(Collectors.toList());
//        	
//        	 challan.setItems(items);
//		} catch (Exception e) {
//			System.out.println("Erorr--->"+e);
//			
//			e.printStackTrace();
//			throw new RuntimeException("Error while processing items", e);
//			
//		}
//
//        return vendorInvoiceRepo.save(challan);
//    }
    
    
//    @Override
//    @Transactional
//    public VendorPoInvoice saveIssuedPoChallan(String jsonData,
//                                               MultipartFile invoiceFile,
//                                               MultipartFile billFile) throws IOException {
//
//        VendorPoInvoiceDTO dto = mapper.readValue(jsonData, VendorPoInvoiceDTO.class);
//        VendorPoInvoice challan = new VendorPoInvoice();
//
//        // Generate invoiceId
//        String lastVendorInvoiceId = vendorInvoiceRepo.findLastVendorInvoiceId();
//        int startInvoiceId = (lastVendorInvoiceId != null) ? Integer.parseInt(lastVendorInvoiceId.substring(3)) + 1 : 1;
//        AtomicInteger nextInvoiceId = new AtomicInteger(startInvoiceId);
//        challan.setInvoiceId("INV" + nextInvoiceId.getAndIncrement());
//
//        challan.setInvoiceNo(dto.getInvoiceNo());
//        challan.setInvoiceDate(dto.getInvoiceDate());
//        challan.setEwayBillChallanNo(dto.getEwayBillChallanNo());
//        challan.setEwayBillChallanDate(dto.getEwayBillChallanDate());
//        challan.setInvoiceReceivedDate(dto.getInvoiceReceivedDate());
//        challan.setTransporter(dto.getTransporter());
//        challan.setVehicleNo(dto.getVehicleNo());
//
//        Vendor vendor = vendorRepo.findById(dto.getVendorId())
//                .orElseThrow(() -> new RuntimeException("Vendor not found with id: " + dto.getVendorId()));
//        challan.setVendor(vendor);
//
//        PurchaseOrder po_number = poOrderRepo.findByPoNumber(dto.getPoNumber())
//                .orElseThrow(() -> new RuntimeException("Purchase Order not found: " + dto.getPoNumber()));
//        challan.setPoNumber(po_number);
//
//        GeneratePo gpo = generatePoRepository.findByVendorPoNumber(dto.getVendorPoNumber());
//        if (gpo == null) {
//            throw new RuntimeException("GeneratePo not found with vendorPoNumber: " + dto.getVendorPoNumber());
//        }
//        challan.setVendorPoNumber(gpo);
//
//        // File uploads
//        if (invoiceFile != null && !invoiceFile.isEmpty()) {
//            challan.setInvoicePath(storeFile(invoiceFile, "invoices"));
//        }
//        if (billFile != null && !billFile.isEmpty()) {
//            challan.setBillPath(storeFile(billFile, "bills"));
//        }
//
//        try {
//            String lastVendorInvoiceItemId = vendorInvoiceItemRepo.findLastVendorInvoiceItemId();
//            int startVendorInvoiceitemId = (lastVendorInvoiceItemId != null) ? Integer.parseInt(lastVendorInvoiceItemId.substring(2)) + 1 : 1;
//            AtomicInteger nextVendorInvoiceItemId = new AtomicInteger(startVendorInvoiceitemId);
//
//            List<VendorPoInvoiceItem> items = dto.getItems().stream().map(i -> {
//                VendorPoInvoiceItem it = new VendorPoInvoiceItem();
//                it.setInvoiceItemId("II" + nextVendorInvoiceItemId.getAndIncrement());
//                it.setDescription(i.getDescription());
//                it.setQtyOrdered(i.getQtyOrdered());
//                it.setPrevQty(i.getPrevQty());
//                it.setCurrentQty(i.getCurrentQty());
//                it.setAddDate(i.getAddDate());
//
//                if (i.getItemIdGpo() != null) {
//                    GeneratePoProduct gpoProduct = generateitemRepo.findById(i.getItemIdGpo()).orElse(null);
//                    if (gpoProduct != null) {
//                        // a) increment addQty
//                        int alreadyReceived = Optional.ofNullable(gpoProduct.getAddQty()).orElse(0);
//                        gpoProduct.setAddQty(alreadyReceived + i.getCurrentQty());
//
//                        // b) update last addDate
//                        gpoProduct.setAddDate(i.getAddDate());
//
//                        generateitemRepo.save(gpoProduct); // update immediately
//                        it.setItemIdGpo(gpoProduct);
//                    }
//                }
//
//                it.setVendorPoInvoice(challan);
//                return it;
//            }).collect(Collectors.toList());
//
//            challan.setItems(items);
//            
//            
//
//         // 🔹 After items are processed → check GeneratePo ADD status
//            boolean allFullyReceived = gpo.getItems().stream()
//                    .allMatch(p -> Optional.ofNullable(p.getAddQty()).orElse(0).equals(p.getQty()));
//
//            
//            String gpoStatus=gpo.getStatus();
//            
//            if (allFullyReceived) {
//
////            	new starts
//               if(gpoStatus.equalsIgnoreCase("ES"))
//                 {
//                 	gpo.setStatus("ECAC");
////                 	po_number.setStatus("EC"); 
//                 }
//               else if(gpoStatus.equalsIgnoreCase("EC"))
//               {
//               	gpo.setStatus("ECAC");
////               	po_number.setStatus("EC"); 
//               }
//                 else if(gpoStatus.equalsIgnoreCase("ECAS"))
//                 {
//                 	gpo.setStatus("ECAC");
//                 }
//                 else if(gpoStatus.equalsIgnoreCase("ECASIS"))
//                 {	
//                 	gpo.setStatus("ECACIS");
//                 }
//               
// 
////            	new ends
//             
//            }
//
//            else {
//            	
//            	 if(gpoStatus.equalsIgnoreCase("ES"))
//                  {
//                 	 gpo.setStatus("ESAS");
//                  }
//            	 else if(gpoStatus.equalsIgnoreCase("EC"))
//                 {
//                	 gpo.setStatus("ECAS");
//                 }
//            	 else if(gpoStatus.equalsIgnoreCase("ECAC"))
//                 {
//                	 gpo.setStatus("ECAS");
//                 }
//            	 else if(gpoStatus.equalsIgnoreCase("ECACIS"))
//                 {
//                	 gpo.setStatus("ECASIS");
//                 }
//            	 
//			}
//            
//
//            generatePoRepository.save(gpo); // update parent status
//
//            // 🔹 Now update PurchaseOrder status based on ALL GeneratePo
////            List<GeneratePo> allGeneratePos = generatePoRepository.findByPoNumber(po_number);
//
////            boolean allChildCompleted = allGeneratePos.stream()
////                    .allMatch(g -> "EAC".equalsIgnoreCase(g.getStatus()));
//
////            if (allChildCompleted) {
////                po_number.setStatus("ECAC");
////            } else {
////                po_number.setStatus("ECAS");
////            }
//
//            poOrderRepo.save(po_number);
//            
//            statusUpdatePoService.updatePurchaseOrderStatus(po_number);
//
//        } catch (Exception e) {
//            e.printStackTrace();
//            throw new RuntimeException("Error while processing items", e);
//        }
//
//        return vendorInvoiceRepo.save(challan);
//    }
    
    
    
    @Override
    @Transactional
    public VendorPoInvoice saveIssuedPoChallan(String jsonData,
                                               MultipartFile invoiceFile,
                                               MultipartFile billFile) throws IOException {

        VendorPoInvoiceDTO dto = mapper.readValue(jsonData, VendorPoInvoiceDTO.class);
        VendorPoInvoice challan = new VendorPoInvoice();
        
        String fyid=dto.getFyId();
        FinancialYear financialYear=financialYearRepository.findById(fyid).orElse(null);
        String fyName=financialYear.getDisplayName();
        

        // Generate invoiceId
//        String lastVendorInvoiceId = vendorInvoiceRepo.findLastVendorInvoiceId();
//        int startInvoiceId = (lastVendorInvoiceId != null) ? Integer.parseInt(lastVendorInvoiceId.substring(3)) + 1 : 1;
//        AtomicInteger nextInvoiceId = new AtomicInteger(startInvoiceId);
        
        challan.setInvoiceId(dto.getInvoiceNo()+"-"+fyName);

        challan.setInvoiceNo(dto.getInvoiceNo());
        challan.setInvoiceDate(dto.getInvoiceDate());
        challan.setEwayBillChallanNo(dto.getEwayBillChallanNo());
        challan.setEwayBillChallanDate(dto.getEwayBillChallanDate());
        challan.setInvoiceReceivedDate(dto.getInvoiceReceivedDate());
        challan.setTransporter(dto.getTransporter());
        challan.setVehicleNo(dto.getVehicleNo());
        
        GeneratePo gp=generatePoRepository.findById(dto.getVendorPoNumber()).orElseGet(null);
        
       
        
        
        String vendorId=gp.getVendor().getVendorId();

//        Vendor vendor = vendorRepo.findById(dto.getVendorId())
        		Vendor vendor = vendorRepo.findById(vendorId)
                .orElseThrow(() -> new RuntimeException("Vendor not found with id: " + dto.getVendorId()));
        challan.setVendor(vendor);

        PurchaseOrder po_number = poOrderRepo.findByPoNumber(dto.getPoNumber())
                .orElseThrow(() -> new RuntimeException("Purchase Order not found: " + dto.getPoNumber()));
        challan.setPoNumber(po_number);

        GeneratePo gpo = generatePoRepository.findByVendorPoNumber(dto.getVendorPoNumber());
        if (gpo == null) {
            throw new RuntimeException("GeneratePo not found with vendorPoNumber: " + dto.getVendorPoNumber());
        }
        challan.setVendorPoNumber(gpo);

        // File uploads
        if (invoiceFile != null && !invoiceFile.isEmpty()) {
            challan.setInvoicePath(storeFile(invoiceFile, "invoices"));
        }
        if (billFile != null && !billFile.isEmpty()) {
            challan.setBillPath(storeFile(billFile, "bills"));
        }

        try {
//            String lastVendorInvoiceItemId = vendorInvoiceItemRepo.findLastVendorInvoiceItemId();
//            int startVendorInvoiceitemId = (lastVendorInvoiceItemId != null) ? Integer.parseInt(lastVendorInvoiceItemId.substring(2)) + 1 : 1;
            int startVendorInvoiceitemId = 1;
            AtomicInteger nextVendorInvoiceItemId = new AtomicInteger(startVendorInvoiceitemId);

            List<VendorPoInvoiceItem> items = dto.getItems().stream().map(i -> {
                VendorPoInvoiceItem it = new VendorPoInvoiceItem();
//                it.setInvoiceItemId("II" + nextVendorInvoiceItemId.getAndIncrement());
                it.setInvoiceItemId(dto.getInvoiceNo()+fyName+"-" + nextVendorInvoiceItemId.getAndIncrement());
                it.setDescription(i.getDescription());
                it.setQtyOrdered(i.getQtyOrdered());
                it.setPrevQty(i.getPrevQty());
                it.setCurrentQty(i.getCurrentQty());
                it.setAddDate(i.getAddDate());
                it.setItemSerials(i.getItemSerials());

                if (i.getItemIdGpo() != null) {
                    GeneratePoProduct gpoProduct = generateitemRepo.findById(i.getItemIdGpo()).orElse(null);
                    if (gpoProduct != null) {
                        // a) increment addQty
                        int alreadyReceived = Optional.ofNullable(gpoProduct.getAddQty()).orElse(0);
                        gpoProduct.setAddQty(alreadyReceived + i.getCurrentQty());

                        // b) update last addDate
                        gpoProduct.setAddDate(i.getAddDate());

                        generateitemRepo.save(gpoProduct); // update immediately
                        it.setItemIdGpo(gpoProduct);
                    }
                }

                it.setVendorPoInvoice(challan);
                return it;
            }).collect(Collectors.toList());

            challan.setItems(items);
            
//            ================NewSubITEMS======================
            
            int startVendorInvoiceSubItemId = 1;
            AtomicInteger nextVendorInvoiceSubItemId = new AtomicInteger(startVendorInvoiceSubItemId);

            List<VendorPoInvoiceSubItem> subItems = dto.getSubItems().stream().map(i -> {
                VendorPoInvoiceSubItem it = new VendorPoInvoiceSubItem();
//                it.setInvoiceItemId("II" + nextVendorInvoiceItemId.getAndIncrement());
                it.setInvoiceItemId(i.getParentItemId()+ nextVendorInvoiceSubItemId.getAndIncrement());
                it.setDescription(i.getDescription());
                it.setQtyOrdered(i.getQtyOrdered());
                it.setPrevQty(i.getPrevQty());
                it.setCurrentQty(i.getCurrentQty());
                it.setAddDate(i.getAddDate());
                it.setItemSerials(i.getItemSerials());
                it.setPartNo(i.getPartNo());

//                if (i.getItemIdGpo() != null) {
//                    GeneratePoProduct gpoProduct = generateitemRepo.findById(i.getItemIdGpo()).orElse(null);
//                    if (gpoProduct != null) {
//                        // a) increment addQty
//                        int alreadyReceived = Optional.ofNullable(gpoProduct.getAddQty()).orElse(0);
//                        gpoProduct.setAddQty(alreadyReceived + i.getCurrentQty());
//
//                        // b) update last addDate
//                        gpoProduct.setAddDate(i.getAddDate());
//
//                        generateitemRepo.save(gpoProduct); // update immediately
//                        it.setItemIdGpo(gpoProduct);
//                    }
//                }

                it.setVendorPoInvoice(challan);
                return it;
            }).collect(Collectors.toList());

            challan.setSubItems(subItems);
//            ==================NewSubITEMSENDS HERE==============
            
            

         // 🔹 After items are processed → check GeneratePo ADD status
//            =======!+!+!+!+!+!+!+!+!+!+!+!+!+!+!+!+!+!+!+!+!+!+!+================
//            =======!+!+!+!+!+!+!+!+!+!+!+!+!+!+!+!+!+!+!+!+!+!+!+================
         // 🔹 Get AnalysisPo for this PurchaseOrder
            AnalysisPo analysisPo = analysisPoRepository.findByPoNumber(po_number);
            if (analysisPo == null) {
                throw new RuntimeException("AnalysisPo not found for PurchaseOrder: " + dto.getPoNumber());
            }

            // ✅ 1) Collect all analysis items IDs
            Set<String> analysisItemIds = analysisPo.getProducts().stream()
                    .map(AnalysisPoProduct::getItemId)
                    .collect(Collectors.toSet());

            // ✅ 2) Collect all generated item IDs for this poNumber (from all GeneratePo)
            List<GeneratePo> allGposForPo = generatePoRepository.findByPoNumber(po_number);
            List<GeneratePoProduct> allGeneratedProducts = allGposForPo.stream()
                    .flatMap(g -> g.getItems().stream())
                    .collect(Collectors.toList());

            Set<String> generatedItemIds = allGeneratedProducts.stream()
                    .map(p -> p.getAnalysisProductItemId() != null ? p.getAnalysisProductItemId().getItemId() : null)
                    .filter(Objects::nonNull)
                    .collect(Collectors.toSet());

            // ✅ 3) Check coverage
            boolean allItemsPresent = generatedItemIds.containsAll(analysisItemIds);

            // ✅ 4) Check quantity sums
            int totalAnalysisQty = analysisPo.getProducts().stream()
                    .mapToInt(p -> Optional.ofNullable(p.getQty()).orElse(0))
                    .sum();

            int totalGeneratedAddQty = allGeneratedProducts.stream()
                    .mapToInt(p -> Optional.ofNullable(p.getAddQty()).orElse(0))
                    .sum();

            // ✅ 5) Check all addDate not null
            boolean allAddDatesPresent = allGeneratedProducts.stream()
                    .allMatch(p -> p.getAddDate() != null);

            // ✅ 6) Check per-item qty match (optional strict check)
            boolean perItemQtyMatch = analysisPo.getProducts().stream().allMatch(ap -> {
                int genSum = allGeneratedProducts.stream()
                        .filter(g -> g.getAnalysisProductItemId() != null &&
                                     g.getAnalysisProductItemId().getItemId().equals(ap.getItemId()))
                        .mapToInt(g -> Optional.ofNullable(g.getAddQty()).orElse(0))
                        .sum();
                return genSum == Optional.ofNullable(ap.getQty()).orElse(0);
            });

            // ✅ Final condition
            boolean allFullyReceived = allItemsPresent
                    && totalAnalysisQty == totalGeneratedAddQty
                    && allAddDatesPresent
                    && perItemQtyMatch;

            if (allFullyReceived) {
                // Mark challan or GeneratePo as fully received
//                gpo.setStatus("RECEIVED");  // example status
//                generatePoRepository.save(gpo);
                System.out.println("✅ ✅ ✅ ✅ ✅ ✅ ✅ ✅ ✅ ✅ ✅ ALL ITEMS PRESENT ADD COMPLETED");
            }else {
            	 System.out.println("❌ ❌❌❌❌❌❌❌❌❌❌❌❌❌❌ ALL ADD not complete"); 
			}
            
            
            
            
//            
//            boolean allFullyReceived = gpo.getItems().stream()
//                    .allMatch(p -> Optional.ofNullable(p.getAddQty()).orElse(0).equals(p.getQty()));

            
            String gpoStatus=gpo.getStatus();
            
            if (allFullyReceived) {

//            	new starts
               if(gpoStatus.equalsIgnoreCase("ES"))
                 {
                 	gpo.setStatus("ECAC");
//                 	po_number.setStatus("EC"); 
                 }
               else if(gpoStatus.equalsIgnoreCase("EC"))
               {
               	gpo.setStatus("ECAC");
//               	po_number.setStatus("EC"); 
               }
                 else if(gpoStatus.equalsIgnoreCase("ECAS"))
                 {
                 	gpo.setStatus("ECAC");
                 }
                 else if(gpoStatus.equalsIgnoreCase("ECASIS"))
                 {	
                 	gpo.setStatus("ECACIS");
                 }
               
 
//            	new ends
             
            }

            else {
            	
            	 if(gpoStatus.equalsIgnoreCase("ES"))
                  {
                 	 gpo.setStatus("ESAS");
                  }
            	 else if(gpoStatus.equalsIgnoreCase("EC"))
                 {
                	 gpo.setStatus("ECAS");
                 }
            	 else if(gpoStatus.equalsIgnoreCase("ECAC"))
                 {
                	 gpo.setStatus("ECAS");
                 }
            	 else if(gpoStatus.equalsIgnoreCase("ECACIS"))
                 {
                	 gpo.setStatus("ECASIS");
                 }
            	 
			}
            

            generatePoRepository.save(gpo); // update parent status

            // 🔹 Now update PurchaseOrder status based on ALL GeneratePo
//            List<GeneratePo> allGeneratePos = generatePoRepository.findByPoNumber(po_number);

//            boolean allChildCompleted = allGeneratePos.stream()
//                    .allMatch(g -> "EAC".equalsIgnoreCase(g.getStatus()));

//            if (allChildCompleted) {
//                po_number.setStatus("ECAC");
//            } else {
//                po_number.setStatus("ECAS");
//            }

            poOrderRepo.save(po_number);
            
            statusUpdatePoService.updatePurchaseOrderStatus(po_number);

        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("Error while processing items", e);
        }

        return vendorInvoiceRepo.save(challan);
    }

    private String storeFile(MultipartFile file, String subFolder) throws IOException {
        try {
	        File dir = new File(FilePathConstants.UPLOAD_DIR);
	        if (!dir.exists()) dir.mkdirs();

	        String filename = System.currentTimeMillis() + "_" + "" + "_" + file.getOriginalFilename();
//	        Path path = Paths.get(UPLOAD_DIR + filename);
	        Path path = Paths.get(FilePathConstants.UPLOAD_DIR+ filename);
	        Files.write(path, file.getBytes());

	        // Return relative path to be stored in DB
//	        return UPLOAD_DIR + filename;
	        return FilePathConstants.UPLOAD_DIR + filename;

	    } catch (IOException e) {
	        throw new RuntimeException("File upload failed: " + e.getMessage());
	    }
        
        
    }
    
    @Override
    public List<VendorPoInvoiceDTO> getAllInvoices() {

        List<VendorPoInvoice> list = vendorInvoiceRepo.findAll();

        return list.stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }
    
    
    private VendorPoInvoiceDTO convertToDto(VendorPoInvoice v) {

        VendorPoInvoiceDTO dto = new VendorPoInvoiceDTO();

        dto.setInvoiceNo(v.getInvoiceNo());
//        dto.setFyId(v.getFyId());
        dto.setInvoiceDate(v.getInvoiceDate());
        dto.setEwayBillChallanNo(v.getEwayBillChallanNo());
        dto.setEwayBillChallanDate(v.getEwayBillChallanDate());
        dto.setInvoiceReceivedDate(v.getInvoiceReceivedDate());
        dto.setTransporter(v.getTransporter());
        dto.setVehicleNo(v.getVehicleNo());
        dto.setBillPath(v.getBillPath());
        dto.setInvoicePath(v.getInvoicePath());

        if (v.getVendor() != null)
            dto.setVendorId(v.getVendor().getVendorId());

        if (v.getPoNumber() != null)
            dto.setPoNumber(v.getPoNumber().getPoNumber());

        if (v.getVendorPoNumber() != null)
            dto.setVendorPoNumber(v.getVendorPoNumber().getVendorPoNumber());

        List<VendorPoInvoiceDTO.ItemDTO> items = v.getItems().stream().map(i -> {
            VendorPoInvoiceDTO.ItemDTO idto = new VendorPoInvoiceDTO.ItemDTO();

            idto.setDescription(i.getDescription());
            idto.setQtyOrdered(i.getQtyOrdered());
            idto.setPrevQty(i.getPrevQty());
            idto.setCurrentQty(i.getCurrentQty());
            idto.setAddDate(i.getAddDate());
//            idto.setItemIdGpo(i.getItemIdGpo() != null ? i.getItemIdGpo().getItemIdGpo() : null);
            idto.setInvoiceItemId(i.getInvoiceItemId());
            idto.setItemSerials(i.getItemSerials());

            return idto;
        }).collect(Collectors.toList());

        dto.setItems(items);

        return dto;
    }
    
}
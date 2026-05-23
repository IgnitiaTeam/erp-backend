//package com.super_admin_erp.service.impl;
//
//import java.io.File;
//import java.io.IOException;
//import java.nio.file.Files;
//import java.nio.file.Path;
//import java.nio.file.Paths;
//import java.nio.file.StandardCopyOption;
//import java.sql.Date;
//import java.util.ArrayList;
//import java.util.List;
//import java.util.Optional;
//import java.util.UUID;
//import java.util.concurrent.atomic.AtomicInteger;
//import java.util.stream.Collectors;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Service;
//import org.springframework.web.multipart.MultipartFile;
//
//import com.fasterxml.jackson.databind.ObjectMapper;
//import com.super_admin_erp.dto.VendorPoInvoiceDTO;
//import com.super_admin_erp.model.GeneratePoProduct;
//import com.super_admin_erp.model.PurchaseOrder;
//import com.super_admin_erp.model.Vendor;
//import com.super_admin_erp.model.GeneratePo;
//import com.super_admin_erp.model.VendorPoInvoice;
//import com.super_admin_erp.model.VendorPoInvoiceItem;
//import com.super_admin_erp.repository.GeneratePoProductRepository;
//import com.super_admin_erp.repository.GeneratePoRepository;
//import com.super_admin_erp.repository.PurchaseOrderRepository;
//import com.super_admin_erp.repository.VendorPoInvoiceItemRepository;
//import com.super_admin_erp.repository.VendorPoInvoiceRepository;
//import com.super_admin_erp.repository.VendorRepository;
//import com.super_admin_erp.service.VendorPoInvoiceService;
//
//import lombok.RequiredArgsConstructor;
//
////@Service
////@RequiredArgsConstructor
//public class VendorPoInvoiceServiceImplBackup implements VendorPoInvoiceService {
//
//	@Autowired
//    private  VendorPoInvoiceRepository vendorInvoiceRepo;
//	@Autowired
//	private VendorPoInvoiceItemRepository vendorInvoiceItemRepo;
//	
//    private final ObjectMapper mapper = new ObjectMapper();
//    
//    @Autowired
//    private GeneratePoProductRepository generateitemRepo;
//
//    @Autowired
//    private GeneratePoRepository generatePoRepository;
//    
//    @Autowired
//    private VendorRepository vendorRepo;
//    
//    @Autowired
//    private PurchaseOrderRepository poOrderRepo;
//
//   
//    private final String UPLOAD_DIR = "/home/agray/Desktop/tempUploads/";
//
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
////        challan.setDistributor(dto.getDistributor());
////        challan.setRecPo(dto.getRecPo());
////        challan.setIssuedPo(dto.getIssuedPo());
////        challan.setPoGeneratedDate(dto.getPoGeneratedDate());
////        challan.setDelStartDate(dto.getDelStartDate());
////        challan.setDelEndDate(dto.getDelEndDate());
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
////        int qtyOrdered=0;
//        
//        ArrayList<Integer> qtyOrderedaArrayList=new ArrayList<Integer>();
//        ArrayList<Integer> prevQtyArrayList=new ArrayList<Integer>();
//        ArrayList<Integer> currentQtyArrayList=new ArrayList<Integer>();
////        ArrayList<Integer> poIdArrayList=new ArrayList<Integer>();
//        
//        ArrayList<String> gemPoArrayList=new ArrayList<String>();
//        
//        ArrayList<String> referenceNoArrayList=new ArrayList<String>();
//        
//        
//        
//        
//        qtyOrderedaArrayList.add(0);
//        prevQtyArrayList.add(0);
//        currentQtyArrayList.add(0);
//        gemPoArrayList.add(".");
//        referenceNoArrayList.add(".");
////        poIdArrayList.add(".");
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
////                        it.setQtyOrdered(i.getQtyOrdered());
////                        qtyOrderedaArrayList.set(0,qty_ordered_local);
//                        qtyOrderedaArrayList.add(qty_ordered_local);
//                        
//                        
//                        int prev_qty_local=i.getPrevQty();
//                        it.setPrevQty(prev_qty_local);
//                        
////                        it.setPrevQty(i.getPrevQty());
//                        
//                        prevQtyArrayList.add(prev_qty_local);
//                        
//                        int current_qty_local=i.getCurrentQty();
//                        it.setCurrentQty(current_qty_local);
//                        currentQtyArrayList.add(current_qty_local);
//                        
////                        it.setEddDate(i.getEddDate());
//                        it.setAddDate(i.getAddDate());
//                        
//                        
//                       
//                        GeneratePoProduct gpo = null;
//                        if (i.getItemIdGpo() != null) {
//                            gpo = generateitemRepo.findById(i.getItemIdGpo()).orElse(null);
//                        }
//                        it.setItemIdGpo(gpo);
////                        it.setItemIdGpo(i.getInvoiceItemId());
//                        it.setVendorPoInvoice(challan);
//                      
//                        String itemIdString =i.getItemIdGpo();
////                      Long itemId=Long.parseLong(itemIdString);
////                      generateitemRepo.findById(itemIdString).ifPresent(poItem -> {
//                    	  generateitemRepo.findById(itemIdString).ifPresent(poItem -> {
//
//            	            // a) set add the received qty
//            	            int alreadyReceived = Optional.ofNullable(poItem.getAddQty()).orElse(0);
//            	            poItem.setAddQty(alreadyReceived + i.getCurrentQty());
//
//            	            // b) keeping the latest ADD date
//            	            poItem.setAddDate(i.getAddDate());
//            	            
////            	            poIdArrayList.set(0, poItem.getPoProduct().getId() );
////            	            gemPoArrayList.set(0, poItem.getPoProduct().getGemPo());
////            	            commented on 9-4-25 12::00 AM
////            	            referenceNoArrayList.set(0, poItem.getPoProduct().getReferenceNo());
//            	            
//            	        });
//            	        
//                        
//                        
//                        return it;
//                    }).collect(Collectors.toList());
//        	
//        	 challan.setItems(items);
//		} catch (Exception e) {
//			System.out.println("Erorr--->"+e);
//			
//			e.printStackTrace();
//			throw new RuntimeException("Error while processing items", e);
//			// TODO: handle exception
//		}
//        
//
////      
//        
//          int final_prev_qty=0;
//        int final_current_qty=0;
//        int final_qty_ordered=0;
//        
//        String addDateStatus="Partial";
//        for(int i=0;i<currentQtyArrayList.size();i++)
//        {
//        	System.out.println("Entering inside or not yessssss");
//        	final_prev_qty+=prevQtyArrayList.get(i);
//        	System.out.println("prevQtyArrayList.get(i)"+prevQtyArrayList.get(i));
//        	System.out.println("final_current_qty.get(i)"+currentQtyArrayList.get(i));
//        	System.out.println("final_qty_ordered.get(i)"+qtyOrderedaArrayList.get(i));
//        	
//        	final_current_qty+=currentQtyArrayList.get(i);
//        	
//        	final_qty_ordered+=qtyOrderedaArrayList.get(i);
//        }
//        if (final_current_qty==0 && final_prev_qty==0 && final_qty_ordered ==0)
//        {
//        	addDateStatus="Partial";
//        	
//		}
//        else if((final_current_qty+final_prev_qty)==final_qty_ordered)
//        {
//        	addDateStatus="Done";
//
//        }
//        else
//        {
//			addDateStatus="Partial";
//		}
//        String finalDateStatus = addDateStatus;  // make it effectively final 
//        
//        if(final_current_qty>0)
//        { System.out.println("Final Statusesesss ---->>ADD Status--<<>>== "+addDateStatus);
//        System.out.println("Final Counts ---->>Current Qty--<<>>== "+final_current_qty);
//        System.out.println("Final Counts ---->>Prev Qty--<<>>== "+final_prev_qty);
//        	
//        }
//         
//        String ffGemPOString=gemPoArrayList.get(0);
//        String ffReferenceNoString=referenceNoArrayList.get(0);
//        System.out.println("ffgem"+ffGemPOString);
//        System.out.println("ffRefence"+ffReferenceNoString);
//  
//        try {
////        	 generatePoProductRepository.findByReferenceNoAndGemPo(ffReferenceNoString, ffGemPOString).ifPresent(poProduct -> {
////                 System.out.println("Final Date Statuas"+finalDateStatus);
//////        		 poProduct.setAddDateStatus(finalDateStatus);
////        		 poProduct.setStatus(finalDateStatus);
////
////                 // poItem.setPrevQty(poItem.getPrevQty() + i.getCurrentQty());
////             });
//		} catch (Exception e) {
//			e.printStackTrace();
//			throw new RuntimeException("Error while processing items", e);
//			// TODO: handle exception
//		}
//     
//        
//        
//       
//        
//
//        return vendorInvoiceRepo.save(challan);
//    }
//    
//
//    private String storeFile(MultipartFile file, String subFolder) throws IOException {
////        Files.createDirectories(UPLOAD_DIR.resolve(subFolder));
////        String fileName = UUID.randomUUID() + "_" + file.getOriginalFilename();
////        Path target = UPLOAD_DIR.resolve(subFolder).resolve(fileName);
////        Files.copy(file.getInputStream(), target, StandardCopyOption.REPLACE_EXISTING);
////        return target.toString();
//        
//        
//        
//        try {
//	        File dir = new File(UPLOAD_DIR);
//	        if (!dir.exists()) dir.mkdirs();
//
//	        String filename = System.currentTimeMillis() + "_" + "" + "_" + file.getOriginalFilename();
//	        Path path = Paths.get(UPLOAD_DIR + filename);
//	        Files.write(path, file.getBytes());
//
//	        // Return relative path to be stored in DB
//	        return UPLOAD_DIR + filename;
//
//	    } catch (IOException e) {
//	        throw new RuntimeException("File upload failed: " + e.getMessage());
//	    }
//        
//        
//    }
//    
//    
//    private Date parseDate(String dateStr) {
//        try {
//            if (dateStr == null || dateStr.isEmpty()) return null;
//            java.text.SimpleDateFormat sdf = new java.text.SimpleDateFormat("yyyy-MM-dd");
//            return new java.sql.Date(sdf.parse(dateStr).getTime());
//        } catch (Exception e) {
//            System.out.println("Date parsing failed for: " + dateStr);
//            return null;
//        }
//    }
//}
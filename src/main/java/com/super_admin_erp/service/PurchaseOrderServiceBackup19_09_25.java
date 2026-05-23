//package com.super_admin_erp.service;
//
//import org.apache.poi.hssf.record.OldCellRecord;
//import org.aspectj.weaver.World.TypeMap;
//import org.modelmapper.ModelMapper;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.data.jpa.domain.Specification;
//import org.springframework.data.jpa.repository.Query;
//import org.springframework.http.ResponseEntity;
//import org.springframework.stereotype.Service;
//
//import com.fasterxml.jackson.databind.ObjectMapper;
//import com.super_admin_erp.dto.ApiResponsePO;
//import com.super_admin_erp.dto.ApiResponsePurchaseOrder;
//import com.super_admin_erp.dto.CustomerMasterDto;
//import com.super_admin_erp.dto.ItemDetailAmcDto;
//import com.super_admin_erp.dto.ItemDetailDto;
//import com.super_admin_erp.dto.PoAnalysisFetchPoOrderAMCDTO;
//import com.super_admin_erp.dto.PoAnalysisFetchPoOrderDTO;
//import com.super_admin_erp.dto.PurchaseOrderAllDto;
//import com.super_admin_erp.dto.PurchaseOrderDto;
//import com.super_admin_erp.dto.PurchaseOrderReportRow;
//import com.super_admin_erp.dto.PurchaseOrderSearchDTO;
//import com.super_admin_erp.dto.PurchaseOrderViewDto;
//import com.super_admin_erp.dto.PurchaseOrderViewDtoSno;
//import com.super_admin_erp.dto.PurchaseOrderViewDtoSnoAmc;
//import com.super_admin_erp.dto.UploadPdfResponse;
//import com.super_admin_erp.exceptions.DuplicateFieldException;
//import com.super_admin_erp.interfaces.PoNumberWithTypeQuery;
//import com.super_admin_erp.model.CustomerMaster;
//import com.super_admin_erp.model.PoConsignee;
//import com.super_admin_erp.model.PoItem;
//import com.super_admin_erp.model.PurchaseOrder;
//
//import com.super_admin_erp.model.PoItemAmc;
//
//import com.super_admin_erp.payLoad.ApiResponse;
//import com.super_admin_erp.repository.CustomerMasterRepository;
//import com.super_admin_erp.repository.PurchaseOrderAmcRepository;
//import com.super_admin_erp.repository.PurchaseOrderConsigneeRepository;
//import com.super_admin_erp.repository.PurchaseOrderItemRepository;
//import com.super_admin_erp.repository.PurchaseOrderRepository;
//
//import java.io.IOException;
//import java.time.LocalDate;
//import java.time.format.DateTimeFormatter;
//import java.util.ArrayList;
//import java.util.Iterator;
//import java.util.List;
//import java.util.Locale;
//import java.util.Optional;
//import java.util.concurrent.atomic.AtomicInteger;
//import java.util.stream.Collectors;
//
//import jakarta.persistence.criteria.Join;
//
//import jakarta.persistence.criteria.Predicate;
//import jakarta.persistence.criteria.Root;
//import jakarta.transaction.Transactional;
//import jakarta.persistence.Entity;
//import jakarta.persistence.criteria.CriteriaBuilder;
//import jakarta.persistence.criteria.CriteriaQuery;
//import jakarta.persistence.criteria.JoinType; 
//
//@Service
//public class PurchaseOrderServiceBackup19_09_25 {
//
//	@Autowired
//	private PurchaseOrderRepository repo;
//
//	@Autowired
//	private PurchaseOrderItemRepository purchaseOrderItemRepository;
//
//	@Autowired
//	private PurchaseOrderAmcRepository purchaseOrderAmcRepository;
//	
//	@Autowired
//	private CustomerMasterRepository customerRepo;
//	
//	@Autowired
//	private PurchaseOrderConsigneeRepository purchaseOrderConsigneeRepository;
//
////    @Autowired
////    private PurchaseOrderRepository purchaseOrderItemrepo;
//
//	private final ModelMapper modelMapper;
//
//	@Autowired
//	public PurchaseOrderServiceBackup19_09_25(ModelMapper modelMapper) {
//		this.modelMapper = modelMapper;
//	}
//
//	@Autowired
////    private PdfExtractionService pdfService;
//	private PdfTikaExtractService pdfService;
//	
//	 public Long getNextId() {
//	        return repo.findMaxId() + 1;
//	    }
//	 
//	 /** Fetch and map a single PO; throws 404 if not found. */
//	    public PurchaseOrderDto getById(String id) {
//	        return repo.findById(id)
//	                     .map(this::toDto)
//	                     .orElseThrow();
//	    }
//	    
//	    public PurchaseOrderDto getbyGemPo(String gemPo) {
//	        return repo.findByPoNumber(gemPo)
//	                     .map(this::toDto)
//	                     .orElseThrow();
//	    }
//	    
//	    
//	    @Autowired private ModelMapper mapper; // or whatever you use
//	    private PurchaseOrderDto toDto(PurchaseOrder po) {
//	        return mapper.map(po, PurchaseOrderDto.class);
//	    }
//
//	public UploadPdfResponse processPdf(String pdfPath, String poType) throws IOException {
//
//		PurchaseOrderDto dto = pdfService.extractDataFromPdf(pdfPath, poType);
//
//		System.out.println("Data extracted all" + pdfService.extractDataFromPdf(pdfPath, poType));
//
//		boolean isGem = dto.getPoNumber() != null && dto.getPoNumber().contains("GEM");
//
//		System.out.println(isGem);
//		UploadPdfResponse response = new UploadPdfResponse();
//		response.setGemFile(isGem);
//		response.setMessage(isGem ? "GEM File Processed" : "Not a GEM File");
//		System.out.println("isGEm" + isGem);
//		response.setData(isGem ? dto : null);
//
//		return response;
//	}
//
////	public ResponseEntity<String> savePurchaseOrder(PurchaseOrderDto dto, String poType) throws Exception {
////	public ApiResponsePO savePurchaseOrder(PurchaseOrderDto dto, String poType) throws Exception {
////		
////		PurchaseOrder entity = new PurchaseOrder();
////		
////
//////	       
////        if (dto.getPoNumber() == null && dto.getPoNumber().trim().isEmpty()) {
////            
////                throw new DuplicateFieldException("PO Number cant be null");
////            
////        }
//////	        
////	        if (repo.existsByPoNumber(dto.getPoNumber())) {
////	            throw new DuplicateFieldException("PO Number already exists");
////	        }
//////	        if (repo.existsByRfpNo(dto.getRfpNo())) {
//////	            throw new DuplicateFieldException("RFP No already exists");
//////	        }
////	       
////	        
////	        if (dto.getBidNumber() != null && !dto.getBidNumber().trim().isEmpty()) {
////	            if (repo.existsByBidNumber(dto.getBidNumber())) {
////	                throw new DuplicateFieldException("Bid Number already exists");
////	            }
////	        }
////
////	        if (dto.getBidNo() != null && !dto.getBidNo().trim().isEmpty()) {
////	            if (repo.existsByBidNo(dto.getBidNo())) {
////	                throw new DuplicateFieldException("Bid No already exists");
////	            }
////	        }
////
////	        if (dto.getPoNumber() != null && !dto.getPoNumber().trim().isEmpty()) {
////	            if (repo.existsByPoNumber(dto.getPoNumber())) {
////	                throw new DuplicateFieldException("PO Number already exists");
////	            }
////	        }
////
////	        if (dto.getRfpNo() != null && !dto.getRfpNo().trim().isEmpty()) {
////	            if (repo.existsByRfpNo(dto.getRfpNo())) {
////	                throw new DuplicateFieldException("RFP No already exists");
////	            }
////	        }
////		
////		int sno_start = 1;
////
////		// Map DTO → Entity (use ModelMapper if preferred)
////		entity.setPoNumber(dto.getPoNumber());
////		// ... (set all fields)
////		entity.setPoDate(dto.getPoDate());
////		entity.setBidNumber(dto.getBidNumber());
////
////		// GEM DETAILS
////		entity.setOrganisationType(dto.getOrganisationType());
////		entity.setOrganisationMinistry(dto.getOrganisationMinistry());
////		entity.setOrganisationDepartment(dto.getOrganisationDepartment());
////		entity.setOrganisationName(dto.getOrganisationName());
////
////		// BUYER DETAILS
////		entity.setBuyerDesg(dto.getBuyerDesg());
////		entity.setBuyerContact(dto.getBuyerContact());
////		entity.setBuyerEmail(dto.getBuyerEmail());
////		entity.setBuyerGstin(dto.getBuyerGstin());
////		entity.setBuyerAddress(dto.getBuyerAddress());
////
////		// FINANCIAL APPROVAL
////		entity.setIfdConcurrence(dto.getIfdConcurrence());
////		entity.setDesgAdminApproval(dto.getDesgAdminApproval());
////		entity.setDesgFinalApproval(dto.getDesgFinalApproval());
////
////		// PAYING AUTHORITY
////		entity.setPayingRole(dto.getPayingRole());
////		entity.setPayingMode(dto.getPayingMode());
////		entity.setPayingDesg(dto.getPayingDesg());
////		entity.setPayingEmail(dto.getPayingEmail());
////		entity.setPayingGstin(dto.getPayingGstin());
////		entity.setPayingAddress(dto.getPayingAddress());
////
////		// MSME/MSE DETAILS
////		entity.setMiiStatus(dto.getMiiStatus());
////		entity.setMsmeVerified(dto.getMsmeVerified());
////		entity.setMsmeRegistrationNumber(dto.getMsmeRegistrationNumber());
////		entity.setMseSocialCategory(dto.getMseSocialCategory());
////		entity.setMseGender(dto.getMseGender());
////		entity.setMseGstin(dto.getMseGstin());
////
//////        RFP BID DETAILS
////		entity.setRfpNo(dto.getRfpNo());
////		entity.setRfpDate(dto.getRfpDate());
////		entity.setRfpFileUploadPath(dto.getRfpFileUploadPath());
////
////		entity.setBidNo(dto.getBidNo());
////		entity.setBidDate(dto.getBidDate());
////		entity.setBidFileUploadPath(dto.getBidFileUploadPath());
////		
////		entity.setPoFileUploadPath(dto.getPoFileUploadPath());
////		
////		
////		System.out.println("Getting po TYPE "+dto.getPoType());
////		entity.setPoType(poType);
////
////		if (dto.getAmcDetails() != null) {
////
////			AtomicInteger sno = new AtomicInteger(1);
////			dto.getAmcDetails().forEach(p -> {
////				System.out.println("End Data: " + p.getEndDate());
////				System.out.println("Start date" + p.getStartDate());
////				System.out.println("Description " + p.getDescriptionBlock());
////				System.out.println("Quantitu " + p.getQuantity());
////			});
////
////			List<PurchaseOrderItemAmc> productList = dto.getAmcDetails().stream().map(p -> {
////				PurchaseOrderItemAmc detail = new PurchaseOrderItemAmc();
////
////				System.out.println(p);
////				detail.setSno(sno.getAndIncrement());
////				detail.setServiceStartDate(p.getStartDate());
////				detail.setServiceEndDate(p.getEndDate());
////				detail.setDescription(p.getDescriptionBlock());
////				detail.setQuantity(p.getQuantity());
////				detail.setUnitPrice(p.getCostPerEquipment());
////
////				
////				detail.setPurchaseOrder(entity); // link back to parent
//////               
////
////				return detail;
//////   			
////
////			}).toList();
////
////			entity.setAmcDetails(productList);
////		}
////
//////        &&&&&&&&&&&&&&&&&&&&
////		if (dto.getProductDetails() != null) {
////
////			AtomicInteger sno = new AtomicInteger(1);
////			dto.getProductDetails().forEach(p -> {
////				System.out.println("Product Name: " + p.getProductName());
////				System.out.println("Catalogue Status: " + p.getCatalogueStatus());
////				System.out.println("Category Name Quadrant : " + p.getCategoryNameQaudrant());
////				System.out.println("Selling As: " + p.getSellingAs());
////				System.out.println("Tax " + p.getTax());
////				System.out.println("Tax Bifurcation" + p.getTaxBifurcation());
////				System.out.println("Unit" + p.getUnit());
////
////				System.out.println("Brand: " + p.getBrand());
////				System.out.println("Brand Type: " + p.getBrandType());
////				System.out.println("Model: " + p.getModel());
////				System.out.println("HSN Code: " + p.getHsnCode());
////				System.out.println("Quantity: " + p.getQuantity());
////				System.out.println("Unit Price: " + p.getUnitPrice());
//////				System.out.println("Unit Price: " + p.getUnitprice());
////				System.out.println("Total Price: " + p.getTotalPrice());
////				System.out.println("-----");
////			});
////
////			List<PurchaseOrderItem> productList = dto.getProductDetails().stream().map(p -> {
////				PurchaseOrderItem detail = new PurchaseOrderItem();
////
////				detail.setSno(sno.getAndIncrement());
//////				detail.setProductName(p.getProductName());
//////				detail.setBrand(p.getBrand());
//////				detail.setBrandType(p.getBrandType());
//////				detail.setModel(p.getModel());
//////				detail.setHsnCode(p.getHsnCode());
////				detail.setQuantity(p.getQuantity());
////				detail.setUnitPrice(p.getUnitPrice());
//////				detail.setUnitPrice(p.getUnitprice());
////				detail.setTotalPrice(p.getTotalPrice());
////				detail.setDescription(p.getDescription());	
//////				detail.setCatalogueStatus(p.getCatalogueStatus());
//////				detail.setCategoryName(p.getCategoryNameQaudrant());
//////				detail.setSellingAs(p.getSellingAs());
//////				detail.setTaxBifurcation(p.getTaxBifurcation());
////				detail.setUnit(p.getUnit());
////				
////				
//////				shubham new code 
////				int tot_item=Integer.parseInt(p.getQuantity());
////				detail.setTotItem(tot_item);
////				detail.setAnalyseItem(0);
////				detail.setGenItem(0);
////				detail.setAnalyseItemCheck("Pending");
////				detail.setGenItemCheck("Pending");
////				
//////				shubham new code ends here
////
////				detail.setPurchaseOrder(entity); // link back to parent
//////                 detail.setPoNumber(entity); // link back to parent
////
////				return detail;
//////   			
////
////			}).toList();
////
////			entity.setProductDetails(productList);
////		}
////
//////		if (dto.getConsigneeDetails() != null &&( poType.equalsIgnoreCase("Product") || poType.equalsIgnoreCase("Product+AMC") )) {
////			if (dto.getConsigneeDetails() != null &&( poType.equalsIgnoreCase("Product")  ) )  {
////
////			dto.getConsigneeDetails().forEach(p -> {
////				System.out.println("Consignee Detail: " + p.getConsigneeDetails());
////				System.out.println("Consignee Item	: " + p.getItem());
////				System.out.println("Consignee Lot no : " + p.getLotNo());
////				System.out.println("Consignee Quanitity: " + p.getQuantity());
////				System.out.println("Consignee Start DAte" + p.getDeliveryStartDate());
////				System.out.println("Consignee End Date" + p.getDeliveryEndDate());
////
//////        	    System.out.println("Quantity: " + p.getQuantity());
////
////			});
////
////			List<PurchaseOrderItemConsignee> productList = dto.getConsigneeDetails().stream().map(p -> {
////				PurchaseOrderItemConsignee detail = new PurchaseOrderItemConsignee();
////				detail.setConsigneeDetails(p.getConsigneeDetails());
////				detail.setItem(p.getItem());
////				detail.setLotNo(p.getLotNo());
////				detail.setQuantity(p.getQuantity());
////				detail.setDeliveryStartDate(p.getDeliveryStartDate());
////				detail.setDeliveryEndDate(p.getDeliveryEndDate());
////
////				detail.setPurchaseOrder(entity); // link back to parent
//////                 detail.setPoNumber(entity); // link back to parent
////				return detail;
//////   
////
////			}).toList();
////
////			entity.setConsigneeDetails(productList);
////		}
////
////		if (dto.getConsigneeAmcDetails()!= null  &&( poType.equalsIgnoreCase("AMC") || poType.equalsIgnoreCase("Product+AMC") )) {
////
////			dto.getConsigneeAmcDetails().forEach(p -> {
////				System.out.println("Consignee Detail: " + p.getConsigneeDetails());
////				System.out.println("Consignee Service Detail	: " + p.getServiceDetails());
////				
////			});
////
////			List<PurchaseOrderAmcConsignee> productList = dto.getConsigneeAmcDetails().stream().map(p -> {
////				PurchaseOrderAmcConsignee detail = new PurchaseOrderAmcConsignee();
////				detail.setConsigneeDetails(p.getConsigneeDetails());
////				detail.setServiceDetails(p.getServiceDetails());
////				
////				detail.setPurchaseOrder(entity); // link back to parent
//////                 detail.setPoNumber(entity); // link back to parent
////				return detail;
//////   
////
////			}).toList();
////
////			entity.setConsigneeAmcDetails(productList);
////		}
////		
////		repo.save(entity);
//////		return new ApiResponsePurchaseOrder(true, "Purchase Order Saved", null);
//////		return ResponseEntity.ok(new ApiResponse());
////		
////		 return new ApiResponsePO(true, "Purchase Order saved");
////	}
////  above was orgnal save function commented on 23-08-2025
//	
//public ApiResponsePO savePurchaseOrder(PurchaseOrderDto dto, String poType) throws Exception {
//		
//	System.out.println("Save PruchaseOrder coming inside");
////	ObjectMapper mapper = new ObjectMapper();
////    String json = mapper.writerWithDefaultPrettyPrinter().writeValueAsString(dto);
////    System.out.println("DTO as JSON: " + json);
//    
//		PurchaseOrder entity = new PurchaseOrder();
//		
//
////	       
//        if (dto.getPoNumber() == null && dto.getPoNumber().trim().isEmpty()) {
//            
//                throw new DuplicateFieldException("PO Number cant be null");
//            
//        }
////	        
//	        if (repo.existsByPoNumber(dto.getPoNumber())) {
//	            throw new DuplicateFieldException("PO Number already exists");
//	        }
//
//
//	        if (dto.getBidNo() != null && !dto.getBidNo().trim().isEmpty()) {
//	            if (repo.existsByBidNo(dto.getBidNo())) {
//	                throw new DuplicateFieldException("Bid No already exists");
//	            }
//	        }
//
//	        if (dto.getPoNumber() != null && !dto.getPoNumber().trim().isEmpty()) {
//	            if (repo.existsByPoNumber(dto.getPoNumber())) {
//	                throw new DuplicateFieldException("PO Number already exists");
//	            }
//	        }
//
//	        if (dto.getRfpNo() != null && !dto.getRfpNo().trim().isEmpty()) {
//	            if (repo.existsByRfpNo(dto.getRfpNo())) {
//	                throw new DuplicateFieldException("RFP No already exists");
//	            }
//	        }
//		
//		int sno_start = 1;
//
//		// Map DTO → Entity (use ModelMapper if preferred)
//		entity.setPoNumber(dto.getPoNumber());
//		entity.setPoDate(dto.getPoDate());
//		
////        RFP BID DETAILS
//		entity.setRfpNo(dto.getRfpNo());
//		entity.setRfpDate(dto.getRfpDate());
//		entity.setRfpUploadPath(dto.getRfpFileUploadPath());
//
//		entity.setBidNo(dto.getBidNo());
//		entity.setBidDate(dto.getBidDate());
//		entity.setBidUploadPath(dto.getBidFileUploadPath());
//		
//		entity.setPoUploadPath(dto.getPoFileUploadPath());
//		entity.setPoType(poType);
//		entity.setStartDate(dto.getStartDate());
//		entity.setEndDate(dto.getEndDate());
//		entity.setServiceStartDate(dto.getServiceStartDate());
//		entity.setServiceEndDate(dto.getServiceEndDate());
//		entity.setTotal(dto.getTotal());
//		entity.setStatus("S");
//		
////		getting customer id for po-order starts here
//		if (dto.getCustomerDetails() != null) {
////        	 CustomerMasterDto customerDto = dto.getCustomerDetails();
//        	 String customerId=dto.getCustomerDetails().getCustomerID();
//        	 System.out.println("Getting Customer Id from dto customers "+customerId);
//             Optional<CustomerMaster> optionalCustomer = customerRepo.findById(customerId);
//             if (optionalCustomer.isPresent()) {
//                 CustomerMaster customer1 = optionalCustomer.get();
//                 System.out.println("Getting Customer Id "+customerId);
//                 entity.setCustomer(customer1);
//             } else {
//                 throw new RuntimeException("Customer not found with ID: " + customerId);
//             }
//        }
//          
////		saving for customer in po_order ends here
//		if (dto.getAmcDetails() != null) {
//
//			AtomicInteger sno = new AtomicInteger(1);
////			dto.getAmcDetails().forEach(p -> {
////			
////				System.out.println("Description " + p.getDescription());
////				System.out.println("Quantitu " + p.getQuantity());
////			});
//			 String lastId = purchaseOrderAmcRepository.findLastPoAmcItemId();
//			    int startId  = (lastId != null) ? Integer.parseInt(lastId.substring(2)) + 1 : 1;
//			    AtomicInteger nextId = new AtomicInteger(startId);
//			List<PoItemAmc> amcProductList = dto.getAmcDetails().stream().map(p -> {
//				PoItemAmc detail = new PoItemAmc();
//				
//				
//		     
//		         String newPOAmcItemId = "SR" + nextId.getAndIncrement();
//		         	
//			System.out.println("PO_ITEM_AMC ID:"+newPOAmcItemId);
//				detail.setSno(sno.getAndIncrement());
//				detail.setDescription(p.getDescriptionBlock());
//				detail.setQuantity(p.getQuantity());
//				detail.setUnitPrice(p.getCostPerEquipment());
//				detail.setPoItemId(newPOAmcItemId);
//				detail.setPurchaseOrder(entity); // link back to parent
//				return detail;
//   				}).toList();
//			entity.setAmcDetails(amcProductList);
//		}
//
//		if (dto.getProductDetails() != null) {
//
//			AtomicInteger sno = new AtomicInteger(1);
////			dto.getProductDetails().forEach(p -> {
////				System.out.println("Product Name: " + p.getDescription());
////				System.out.println("-----");
////			});
//			String lastId = purchaseOrderItemRepository.findLastPoItemId();
//			 int startId = (lastId != null) ? Integer.parseInt(lastId.substring(2)) + 1 : 1;
//			  AtomicInteger nextId = new AtomicInteger(startId);
//			List<PoItem> productList = dto.getProductDetails().stream().map(p -> {
//				PoItem detail = new PoItem();
//				
//				
//				
//				
//	           
//	            String newPOItemId = "PI" + nextId.getAndIncrement();
//	            System.out.println("newPOItemId"+newPOItemId);
//	            detail.setPoItemId(newPOItemId);
////				poItemId
//
//				detail.setSno(sno.getAndIncrement());
//				
//				
//				detail.setQuantity(p.getQuantity());
//				System.out.println("p.getQuantity()"+p.getQuantity());
//				
//				
//				detail.setUnitPrice(p.getUnitPrice());
//				System.out.println("p.getUnitPrice()"+p.getUnitPrice());
//				
//				detail.setTotalPrice(p.getTotalPrice());
//				System.out.println("p.getTotalPrice()"+p.getTotalPrice());
//				
//				detail.setDescription(p.getDescription());
//				System.out.println("p.getDescription()"+p.getDescription());
//				detail.setUnit(p.getUnit());
//				System.out.println("p.getUnit()"+p.getUnit());
//				
//				
////				shubham new code 
////				int tot_item=Integer.parseInt(p.getQuantity());
//				detail.setAnalyseItem(0);
//				detail.setGenItem(0);
//				detail.setAnalyseItemCheck("Pending");
//				detail.setGenItemCheck("Pending");
////				shubham new code ends here
////				System.out.println("enitity "+entity);
//				detail.setPurchaseOrder(entity); // link back to parent
//				return detail;
//
//			}).toList();
//		
//			
//			entity.setProductDetails(productList);
//		}
//	//  PO CONSIGNEE SAVE Start
//		
//				PoConsignee poConsigneeDetails =new PoConsignee(); 
//					poConsigneeDetails.setConsigneeName(dto.getPoConsignee().getConsigneeName()); 
//					
//					System.out.println("Consignee NAME DTO"+dto.getPoConsignee().getConsigneeName());
//					poConsigneeDetails.setAddress1(dto.getPoConsignee().getAddress1());
//					poConsigneeDetails.setAddress2(dto.getPoConsignee().getAddress2());
//					poConsigneeDetails.setState(dto.getPoConsignee().getState());
//					poConsigneeDetails.setDistrict(dto.getPoConsignee().getDistrict());
//					poConsigneeDetails.setEmail(dto.getPoConsignee().getEmail());
//					poConsigneeDetails.setContact(dto.getPoConsignee().getContact());
//					poConsigneeDetails.setPincode(dto.getPoConsignee().getPincode());
//					poConsigneeDetails.setConsigneePdfPath(dto.getPoConsignee().getConsigneePdfPath());
//					poConsigneeDetails.setSingleMultiple(dto.getPoConsignee().getSingleMultiple());
//					poConsigneeDetails.setPurchaseOrder(entity);
//					
//		
//			
//				 String lastId = purchaseOrderConsigneeRepository.findLastConsigneeId();
//		            int nextId = (lastId != null) ? Integer.parseInt(lastId.substring(2)) + 1 : 1;
//		            String newPOConsigneeId = "CS" + nextId;
//		          System.out.println("new Consognee id"+nextId);
//		         
//					poConsigneeDetails.setConsigneeId(newPOConsigneeId);
//					
//					entity.setPoConsignee(poConsigneeDetails);
//					
//					
//					System.out.println("dto.getPoConsignee().getConsigneeName()"+dto.getPoConsignee().getConsigneeName());
//					System.out.println("dto.getPoConsignee().getAddress1()"+dto.getPoConsignee().getAddress1());
//					System.out.println("dto.getPoConsignee().getAddress2()"+dto.getPoConsignee().getAddress2());
//					System.out.println("dto.getPoConsignee().getState()"+dto.getPoConsignee().getState());
//					System.out.println("dto.getPoConsignee().getDistrict()"+dto.getPoConsignee().getDistrict());
//					System.out.println("dto.getPoConsignee().getEmail()"+dto.getPoConsignee().getEmail());
//					System.out.println("dto.getPoConsignee().getContact()"+dto.getPoConsignee().getContact());
//					System.out.println("dto.getPoConsignee().getPincode()"+dto.getPoConsignee().getPincode());
//					System.out.println("dto.getPoConsignee().getConsigneePdfPath()"+dto.getPoConsignee().getConsigneePdfPath());
//					System.out.println("dto.getPoConsignee().getSingleMultiple()"+dto.getPoConsignee().getSingleMultiple());
//					System.out.println("poConsigneeDetails"+poConsigneeDetails);
//					System.out.println("");
//					System.out.println("");
//				//end
//		
//		repo.save(entity);
//		
//		 return new ApiResponsePO(true, "Purchase Order saved");
//	}
//	
//	
//	
//	
//	@Transactional
//public ApiResponsePO updatePurchaseOrder(PurchaseOrderDto dto, String poType) throws Exception {
//		
//		
//		try {
//			// 1. Load existing entity
//		    PurchaseOrder entity = repo.findByPoNumber(dto.getPoNumber())
//		        .orElseThrow(() -> new RuntimeException("PO Number not found"));
//
//		   
////		    if (!entity.getBidNo().equals(dto.getBidNo()) && repo.existsByBidNo(dto.getBidNo())) {
////		        throw new DuplicateFieldException("Bid No already exists");
////		    }
////		    if (dto.getBidNo() != null && !dto.getBidNo().trim().isEmpty()) {
////	            if (repo.existsByBidNo(dto.getBidNo())) {
////	                throw new DuplicateFieldException("Bid No already exists");
////	            }
////	        }
////		    if (!entity.getRfpNo().equals(dto.getRfpNo()) && repo.existsByRfpNo(dto.getRfpNo())) {
////		        throw new DuplicateFieldException("RFP No already exists");
////		    }
//		    System.out.println("entered in update service");
//		    // 3. Update all fields
//		    entity.setPoDate(dto.getPoDate());
//		    entity.setRfpNo(dto.getRfpNo());
//		    entity.setRfpDate(dto.getRfpDate());
//		    entity.setRfpUploadPath(dto.getRfpFileUploadPath());
//		    
//		    entity.setBidNo(dto.getBidNo());
//		    entity.setBidDate(dto.getBidDate());
//		    entity.setBidUploadPath(dto.getBidFileUploadPath());
//		    System.out.println("poType"+poType);
//		    entity.setPoType(poType);
//		    
//		    entity.setStartDate(dto.getStartDate());
//		    entity.setEndDate(dto.getEndDate());
//		    
//		    entity.setServiceStartDate(dto.getServiceStartDate());
//		    entity.setServiceEndDate(dto.getServiceEndDate());
//		    
//		    
//		    entity.setPoUploadPath(dto.getPoFileUploadPath());
//		    entity.setTotal(dto.getTotal());
//
//		    System.out.println(dto.getCustomer().getCustomerID());
////		    CustomerMaster c1 = customerRepo.findById(dto.getCustomer().getCustomerID());
//		    CustomerMaster c1 = customerRepo.findById(dto.getCustomer().getCustomerID())
//		            .orElseThrow(() -> new RuntimeException("Customer not found"));
//		    entity.setCustomer(c1);
//	
////		  new 
//		  if (dto.getProductDetails() != null) {
//			  try {
////		            entity.getProductDetails().clear();
//		            purchaseOrderItemRepository.deleteAll(entity.getProductDetails());
//		            purchaseOrderItemRepository.flush(); 
//		            entity.getProductDetails().clear();
//		        } catch (Exception e) {
//		            System.out.println("❌ Error clearing productDetails: " + e.getMessage());
//		            e.printStackTrace();
//		            entity.setProductDetails(new ArrayList<>()); // reset if clear fails
//		        }
//			  
//			    String lastId = purchaseOrderItemRepository.findLastPoItemId();
//			    int startId = (lastId != null) ? Integer.parseInt(lastId.substring(2)) + 1 : 1;
//			    AtomicInteger nextId = new AtomicInteger(startId);
//			    AtomicInteger sno = new AtomicInteger(1);
//
//			    List<PoItem> productList = dto.getProductDetails().stream().map(p -> {
//			        PoItem detail = new PoItem();
//			        detail.setPoItemId("PI" + nextId.getAndIncrement());
//			        detail.setSno(sno.getAndIncrement());
//			        detail.setDescription(p.getDescription());
//			        detail.setQuantity(p.getQuantity());
//			        detail.setUnitPrice(p.getUnitPrice());
//			        detail.setTotalPrice(p.getTotalPrice());
//			        detail.setUnit(p.getUnit());
//			        detail.setAnalyseItem(0);
//			        detail.setGenItem(0);
//			        detail.setAnalyseItemCheck("Pending");
//			        detail.setGenItemCheck("Pending");
//			        detail.setPurchaseOrder(entity);
//			        return detail;
//			    }).toList();
//			    
//			    entity.getProductDetails().addAll(productList);
//    
//			}
////		  new ends
//	
//		  
//		  if (dto.getAmcDetails() != null) {
//			  
//			  try {
//			        purchaseOrderAmcRepository.deleteAll(entity.getAmcDetails());
//			        purchaseOrderAmcRepository.flush();
//			        entity.getAmcDetails().clear();
//			    } catch (Exception e) {
//			        e.printStackTrace();
//			        entity.setAmcDetails(new ArrayList<>());
//			    }
//			    String lastId = purchaseOrderAmcRepository.findLastPoAmcItemId();
//			    int startId = (lastId != null) ? Integer.parseInt(lastId.substring(2)) + 1 : 1;
//			    AtomicInteger nextId = new AtomicInteger(startId);
//			    AtomicInteger sno = new AtomicInteger(1);
//
//			    List<PoItemAmc> amcList = dto.getAmcDetails().stream().map(p -> {
//			        PoItemAmc amc = new PoItemAmc();
//			        amc.setPoItemId("SR" + nextId.getAndIncrement());
//			        amc.setSno(sno.getAndIncrement());
//			        amc.setDescription(p.getDescriptionBlock());
//			        amc.setQuantity(p.getQuantity());
//			        amc.setUnitPrice(p.getCostPerEquipment());
//			        amc.setPurchaseOrder(entity);
//			        return amc;
//			    }).toList();
//
//			    if (entity.getAmcDetails() != null) {
//			        entity.getAmcDetails().clear();
//			        entity.getAmcDetails().addAll(amcList);
//			    } else {
//			        entity.setAmcDetails(amcList);
//			    }
//			}
//
//		  
//		  if (dto.getPoConsignee() != null) {
//			    String lastId = purchaseOrderConsigneeRepository.findLastConsigneeId();
//			    int nextId = (lastId != null) ? Integer.parseInt(lastId.substring(2)) + 1 : 1;
//			    String newPOConsigneeId = "CS" + nextId;
//
//			    PoConsignee poConsigneeDetails = new PoConsignee();
//			    poConsigneeDetails.setConsigneeId(newPOConsigneeId);
//			    poConsigneeDetails.setConsigneeName(dto.getPoConsignee().getConsigneeName());
//			    poConsigneeDetails.setAddress1(dto.getPoConsignee().getAddress1());
//			    poConsigneeDetails.setAddress2(dto.getPoConsignee().getAddress2());
//			    poConsigneeDetails.setState(dto.getPoConsignee().getState());
//			    poConsigneeDetails.setDistrict(dto.getPoConsignee().getDistrict());
//			    poConsigneeDetails.setEmail(dto.getPoConsignee().getEmail());
//			    poConsigneeDetails.setContact(dto.getPoConsignee().getContact());
//			    poConsigneeDetails.setPincode(dto.getPoConsignee().getPincode());
//			    poConsigneeDetails.setConsigneePdfPath(dto.getPoConsignee().getConsigneePdfPath());
//			    poConsigneeDetails.setSingleMultiple(dto.getPoConsignee().getSingleMultiple());
//			    poConsigneeDetails.setPurchaseOrder(entity);
//
////			    if (entity.getPoConsignee() != null) {
////			        // overwrite fields instead of replacing the reference
////			        PoConsignee existing = entity.getPoConsignee();
////			        existing.setConsigneeId(poConsigneeDetails.getConsigneeId());
////			        existing.setConsigneeName(poConsigneeDetails.getConsigneeName());
////			        existing.setAddress1(poConsigneeDetails.getAddress1());
////			        existing.setAddress2(poConsigneeDetails.getAddress2());
////			        existing.setState(poConsigneeDetails.getState());
////			        existing.setDistrict(poConsigneeDetails.getDistrict());
////			        existing.setEmail(poConsigneeDetails.getEmail());
////			        existing.setContact(poConsigneeDetails.getContact());
////			        existing.setPincode(poConsigneeDetails.getPincode());
////			        existing.setConsigneePdfPath(poConsigneeDetails.getConsigneePdfPath());
////			        existing.setSingleMultiple(poConsigneeDetails.getSingleMultiple());
////			        existing.setPurchaseOrder(entity);
////			    } else {
////			        entity.setPoConsignee(poConsigneeDetails);
////			    }
//			    
//			    if (entity.getPoConsignee() != null) {
//			        // just update fields, DO NOT reset consigneeId
//			        PoConsignee existing = entity.getPoConsignee();
//			        existing.setConsigneeName(dto.getPoConsignee().getConsigneeName());
//			        existing.setAddress1(dto.getPoConsignee().getAddress1());
//			        existing.setAddress2(dto.getPoConsignee().getAddress2());
//			        existing.setState(dto.getPoConsignee().getState());
//			        existing.setDistrict(dto.getPoConsignee().getDistrict());
//			        existing.setEmail(dto.getPoConsignee().getEmail());
//			        existing.setContact(dto.getPoConsignee().getContact());
//			        existing.setPincode(dto.getPoConsignee().getPincode());
//			        existing.setConsigneePdfPath(dto.getPoConsignee().getConsigneePdfPath());
//			        existing.setSingleMultiple(dto.getPoConsignee().getSingleMultiple());
//			    } else {
////			        // only assign ID for NEW consignee
////			        String lastId = purchaseOrderConsigneeRepository.findLastConsigneeId();
////			        int nextId = (lastId != null) ? Integer.parseInt(lastId.substring(3)) + 1 : 1;
////			        String newId = "CS" + nextId;
////
////			        PoConsignee poConsigneeDetails = new PoConsignee();
////			        poConsigneeDetails.setConsigneeId(newId);
////			        poConsigneeDetails.setConsigneeName(dto.getPoConsignee().getConsigneeName());
////			        // ... set rest
////			        poConsigneeDetails.setPurchaseOrder(entity);
////			        entity.setPoConsignee(poConsigneeDetails);
//			    }
//			}
//
//		  System.out.println("ProductDetails IDs: " + entity.getProductDetails().stream().map(PoItem::getPoItemId).toList());
//		  System.out.println("AMC IDs: " + entity.getAmcDetails().stream().map(PoItemAmc::getPoItemId).toList());
//		  System.out.println("Consignee ID: " + (entity.getPoConsignee() != null ? entity.getPoConsignee().getConsigneeId() : "null"));
//		  
//		  repo.save(entity);
//
//		  return new ApiResponsePO(true, "Purchase Order updated successfully");
//		} catch (Exception e) {
//			  System.out.println("❌ Exception in updatePurchaseOrder: " + e.getMessage());
//		        e.printStackTrace();
//		        throw e; 
//		}
//
//}
////    return new ApiResponsePO(true, "Purchase Order updated successfully");
////	}
//
//	
//	
//	
//	public List<String> getAllPoNumbers() {
//		return repo.findAllPoNumbers(); // Custom repository method
//	}
//
//	
//	public List<PoNumberWithTypeQuery> getAllPoNumbersWithType() {
//		return repo.findAllPoNumbersWithType(); // Custom repository method
//	}
//
//	
//
//	public List<String> getPoNumbersProduct() {
//		return repo.findPoNumbersProduct(); // Custom repository method
//	}
//	
//	
//	public List<String> getPoNumbersProductAnalysed() {
//		return repo.findPoNumbersProductAnalysed(); // Custom repository method
//	}
//	public List<String> getPoNumbersAmc() {
//		return repo.findPoNumbersAmc(); // Custom repository method
//	}
//	public PurchaseOrderDto getByPoNumber(String poNumber) {
//		PurchaseOrder entity = repo.findByPoNumber(poNumber).orElseThrow(() -> new RuntimeException("PO not found"));
//		
//		return convertToDto(entity);
//	}
//
//	public PurchaseOrderAllDto getByPoNumberNewdto(String poNumber) {
//		PurchaseOrder entity = repo.findByPoNumber(poNumber).orElseThrow(() -> new RuntimeException("PO not found"));
//		
//		return convertToDtoNew(entity);
//	}
//	private PurchaseOrderAllDto convertToDtoNew(PurchaseOrder entity) {
//		ModelMapper modelMapper = new ModelMapper();
////		return modelMapper.map(entity, PurchaseOrderAllDto.class);
//		  // ✅ map PurchaseOrder to DTO
//	    PurchaseOrderAllDto dto = modelMapper.map(entity, PurchaseOrderAllDto.class);
//		// ✅ add customer mapping
//	    if (entity.getCustomer() != null) {
//	        CustomerMasterDto customerDto = modelMapper.map(entity.getCustomer(), CustomerMasterDto.class);
//	        dto.setCustomer(customerDto);
//	    }
//
//	    // ✅ custom rename (if ModelMapper doesn't handle @JsonProperty)
//	    dto.setPoFileUploadPath(entity.getPoUploadPath());
//	    dto.setBidFileUploadPath(entity.getPoUploadPath());
//	    dto.setRfpFileUploadPath(entity.getPoUploadPath());
////	    dto.setAmcDetails(entity.getAmcDetails());
//	    
//	    List<ItemDetailAmcDto> amcDtos = entity.getAmcDetails().stream()
//	            .map(amc -> {
//	                ItemDetailAmcDto amcDto = new ItemDetailAmcDto();
////	                amcDto.setAmcItemId(amc.getPoItemId());
//	                amcDto.setSno(amc.getSno());
//	                amcDto.setDescriptionBlock(amc.getDescription());   // custom rename
//	                amcDto.setQuantity(amc.getQuantity());
//	                amcDto.setCostPerEquipment(amc.getUnitPrice());     // custom rename
//	                return amcDto;
//	            })
//	            .collect(Collectors.toList());
//
//	    dto.setAmcDetails(amcDtos);
//	    	
//	    	
//	    // If you want explicit collections mapping, you can still add:
//	    // dto.setProductDetails(entity.getProductDetails()
//	    //        .stream().map(item -> modelMapper.map(item, ItemDetailDto.class))
//	    //        .collect(Collectors.toList()));
//
//	    return dto;
//	}
//	private PurchaseOrderDto convertToDto(PurchaseOrder entity) {
//		ModelMapper modelMapper = new ModelMapper();
//		return modelMapper.map(entity, PurchaseOrderDto.class);
////		
////		 PurchaseOrderDto dto = modelMapper.map(entity, PurchaseOrderDto.class);
////
////		    dto.setProductDetails(entity.getProductDetails()
////		        .stream()
////		        .map(item -> modelMapper.map(item, ItemDetailDto.class))
////		        .collect(Collectors.toList()));
//
////		    dto.setConsigneeDetails(entity.getConsigneeDetails()
////		        .stream()
////		        .map(item -> modelMapper.map(item, ItemDetailConsigneeDto.class))
////		        .collect(Collectors.toList()));
//
//		    // same for amcDetails, fmsDetails, consigneeAmcDetails...
//
////		    return dto;
//	}
//
//	private ItemDetailDto ItemconvertToDto(PoItem entity) {
//		ModelMapper modelMapper = new ModelMapper();
//		return modelMapper.map(entity, ItemDetailDto.class);
//	}
//
////	public PurchaseOrderDto getByOrganisationMinistry(String organisationMinistry) {
////		PurchaseOrder entity = repo.findByOrgMinistry(organisationMinistry)
////				.orElseThrow(() -> new RuntimeException("Organization Ministry not found"));
////		return convertToDto(entity);
////
////		// Here you can write your logic to fetch PurchaseOrderDto based on
////		// organisationMinistry
//////        return repository.findByOrganisationMinistryContaining(organisationMinistry); // Adjust according to your repository's method
////	}
//
////    private PurchaseOrderDto convertToDto(PurchaseOrder entity) {
////        // Configure date mapping if needed
////        TypeMap<PurchaseOrder, PurchaseOrderDto> typeMap = modelMapper.getTypeMap(PurchaseOrder.class, PurchaseOrderDto.class);
////        if (typeMap == null) {
////            modelMapper.createTypeMap(PurchaseOrder.class, PurchaseOrderDto.class)
////                .addMapping(PurchaseOrder::getPoDate, PurchaseOrderDto::setPoDate);
////        }
////        
////        return modelMapper.map(entity, PurchaseOrderDto.class);
////    }
//
//	
//
//	private String toNullIfEmpty(String value) {
//		return (value == null || value.trim().isEmpty()) ? null : value.trim();
//	}
//
////	 26-08-2025 commented 12:50PM
////	public List<PurchaseOrderViewDto> searchByModel(String model) {
////		return purchaseOrderItemRepository.findByModelContaining(model);
////	}
////	 26-08-2025 commented 12:50PM
////	public List<PurchaseOrderViewDto> searchByBrand(String model) {
////		return purchaseOrderItemRepository.findByBrandContaining(model);
////	}
//
//	public List<PurchaseOrderViewDto> searchByAllFields(String model, String brand, String productName, String poNumber,
//			String fromDate, String toDate) {
//
//		System.out.println("SERVICE FROM DATE" + fromDate);
//		System.out.println("SERVICE TO DATE" + toDate);
//		return purchaseOrderItemRepository.searchByAllFields(model, brand, productName, poNumber, fromDate, toDate);
//	}
////	 26-08-2025 commented 12:50PM
//	public List<PoAnalysisFetchPoOrderDTO> searchByAllFieldsGem(String poNumber) {
//		return purchaseOrderItemRepository.searchByAllFieldsGem(poNumber);
//	}
//
////	26-08-2025 commented 12:50PM
////	public List<PurchaseOrderViewDtoSnoAmc> searchByAllFieldsGemAmc(String poNumber) {
//		public List<PoAnalysisFetchPoOrderAMCDTO> searchByAllFieldsGemAmc(String poNumber) {
//
////		System.out.println("printinh all values gem amc");
////		System.out.println(purchaseOrderAmcRepository.searchByAllFieldsGemAmc(poNumber));
////		purchaseOrderAmcRepository.searchByAllFieldsGemAmc(poNumber).forEach(System.out::println);
//		return purchaseOrderAmcRepository.searchByAllFieldsGemAmcNew(poNumber);
//	}
//	
//	
////	 26-08-2025 commented 12:50PM
////	public List<PurchaseOrderViewDto> searchByAll(String model, String brand, String productName, String fromDate,
////			String toDate) {
////		List<PurchaseOrderViewDto> allOrders = purchaseOrderItemRepository.searchByAll(model, brand, productName,
////				fromDate, toDate);
////
////		// Date format from DB poDate (e.g. '25-Apr-2024')
////		DateTimeFormatter dbFormatter = DateTimeFormatter.ofPattern("dd-MMM-yyyy", Locale.ENGLISH);
////		// Date format from frontend (e.g. '5/14/2025')
////		DateTimeFormatter inputFormatter = DateTimeFormatter.ofPattern("M/d/yyyy");
////
////		// Parse input date range
////		LocalDate from = (fromDate != null && !fromDate.isEmpty()) ? LocalDate.parse(fromDate, inputFormatter) : null;
////		LocalDate to = (toDate != null && !toDate.isEmpty()) ? LocalDate.parse(toDate, inputFormatter) : null;
////
////		return allOrders.stream()
////				.filter(po -> description == null || model.isEmpty()
////						|| po.getModel().toLowerCase().contains(model.toLowerCase()))
////				.filter(po -> brand == null || brand.isEmpty()
////						|| po.getBrand().toLowerCase().contains(brand.toLowerCase()))
////				.filter(po -> productName == null || productName.isEmpty()
////						|| po.getProductName().toLowerCase().contains(productName.toLowerCase()))
////				.filter(po -> {
////					try {
////						LocalDate poDate = LocalDate.parse(po.getPoDate(), dbFormatter);
////						boolean afterFrom = from == null || !poDate.isBefore(from);
////						boolean beforeTo = to == null || !poDate.isAfter(to);
////						return afterFrom && beforeTo;
////					} catch (Exception e) {
////						return false;
////					}
////				}).collect(Collectors.toList());
////
//////		  return purchaseOrderItemRepository.searchByAll(model,brand,productName,fromDate,toDate);
////	}
////	
//	
//	
//	
//	
//	
//	private final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MMM-yyyy", Locale.ENGLISH);
//
//	public List<PurchaseOrder> finalSearchPurchaseOrders(String poNumber, String productName, String model,
//			String brand, String description, String buyerAddress, String buyerContact, String fromDate,
//			String toDate) {
//
//		return repo.findAll((root, query, cb) -> {
//			List<Predicate> predicates = new ArrayList<>();
//
//			if (poNumber != null && !poNumber.isEmpty())
//				predicates.add(cb.like(root.get("poNumber"), "%" + poNumber + "%"));
//
//			if (buyerAddress != null && !buyerAddress.isEmpty())
//				predicates.add(cb.like(root.get("buyerAddress"), "%" + buyerAddress + "%"));
//
//			if (buyerContact != null && !buyerContact.isEmpty())
//				predicates.add(cb.like(root.get("buyerContact"), "%" + buyerContact + "%"));
//
//// Filtering based on date string comparison
//			if (fromDate != null && !fromDate.isEmpty())
//				predicates.add(cb.greaterThanOrEqualTo(root.get("poDate"), fromDate));
//
//			if (toDate != null && !toDate.isEmpty())
//				predicates.add(cb.lessThanOrEqualTo(root.get("poDate"), toDate));
//
//			if (productName != null || brand != null || model != null) {
//				Join<?, ?> itemJoin = root.join("productDetails", JoinType.LEFT);
//				if (productName != null && !productName.isEmpty())
//					predicates.add(cb.like(itemJoin.get("productName"), "%" + productName + "%"));
//				if (brand != null && !brand.isEmpty())
//					predicates.add(cb.like(itemJoin.get("brand"), "%" + brand + "%"));
//				if (model != null && !model.isEmpty())
//					predicates.add(cb.like(itemJoin.get("model"), "%" + model + "%"));
//			}
//
//			if (description != null && !description.isEmpty()) {
//				Join<?, ?> amcJoin = root.join("amcDetails", JoinType.LEFT);
//				predicates.add(cb.like(amcJoin.get("description"), "%" + description + "%"));
//			}
//
//			return cb.and(predicates.toArray(new Predicate[0]));
//
//		});
//	}
//
//	public void deleteById(String id) {
//		repo.deleteById(id);
//	}
//
////public Optional<PurchaseOrder> getById(Long id) {
////return repo.findById(id);
////}
//	
//	
//	public List<PurchaseOrderReportRow> getReportByFinancialYear(LocalDate startDate, LocalDate endDate) {
//        return repo.findReportByPoDateFYBetween(startDate, endDate);
//    }
//	
//	  public List<PurchaseOrderReportRow> searchPurchaseOrdersBefore(
//	            String poNumber, String poType, LocalDate startDate, LocalDate endDate,
//	            String customerName, String customerDepartment,
//	            String itemDescription, String amcDescription) {
//
//	        return repo.searchPurchaseOrdersNewCustomerWithItems(
//	                poNumber, poType, startDate, endDate,
//	                customerName, customerDepartment, itemDescription, amcDescription
//	        );
//	    }
//	  
//	  
//	  
//	  
//	  public List<PurchaseOrderReportRow> searchPurchaseOrders(
//	            String poNumber, String poType, LocalDate startDate, LocalDate endDate,
//	            String customerName, String customerDepartment,
//	            String itemDescription, String amcDescription) {
//
//	        Specification<PurchaseOrder> spec = (root, query, cb) -> {
//	            // Make sure duplicates are avoided
//	            query.distinct(true);
//
//	            List<Predicate> predicates = new ArrayList<>();
//
//	            if (poNumber != null && !poNumber.isBlank()) {
//	                predicates.add(cb.like(cb.lower(root.get("poNumber")), "%" + poNumber.toLowerCase() + "%"));
//	            }
//	            if (poType != null && !poType.isBlank()) {
//	                predicates.add(cb.like(cb.lower(root.get("poType")), "%" + poType.toLowerCase() + "%"));
//	            }
//	            if (startDate != null) {
//	                predicates.add(cb.greaterThanOrEqualTo(root.get("poDate"), startDate));
//	            }
//	            if (endDate != null) {
//	                predicates.add(cb.lessThanOrEqualTo(root.get("poDate"), endDate));
//	            }
//
//	            if (customerName != null && !customerName.isBlank()) {
//	                Join<PurchaseOrder, CustomerMaster> customerJoin = root.join("customer", JoinType.INNER);
//	                predicates.add(cb.like(cb.lower(customerJoin.get("customerName")), "%" + customerName.toLowerCase() + "%"));
//	            }
//	            if (customerDepartment != null && !customerDepartment.isBlank()) {
//	                Join<PurchaseOrder, CustomerMaster> customerJoin = root.join("customer", JoinType.INNER);
//	                predicates.add(cb.like(cb.lower(customerJoin.get("customerDepartment")), "%" + customerDepartment.toLowerCase() + "%"));
//	            }
//
//	            if (itemDescription != null && !itemDescription.isBlank()) {
//	                Join<PurchaseOrder, PoItem> itemJoin = root.join("productDetails", JoinType.LEFT);
//	                predicates.add(cb.like(cb.lower(itemJoin.get("description")), "%" + itemDescription.toLowerCase() + "%"));
//	            }
//	            if (amcDescription != null && !amcDescription.isBlank()) {
//	                Join<PurchaseOrder, PoItemAmc> amcJoin = root.join("amcDetails", JoinType.LEFT);
//	                predicates.add(cb.like(cb.lower(amcJoin.get("description")), "%" + amcDescription.toLowerCase() + "%"));
//	            }
//
//	            return cb.and(predicates.toArray(new Predicate[0]));
//	        };
//
//	        List<PurchaseOrder> pos = repo.findAll(spec);
//
//	        // map to DTO
//	        return pos.stream().map(po -> new PurchaseOrderReportRow(
//	                po.getPoNumber(),
//	                po.getPoDate(),
//	                po.getCustomer().getCustomerName(),
//	                po.getCustomer().getCustomerDepartment(),
//	                po.getCustomer().getCustomerType(),
//	                po.getPoType(),
//	                po.getRfpUploadPath(),
//	                po.getBidUploadPath(),
//	                po.getPoUploadPath()
//	        )).toList();
//	    }
//
//}

package com.super_admin_erp.service;

import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
//import jakarta.transaction.Transactional;
import org.springframework.transaction.annotation.Transactional;

import com.super_admin_erp.dto.ApiResponsePO;
import com.super_admin_erp.dto.CustomerMasterDto;
import com.super_admin_erp.dto.CustomerOfficeMasterDto;
import com.super_admin_erp.dto.ItemDetailAmcDto;
import com.super_admin_erp.dto.ItemDetailDto;
import com.super_admin_erp.dto.PoAnalysisFetchPoOrderAMCDTO;
import com.super_admin_erp.dto.PoAnalysisFetchPoOrderDTO;
import com.super_admin_erp.dto.PoAnalysisFetchPoOrderNewDto;
import com.super_admin_erp.dto.PoAnalysisUpdateFetchPoOrderNewDto;
import com.super_admin_erp.dto.PoJobWorkDto;
import com.super_admin_erp.dto.PurchaseOrderAllDto;
import com.super_admin_erp.dto.PurchaseOrderCombinedDTO;
import com.super_admin_erp.dto.PurchaseOrderDto;
import com.super_admin_erp.dto.PurchaseOrderReportRow;
import com.super_admin_erp.dto.PurchaseOrderViewDto;
import com.super_admin_erp.dto.UploadPdfResponse;
import com.super_admin_erp.interfaces.PoNumberWithTypeQuery;
import com.super_admin_erp.model.CustomerMaster;
import com.super_admin_erp.model.CustomerOfficeMaster;
import com.super_admin_erp.model.MergePoItem;
import com.super_admin_erp.model.MergePoItemAmc;
import com.super_admin_erp.model.MergePurchaseOrder;
import com.super_admin_erp.model.NodalAgency;
import com.super_admin_erp.model.PoItem;
import com.super_admin_erp.model.PoItemAmc;
import com.super_admin_erp.model.PoJobWork;
import com.super_admin_erp.model.PurchaseOrder;
import com.super_admin_erp.repository.AnalysisJobWorkRepository;
import com.super_admin_erp.repository.AnalysisPoAmcRepository;
import com.super_admin_erp.repository.AnalysisPoProductRepository;
import com.super_admin_erp.repository.AnalysisPoRepository;
import com.super_admin_erp.repository.CustomerMasterRepository;
import com.super_admin_erp.repository.CustomerOfficeMasterRepository;
import com.super_admin_erp.repository.MergePurchaseOrderRepository;
import com.super_admin_erp.repository.NodalAgencyRepository;
import com.super_admin_erp.repository.PoJobWorkRepository;
import com.super_admin_erp.repository.PurchaseOrderAmcRepository;
import com.super_admin_erp.repository.PurchaseOrderItemRepository;
import com.super_admin_erp.repository.PurchaseOrderRepository;

import jakarta.persistence.criteria.Join;
import jakarta.persistence.criteria.JoinType;
import jakarta.persistence.criteria.Predicate;


@Service
public class PurchaseOrderService {

	@Autowired
	private PurchaseOrderRepository repo;

	@Autowired
	private MergePurchaseOrderRepository mergePurchaseOrderRepository;

	@Autowired
	private PurchaseOrderItemRepository purchaseOrderItemRepository;

	@Autowired
	private PurchaseOrderAmcRepository purchaseOrderAmcRepository;

	@Autowired
	private CustomerMasterRepository customerRepo;

	@Autowired
	private CustomerOfficeMasterRepository customerOfficeMasterRepository;

	@Autowired
	private NodalAgencyRepository nodalAgencyRepository;

//    @Autowired
//    private PurchaseOrderRepository purchaseOrderItemrepo;

	private final ModelMapper modelMapper;

	@Autowired
	public PurchaseOrderService(ModelMapper modelMapper) {
		this.modelMapper = modelMapper;
	}

	@Autowired
//    private PdfExtractionService pdfService;
	private PdfTikaExtractService pdfService;

	public Long getNextId() {
		return repo.findMaxId() + 1;
	}

	/** Fetch and map a single PO; throws 404 if not found. */
	public PurchaseOrderDto getById(String id) {
		return repo.findById(id).map(this::toDto).orElseThrow();
	}

	public PurchaseOrderDto getbyGemPo(String gemPo) {
		return repo.findByPoNumber(gemPo).map(this::toDto).orElseThrow();
	}

	@Autowired
	private ModelMapper mapper; // or whatever you use

	private PurchaseOrderDto toDto(PurchaseOrder po) {
		return mapper.map(po, PurchaseOrderDto.class);
	}

	public UploadPdfResponse processPdf(String pdfPath, String poType) throws IOException {

    System.out.println("========== PDF PROCESS START ==========");

    // Step 1: Extract PO data from PDF
    PurchaseOrderDto dto = pdfService.extractDataFromPdf(pdfPath, poType);

    UploadPdfResponse response = new UploadPdfResponse();

    // Step 2: Extract PO Number
    String poNumber = dto.getPoNumber();

    System.out.println("🔍 Extracted PO Number RAW => [" + poNumber + "]");

    if (poNumber == null || poNumber.isEmpty()) {
        System.out.println("❌ PO Number is NULL or EMPTY");
        response.setMessage("PO Number not found in uploaded PDF");
        return response;
    }

    System.out.println("🔍 PO Length => " + poNumber.length());

    // Show hidden characters
    for (int i = 0; i < poNumber.length(); i++) {
        System.out.println("Char[" + i + "] => '" + poNumber.charAt(i) + "' (ASCII " + (int) poNumber.charAt(i) + ")");
    }

    // Step 3: DB existence check (TRIM ONLY FOR CHECK)
    String poNumberForCheck = poNumber.trim();

    System.out.println("🔍 PO used for DB check => [" + poNumberForCheck + "]");
    System.out.println("🔍 Trimmed PO Length => " + poNumberForCheck.length());

    boolean poExists = repo.existsByPoNumber(poNumberForCheck);

    System.out.println("🔍 PO Exists in DB => " + poExists);

    if (poExists) {
        System.out.println("🚨 DUPLICATE PO FOUND IN DB");
        response.setMessage("Purchase Order already exists");
        response.setGemFile(true);
        response.setData(null);
        return response;
    }

    // Step 4: GEM validation (case-safe)
    boolean isGem = poNumberForCheck.toUpperCase().contains("GEM");

    System.out.println("🔍 Is GEM PO => " + isGem);

    response.setGemFile(isGem);
    response.setMessage(isGem ? "GEM File Processed" : null);
    response.setData(isGem ? dto : null);

    System.out.println("========== PDF PROCESS END ==========");

    return response;
}


//	public ResponseEntity<String> savePurchaseOrder(PurchaseOrderDto dto, String poType) throws Exception {
//	public ApiResponsePO savePurchaseOrder(PurchaseOrderDto dto, String poType) throws Exception {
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
////	        if (repo.existsByRfpNo(dto.getRfpNo())) {
////	            throw new DuplicateFieldException("RFP No already exists");
////	        }
//	       
//	        
//	        if (dto.getBidNumber() != null && !dto.getBidNumber().trim().isEmpty()) {
//	            if (repo.existsByBidNumber(dto.getBidNumber())) {
//	                throw new DuplicateFieldException("Bid Number already exists");
//	            }
//	        }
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
//		// ... (set all fields)
//		entity.setPoDate(dto.getPoDate());
//		entity.setBidNumber(dto.getBidNumber());
//
//		// GEM DETAILS
//		entity.setOrganisationType(dto.getOrganisationType());
//		entity.setOrganisationMinistry(dto.getOrganisationMinistry());
//		entity.setOrganisationDepartment(dto.getOrganisationDepartment());
//		entity.setOrganisationName(dto.getOrganisationName());
//
//		// BUYER DETAILS
//		entity.setBuyerDesg(dto.getBuyerDesg());
//		entity.setBuyerContact(dto.getBuyerContact());
//		entity.setBuyerEmail(dto.getBuyerEmail());
//		entity.setBuyerGstin(dto.getBuyerGstin());
//		entity.setBuyerAddress(dto.getBuyerAddress());
//
//		// FINANCIAL APPROVAL
//		entity.setIfdConcurrence(dto.getIfdConcurrence());
//		entity.setDesgAdminApproval(dto.getDesgAdminApproval());
//		entity.setDesgFinalApproval(dto.getDesgFinalApproval());
//
//		// PAYING AUTHORITY
//		entity.setPayingRole(dto.getPayingRole());
//		entity.setPayingMode(dto.getPayingMode());
//		entity.setPayingDesg(dto.getPayingDesg());
//		entity.setPayingEmail(dto.getPayingEmail());
//		entity.setPayingGstin(dto.getPayingGstin());
//		entity.setPayingAddress(dto.getPayingAddress());
//
//		// MSME/MSE DETAILS
//		entity.setMiiStatus(dto.getMiiStatus());
//		entity.setMsmeVerified(dto.getMsmeVerified());
//		entity.setMsmeRegistrationNumber(dto.getMsmeRegistrationNumber());
//		entity.setMseSocialCategory(dto.getMseSocialCategory());
//		entity.setMseGender(dto.getMseGender());
//		entity.setMseGstin(dto.getMseGstin());
//
////        RFP BID DETAILS
//		entity.setRfpNo(dto.getRfpNo());
//		entity.setRfpDate(dto.getRfpDate());
//		entity.setRfpFileUploadPath(dto.getRfpFileUploadPath());
//
//		entity.setBidNo(dto.getBidNo());
//		entity.setBidDate(dto.getBidDate());
//		entity.setBidFileUploadPath(dto.getBidFileUploadPath());
//		
//		entity.setPoFileUploadPath(dto.getPoFileUploadPath());
//		
//		
//		System.out.println("Getting po TYPE "+dto.getPoType());
//		entity.setPoType(poType);
//
//		if (dto.getAmcDetails() != null) {
//
//			AtomicInteger sno = new AtomicInteger(1);
//			dto.getAmcDetails().forEach(p -> {
//				System.out.println("End Data: " + p.getEndDate());
//				System.out.println("Start date" + p.getStartDate());
//				System.out.println("Description " + p.getDescriptionBlock());
//				System.out.println("Quantitu " + p.getQuantity());
//			});
//
//			List<PurchaseOrderItemAmc> productList = dto.getAmcDetails().stream().map(p -> {
//				PurchaseOrderItemAmc detail = new PurchaseOrderItemAmc();
//
//				System.out.println(p);
//				detail.setSno(sno.getAndIncrement());
//				detail.setServiceStartDate(p.getStartDate());
//				detail.setServiceEndDate(p.getEndDate());
//				detail.setDescription(p.getDescriptionBlock());
//				detail.setQuantity(p.getQuantity());
//				detail.setUnitPrice(p.getCostPerEquipment());
//
//				
//				detail.setPurchaseOrder(entity); // link back to parent
////               
//
//				return detail;
////   			
//
//			}).toList();
//
//			entity.setAmcDetails(productList);
//		}
//
////        &&&&&&&&&&&&&&&&&&&&
//		if (dto.getProductDetails() != null) {
//
//			AtomicInteger sno = new AtomicInteger(1);
//			dto.getProductDetails().forEach(p -> {
//				System.out.println("Product Name: " + p.getProductName());
//				System.out.println("Catalogue Status: " + p.getCatalogueStatus());
//				System.out.println("Category Name Quadrant : " + p.getCategoryNameQaudrant());
//				System.out.println("Selling As: " + p.getSellingAs());
//				System.out.println("Tax " + p.getTax());
//				System.out.println("Tax Bifurcation" + p.getTaxBifurcation());
//				System.out.println("Unit" + p.getUnit());
//
//				System.out.println("Brand: " + p.getBrand());
//				System.out.println("Brand Type: " + p.getBrandType());
//				System.out.println("Model: " + p.getModel());
//				System.out.println("HSN Code: " + p.getHsnCode());
//				System.out.println("Quantity: " + p.getQuantity());
//				System.out.println("Unit Price: " + p.getUnitPrice());
////				System.out.println("Unit Price: " + p.getUnitprice());
//				System.out.println("Total Price: " + p.getTotalPrice());
//				System.out.println("-----");
//			});
//
//			List<PurchaseOrderItem> productList = dto.getProductDetails().stream().map(p -> {
//				PurchaseOrderItem detail = new PurchaseOrderItem();
//
//				detail.setSno(sno.getAndIncrement());
////				detail.setProductName(p.getProductName());
////				detail.setBrand(p.getBrand());
////				detail.setBrandType(p.getBrandType());
////				detail.setModel(p.getModel());
////				detail.setHsnCode(p.getHsnCode());
//				detail.setQuantity(p.getQuantity());
//				detail.setUnitPrice(p.getUnitPrice());
////				detail.setUnitPrice(p.getUnitprice());
//				detail.setTotalPrice(p.getTotalPrice());
//				detail.setDescription(p.getDescription());	
////				detail.setCatalogueStatus(p.getCatalogueStatus());
////				detail.setCategoryName(p.getCategoryNameQaudrant());
////				detail.setSellingAs(p.getSellingAs());
////				detail.setTaxBifurcation(p.getTaxBifurcation());
//				detail.setUnit(p.getUnit());
//				
//				
////				shubham new code 
//				int tot_item=Integer.parseInt(p.getQuantity());
//				detail.setTotItem(tot_item);
//				detail.setAnalyseItem(0);
//				detail.setGenItem(0);
//				detail.setAnalyseItemCheck("Pending");
//				detail.setGenItemCheck("Pending");
//				
////				shubham new code ends here
//
//				detail.setPurchaseOrder(entity); // link back to parent
////                 detail.setPoNumber(entity); // link back to parent
//
//				return detail;
////   			
//
//			}).toList();
//
//			entity.setProductDetails(productList);
//		}
//
////		if (dto.getConsigneeDetails() != null &&( poType.equalsIgnoreCase("Product") || poType.equalsIgnoreCase("Product+AMC") )) {
//			if (dto.getConsigneeDetails() != null &&( poType.equalsIgnoreCase("Product")  ) )  {
//
//			dto.getConsigneeDetails().forEach(p -> {
//				System.out.println("Consignee Detail: " + p.getConsigneeDetails());
//				System.out.println("Consignee Item	: " + p.getItem());
//				System.out.println("Consignee Lot no : " + p.getLotNo());
//				System.out.println("Consignee Quanitity: " + p.getQuantity());
//				System.out.println("Consignee Start DAte" + p.getDeliveryStartDate());
//				System.out.println("Consignee End Date" + p.getDeliveryEndDate());
//
////        	    System.out.println("Quantity: " + p.getQuantity());
//
//			});
//
//			List<PurchaseOrderItemConsignee> productList = dto.getConsigneeDetails().stream().map(p -> {
//				PurchaseOrderItemConsignee detail = new PurchaseOrderItemConsignee();
//				detail.setConsigneeDetails(p.getConsigneeDetails());
//				detail.setItem(p.getItem());
//				detail.setLotNo(p.getLotNo());
//				detail.setQuantity(p.getQuantity());
//				detail.setDeliveryStartDate(p.getDeliveryStartDate());
//				detail.setDeliveryEndDate(p.getDeliveryEndDate());
//
//				detail.setPurchaseOrder(entity); // link back to parent
////                 detail.setPoNumber(entity); // link back to parent
//				return detail;
////   
//
//			}).toList();
//
//			entity.setConsigneeDetails(productList);
//		}
//
//		if (dto.getConsigneeAmcDetails()!= null  &&( poType.equalsIgnoreCase("AMC") || poType.equalsIgnoreCase("Product+AMC") )) {
//
//			dto.getConsigneeAmcDetails().forEach(p -> {
//				System.out.println("Consignee Detail: " + p.getConsigneeDetails());
//				System.out.println("Consignee Service Detail	: " + p.getServiceDetails());
//				
//			});
//
//			List<PurchaseOrderAmcConsignee> productList = dto.getConsigneeAmcDetails().stream().map(p -> {
//				PurchaseOrderAmcConsignee detail = new PurchaseOrderAmcConsignee();
//				detail.setConsigneeDetails(p.getConsigneeDetails());
//				detail.setServiceDetails(p.getServiceDetails());
//				
//				detail.setPurchaseOrder(entity); // link back to parent
////                 detail.setPoNumber(entity); // link back to parent
//				return detail;
////   
//
//			}).toList();
//
//			entity.setConsigneeAmcDetails(productList);
//		}
//		
//		repo.save(entity);
////		return new ApiResponsePurchaseOrder(true, "Purchase Order Saved", null);
////		return ResponseEntity.ok(new ApiResponse());
//		
//		 return new ApiResponsePO(true, "Purchase Order saved");
//	}
//  above was orgnal save function commented on 23-08-2025

	@Autowired
	private PoJobWorkRepository poJobWorkRepository;

	@Transactional(rollbackFor = Exception.class)
public ApiResponsePO savePurchaseOrder(PurchaseOrderDto dto, String poType) {

    System.out.println("✅ Entered savePurchaseOrder");

    
    boolean hasProducts = dto.getProductDetails() != null && !dto.getProductDetails().isEmpty();
    boolean hasAmc = dto.getAmcDetails() != null && !dto.getAmcDetails().isEmpty();
    boolean hasJobWork = dto.getJobWorkDetails() != null && !dto.getJobWorkDetails().isEmpty();

    if ("Project".equalsIgnoreCase(poType)) {

        // ✅ Project: allow any combination except all empty
        if (!hasProducts && !hasAmc && !hasJobWork) {
            throw new RuntimeException("For Project PO, at least one of Product, AMC, or Job Work is required");
        }

    } else if ("Product".equalsIgnoreCase(poType)) {

        if (!hasProducts) {
            throw new RuntimeException("At least one product item is required");
        }

    } else if ("AMC".equalsIgnoreCase(poType)) {

        if (!hasAmc) {
            throw new RuntimeException("At least one AMC item is required");
        }

    } else {
        throw new RuntimeException("Invalid PO Type: " + poType);
    }

    // -------------------------------
    // 1️⃣ Basic validations
    // -------------------------------
    if (dto.getPoNumber() == null || dto.getPoNumber().trim().isEmpty()) {
        throw new RuntimeException("PO Number cannot be null or empty");
    }

    if (repo.existsByPoNumber(dto.getPoNumber())) {
        throw new RuntimeException("PO Number already exists");
    }

//    if (dto.getProductDetails() == null || dto.getProductDetails().isEmpty()) {
//        throw new RuntimeException("At least one product item is required");
//    }

    // -------------------------------
    // 2️⃣ Create PO entity
    // -------------------------------
    PurchaseOrder entity = new PurchaseOrder();

    entity.setPoNumber(dto.getPoNumber());
    entity.setPoDate(dto.getPoDate());
    entity.setPoType(poType);
    entity.setAllowChanges("no");
    entity.setStatus("S");

    entity.setRfpNo(dto.getRfpNo());
    entity.setRfpDate(dto.getRfpDate());
    entity.setRfpUploadPath(dto.getRfpFileUploadPath());

    entity.setBidNo(dto.getBidNo());
    entity.setBidDate(dto.getBidDate());
    entity.setBidUploadPath(dto.getBidFileUploadPath());

    entity.setTaxType(dto.getTaxType());
    entity.setTaxPer(Integer.parseInt(dto.getTaxPer()));
    entity.setTaxValue(Double.parseDouble(dto.getTaxValue()));
    entity.setTotAmtWithTax(Double.parseDouble(dto.getTotAmtWithTax()));

    entity.setStartDate(dto.getStartDate());
    entity.setEndDate(dto.getEndDate());
    entity.setServiceStartDate(dto.getServiceStartDate());
    entity.setServiceEndDate(dto.getServiceEndDate());

    entity.setPoUploadPath(dto.getPoFileUploadPath());
    entity.setTotal(dto.getTotal());
    entity.setConsigneePdfPath(dto.getConsigneePdfPath());
    entity.setSingleMultiple(dto.getSingleMultiple());

    // -------------------------------
    // 3️⃣ Customer mapping
    // -------------------------------
    CustomerMaster customer = customerRepo
            .findById(dto.getCustomerDetails().getCustomerID())
            .orElseThrow(() -> new RuntimeException("Customer not found"));

    entity.setCustomer(customer);

    if (dto.getCustomerOfficeId() != null) {
        CustomerOfficeMaster office =
                customerOfficeMasterRepository.findById(dto.getCustomerOfficeId()).orElse(null);
        entity.setCustomerOfficeId(office);
    }

    if (dto.getNodalId() != null && !dto.getNodalId().isBlank()) {
        NodalAgency nodal =
                nodalAgencyRepository.findById(dto.getNodalId()).orElse(null);
        entity.setNodalId(nodal);
    }

 // ============================================================
 // 4️⃣ PRODUCT ITEMS (only if present)
 // ============================================================
 if (hasProducts) {

     AtomicInteger snoCounter = new AtomicInteger(1);

     // ✅ Get GLOBAL last Product Item Id like PO25
     String lastPoItemId = purchaseOrderItemRepository.findLastPoItemIdGlobal();
     int startId = 1;

     if (lastPoItemId != null && lastPoItemId.matches("PO\\d+")) {
         startId = Integer.parseInt(lastPoItemId.substring(2)) + 1;
     }

     AtomicInteger nextPoItemId = new AtomicInteger(startId);

     List<PoItem> productItems = dto.getProductDetails().stream().map(p -> {

         PoItem item = new PoItem();

         // ✅ Always unique globally
         item.setPoItemId("PO" + nextPoItemId.getAndIncrement());

         item.setSno(snoCounter.getAndIncrement());
         item.setDescription(p.getDescription());
         item.setQuantity(p.getQuantity());
         item.setUnit(p.getUnit());
         item.setUnitPrice(p.getUnitPrice());
         item.setTotalPrice(p.getTotalPrice());

         item.setAnalyseItem(0);
         item.setGenItem(0);
         item.setAnalyseItemCheck("Pending");
         item.setGenItemCheck("Pending");

         item.setPurchaseOrder(entity);
         return item;

     }).toList();

     entity.setProductDetails(productItems);
 }


    // ============================================================
    // 5️⃣ AMC ITEMS (if any)
    // ============================================================
    if (dto.getAmcDetails() != null && !dto.getAmcDetails().isEmpty()) {

        AtomicInteger sno = new AtomicInteger(1);
        AtomicInteger amcId = new AtomicInteger(1);

        List<PoItemAmc> amcItems = dto.getAmcDetails().stream().map(p -> {

            PoItemAmc amc = new PoItemAmc();
            amc.setPoItemId(dto.getPoNumber() + "-" + amcId.getAndIncrement());
            amc.setSno(sno.getAndIncrement());
            amc.setDescription(p.getDescriptionBlock());
            amc.setQuantity(p.getQuantity());
            amc.setUnitPrice(p.getCostPerEquipment());
            amc.setPurchaseOrder(entity);

            return amc;

        }).toList();

        entity.setAmcDetails(amcItems);
    }

 // ============================================================
 // 6️⃣ JOB WORK (Project only)
 // ============================================================
 if ("Project".equalsIgnoreCase(poType)
         && dto.getJobWorkDetails() != null
         && !dto.getJobWorkDetails().isEmpty()) {

     AtomicInteger sno = new AtomicInteger(1);

     // ✅ Generate next JobWork ID safely from DB
     String lastJobId = poJobWorkRepository.findLastPoJobWorkId(); // ex: PJ12
     int startJobId = 1;

     if (lastJobId != null && lastJobId.startsWith("PJ")) {
         startJobId = Integer.parseInt(lastJobId.substring(2)) + 1;
     }

     AtomicInteger nextJobId = new AtomicInteger(startJobId);

     List<PoJobWork> jobWorks = dto.getJobWorkDetails().stream().map(j -> {

         PoJobWork jw = new PoJobWork();
         jw.setPoJobWorkId("PJ" + nextJobId.getAndIncrement());
         jw.setSno(sno.getAndIncrement());
         jw.setDescription(j.getDescription());
         jw.setTentativeDate(j.getTentativeDate());
         jw.setUnitPrice(j.getUnitPrice());

         jw.setPurchaseOrder(entity); // ✅ link PO
         return jw;

     }).toList();

     entity.setJobWorkDetails(jobWorks);
 }

    // -------------------------------
    // 7️⃣ Final save
    // -------------------------------
    repo.save(entity);

    return new ApiResponsePO(true, "Purchase Order saved successfully");
}

//public ApiResponsePO savePurchaseOrderCombined(PurchaseOrderCombinedDTO dto) throws Exception {
//	
//	System.out.println("Save PruchaseOrder coming inside");
//		MergePurchaseOrder entity = new MergePurchaseOrder();
//		entity.setPoNumber(dto.getPoNumber());
//
//		if (dto.getItemsAmc() != null) {
//   
//			List<MergePoItemAmc> amcProductList = dto.getItemsAmc().stream().map(p -> {
//				MergePoItemAmc detail = new MergePoItemAmc();
//			
//				detail.setSno(p.getSno());
//				detail.setCombinedSno(p.getCombinedSno());
//				detail.setDescription(p.getDescription());
//				detail.setQuantity(p.getQuantity());
//				detail.setUnitPrice(p.getUnitPrice());
//				detail.setPoItemId(p.getPoItemId());
//				detail.setCombinedPoItemId(p.getCombinedPoItemId());
//				
//				detail.setMergePurchaseOrder(entity); // link back to parent
//				return detail;
//   				}).toList();
//			entity.setMergeAmcDetails(amcProductList);
//		}
//
//		if (dto.getItems()!= null) {
//			List<MergePoItem> productList = dto.getItems().stream().map(p -> {
//				MergePoItem detail = new MergePoItem();
//				
//				detail.setSno(p.getSno());
//				detail.setCombinedSno(p.getCombinedSno());
//				
//				detail.setQuantity(p.getQuantity());
//				
//				detail.setUnitPrice(p.getUnitPrice());
//				
//				detail.setTotalPrice(p.getTotalPrice());
//				
//				detail.setDescription(p.getDescription());
//				
//				detail.setUnit(p.getUnit());
//				
//				detail.setPoItemId(p.getPoItemId());
//				detail.setCombinedPoItemId(p.getCombinedPoItemId());
//				detail.setMergePurchaseOrder(entity); // link back to parent
//				return detail;
//
//			}).toList();
//		
//			
//			entity.setMergeProductDetails(productList);
//		}
//		
//		mergePurchaseOrderRepository.save(entity);
//		
//		 return new ApiResponsePO(true, "Purchase Order saved");
//	}

	@Transactional
	public ApiResponsePO savePurchaseOrderCombined(PurchaseOrderCombinedDTO dto) throws Exception {
		System.out.println("✅ Save Purchase Order Combined - Entered");

		// Create or reuse parent PO
		MergePurchaseOrder entity = new MergePurchaseOrder();
		entity.setPoNumber(dto.getPoNumber());

		// 🟣 Save AMC items (if present)
		if (dto.getItemsAmc() != null && !dto.getItemsAmc().isEmpty()) {
			List<MergePoItemAmc> amcItems = dto.getItemsAmc().stream().map(amc -> {
				MergePoItemAmc detail = new MergePoItemAmc();

				// ID auto-generated (no need to set)
				detail.setPoItemId(amc.getPoItemId());
//				detail.setCombinedPoItemId(amc.getCombinedPoItemId());
				detail.setSno(amc.getSno());
//				detail.setCombinedSno(amc.getCombinedSno());
				if(amc.getCombinedPoItemId() != null) {
					detail.setCombinedPoItemId(amc.getCombinedPoItemId());
					detail.setCombinedSno(amc.getCombinedSno());
					}
					else {
						detail.setCombinedPoItemId(amc.getPoItemId());
						detail.setCombinedSno(String.valueOf(amc.getSno()));
					}
				detail.setDescription(amc.getDescription());
				detail.setQuantity(amc.getQuantity());
				detail.setUnitPrice(amc.getUnitPrice());

				// link parent
				detail.setMergePurchaseOrder(entity);
				return detail;
			}).toList();

			entity.setMergeAmcDetails(amcItems);
		}

		// 🔵 Save Product items (if present)
		if (dto.getItems() != null && !dto.getItems().isEmpty()) {
			List<MergePoItem> productItems = dto.getItems().stream().map(item -> {
				MergePoItem detail = new MergePoItem();

				// ID auto-generated (skip manually setting ID)
				detail.setPoItemId(item.getPoItemId());
				
				detail.setSno(item.getSno());
				System.out.println(item);
				if(item.getCombinedPoItemId() != null) {
				detail.setCombinedPoItemId(item.getCombinedPoItemId());
				detail.setCombinedSno(item.getCombinedSno());
				}
				else {
					detail.setCombinedPoItemId(item.getPoItemId());
					detail.setCombinedSno(String.valueOf(item.getSno()));
				}

				detail.setUnitPrice(item.getUnitPrice());
				detail.setQuantity(item.getQuantity());
				detail.setTotalPrice(item.getTotalPrice());
				detail.setDescription(item.getDescription());

				detail.setMergePurchaseOrder(entity);
				return detail;
			}).toList();

			entity.setMergeProductDetails(productItems);
		}

		mergePurchaseOrderRepository.save(entity);

		return new ApiResponsePO(true, "✅ Purchase Order (Combined) saved successfully");
	}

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
//		    entity.setAllowChanges("no");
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
//		    System.out.println(dto.getCustomerDetails().getCustomerID());
////		    CustomerMaster c1 = customerRepo.findById(dto.getCustomer().getCustomerID());
////		    CustomerMaster c1 = customerRepo.findById(dto.getCustomer().getCustomerID())
//		    		CustomerMaster c1 = customerRepo.findById(dto.getCustomerDetails().getCustomerID())
//		            .orElseThrow(() -> new RuntimeException("Customer not found"));
//		    entity.setCustomer(c1);
//		    
//		    if(dto.getCustomerOfficeId()!=null)
//			{
//				CustomerOfficeMaster coM = customerOfficeMasterRepository.findById(dto.getCustomerOfficeId()).orElse(null);
//	            if (coM!= null) {
//	               
//	            entity.setCustomerOfficeId(coM);
//	            }
//	            else {
//					entity.setCustomerOfficeId(null);
//				}
//
//			}
//		    
//		    
//
//			if(dto.getCustomerOfficeId()!=null)
//			{
//				CustomerOfficeMaster coM = customerOfficeMasterRepository.findById(dto.getCustomerOfficeId()).orElse(null);
//	            if (coM != null) {
//	              
//	            entity.setCustomerOfficeId(coM);
//	            }
//	           
//
//			}
//			 else {
//					entity.setCustomerOfficeId(null);
//				}
//			
//			if(dto.getNodalId()!=null)
//			{
//				NodalAgency nodalAgenc = nodalAgencyRepository.findById(dto.getNodalId()).orElse(null);
//	            if (nodalAgenc != null) {
//	            	
//	            entity.setNodalId(nodalAgenc);
//	            }
//	           
//
//			}
//			 else {
//					entity.setNodalId(null);
//				}
//			
//		    if(dto.getNodalId()!=null)
//			{
//				NodalAgency nodalAgenc = null;
////	            if (nodalAgenc.getNodalId() != null) {
////	            	nodalAgenc = nodalAgencyRepository.findById(dto.getNodalId()).orElse(null);
////	            entity.setNodalId(nodalAgenc);
////	            }
////	            else {
////					entity.setNodalId(null);
////				}
//				entity.setNodalId(null);
//
//			}
//			entity.setConsigneePdfPath(dto.getConsigneePdfPath());
//			entity.setSingleMultiple(dto.getSingleMultiple());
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
////			    String lastId = purchaseOrderAmcRepository.findLastPoAmcItemId();
////			    int startId = (lastId != null) ? Integer.parseInt(lastId.substring(2)) + 1 : 1;
////			    AtomicInteger nextId = new AtomicInteger(startId);
//			    AtomicInteger sno = new AtomicInteger(1);
//
////			    Ashok Changes
//				int startIdnew=1;
//				 AtomicInteger newNextId = new AtomicInteger(startIdnew);
//		     
//			    
//			    
//			    List<PoItemAmc> amcList = dto.getAmcDetails().stream().map(p -> {
//			        PoItemAmc amc = new PoItemAmc();
////			        String newPOAmcItemId = dto.getPoNumber() + newNextId.getAndIncrement();
////			        amc.setPoItemId("SR" + nextId.getAndIncrement());
//			        amc.setPoItemId(dto.getPoNumber() + newNextId.getAndIncrement());
//			        
//			        
//			        
//			        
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
////		  if (dto.getPoConsignee() != null) {
////			    String lastId = purchaseOrderConsigneeRepository.findLastConsigneeId();
////			    int nextId = (lastId != null) ? Integer.parseInt(lastId.substring(2)) + 1 : 1;
////			    String newPOConsigneeId = "CS" + nextId;
////
////			    PoConsignee poConsigneeDetails = new PoConsignee();
////			    poConsigneeDetails.setConsigneeId(newPOConsigneeId);
////			    poConsigneeDetails.setConsigneeName(dto.getPoConsignee().getConsigneeName());
////			    poConsigneeDetails.setAddress1(dto.getPoConsignee().getAddress1());
////			    poConsigneeDetails.setAddress2(dto.getPoConsignee().getAddress2());
////			    poConsigneeDetails.setState(dto.getPoConsignee().getState());
////			    poConsigneeDetails.setDistrict(dto.getPoConsignee().getDistrict());
////			    poConsigneeDetails.setEmail(dto.getPoConsignee().getEmail());
////			    poConsigneeDetails.setContact(dto.getPoConsignee().getContact());
////			    poConsigneeDetails.setPincode(dto.getPoConsignee().getPincode());
////			    poConsigneeDetails.setConsigneePdfPath(dto.getPoConsignee().getConsigneePdfPath());
////			    poConsigneeDetails.setSingleMultiple(dto.getPoConsignee().getSingleMultiple());
////			    poConsigneeDetails.setPurchaseOrder(entity);
////
////			    
////			    if (entity.getPoConsignee() != null) {
////			        // just update fields, DO NOT reset consigneeId
////			        PoConsignee existing = entity.getPoConsignee();
////			        existing.setConsigneeName(dto.getPoConsignee().getConsigneeName());
////			        existing.setAddress1(dto.getPoConsignee().getAddress1());
////			        existing.setAddress2(dto.getPoConsignee().getAddress2());
////			        existing.setState(dto.getPoConsignee().getState());
////			        existing.setDistrict(dto.getPoConsignee().getDistrict());
////			        existing.setEmail(dto.getPoConsignee().getEmail());
////			        existing.setContact(dto.getPoConsignee().getContact());
////			        existing.setPincode(dto.getPoConsignee().getPincode());
////			        existing.setConsigneePdfPath(dto.getPoConsignee().getConsigneePdfPath());
////			        existing.setSingleMultiple(dto.getPoConsignee().getSingleMultiple());
////			    } 
////			}
//
//		  System.out.println("ProductDetails IDs: " + entity.getProductDetails().stream().map(PoItem::getPoItemId).toList());
//		  System.out.println("AMC IDs: " + entity.getAmcDetails().stream().map(PoItemAmc::getPoItemId).toList());
////		  System.out.println("Consignee ID: " + (entity.getPoConsignee() != null ? entity.getPoConsignee().getConsigneeId() : "null"));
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
	
	
	@Autowired
	private AnalysisPoAmcRepository AnalysisPoAmcRepository;

	@Transactional(rollbackFor = Exception.class)
public ApiResponsePO updatePurchaseOrder(PurchaseOrderDto dto, String poType) {

    // -------------------------------
    // 1️⃣ Load existing PO
    // -------------------------------
    PurchaseOrder entity = repo.findByPoNumber(dto.getPoNumber())
            .orElseThrow(() -> new RuntimeException("PO Number not found: " + dto.getPoNumber()));

    System.out.println("✅ Entered updatePurchaseOrder for PO: " + dto.getPoNumber());

    // -------------------------------
    // 2️⃣ Update PO basic fields
    // -------------------------------
    entity.setPoDate(dto.getPoDate());
    entity.setRfpNo(dto.getRfpNo());
    entity.setRfpDate(dto.getRfpDate());
    entity.setRfpUploadPath(dto.getRfpFileUploadPath());

    entity.setBidNo(dto.getBidNo());
    entity.setBidDate(dto.getBidDate());
    entity.setBidUploadPath(dto.getBidFileUploadPath());

    entity.setPoType(poType);
    entity.setAllowChanges("no");

    entity.setStartDate(dto.getStartDate());
    entity.setEndDate(dto.getEndDate());
    entity.setServiceStartDate(dto.getServiceStartDate());
    entity.setServiceEndDate(dto.getServiceEndDate());

    entity.setPoUploadPath(dto.getPoFileUploadPath());
    entity.setTotal(dto.getTotal());
    entity.setConsigneePdfPath(dto.getConsigneePdfPath());
    entity.setSingleMultiple(dto.getSingleMultiple());
 // ✅ TAX FIELDS UPDATE
    entity.setTaxType(dto.getTaxType());

    if (dto.getTaxPer() != null) {
        entity.setTaxPer(Integer.parseInt(dto.getTaxPer().toString()));
    }

    if (dto.getTaxValue() != null) {
        entity.setTaxValue(Double.parseDouble(dto.getTaxValue().toString()));
    }

    if (dto.getTotAmtWithTax() != null) {
        entity.setTotAmtWithTax(Double.parseDouble(dto.getTotAmtWithTax().toString()));
    }


    // -------------------------------
    // 3️⃣ Customer & Office
    // -------------------------------
    CustomerMaster customer = customerRepo.findById(dto.getCustomerDetails().getCustomerID())
            .orElseThrow(() -> new RuntimeException("Customer not found"));
    entity.setCustomer(customer);

    if (dto.getCustomerOfficeId() != null) {
        CustomerOfficeMaster office =
                customerOfficeMasterRepository.findById(dto.getCustomerOfficeId()).orElse(null);
        entity.setCustomerOfficeId(office);
    } else {
        entity.setCustomerOfficeId(null);
    }

    if (dto.getNodalId() != null && !dto.getNodalId().isBlank()) {
        NodalAgency nodal =
                nodalAgencyRepository.findById(dto.getNodalId()).orElse(null);
        entity.setNodalId(nodal);
    } else {
        entity.setNodalId(null);
    }
 // ============================================================
 // 4️⃣ PRODUCT DETAILS (SAFE UPDATE / INSERT ONLY)
 // ============================================================
 boolean hasProducts = dto.getProductDetails() != null && !dto.getProductDetails().isEmpty();
 boolean hasAmc = dto.getAmcDetails() != null && !dto.getAmcDetails().isEmpty();
 boolean hasJobWork = dto.getJobWorkDetails() != null && !dto.getJobWorkDetails().isEmpty();

 // ✅ Correct validation by PO type
 if ("Project".equalsIgnoreCase(poType)) {

     if (!hasProducts && !hasAmc && !hasJobWork) {
         throw new RuntimeException(
                 "At least one of Product, AMC, or Job Work must be present for a Project PO."
         );
     }

 } else if ("Product".equalsIgnoreCase(poType)) {

     if (!hasProducts) {
         throw new RuntimeException("At least one Product item is required.");
     }

 } else if ("AMC".equalsIgnoreCase(poType)) {

     if (!hasAmc) {
         throw new RuntimeException("At least one AMC item is required.");
     }

 } else {
     throw new RuntimeException("Invalid PO type: " + poType);
 }

 // ✅ Only run product upsert if products exist
 // (Project PO may have only AMC/jobWork, so product list can be empty)
 if (hasProducts) {

     // Existing DB items
     List<PoItem> existingItems = new ArrayList<>(entity.getProductDetails());

     Map<String, PoItem> existingMap = existingItems.stream()
             .filter(p -> p.getPoItemId() != null)
             .collect(Collectors.toMap(PoItem::getPoItemId, p -> p));

     List<PoItem> updatedItems = new ArrayList<>();

     // ✅ GLOBAL last product item id (PO1, PO2, PO3...)
     String lastProductId = purchaseOrderItemRepository.findLastPoItemIdGlobal();

     int startProductId = 1;
     if (lastProductId != null && lastProductId.matches("PO\\d+")) {
         startProductId = Integer.parseInt(lastProductId.substring(2)) + 1;
     }

     AtomicInteger nextProductId = new AtomicInteger(startProductId);


     // ✅ max sno within this PO only
     int maxSno = existingItems.stream()
             .mapToInt(PoItem::getSno)
             .max()
             .orElse(0);

     AtomicInteger snoCounter = new AtomicInteger(maxSno + 1);

     // ---- Update / Insert items ----
     for (ItemDetailDto p : dto.getProductDetails()) {

    	 if (p.getDescription() == null || p.getDescription().trim().isEmpty()) {
    	        throw new RuntimeException("Description is empty for one of the Product items.");
    	    }
    	 
         // 🔄 Update existing item
         if (p.getPoItemId() != null && existingMap.containsKey(p.getPoItemId())) {

             PoItem existing = existingMap.get(p.getPoItemId());
             existing.setDescription(p.getDescription());
             existing.setQuantity(p.getQuantity());
             existing.setUnit(p.getUnit());
             existing.setUnitPrice(p.getUnitPrice());
             existing.setTotalPrice(p.getTotalPrice());

             updatedItems.add(existing);

         } else {

             // ➕ Insert new item
             PoItem newItem = new PoItem();
             newItem.setPoItemId("PO" + nextProductId.getAndIncrement());
             newItem.setSno(snoCounter.getAndIncrement());

             newItem.setDescription(p.getDescription());
             newItem.setQuantity(p.getQuantity());
             newItem.setUnit(p.getUnit());
             newItem.setUnitPrice(p.getUnitPrice());
             newItem.setTotalPrice(p.getTotalPrice());

             newItem.setAnalyseItem(0);
             newItem.setGenItem(0);
             newItem.setAnalyseItemCheck("Pending");
             newItem.setGenItemCheck("Pending");

             newItem.setPurchaseOrder(entity);

             updatedItems.add(newItem);
         }
     }

  // ✅ Detect deleted product items
     Set<String> existingIds = existingItems.stream()
             .map(PoItem::getPoItemId)
             .collect(Collectors.toSet());

     Set<String> incomingIds = dto.getProductDetails().stream()
             .map(ItemDetailDto::getPoItemId)
             .filter(Objects::nonNull)
             .collect(Collectors.toSet());

     // Items missing in payload => user deleted them in UI
     Set<String> deletedIds = new HashSet<>(existingIds);
     deletedIds.removeAll(incomingIds);

     // ✅ Block deletion if analyzed
     for (String deletedId : deletedIds) {

         PoItem deletedItem = existingMap.get(deletedId);

         // Rule: If analyzed, don't allow delete
         Integer analysedQty = deletedItem.getAnalyseItem() == null ? 0 : deletedItem.getAnalyseItem();

         if (analysedQty > 0) {
             throw new RuntimeException(
                     "Item has been analysed, the analysed item cannot be deleted"
             );
         }
     }

     // ✅ Replace safely (no delete)
     entity.setProductDetails(updatedItems);
 }


//============================================================
//5️⃣ AMC DETAILS (SAFE UPDATE / INSERT + BLOCK DELETE IF ANALYSED)
//============================================================
if (dto.getAmcDetails() != null && !dto.getAmcDetails().isEmpty()) {

  // ✅ Existing AMC items in DB
  List<PoItemAmc> existingAmcItems = new ArrayList<>(entity.getAmcDetails());

  Map<String, PoItemAmc> existingAmcMap = existingAmcItems.stream()
          .filter(a -> a.getPoItemId() != null)
          .collect(Collectors.toMap(PoItemAmc::getPoItemId, a -> a));

  // ✅ 1) Detect deleted AMC rows (present in DB but missing in payload)
  Set<String> existingAmcIds = existingAmcItems.stream()
          .map(PoItemAmc::getPoItemId)
          .collect(Collectors.toSet());

  Set<String> incomingAmcIds = dto.getAmcDetails().stream()
          .map(ItemDetailAmcDto::getPoItemId)
          .filter(Objects::nonNull)
          .collect(Collectors.toSet());

  Set<String> deletedAmcIds = new HashSet<>(existingAmcIds);
  deletedAmcIds.removeAll(incomingAmcIds);

  // ❌ 2) Block deletion if AMC is already analysed
  for (String deletedId : deletedAmcIds) {
      if (AnalysisPoAmcRepository.existsByPoItemAmc_PoItemId(deletedId)) {
          throw new RuntimeException(
                  "Cannot delete analysed AMC item: " + deletedId +
                  ". Please update the existing row instead of deleting."
          );
      }
  }

  // ✅ 3) Prepare updated AMC list (upsert)
  List<PoItemAmc> updatedAmcItems = new ArrayList<>();

  // ✅ Max SNO for safe new sno
  int maxAmcSno = existingAmcItems.stream()
          .mapToInt(PoItemAmc::getSno)
          .max()
          .orElse(0);

  AtomicInteger amcSnoCounter = new AtomicInteger(maxAmcSno + 1);

  // ✅ Generate new AMC poItemId only for NEW rows
  String lastAmcPoItemId = purchaseOrderAmcRepository.findLastPoItemAmcId(dto.getPoNumber());
  int startAmcId = 1;

  if (lastAmcPoItemId != null && lastAmcPoItemId.startsWith(dto.getPoNumber())) {
      String suffix = lastAmcPoItemId.substring(dto.getPoNumber().length()); // ex: "3"
      if (suffix.matches("\\d+")) {
          startAmcId = Integer.parseInt(suffix) + 1;
      }
  }

  AtomicInteger nextAmcId = new AtomicInteger(startAmcId);

  // ✅ Update / Insert loop
  for (ItemDetailAmcDto a : dto.getAmcDetails()) {

	  
	  if (a.getDescriptionBlock() == null || a.getDescriptionBlock().trim().isEmpty()) {
	        throw new RuntimeException("AMC Description is empty for one of the AMC items.");
	    }
	  
      PoItemAmc amcItem;

      // ✅ UPDATE if exists
      if (a.getPoItemId() != null && existingAmcMap.containsKey(a.getPoItemId())) {

          amcItem = existingAmcMap.get(a.getPoItemId());

      } else {
          // ✅ INSERT new AMC row
          amcItem = new PoItemAmc();
          amcItem.setPoItemId(dto.getPoNumber() + nextAmcId.getAndIncrement());
          amcItem.setSno(amcSnoCounter.getAndIncrement());
          amcItem.setPurchaseOrder(entity);
      }

      // ✅ Common mapping
      amcItem.setDescription(a.getDescriptionBlock());
      amcItem.setQuantity(a.getQuantity());
      amcItem.setUnitPrice(a.getCostPerEquipment());

      updatedAmcItems.add(amcItem);
  }

  // ✅ Replace with updated list (no clear)
  entity.setAmcDetails(updatedAmcItems);
}

    
 // ============================================================
 // 6️⃣ JOB WORK UPDATE (PROJECT ONLY, SNO-BASED)
 // ============================================================
 if ("Project".equalsIgnoreCase(poType)
         && dto.getJobWorkDetails() != null
         && !dto.getJobWorkDetails().isEmpty()) {

     // Existing job works from DB
     List<PoJobWork> existingJobWorks =
             entity.getJobWorkDetails() != null
                     ? new ArrayList<>(entity.getJobWorkDetails())
                     : new ArrayList<>();

     // Map existing job works by SNO
     Map<Integer, PoJobWork> existingBySno =
             existingJobWorks.stream()
                     .collect(Collectors.toMap(PoJobWork::getSno, jw -> jw));

     List<PoJobWork> updatedJobWorks = new ArrayList<>();

     // Generate next JobWork ID safely
     String lastJobId = poJobWorkRepository.findLastPoJobWorkId();
     int startJobId = 1;
     if (lastJobId != null && lastJobId.startsWith("PJ")) {
         startJobId = Integer.parseInt(lastJobId.substring(2)) + 1;
     }
     AtomicInteger nextJobId = new AtomicInteger(startJobId);

     // Track max sno
     int maxJobWorkSno = existingJobWorks.stream()
    	        .mapToInt(PoJobWork::getSno)
    	        .max()
    	        .orElse(0);


     // ---- Update / Insert by SNO ----
     for (PoJobWorkDto j : dto.getJobWorkDetails()) {

         if (existingBySno.containsKey(j.getSno())) {
             // 🔄 Update existing
             PoJobWork existing = existingBySno.get(j.getSno());
             existing.setDescription(j.getDescription());
             existing.setTentativeDate(j.getTentativeDate());
             existing.setUnitPrice(j.getUnitPrice());
             updatedJobWorks.add(existing);

         } else {
             // ➕ Insert new (new SNO)
             PoJobWork jw = new PoJobWork();
             jw.setPoJobWorkId("PJ" + nextJobId.getAndIncrement());
             jw.setSno(j.getSno() > 0 ? j.getSno() : ++maxJobWorkSno);
             jw.setDescription(j.getDescription());
             jw.setTentativeDate(j.getTentativeDate());
             jw.setUnitPrice(j.getUnitPrice());
             jw.setPurchaseOrder(entity);
             updatedJobWorks.add(jw);
         }
     }

     // 🔒 Replace collection safely (NO delete)
     entity.setJobWorkDetails(updatedJobWorks);
 }


    // -------------------------------
    // 6️⃣ Final save
    // -------------------------------
    repo.save(entity);

    return new ApiResponsePO(true, "Purchase Order updated successfully");
}


//    return new ApiResponsePO(true, "Purchase Order updated successfully");
//	}

	public List<String> getAllPoNumbers() {
		return repo.findAllPoNumbers(); // Custom repository method
	}

	public List<PoNumberWithTypeQuery> getAllPoNumbersWithType() {
		return repo.findAllPoNumbersWithType(); // Custom repository method
	}

	public List<String> getPoNumbersProduct() {
		return repo.findPoNumbersProduct(); // Custom repository method
	}

	public List<String> getPoNumbersProductAnalysed() {
		return repo.findPoNumbersProductAnalysed(); // Custom repository method
	}

	public List<String> getPoNumbersAmc() {
		return repo.findPoNumbersAmc(); // Custom repository method
	}

	public PurchaseOrderDto getByPoNumber(String poNumber) {
		PurchaseOrder entity = repo.findByPoNumber(poNumber).orElseThrow(() -> new RuntimeException("PO not found"));

		return convertToDto(entity);
	}

	public PurchaseOrderAllDto getByPoNumberNewdto(String poNumber) {
		PurchaseOrder entity = repo.findByPoNumber(poNumber).orElseThrow(() -> new RuntimeException("PO not found"));

		return convertToDtoNew(entity);
	}

	private PurchaseOrderAllDto convertToDtoNew(PurchaseOrder entity) {
		ModelMapper modelMapper = new ModelMapper();
//		return modelMapper.map(entity, PurchaseOrderAllDto.class);
		// ✅ map PurchaseOrder to DTO
		PurchaseOrderAllDto dto = modelMapper.map(entity, PurchaseOrderAllDto.class);
		// ✅ add customer mapping
		if (entity.getCustomer() != null) {
			CustomerMasterDto customerDto = modelMapper.map(entity.getCustomer(), CustomerMasterDto.class);
			dto.setCustomer(customerDto);
		}

		if (entity.getCustomerOfficeId() != null) {
			CustomerOfficeMasterDto customerOfficeDto = modelMapper.map(entity.getCustomerOfficeId(),
					CustomerOfficeMasterDto.class);
			dto.setCustomerOfficeDetails(customerOfficeDto);
		}

		// ✅ custom rename (if ModelMapper doesn't handle @JsonProperty)
		dto.setPoFileUploadPath(entity.getPoUploadPath());
		dto.setBidFileUploadPath(entity.getBidUploadPath());
		dto.setRfpFileUploadPath(entity.getRfpUploadPath());
//	    dto.setAmcDetails(entity.getAmcDetails());

		List<ItemDetailAmcDto> amcDtos = entity.getAmcDetails().stream().map(amc -> {
			ItemDetailAmcDto amcDto = new ItemDetailAmcDto();
//	                amcDto.setAmcItemId(amc.getPoItemId());
			amcDto.setPoItemId(amc.getPoItemId());
			amcDto.setSno(amc.getSno());
			amcDto.setDescriptionBlock(amc.getDescription()); // custom rename
			amcDto.setQuantity(amc.getQuantity());
			amcDto.setCostPerEquipment(amc.getUnitPrice()); // custom rename
			return amcDto;
		}).collect(Collectors.toList());

		dto.setAmcDetails(amcDtos);

		
		// ===============================
		// ✅ JOB WORK MAPPING (PROJECT)
		// ===============================
		if (entity.getJobWorkDetails() != null && !entity.getJobWorkDetails().isEmpty()) {

		    List<PoJobWorkDto> jobWorkDtos = entity.getJobWorkDetails()
		            .stream()
		            .sorted(Comparator.comparingInt(PoJobWork::getSno))
		            .map(jw -> {
		                PoJobWorkDto jwDto = new PoJobWorkDto();

		                jwDto.setPoJobWorkId(jw.getPoJobWorkId());  // ✅ NEW FIELD

		                jwDto.setSno(jw.getSno());
		                jwDto.setDescription(jw.getDescription());
		                jwDto.setUnitPrice(jw.getUnitPrice());
		                jwDto.setTentativeDate(jw.getTentativeDate());

		                return jwDto;
		            })
		            .collect(Collectors.toList());

		    dto.setJobWorkDetails(jobWorkDtos);
		}


		// If you want explicit collections mapping, you can still add:
		// dto.setProductDetails(entity.getProductDetails()
		// .stream().map(item -> modelMapper.map(item, ItemDetailDto.class))
		// .collect(Collectors.toList()));

		return dto;
	}

	private PurchaseOrderDto convertToDto(PurchaseOrder entity) {
		ModelMapper modelMapper = new ModelMapper();
		return modelMapper.map(entity, PurchaseOrderDto.class);
//		
//		 PurchaseOrderDto dto = modelMapper.map(entity, PurchaseOrderDto.class);
//
//		    dto.setProductDetails(entity.getProductDetails()
//		        .stream()
//		        .map(item -> modelMapper.map(item, ItemDetailDto.class))
//		        .collect(Collectors.toList()));

//		    dto.setConsigneeDetails(entity.getConsigneeDetails()
//		        .stream()
//		        .map(item -> modelMapper.map(item, ItemDetailConsigneeDto.class))
//		        .collect(Collectors.toList()));

		// same for amcDetails, fmsDetails, consigneeAmcDetails...

//		    return dto;
	}

	private ItemDetailDto ItemconvertToDto(PoItem entity) {
		ModelMapper modelMapper = new ModelMapper();
		return modelMapper.map(entity, ItemDetailDto.class);
	}

//	public PurchaseOrderDto getByOrganisationMinistry(String organisationMinistry) {
//		PurchaseOrder entity = repo.findByOrgMinistry(organisationMinistry)
//				.orElseThrow(() -> new RuntimeException("Organization Ministry not found"));
//		return convertToDto(entity);
//
//		// Here you can write your logic to fetch PurchaseOrderDto based on
//		// organisationMinistry
////        return repository.findByOrganisationMinistryContaining(organisationMinistry); // Adjust according to your repository's method
//	}

//    private PurchaseOrderDto convertToDto(PurchaseOrder entity) {
//        // Configure date mapping if needed
//        TypeMap<PurchaseOrder, PurchaseOrderDto> typeMap = modelMapper.getTypeMap(PurchaseOrder.class, PurchaseOrderDto.class);
//        if (typeMap == null) {
//            modelMapper.createTypeMap(PurchaseOrder.class, PurchaseOrderDto.class)
//                .addMapping(PurchaseOrder::getPoDate, PurchaseOrderDto::setPoDate);
//        }
//        
//        return modelMapper.map(entity, PurchaseOrderDto.class);
//    }

	private String toNullIfEmpty(String value) {
		return (value == null || value.trim().isEmpty()) ? null : value.trim();
	}

//	 26-08-2025 commented 12:50PM
//	public List<PurchaseOrderViewDto> searchByModel(String model) {
//		return purchaseOrderItemRepository.findByModelContaining(model);
//	}
//	 26-08-2025 commented 12:50PM
//	public List<PurchaseOrderViewDto> searchByBrand(String model) {
//		return purchaseOrderItemRepository.findByBrandContaining(model);
//	}

	public List<PurchaseOrderViewDto> searchByAllFields(String model, String brand, String productName, String poNumber,
			String fromDate, String toDate) {

		System.out.println("SERVICE FROM DATE" + fromDate);
		System.out.println("SERVICE TO DATE" + toDate);
		return purchaseOrderItemRepository.searchByAllFields(model, brand, productName, poNumber, fromDate, toDate);
	}

//	 26-08-2025 commented 12:50PM
//	public List<PoAnalysisFetchPoOrderDTO> searchByAllFieldsGem(String poNumber) {
	public List<PoAnalysisFetchPoOrderNewDto> searchByAllFieldsGem(String poNumber) {
		return purchaseOrderItemRepository.searchByAllFieldsGem(poNumber);
	}

//	[[[[[[[[[[[[[[nikhil new code dec 30]]]]]]]]]]]]]]
	public List<PoJobWorkDto> getJobWorkDetailsByPoNumber(String poNumber) {
	    return poJobWorkRepository.searchJobWork(poNumber);
	}

	
//	[[[[[[[[[[[[[[new code end]]]]]]]]]]]]]]
	public List<PoAnalysisFetchPoOrderNewDto> searchByAllFieldsGemCombine(String poNumber) {
		return purchaseOrderItemRepository.searchByAllFieldsGemCombine(poNumber);
	}

	public List<PoAnalysisUpdateFetchPoOrderNewDto> searchByAllFieldsGemUpdate(String poNumber) {
		return purchaseOrderItemRepository.searchByAllFieldsGemUpdate(poNumber);
	}

	public List<PoAnalysisFetchPoOrderDTO> searchByAllFieldsGemMerge(String poNumber) {
		return purchaseOrderItemRepository.searchByAllFieldsGemMerge(poNumber);
	}

//	26-08-2025 commented 12:50PM
//	public List<PurchaseOrderViewDtoSnoAmc> searchByAllFieldsGemAmc(String poNumber) {
	public List<PoAnalysisFetchPoOrderAMCDTO> searchByAllFieldsGemAmc(String poNumber) {

//		System.out.println("printinh all values gem amc");
//		System.out.println(purchaseOrderAmcRepository.searchByAllFieldsGemAmc(poNumber));
//		purchaseOrderAmcRepository.searchByAllFieldsGemAmc(poNumber).forEach(System.out::println);
		return purchaseOrderAmcRepository.searchByAllFieldsGemAmcNew(poNumber);
	}

//	 26-08-2025 commented 12:50PM
//	public List<PurchaseOrderViewDto> searchByAll(String model, String brand, String productName, String fromDate,
//			String toDate) {
//		List<PurchaseOrderViewDto> allOrders = purchaseOrderItemRepository.searchByAll(model, brand, productName,
//				fromDate, toDate);
//
//		// Date format from DB poDate (e.g. '25-Apr-2024')
//		DateTimeFormatter dbFormatter = DateTimeFormatter.ofPattern("dd-MMM-yyyy", Locale.ENGLISH);
//		// Date format from frontend (e.g. '5/14/2025')
//		DateTimeFormatter inputFormatter = DateTimeFormatter.ofPattern("M/d/yyyy");
//
//		// Parse input date range
//		LocalDate from = (fromDate != null && !fromDate.isEmpty()) ? LocalDate.parse(fromDate, inputFormatter) : null;
//		LocalDate to = (toDate != null && !toDate.isEmpty()) ? LocalDate.parse(toDate, inputFormatter) : null;
//
//		return allOrders.stream()
//				.filter(po -> description == null || model.isEmpty()
//						|| po.getModel().toLowerCase().contains(model.toLowerCase()))
//				.filter(po -> brand == null || brand.isEmpty()
//						|| po.getBrand().toLowerCase().contains(brand.toLowerCase()))
//				.filter(po -> productName == null || productName.isEmpty()
//						|| po.getProductName().toLowerCase().contains(productName.toLowerCase()))
//				.filter(po -> {
//					try {
//						LocalDate poDate = LocalDate.parse(po.getPoDate(), dbFormatter);
//						boolean afterFrom = from == null || !poDate.isBefore(from);
//						boolean beforeTo = to == null || !poDate.isAfter(to);
//						return afterFrom && beforeTo;
//					} catch (Exception e) {
//						return false;
//					}
//				}).collect(Collectors.toList());
//
////		  return purchaseOrderItemRepository.searchByAll(model,brand,productName,fromDate,toDate);
//	}
//	

	private final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MMM-yyyy", Locale.ENGLISH);

	public List<PurchaseOrder> finalSearchPurchaseOrders(String poNumber, String productName, String model,
			String brand, String description, String buyerAddress, String buyerContact, String fromDate,
			String toDate) {

		return repo.findAll((root, query, cb) -> {
			List<Predicate> predicates = new ArrayList<>();

			if (poNumber != null && !poNumber.isEmpty())
				predicates.add(cb.like(root.get("poNumber"), "%" + poNumber + "%"));

			if (buyerAddress != null && !buyerAddress.isEmpty())
				predicates.add(cb.like(root.get("buyerAddress"), "%" + buyerAddress + "%"));

			if (buyerContact != null && !buyerContact.isEmpty())
				predicates.add(cb.like(root.get("buyerContact"), "%" + buyerContact + "%"));

// Filtering based on date string comparison
			if (fromDate != null && !fromDate.isEmpty())
				predicates.add(cb.greaterThanOrEqualTo(root.get("poDate"), fromDate));

			if (toDate != null && !toDate.isEmpty())
				predicates.add(cb.lessThanOrEqualTo(root.get("poDate"), toDate));

			if (productName != null || brand != null || model != null) {
				Join<?, ?> itemJoin = root.join("productDetails", JoinType.LEFT);
				if (productName != null && !productName.isEmpty())
					predicates.add(cb.like(itemJoin.get("productName"), "%" + productName + "%"));
				if (brand != null && !brand.isEmpty())
					predicates.add(cb.like(itemJoin.get("brand"), "%" + brand + "%"));
				if (model != null && !model.isEmpty())
					predicates.add(cb.like(itemJoin.get("model"), "%" + model + "%"));
			}

			if (description != null && !description.isEmpty()) {
				Join<?, ?> amcJoin = root.join("amcDetails", JoinType.LEFT);
				predicates.add(cb.like(amcJoin.get("description"), "%" + description + "%"));
			}

			return cb.and(predicates.toArray(new Predicate[0]));

		});
	}

	public void deleteById(String id) {
		repo.deleteById(id);
	}

//public Optional<PurchaseOrder> getById(Long id) {
//return repo.findById(id);
//}

	public List<PurchaseOrderReportRow> getReportByFinancialYear(LocalDate startDate, LocalDate endDate) {
		return repo.findReportByPoDateFYBetween(startDate, endDate);
	}

	public List<PurchaseOrderReportRow> searchPurchaseOrdersBefore(String poNumber, String poType, LocalDate startDate,
			LocalDate endDate, String customerName, String customerDepartment, String itemDescription,
			String amcDescription) {

		return repo.searchPurchaseOrdersNewCustomerWithItems(poNumber, poType, startDate, endDate, customerName,
				customerDepartment, itemDescription, amcDescription);
	}

	public List<PurchaseOrderReportRow> searchPurchaseOrders(String poNumber, String poType, LocalDate startDate,
			LocalDate endDate, String customerName, String customerDepartment, String itemDescription,
			String amcDescription) {

		Specification<PurchaseOrder> spec = (root, query, cb) -> {
			// Make sure duplicates are avoided
			query.distinct(true);

			List<Predicate> predicates = new ArrayList<>();

			if (poNumber != null && !poNumber.isBlank()) {
				predicates.add(cb.like(cb.lower(root.get("poNumber")), "%" + poNumber.toLowerCase() + "%"));
			}
			if (poType != null && !poType.isBlank()) {
				predicates.add(cb.like(cb.lower(root.get("poType")), "%" + poType.toLowerCase() + "%"));
			}
			if (startDate != null) {
				predicates.add(cb.greaterThanOrEqualTo(root.get("poDate"), startDate));
			}
			if (endDate != null) {
				predicates.add(cb.lessThanOrEqualTo(root.get("poDate"), endDate));
			}

			if (customerName != null && !customerName.isBlank()) {
				Join<PurchaseOrder, CustomerMaster> customerJoin = root.join("customer", JoinType.INNER);
				predicates.add(
						cb.like(cb.lower(customerJoin.get("customerName")), "%" + customerName.toLowerCase() + "%"));
			}
			if (customerDepartment != null && !customerDepartment.isBlank()) {
				Join<PurchaseOrder, CustomerMaster> customerJoin = root.join("customer", JoinType.INNER);
				predicates.add(cb.like(cb.lower(customerJoin.get("customerDepartment")),
						"%" + customerDepartment.toLowerCase() + "%"));
			}

			if (itemDescription != null && !itemDescription.isBlank()) {
				Join<PurchaseOrder, PoItem> itemJoin = root.join("productDetails", JoinType.LEFT);
				predicates
						.add(cb.like(cb.lower(itemJoin.get("description")), "%" + itemDescription.toLowerCase() + "%"));
			}
			if (amcDescription != null && !amcDescription.isBlank()) {
				Join<PurchaseOrder, PoItemAmc> amcJoin = root.join("amcDetails", JoinType.LEFT);
				predicates.add(cb.like(cb.lower(amcJoin.get("description")), "%" + amcDescription.toLowerCase() + "%"));
			}

			return cb.and(predicates.toArray(new Predicate[0]));
		};

		List<PurchaseOrder> pos = repo.findAll(spec);

		// map to DTO
		return pos.stream()
				.map(po -> new PurchaseOrderReportRow(po.getPoNumber(), po.getPoDate(),
						po.getCustomer().getCustomerName(), po.getCustomer().getCustomerDepartment(),
						po.getCustomer().getCustomerType(), po.getPoType(), po.getRfpUploadPath(),
						po.getBidUploadPath(), po.getPoUploadPath()))
				.toList();
	}
	
	
//	[[[[[[[[[[[[[[[[[[[[new delete code on 24 jan 2026]]]]]]]]]]]]]]]]]]]]
	
	@Autowired
	private AnalysisPoProductRepository analysisProductRepo;
	
	@Transactional
	public String deletePoProductItem(String poItemId) {

	    // ✅ Check if analysed (exists in analysis_po_product)
	    boolean analysed = analysisProductRepo.existsByPoItem_PoItemId(poItemId);

	    if (analysed) {
	        return "This product item is already analysed. Please remove/update analysis first to delete this item.";
	    }

	    // ✅ Delete from po_item table
	    PoItem item = purchaseOrderItemRepository.findById(poItemId)
	            .orElseThrow(() -> new RuntimeException("Product item not found: " + poItemId));

	    purchaseOrderItemRepository.delete(item);

	    System.out.println("🗑️ Deleted Product PO Item: " + poItemId);

	    return "Product item deleted successfully";
	}

	
	@Autowired
	private AnalysisPoAmcRepository analysisAmcRepo;

	@Transactional
	public String deletePoAmcItem(String poItemId) {

	    // ✅ Check if analysed (exists in analysis_po_amc)
	    boolean analysed = analysisAmcRepo.existsByPoItemAmc_PoItemId(poItemId);

	    if (analysed) {
	        return "This AMC item is already analysed. Please remove/update analysis first to delete this item.";
	    }

	    // ✅ Delete from po_item_amc table
	    PoItemAmc item = purchaseOrderAmcRepository.findById(poItemId)
	            .orElseThrow(() -> new RuntimeException("AMC item not found: " + poItemId));

	    purchaseOrderAmcRepository.delete(item);

	    System.out.println("🗑️ Deleted AMC PO Item: " + poItemId);

	    return "AMC item deleted successfully";
	}


	@Autowired
	private AnalysisJobWorkRepository analysisJobWorkRepo;
	
	@Transactional
	public String deletePoJobWork(String poJobWorkId) {

	    boolean analysed = analysisJobWorkRepo.existsByPoJobWork_PoJobWorkId(poJobWorkId);

	    if (analysed) {
	        return "This Job Work is already analysed. Please remove/update analysis first to delete this Job Work.";
	    }

	    PoJobWork jw = poJobWorkRepository.findById(poJobWorkId)
	            .orElseThrow(() -> new RuntimeException("Job Work not found: " + poJobWorkId));

	    poJobWorkRepository.delete(jw);

	    return "Job Work deleted successfully";
	}
	
//	[[[[[[[[[[[[[new code 27 jan 2026]]]]]]]]]]]]]
	

	public List<PoJobWorkDto> getJobWorkByPoNumber(String poNumber) {
	    return poJobWorkRepository.searchJobWork(poNumber);
	}


}

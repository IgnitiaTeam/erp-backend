package com.super_admin_erp.controller;

import java.io.FileInputStream;
//import java.awt.PageAttributes.MediaType;
import java.io.InputStream;
import java.sql.Date;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.AutoConfigureOrder;
import org.springframework.http.ResponseEntity;

import com.super_admin_erp.config.DataSourceConfig;
import com.super_admin_erp.config.DatabaseContextHolder;
import com.super_admin_erp.dto.AfterGeneratePoProductViewDTO;
import com.super_admin_erp.dto.GeneratePoItemsEddPageDto;
import com.super_admin_erp.dto.GeneratePoProductViewDTO;
import com.super_admin_erp.dto.GeneratePoRequestDto;
import com.super_admin_erp.dto.InspectionRequestDto;
import com.super_admin_erp.dto.VendorInvoicePoPdiPageDto;
import com.super_admin_erp.model.Vendor;
import com.super_admin_erp.model.GeneratePoProduct;
import com.super_admin_erp.model.GeneratePo;
import com.super_admin_erp.model.Inspection;
import com.super_admin_erp.model.InspectionItems;
import com.super_admin_erp.model.VendorPoInvoice;
import com.super_admin_erp.model.VendorPoInvoiceItem;
import com.super_admin_erp.model.PurchaseOrder;
import com.super_admin_erp.repository.GeneratePoProductRepository;
import com.super_admin_erp.repository.GeneratePoRepository;
import com.super_admin_erp.repository.InspectionItemsRepository;
import com.super_admin_erp.repository.InspectionRepository;
import com.super_admin_erp.repository.VendorPoInvoiceRepository;
import com.super_admin_erp.repository.VendorRepository;
import com.super_admin_erp.repository.PurchaseOrderRepository;
import com.super_admin_erp.service.GeneratePoService;
import com.super_admin_erp.service.InspectionService;
import com.super_admin_erp.service.VendorPoInvoiceService;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.transaction.Transactional;
import net.sf.jasperreports.engine.*;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;
import org.springframework.core.io.ClassPathResource;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;

//import java.net.http.HttpHeaders;
import java.util.*;

@RestController
@RequestMapping("/api/inspection")
public class InspectionController extends BaseController{
//	  
	@Autowired
	    private InspectionService inspectionService;
//	
//	@Autowired
//	private IssuedPoChallanService issuedPoChallanService;
//	
//	@Autowired
//	private IssuedPoChallanRepository issuedPoChallanRepository;
//	
	@Autowired
    private DataSourceConfig dataSourceConfig;
	
	@Autowired
	private InspectionRepository inspectionRepository;
//	
//	@Autowired
//	private InspectionItemsRepository inspectionItemRepository;
	
	@Autowired
	private VendorPoInvoiceRepository vendorPoInvoiceRepository;
	
	@Autowired
	private VendorRepository vendorRepository;
	
	@Autowired
	private GeneratePoRepository generatePoRepository;
	
	  @GetMapping("/fetch-distributors-for-inspection")
	    public List<Map<String, Object>> getVendorsForinspection(HttpServletRequest request) {
	        setDatabaseContextFromHeader(request);
	        dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
	        DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));
	        System.out.println("Current DB set to: " + request.getHeader("X-DB-Name"));

	        return inspectionService.getAllVendorsNamesWithIdForInspection();
	    }
	  
	  @GetMapping("/get-all-po-numbers-inspection")
	    public ResponseEntity<?> getAllDistributorsPO(
//	            @RequestParam String gemPo,
//	            @RequestParam String vendor,
	            HttpServletRequest requestHttp) {
	    	

	        setDatabaseContextFromHeader(requestHttp);
	        dataSourceConfig.registerNewDataSource(requestHttp.getHeader("X-DB-Name"));
	        DatabaseContextHolder.setCurrentDb(requestHttp.getHeader("X-DB-Name"));

//	        System.out.println("selected distributor ki value dekhko "+vendor);
	        
	        List<String> poNumberList =
//	                issuedPoChallanRepository.findDistinctDistributors();
//	        issuedPoChallanRepository.findGemByDistributor(distributor);

	        		
//	        		inspectionRepository.findPoNumberByVendor(vendor);
	        inspectionRepository.findCustomerPoNumberInspection();

	        poNumberList.forEach(System.out::println);
	        return ResponseEntity.ok(Map.of(
//	                "issuedPo",      referenceNo,
	                "po_numbers",    poNumberList
	        ));
	    }
	  
	  @GetMapping("/get-all-vendor-po-numbers-inspection")
	    public ResponseEntity<?>  getAllReferenceNumbersByPOEDD(@RequestParam String poNumber, HttpServletRequest request) {
	    	setDatabaseContextFromHeader(request);
	    	dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
	        DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));
	        System.out.println("Current DB set to: " + request.getHeader("X-DB-Name"));
//	        return ResponseEntity.ok(poService.getAllPurchaseOrders());
	        
	        
	        System.out.println("Received PO Number is SHUBham"+poNumber);
	        List<String> referenceNumbers =
	        		inspectionRepository.findVendorPoNumberInspection(poNumber);

	        referenceNumbers.forEach(System.out::println);
	        
	        
	        return ResponseEntity.ok(Map.of(
	                "referenceNumbers",      referenceNumbers
	             
	        ));
	    }
	    
	  @GetMapping("/get-invoiceNos-inspection")
	    public ResponseEntity<?>  getAllinvoiceNumbersByVendorPO(@RequestParam String vendorPoNumber, HttpServletRequest request) {
	    	setDatabaseContextFromHeader(request);
	    	dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
	        DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));
	        System.out.println("Current DB set to: " + request.getHeader("X-DB-Name"));
//	        return ResponseEntity.ok(poService.getAllPurchaseOrders());
	        
	        
	        System.out.println("Received PO Number is SHUBham"+vendorPoNumber);
	        List<String> referenceNumbers =
	        		inspectionRepository.findVendorPoNumberInspection(vendorPoNumber);

	        referenceNumbers.forEach(System.out::println);
	        
	        
	        return ResponseEntity.ok(Map.of(
	                "referenceNumbers",      referenceNumbers
	             
	        ));
	    }
	  
	  
	  @GetMapping("/fetch-invoiceNo-inspection")
	    public ResponseEntity<?> getInvoiceNumberInspection(
//	            @RequestParam String gemPo,
	            @RequestParam String referenceNo,
	            HttpServletRequest requestHttp) {

	        setDatabaseContextFromHeader(requestHttp);
	        dataSourceConfig.registerNewDataSource(requestHttp.getHeader("X-DB-Name"));
	        DatabaseContextHolder.setCurrentDb(requestHttp.getHeader("X-DB-Name"));

//	        List<String> invoiceNumbers =
////	                inspectionRepository.findInvoiceNosInspection(referenceNo);
//	        inspectionRepository.findInvoiceNosInspectionWithInvoiceId(referenceNo);
	        
	        List<Map<String, String>> invoiceNumbers = inspectionRepository.findInvoiceNosInspectionWithInvoiceId(referenceNo)
	        	    .stream()
	        	    .map(arr -> Map.of("invoiceId", (String) arr[0], "invoiceNo", (String) arr[1]))
	        	    .collect(Collectors.toList());

	        GeneratePo gPo=generatePoRepository.findByVendorPoNumber(referenceNo);
	        String vendorName=gPo.getVendor().getName();
	        
	        HashMap<String,String> s1=new HashMap();
	        	        
	        
	        	
	        return ResponseEntity.ok(Map.of(
	                "issuedPo",      referenceNo,
	                "challanNos",    invoiceNumbers,
	                "vendorName",   vendorName       ));
	    }
	
//
	    @PostMapping("/save")
	    public ResponseEntity<?> saveGeneratePo(@RequestBody InspectionRequestDto request ,HttpServletRequest requesthttp) {
	    	setDatabaseContextFromHeader(requesthttp);
	    	dataSourceConfig.registerNewDataSource(requesthttp.getHeader("X-DB-Name"));
	        DatabaseContextHolder.setCurrentDb(requesthttp.getHeader("X-DB-Name"));
	        System.out.println("Current DB set to: " + requesthttp.getHeader("X-DB-Name"));
//	    	Inspection saved = inspectionService.saveInspection(request);
	        inspectionService.saveInspection(request);
//	        return ResponseEntity.ok(Map.of("message", "PO saved successfully"));
	        
	        return ResponseEntity.ok(Map.of("message", "Inspection Saved.."));
	        
	    }
//	    
//	    @GetMapping("/fetch")
//	    public ResponseEntity<?> getInspectionByGemPoAndReferenceNumber(
//	            @RequestParam String gemPo,
//	            @RequestParam String referenceNo,
//	            HttpServletRequest requestHttp) {
//
//	        setDatabaseContextFromHeader(requestHttp);
//	        dataSourceConfig.registerNewDataSource(requestHttp.getHeader("X-DB-Name"));
//	        DatabaseContextHolder.setCurrentDb(requestHttp.getHeader("X-DB-Name"));
//
//	        Optional<Inspection> inspectionOpt = inspectionService.getInspectionByGemPoAndReferenceNumber(gemPo, referenceNo);
//
//	        if (inspectionOpt.isPresent()) {
//	            Inspection inspection = inspectionOpt.get();
//
//	            // Convert entity to response DTO
//	            Map<String, Object> response = new HashMap<>();
//	            response.put("distributorName", inspection.getDistributorName());
//	            response.put("inspectionPname", inspection.getInspectionPname());
//	            response.put("inspectionType", inspection.getInspectionType());
//	            response.put("newInspectionPname", inspection.getNewInspectionPname());
//	            response.put("newInspectionDesignation", inspection.getNewInspectionDesignation());
//	            response.put("newInspectionAgency", inspection.getNewInspectionAgency());
//	            response.put("generalRemark", inspection.getGeneralRemark());
//	            response.put("inspectionDate", inspection.getInspectionDate());
//	        
//	            
//
//	            List<Map<String, Object>> itemsDto = inspection.getItems().stream().map(item -> {
//	                Map<String, Object> itemMap = new HashMap<>();
//	                itemMap.put("description", item.getDescription());
//	                itemMap.put("qty", item.getQty());
//	                itemMap.put("acceptedQty", item.getAcceptedQty());
//	                itemMap.put("rejectedQty", item.getRejectedQty());
//	                itemMap.put("verified", item.isVerified());
//	                itemMap.put("remarks", item.getRemarks());
////	                itemMap.put("serialno", item.getSerialNo());
//	                itemMap.put("serialno", item.getAcceptedSerials());
//	                return itemMap;
//	            }).toList();
//
//	            response.put("items", itemsDto);
//
//	            return ResponseEntity.ok(response);
//	        }
//
//	        return ResponseEntity.status(HttpStatus.NOT_FOUND)
//	                .body(Map.of("message", "Inspection not found"));
//	    }
//	
//	    @Autowired
//	    private InspectionRepository inspectionRepository;
//	    
//	    @GetMapping("/fetchInspection-by-ref-no/{refNo}")
//	    public ResponseEntity<?> getInspectionByReferenceNumber(
//	    		@PathVariable String refNo,
////	            @RequestParam String referenceNo,
//	            HttpServletRequest requestHttp) {
//
//	        setDatabaseContextFromHeader(requestHttp);
//	        dataSourceConfig.registerNewDataSource(requestHttp.getHeader("X-DB-Name"));
//	        DatabaseContextHolder.setCurrentDb(requestHttp.getHeader("X-DB-Name"));
//
//	        Optional<Inspection> inspectionOpt = inspectionRepository.findByReferenceNumber( refNo);
//
//	        if (inspectionOpt.isPresent()) {
//	            Inspection inspection = inspectionOpt.get();
//
//	            // Convert entity to response DTO
//	            Map<String, Object> response = new HashMap<>();
//	            response.put("distributorName", inspection.getDistributorName());
//	            response.put("inspectionPname", inspection.getInspectionPname());
//	            response.put("inspectionType", inspection.getInspectionType());
//	            response.put("newInspectionPname", inspection.getNewInspectionPname());
//	            response.put("newInspectionDesignation", inspection.getNewInspectionDesignation());
//	            response.put("newInspectionAgency", inspection.getNewInspectionAgency());
//	            response.put("generalRemark", inspection.getGeneralRemark());
//	            response.put("inspectionDate", inspection.getInspectionDate());
//	        
//	            
//
//	            List<Map<String, Object>> itemsDto = inspection.getItems().stream().map(item -> {
//	                Map<String, Object> itemMap = new HashMap<>();
//	                itemMap.put("description", item.getDescription());
//	                itemMap.put("qty", item.getQty());
//	                itemMap.put("acceptedQty", item.getAcceptedQty());
//	                itemMap.put("rejectedQty", item.getRejectedQty());
//	                itemMap.put("verified", item.isVerified());
//	                itemMap.put("remarks", item.getRemarks());
////	                itemMap.put("serialno", item.getSerialNo());
//	                itemMap.put("serialno", item.getAcceptedSerials());
//	                return itemMap;
//	            }).toList();
//
//	            response.put("items", itemsDto);
//
//	            return ResponseEntity.ok(response);
//	        }
//
//	        return ResponseEntity.status(HttpStatus.NOT_FOUND)
//	                .body(Map.of("message", "Inspection not found"));
//	    }
//	    
//	    @GetMapping("/fetch-ReferenceNo")
//	    public ResponseEntity<?> getReferenceNumber(
//	         
//	            HttpServletRequest requestHttp) {
//
//	        setDatabaseContextFromHeader(requestHttp);
//	        dataSourceConfig.registerNewDataSource(requestHttp.getHeader("X-DB-Name"));
//	        DatabaseContextHolder.setCurrentDb(requestHttp.getHeader("X-DB-Name"));
//
//	        List<String> challanNumbers =
//	                issuedPoChallanRepository.findDistinctIssuedPo();
//	        
//
//	        return ResponseEntity.ok(Map.of(
//	               
//	                "IssuedPos",    challanNumbers
//	        ));
//	    }
//	    
//	    
//	    
//	    @GetMapping("/fetch-invoiceNo")
//	    public ResponseEntity<?> getInvoiceNumber(
////	            @RequestParam String gemPo,
//	            @RequestParam String referenceNo,
//	            HttpServletRequest requestHttp) {
//
//	        setDatabaseContextFromHeader(requestHttp);
//	        dataSourceConfig.registerNewDataSource(requestHttp.getHeader("X-DB-Name"));
//	        DatabaseContextHolder.setCurrentDb(requestHttp.getHeader("X-DB-Name"));
//
//	        List<String> challanNumbers =
//	                issuedPoChallanRepository.findDistinctChallanNoByIssuedPo(referenceNo);
//
//	        return ResponseEntity.ok(Map.of(
//	                "issuedPo",      referenceNo,
//	                "challanNos",    challanNumbers
//	        ));
//	    }
//	    
//	    
//	    @GetMapping("/fetch-invoiceNo-inspection")
//	    public ResponseEntity<?> getInvoiceNumberInspection(
////	            @RequestParam String gemPo,
//	            @RequestParam String referenceNo,
//	            HttpServletRequest requestHttp) {
//
//	        setDatabaseContextFromHeader(requestHttp);
//	        dataSourceConfig.registerNewDataSource(requestHttp.getHeader("X-DB-Name"));
//	        DatabaseContextHolder.setCurrentDb(requestHttp.getHeader("X-DB-Name"));
//
//	        List<String> challanNumbers =
//	                issuedPoChallanRepository.findDistinctChallanNoByIssuedPoInspection(referenceNo);
//
//	        return ResponseEntity.ok(Map.of(
//	                "issuedPo",      referenceNo,
//	                "challanNos",    challanNumbers
//	        ));
//	    }
//	    
//	    @GetMapping("/fetch-invoiceNo-Details")
//	    @Transactional
//	    public ResponseEntity<?> getInvoiceNumberDetails(
//	            @RequestParam String invoiceNo,
//	            HttpServletRequest requestHttp) {
//
//	    	System.out.println("entering in for getting all details for a reference no"+invoiceNo);
//	        setDatabaseContextFromHeader(requestHttp);
//	        dataSourceConfig.registerNewDataSource(requestHttp.getHeader("X-DB-Name"));
//	        DatabaseContextHolder.setCurrentDb(requestHttp.getHeader("X-DB-Name"));
////
////	        List<IssuedPoChallan> allIssuedPoInvoice =
//////	                issuedPoChallanRepository.findByIssuedPo(referenceNo);
////	        issuedPoChallanRepository.findByChallanNo(referenceNo);
//	        List<VendorPoInvoice> allIssuedPoInvoice = vendorPoInvoiceRepository.findByInvoiceNo(invoiceNo);
//
//	        
////	        List<VendorPoInvoice> allIssuedPoInvoice = vendorPoInvoiceRepository.findByInvoiceNoWithItems(invoiceNo);
////	        List<VendorPoInvoice> allIssuedPoInvoice = vendorPoInvoiceRepository.findByInvoiceNoWithItems(vendorInvoiceID);
//	        
//
////	        if using optional then need to write this below map Collection singletonList
////	        	    .map(Collections::singletonList)
////	        	    .orElse(Collections.emptyList());
//	       
//	        return ResponseEntity.ok(Map.of(
////	                "issuedPo",      referenceNo,
//	                "allIssuedPoInvoice",    allIssuedPoInvoice
//	        ));
//	        
//	    
//	    }
//	    
	    
	    @GetMapping("/fetch-invoiceNo-Details")
	    @Transactional
	    public ResponseEntity<?> getInvoiceNumberDetails(
	            @RequestParam String invoiceId,
	            HttpServletRequest requestHttp) {

	    	System.out.println("entering in for getting all details for a reference no"+invoiceId);
	        setDatabaseContextFromHeader(requestHttp);
	        dataSourceConfig.registerNewDataSource(requestHttp.getHeader("X-DB-Name"));
	        DatabaseContextHolder.setCurrentDb(requestHttp.getHeader("X-DB-Name"));
	        System.out.println("Invoice ID getting to fetch invoice details"+invoiceId);
////
////	        List<IssuedPoChallan> allIssuedPoInvoice =
//////	                issuedPoChallanRepository.findByIssuedPo(referenceNo);
////	        issuedPoChallanRepository.findByChallanNo(referenceNo);
//	        VendorPoInvoice allIssuedPoInvoice = vendorPoInvoiceRepository.findById(invoiceId).orElse(null);
//	        
//	        List<VendorPoInvoiceItem> allInvoiceItems=allIssuedPoInvoice.getItems();
//
//	        allInvoiceItems.forEach(i->{ System.out.println(i.getItemIdGpo()); });
//	        
////	        List<VendorPoInvoice> allIssuedPoInvoice = vendorPoInvoiceRepository.findByInvoiceNoWithItems(invoiceNo);
////	        List<VendorPoInvoice> allIssuedPoInvoice = vendorPoInvoiceRepository.findByInvoiceNoWithItems(vendorInvoiceID);
//	        
//
////	        if using optional then need to write this below map Collection singletonList
////	        	    .map(Collections::singletonList)
////	        	    .orElse(Collections.emptyList());
//	       
//	        return ResponseEntity.ok(Map.of(
////	                "issuedPo",      referenceNo,
////	                "allIssuedPoInvoice",    allIssuedPoInvoice
//	                "allIssuedPoInvoice",    allInvoiceItems
//	        ));
	        
	        
	        VendorPoInvoice vpi = vendorPoInvoiceRepository.findById(invoiceId).orElse(null);
	        List<VendorInvoicePoPdiPageDto.InvoiceItemDto> dtoItems = vpi.getItems()
	                .stream()
	                .map(p -> {
	                    VendorInvoicePoPdiPageDto.InvoiceItemDto dto = new VendorInvoicePoPdiPageDto.InvoiceItemDto();
	                    dto.setInvoiceItemId(p.getInvoiceItemId());
	                    dto.setDescription(p.getDescription());
	                    dto.setQtyOrdered(p.getQtyOrdered());
	                    dto.setPrevQty(p.getPrevQty());
	                    dto.setCurrentQty(p.getCurrentQty());
	                    dto.setEddDate(p.getEddDate());
	                    dto.setAddDate(p.getAddDate());
	                    dto.setItemIdGpo(p.getItemIdGpo().getItemId());
	                    dto.setItemSerials(p.getItemSerials());
	                    
//	                	
	                    return dto;
	                }).toList();
	        
	        
	        
	        List<VendorInvoicePoPdiPageDto.InvoiceSubItemDto> dtoSubItems = vpi.getSubItems()
	                .stream()
	                .map(p -> {
	                    VendorInvoicePoPdiPageDto.InvoiceSubItemDto dto = new VendorInvoicePoPdiPageDto.InvoiceSubItemDto();
	                    dto.setInvoiceItemId(p.getInvoiceItemId());
	                    dto.setDescription(p.getDescription());
	                    dto.setQtyOrdered(p.getQtyOrdered());
	                    dto.setPrevQty(p.getPrevQty());
	                    dto.setCurrentQty(p.getCurrentQty());
	                    dto.setEddDate(p.getEddDate());
	                    dto.setAddDate(p.getAddDate());
//	                    dto.setItemIdGpo(p.getItemIdGpo().getItemId());
	                    dto.setParentId(p.getInvoiceItemId());
	                    dto.setItemSerials(p.getItemSerials());
	                    
//	                	
	                    return dto;
	                }).toList();
	                // Wrap in DTO
	            VendorInvoicePoPdiPageDto responseDto = new VendorInvoicePoPdiPageDto();
	            responseDto.setVendorInvoiceId(vpi.getInvoiceId());
	            responseDto.setVendorInvoiceNo(vpi.getInvoiceNo());
	            responseDto.setItems(dtoItems);
	            responseDto.setSubItems(dtoSubItems);
	            
//	            List<VendorInvoicePoPdiPageDto.InvoiceItemDto> finalItems =
//	                    Stream.concat(dtoItems.stream(), dtoSubItems.stream())
//	                          .toList();
//
//	            responseDto.setItems(finalItems);


	            return ResponseEntity.ok(responseDto);
	        
	    
	    }
	    
	    
////	    @Autowired
////	    private GeneratePoProductRepository generatePoProductRepository;
//	    
//	    @GetMapping("/get-all-distributors")
//	    public ResponseEntity<?> getAllDistributors(
////	            @RequestParam String gemPo,
////	            @RequestParam String referenceNo,
//	            HttpServletRequest requestHttp) {
//	    	
//
//	        setDatabaseContextFromHeader(requestHttp);
//	        dataSourceConfig.registerNewDataSource(requestHttp.getHeader("X-DB-Name"));
//	        DatabaseContextHolder.setCurrentDb(requestHttp.getHeader("X-DB-Name"));
//
//	      
//	        List<String> distributorsList = issuedPoChallanRepository.findDistinctDistributors();
//	        		
////	               
//
//	        distributorsList.forEach(System.out::println);
//	        return ResponseEntity.ok(Map.of(
////	                "issuedPo",      referenceNo,
//	                "distributorsList",    distributorsList
//	        ));
//	    }
//	    
//	    
//	    @GetMapping("/get-all-distributors-edd")
//	    public ResponseEntity<?> getAllDistributorsEDD(
////	            @RequestParam String gemPo,
////	            @RequestParam String referenceNo,
//	            HttpServletRequest requestHttp) {
//	    	
//
//	        setDatabaseContextFromHeader(requestHttp);
//	        dataSourceConfig.registerNewDataSource(requestHttp.getHeader("X-DB-Name"));
//	        DatabaseContextHolder.setCurrentDb(requestHttp.getHeader("X-DB-Name"));
//
//	      
//	        List<String> distributorsList =generatePoProductRepository.findAllDistributors();
////	                issuedPoChallanRepository.findDistinctDistributors();
//
//	        distributorsList.forEach(System.out::println);
//	        return ResponseEntity.ok(Map.of(
////	                "issuedPo",      referenceNo,
//	                "distributorsList",    distributorsList
//	        ));
//	    }
//	    
//	    @Autowired
//	    private GeneratePoProductRepository generatePoProductRepository;
//	    
//	    @GetMapping("/get-all-distributors-PO")
//	    public ResponseEntity<?> getAllDistributorsPO(
////	            @RequestParam String gemPo,
//	            @RequestParam String distributor,
//	            HttpServletRequest requestHttp) {
//	    	
//
//	        setDatabaseContextFromHeader(requestHttp);
//	        dataSourceConfig.registerNewDataSource(requestHttp.getHeader("X-DB-Name"));
//	        DatabaseContextHolder.setCurrentDb(requestHttp.getHeader("X-DB-Name"));
//
//	        System.out.println("selected distributor ki value dekhko "+distributor);
//	        
//	        List<String> distributorsList =
////	                issuedPoChallanRepository.findDistinctDistributors();
////	        issuedPoChallanRepository.findGemByDistributor(distributor);
//	        		generatePoProductRepository.findGemByDistributor(distributor);
//
//	        distributorsList.forEach(System.out::println);
//	        return ResponseEntity.ok(Map.of(
////	                "issuedPo",      referenceNo,
//	                "gemPOLists",    distributorsList
//	        ));
//	    }
//	    
//	    @GetMapping("/get-all-distributors-PO-add")
//	    public ResponseEntity<?> getAllDistributorsPoAdd(
////	            @RequestParam String gemPo,
//	            @RequestParam String distributor,
//	            HttpServletRequest requestHttp) {
//	    	
//
//	        setDatabaseContextFromHeader(requestHttp);
//	        dataSourceConfig.registerNewDataSource(requestHttp.getHeader("X-DB-Name"));
//	        DatabaseContextHolder.setCurrentDb(requestHttp.getHeader("X-DB-Name"));
//
//	        System.out.println("selected distributor ki value dekhko "+distributor);
//	        
//	        List<String> distributorsList =
////	                issuedPoChallanRepository.findDistinctDistributors();
////	        issuedPoChallanRepository.findGemByDistributor(distributor);
//	        		generatePoProductRepository.findGemByDistributoradd(distributor);
//
//	        distributorsList.forEach(System.out::println);
//	        return ResponseEntity.ok(Map.of(
////	                "issuedPo",      referenceNo,
//	                "gemPOLists",    distributorsList
//	        ));
//	    }
//	    
//	    
//	    @GetMapping("/get-invoice-no-by-recPO")
//	    public ResponseEntity<?> getInvoiceByPo(
//	            @RequestParam String gemPo,
////	            @RequestParam String distributor,
//	            HttpServletRequest requestHttp) {
//	    	
//
//	        setDatabaseContextFromHeader(requestHttp);
//	        dataSourceConfig.registerNewDataSource(requestHttp.getHeader("X-DB-Name"));
//	        DatabaseContextHolder.setCurrentDb(requestHttp.getHeader("X-DB-Name"));
//
//	        List<String> distributorsList =
////	                issuedPoChallanRepository.findDistinctDistributors();
//	        issuedPoChallanRepository.findByReceivedPo(gemPo);
//
//	        distributorsList.forEach(System.out::println);
//	        return ResponseEntity.ok(Map.of(
////	                "issuedPo",      referenceNo,
//	        		   "challanNos",    distributorsList
//	        ));
//	    }
//
//	    
//	    
//	    
////	    nikhil changes
//	    
//	    // ---------------- Nikhil: NEW API used by Angular table to list records ----------------
//	    @GetMapping("/records")
//	    public ResponseEntity<?> getAllInspectionRecords(HttpServletRequest requestHttp) {
//	        // Nikhil: tenant context setup
//	        setDatabaseContextFromHeader(requestHttp);
//	        dataSourceConfig.registerNewDataSource(requestHttp.getHeader("X-DB-Name"));
//	        DatabaseContextHolder.setCurrentDb(requestHttp.getHeader("X-DB-Name"));
//
//	        List<Inspection> inspections = inspectionRepository.findAll();
//
//	        // Nikhil: Flatten Inspection + Items so Angular table can bind each row easily
//	        List<Map<String, Object>> rows = inspections.stream().flatMap(inspection -> {
//	            // All challans linked to this Issued PO (referenceNumber) that were used for inspection entries
//	            List<String> challanNos = issuedPoChallanRepository
//	                    .findDistinctChallanNoByIssuedPoInspection(inspection.getReferenceNumber());
//
//	            if (inspection.getItems() == null || inspection.getItems().isEmpty()) {
//	                Map<String, Object> row = new HashMap<>();
//	                row.put("inspectionId", inspection.getId());
//	                row.put("distributorName", inspection.getDistributorName());
//	                row.put("gemPo", inspection.getGemPo());
//	                row.put("referenceNumber", inspection.getReferenceNumber());
//	                row.put("challanNo", String.join(",", challanNos));
//	                row.put("inspectionDate", inspection.getInspectionDate());
//	                row.put("inspectionPname", inspection.getInspectionPname());
//	                row.put("inspectionType", inspection.getInspectionType());
//	                row.put("generalRemark", inspection.getGeneralRemark());
//
//	                // Item-level columns (empty since no items)
//	                row.put("itemName", null);
//	                row.put("itemModel", null);
//	                row.put("itemSerial", null);
//	                row.put("quantity", null);
//	                row.put("unit", null);
//	                row.put("status", null);
//	                row.put("passedQty", null);
//	                row.put("failedQty", null);
//	                row.put("failureReason", null);
//	                row.put("uploadedFileUrl", null);
//	                row.put("remarks", null);
//
//	                // Audit placeholders (if you add auditing later)
//	                row.put("createdBy", null);
//	                row.put("createdDate", null);
//	                row.put("updatedBy", null);
//	                row.put("updatedDate", null);
//
//	                return java.util.stream.Stream.of(row);
//	            }
//
//	            return inspection.getItems().stream().map(item -> {
//	                Map<String, Object> row = new HashMap<>();
//	                row.put("inspectionId", inspection.getId());
//	                row.put("distributorName", inspection.getDistributorName());
//	                row.put("gemPo", inspection.getGemPo());
//	                row.put("referenceNumber", inspection.getReferenceNumber());
//	                row.put("challanNo", String.join(",", challanNos));
//	                row.put("inspectionDate", inspection.getInspectionDate());
//	                row.put("inspectionPname", inspection.getInspectionPname());
//	                row.put("inspectionType", inspection.getInspectionType());
//	                row.put("generalRemark", inspection.getGeneralRemark());
//
//	                // Item-level columns derived from InspectionItems
//	                row.put("itemName", item.getDescription());           // Nikhil
//	                row.put("itemModel", null);                            // Nikhil: not in schema; left null
//	                row.put("itemSerial", item.getAcceptedSerials());      // Nikhil
//	                row.put("quantity", item.getQty());
//	                row.put("unit", null);                                 // Nikhil: not in schema; left null
//	                row.put("status", item.isVerified() ? "Verified" : "Pending");
//	                row.put("passedQty", item.getAcceptedQty());
//	                row.put("failedQty", item.getRejectedQty());
//	                row.put("failureReason", null);                        // Nikhil: not in schema; left null
//	                row.put("uploadedFileUrl", null);                      // Nikhil: not in schema; left null
//	                row.put("remarks", item.getRemarks());
//
//	                // Audit placeholders
//	                row.put("createdBy", null);
//	                row.put("createdDate", null);
//	                row.put("updatedBy", null);
//	                row.put("updatedDate", null);
//
//	                return row;
//	            });
//	        }).toList();
//
//	        return ResponseEntity.ok(rows);
//	    }
//
//	    // ---------------- Nikhil: NEW API to delete an inspection by ID ----------------
//	    @DeleteMapping("/{id}")
//	    public ResponseEntity<?> deleteInspection(@PathVariable Long id, HttpServletRequest requestHttp) {
//	        // Nikhil: tenant context setup
//	        setDatabaseContextFromHeader(requestHttp);
//	        dataSourceConfig.registerNewDataSource(requestHttp.getHeader("X-DB-Name"));
//	        DatabaseContextHolder.setCurrentDb(requestHttp.getHeader("X-DB-Name"));
//
//	        Optional<Inspection> inspectionOpt = inspectionRepository.findById(id);
//	        if (inspectionOpt.isPresent()) {
//	            // orphanRemoval = true on items → children removed automatically
//	            inspectionRepository.deleteById(id); // Nikhil
//	            return ResponseEntity.ok(Map.of("message", "Inspection deleted successfully")); // Nikhil
//	        } else {
//	            return ResponseEntity.status(HttpStatus.NOT_FOUND)
//	                    .body(Map.of("message", "Inspection not found")); // Nikhil
//	        }
//	    }
//	    
//	 // ---------------- NEW API: fetch single inspection by ID ----------------
//	    @GetMapping("/{id}")
//	    public ResponseEntity<?> getInspectionById(@PathVariable Long id, HttpServletRequest requestHttp) {
//
//	        setDatabaseContextFromHeader(requestHttp);
//	        dataSourceConfig.registerNewDataSource(requestHttp.getHeader("X-DB-Name"));
//	        DatabaseContextHolder.setCurrentDb(requestHttp.getHeader("X-DB-Name"));
//
//	        Optional<Inspection> inspectionOpt = inspectionRepository.findById(id);
//
//	        if (inspectionOpt.isPresent()) {
//	            Inspection inspection = inspectionOpt.get();
//
//	            Map<String, Object> response = new HashMap<>();
//	            response.put("inspectionId", inspection.getId());
//	            response.put("distributorName", inspection.getDistributorName());
//	            response.put("gemPo", inspection.getGemPo());                     // Added
//	            response.put("referenceNumber", inspection.getReferenceNumber()); // Added
////	            response.put("challanNo", inspection.getChallanNo());             // Added
//	            response.put("invoiceno", inspection.getInvoiceno());
//	            response.put("inspectionPname", inspection.getInspectionPname());
//	            response.put("inspectionType", inspection.getInspectionType());
//	            response.put("newInspectionPname", inspection.getNewInspectionPname());
//	            response.put("newInspectionDesignation", inspection.getNewInspectionDesignation());
//	            response.put("newInspectionAgency", inspection.getNewInspectionAgency());
//	            response.put("generalRemark", inspection.getGeneralRemark());
//	            response.put("inspectionDate", inspection.getInspectionDate());
//
//	            List<Map<String, Object>> itemsDto = inspection.getItems().stream().map(item -> {
//	                Map<String, Object> itemMap = new HashMap<>();
//	                itemMap.put("description", item.getDescription());
//	                itemMap.put("invoiceQty", item.getInvoiceQty());
//	                itemMap.put("qty", item.getQty());
//	                itemMap.put("acceptedQty", item.getAcceptedQty());
//	                itemMap.put("rejectedQty", item.getRejectedQty());
//	                itemMap.put("verified", item.isVerified());
//	                itemMap.put("remarks", item.getRemarks());
//	                itemMap.put("serialno", item.getAcceptedSerials());
//	                return itemMap;
//	            }).toList();
//
//	            response.put("items", itemsDto);
//
//	            return ResponseEntity.ok(response);
//	        }
//
//	        return ResponseEntity.status(HttpStatus.NOT_FOUND)
//	                .body(Map.of("message", "Inspection not found"));
//	    }
//
//	    @PutMapping("/update/{id}")
//	    public ResponseEntity<?> updateInspection(
//	            @PathVariable Long id,
//	            @RequestBody InspectionRequestDto requestDto,
//	            HttpServletRequest requestHttp) {
//
//	        // Set tenant/database context
//	        setDatabaseContextFromHeader(requestHttp);
//	        dataSourceConfig.registerNewDataSource(requestHttp.getHeader("X-DB-Name"));
//	        DatabaseContextHolder.setCurrentDb(requestHttp.getHeader("X-DB-Name"));
//
//	        Optional<Inspection> inspectionOpt = inspectionRepository.findById(id);
//
//	        if (inspectionOpt.isPresent()) {
//	            Inspection inspection = inspectionOpt.get();
//
//	            // Update top-level fields
//	            inspection.setDistributorName(requestDto.getDistributorName());
//	            inspection.setGemPo(requestDto.getGemPo());
//	            inspection.setReferenceNumber(requestDto.getReferenceNumber());
//	            inspection.setInvoiceno(requestDto.getInvoiceno()); // ✅ Invoice No
//	            inspection.setInspectionDate(requestDto.getInspectionDate());
//	            inspection.setInspectionPname(requestDto.getInspectionPname());
//	            inspection.setInspectionType(requestDto.getInspectionType());
//	            inspection.setNewInspectionPname(requestDto.getNewInspectionPname());
//	            inspection.setNewInspectionDesignation(requestDto.getNewInspectionDesignation());
//	            inspection.setNewInspectionAgency(requestDto.getNewInspectionAgency());
//	            inspection.setGeneralRemark(requestDto.getGeneralRemark());
//
//	            // Clear existing items
//	            inspection.getItems().clear();
//
//	            // Add updated items
//	            if (requestDto.getItems() != null) {
//	                requestDto.getItems().forEach(itemDto -> {
//	                    InspectionRequestDto.InspectionItemDTO dto = itemDto;
//
//	                    // Convert DTO to entity
//	                    InspectionItems item = new InspectionItems();
//	                    item.setDescription(dto.getDescription());
//	                    item.setInvoiceQty(dto.getInvoiceQty());
//	                    item.setQty(dto.getQty());
//	                    item.setAcceptedQty(dto.getAcceptedQty());
//	                    item.setRejectedQty(dto.getRejectedQty());
//	                    item.setRemarks(dto.getRemarks());
//	                    item.setAcceptedSerials(dto.getAcceptedSerials());
//	                    item.setInspection(inspection);
//
//	                    inspection.getItems().add(item);
//	                });
//	            }
//
//	            inspectionRepository.save(inspection);
//
//	            return ResponseEntity.ok(Map.of("message", "Inspection updated successfully"));
//	        }
//
//	        return ResponseEntity.status(HttpStatus.NOT_FOUND)
//	                .body(Map.of("message", "Inspection not found"));
//	    }
////	    nihil changes ends here
//	    
//	    
//	    
}

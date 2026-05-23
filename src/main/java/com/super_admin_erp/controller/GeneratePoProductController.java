package com.super_admin_erp.controller;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
//import java.net.http.HttpHeaders;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ContentDisposition;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ResponseStatusException;

import com.super_admin_erp.config.DataSourceConfig;
import com.super_admin_erp.config.DatabaseContextHolder;
import com.super_admin_erp.config.FilePathConstants;
import com.super_admin_erp.dto.GeneratePoItemsEddPageDto;
import com.super_admin_erp.dto.GeneratePoRequestDto;
import com.super_admin_erp.dto.GeneratePoViewDto;
import com.super_admin_erp.dto.VendorPoInvoiceDTO;
import com.super_admin_erp.model.FinancialYear;
import com.super_admin_erp.model.GeneratePo;
import com.super_admin_erp.model.VendorPoInvoice;
import com.super_admin_erp.repository.AnalysisPoProductRepository;
import com.super_admin_erp.repository.AnalysisPoRepository;
import com.super_admin_erp.repository.FinancialYearRepository;
import com.super_admin_erp.repository.GeneratePoProductRepository;
import com.super_admin_erp.repository.GeneratePoRepository;
import com.super_admin_erp.repository.VendorPoInvoiceRepository;
import com.super_admin_erp.service.GeneratePoService;
import com.super_admin_erp.service.VendorPoInvoiceService;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.transaction.Transactional;
@RestController
@RequestMapping("/api/generate-purchase-order")
public class GeneratePoProductController extends BaseController{
//	  
	@Autowired
	    private GeneratePoService generatePoService;
	
	@Autowired
	private GeneratePoRepository generatePoRepo;
	
	@Autowired
	private GeneratePoProductRepository generatePoProductRepository;
	
	@Autowired
    private DataSourceConfig dataSourceConfig;
	
	@Autowired
	private VendorPoInvoiceRepository vendorPoInvoiceRepository;
	
	@Autowired
	private VendorPoInvoiceService vendorPoInvoiceService;
	
	
	
	

	@Autowired
	private AnalysisPoRepository analysisPoRepository;
	
	@Autowired
	private AnalysisPoProductRepository analysisPoProductRepository;
//	
//	@Autowired
//	private GeneratePoProductRepository productRepo;
	
//	local
//	  Path rootFilesUpload = Paths.get("C:/tempuploads");
//	  
//	  server
//      Path rootFilesUpload = Paths.get("/home/agray/Desktop/tempUploads/"); 
//
	int count=0;
	    @PostMapping("/save")
	    public ResponseEntity<?> saveGeneratePo(@RequestBody GeneratePoRequestDto request ,HttpServletRequest requesthttp) {
	    	System.out.println("🔥🔥 saveOrder() called..."+count);
	    	count=count+1;
	    	
	    	setDatabaseContextFromHeader(requesthttp);
	    	
	    	dataSourceConfig.registerNewDataSource(requesthttp.getHeader("X-DB-Name"));
	        DatabaseContextHolder.setCurrentDb(requesthttp.getHeader("X-DB-Name"));
	        System.out.println("Current DB set to: " + requesthttp.getHeader("X-DB-Name"));
	        
	        System.out.println("request from purchase order"+request);
//	    	GeneratePo saved = generatePoService.saveOrder(request);
	    	String savedId = generatePoService.saveOrder(request);
	    	 return ResponseEntity.ok(Map.of(
	    		        "message", "PO saved successfully",
	    		        "poId", savedId
//	    		        "poId", saved.getVendorPoNumber()
	    		    ));
	    }
//	    
//	    
//	    
////	    @GetMapping("/print/{id}")
////	    public ResponseEntity<byte[]> printGeneratedPurchaseOrder(@PathVariable Long id, HttpServletRequest requestHttp) {
////	        setDatabaseContextFromHeader(requestHttp);
////	        dataSourceConfig.registerNewDataSource(requestHttp.getHeader("X-DB-Name"));
////	        DatabaseContextHolder.setCurrentDb(requestHttp.getHeader("X-DB-Name"));
////
//////	        GeneratedPoProduct savedPo = poService.findById(id);
////	        GeneratedPoProduct savedPo = generatepoRepository.findById(id)
////	                .orElseThrow(() -> new RuntimeException("Purchase Order not found with ID: " + id));
////	        byte[] pdfBytes = poService.generatePurchaseOrderPdf(savedPo); // pass DTO if needed
////
////	        HttpHeaders headers = new HttpHeaders();
////	        headers.setContentType(MediaType.APPLICATION_PDF);
////	        headers.setContentDisposition(ContentDisposition.builder("inline")
////	                .filename("purchase_order_" + id + ".pdf")
////	                .build());
////
////	        return new ResponseEntity<>(pdfBytes, headers, HttpStatus.OK);
////	    }
////	    above code is orgnal
//	    
//	    @GetMapping("/print/{id}")
//	    @GetMapping("/print/{id:.+}")
	    @GetMapping("/print-VPO")
	    public ResponseEntity<byte[]> printGeneratedPurchaseOrder(
//	            @PathVariable String id,
	    		  @RequestParam String vendorPoNumber,
	            HttpServletRequest requestHttp) {
//	    	String vendorPoNumber = payload.get("vendorPoNumber");
System.out.println("prinintgggggggggggggggggggggggggggggggg ID"+vendorPoNumber);
	        /* 1️⃣  DB‑switching (unchanged) */
	        setDatabaseContextFromHeader(requestHttp);
	        dataSourceConfig.registerNewDataSource(requestHttp.getHeader("X-DB-Name"));
	        DatabaseContextHolder.setCurrentDb(requestHttp.getHeader("X-DB-Name"));

	        /* 2️⃣  fetch the PO as before */
	        GeneratePo po = generatePoRepo.findById(vendorPoNumber)
	                .orElseThrow(() -> new RuntimeException("Purchase Order not found with ID: " + vendorPoNumber));

	        /* 3️⃣  build ONE merged PDF */
	        byte[] mergedPdf = generatePoService.buildMergedPoPdf(po);

	        /* 4️⃣  stream it back */
	        HttpHeaders headers = new HttpHeaders();
	        headers.setContentType(MediaType.APPLICATION_PDF);
	        headers.setContentDisposition(ContentDisposition
	                .builder("inline")
	                .filename("purchase_order_" + vendorPoNumber + ".pdf")
	                .build());

	        return new ResponseEntity<>(mergedPdf, headers, HttpStatus.OK);
	    }
	    
	    @GetMapping("/print-VPO-services")
	    public ResponseEntity<byte[]> printGeneratedPurchaseOrderServices(
//	            @PathVariable String id,
	    		  @RequestParam String vendorPoNumber,
	            HttpServletRequest requestHttp) {
//	    	String vendorPoNumber = payload.get("vendorPoNumber");
System.out.println("prinintgggggggggggggggggggggggggggggggg ID"+vendorPoNumber);
	        /* 1️⃣  DB‑switching (unchanged) */
	        setDatabaseContextFromHeader(requestHttp);
	        dataSourceConfig.registerNewDataSource(requestHttp.getHeader("X-DB-Name"));
	        DatabaseContextHolder.setCurrentDb(requestHttp.getHeader("X-DB-Name"));

	        /* 2️⃣  fetch the PO as before */
	        GeneratePo po = generatePoRepo.findById(vendorPoNumber)
	                .orElseThrow(() -> new RuntimeException("Purchase Order not found with ID: " + vendorPoNumber));

	        /* 3️⃣  build ONE merged PDF */
	        byte[] mergedPdf = generatePoService.buildMergedPoPdf(po);

	        /* 4️⃣  stream it back */
	        HttpHeaders headers = new HttpHeaders();
	        headers.setContentType(MediaType.APPLICATION_PDF);
	        headers.setContentDisposition(ContentDisposition
	                .builder("inline")
	                .filename("purchase_order_" + vendorPoNumber + ".pdf")
	                .build());

	        return new ResponseEntity<>(mergedPdf, headers, HttpStatus.OK);
	    }
//	    
//////	    @GetMapping("/printByReference/{id}")
////	    @GetMapping("/printByReference/{id:.+}")
////	    public ResponseEntity<byte[]> printGeneratedPurchaseOrderReference(@PathVariable String id, HttpServletRequest requestHttp) {
////	       
////	    		System.out.println("coming in printing reference no"+id);
////	    	setDatabaseContextFromHeader(requestHttp);
////	        dataSourceConfig.registerNewDataSource(requestHttp.getHeader("X-DB-Name"));
////	        DatabaseContextHolder.setCurrentDb(requestHttp.getHeader("X-DB-Name"));
////
////
////	        		GeneratedPoProduct savedPo = generatepoRepository.findByReferenceNo(id);
////	        byte[] pdfBytes = poService.generatePurchaseOrderPdf(savedPo); // pass DTO if needed
////
////	        HttpHeaders headers = new HttpHeaders();
////	        headers.setContentType(MediaType.APPLICATION_PDF);
////	        headers.setContentDisposition(ContentDisposition.builder("inline")
////	                .filename("purchase_order_" + id + ".pdf")
////	                .build());
////
////	        return new ResponseEntity<>(pdfBytes, headers, HttpStatus.OK);
////	    }
//	    
//
	    @Autowired
	    FinancialYearRepository financialYearRepository;
//	    
//	    @GetMapping("/next-serial")
//	    public Integer getNextSerialNumber(@RequestParam String selectedYearId,HttpServletRequest request) {
//	    	setDatabaseContextFromHeader(request);
//	    	dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
//	        DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));
//	        System.out.println("Current DB set to: " + request.getHeader("X-DB-Name"));
//	        FinancialYear fYear=financialYearRepository.findById(selectedYearId).orElse(null);
//	        return generatePoService.getNextSerialNumber();
//	    }
//	    @GetMapping("/next-serial-using-fy")
//	    public String getNextSerialNumber(@RequestParam String selectedYearId,HttpServletRequest request) {
//	    	setDatabaseContextFromHeader(request);
//	    	dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
//	        DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));
//	        System.out.println("Current DB set to: " + request.getHeader("X-DB-Name"));
//	        FinancialYear fYear=financialYearRepository.findById(selectedYearId).orElse(null);
//	        return generatePoService.generateNextVendorPoNumber(fYear);
//	    }
	    
	    @GetMapping("/next-serial-using-fy")
	    public ResponseEntity<Map<String, String>> getNextVendorPoNumber(
	            @RequestParam String selectedYearId,
	            HttpServletRequest request) {

	        setDatabaseContextFromHeader(request);
	        dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
	        DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));

	        FinancialYear fYear = financialYearRepository.findById(selectedYearId)
	                .orElseThrow(() -> new RuntimeException("Invalid Financial Year"));

	        String vendorPoNumber = generatePoService.generateNextVendorPoNumber(fYear);

	        Map<String, String> response = new HashMap<>();
	        response.put("vendorPoNumber", vendorPoNumber);

	        return ResponseEntity.ok(response);
	    }
	    
//	    
//	    @GetMapping("/view-all")
////	    public ResponseEntity<List<GeneratePoProductViewDTO>> viewAll(HttpServletRequest request) {
//	    	public ResponseEntity<List<GeneratePoViewDto>> viewAll(HttpServletRequest request) {
//	    	setDatabaseContextFromHeader(request);
//	    	dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
//	        DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));
//	        System.out.println("Current DB set to: " + request.getHeader("X-DB-Name"));
////	        return ResponseEntity.ok(generatePoService.getAllPurchaseOrders());
//	        return ResponseEntity.ok(generatePoService.getAllPurchaseOrdersNew());
//	    }
	    
	    
	    @GetMapping("/view-all")
//	    public ResponseEntity<List<GeneratePoProductViewDTO>> viewAll(HttpServletRequest request) {
	    	public ResponseEntity<List<GeneratePoViewDto>> viewAll(HttpServletRequest request) {
	    	setDatabaseContextFromHeader(request);
	    	dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
	        DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));
	        System.out.println("Current DB set to: " + request.getHeader("X-DB-Name"));
//	        return ResponseEntity.ok(generatePoService.getAllPurchaseOrders());
	        return ResponseEntity.ok(generatePoService.getAllPurchaseOrdersNew());
	    }
	    
//	    
//	    
//	    
//	    
//	    @GetMapping("/get-all-reference-numbers")
//	    public ResponseEntity<?>  getAllReferenceNumbers(HttpServletRequest request) {
//	    	setDatabaseContextFromHeader(request);
//	    	dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
//	        DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));
//	        System.out.println("Current DB set to: " + request.getHeader("X-DB-Name"));
////	        return ResponseEntity.ok(poService.getAllPurchaseOrders());
//	        
//	        List<String> referenceNumbers =
//	        		productRepo.findDistinctReferenceNumbers();
//
//	        return ResponseEntity.ok(Map.of(
//	                "referenceNumbers",      referenceNumbers
//	             
//	        ));
//	    }
//	    
//	    @GetMapping("/get-all-reference-numbers-byPO")
//	    public ResponseEntity<?>  getAllReferenceNumbersByPO(@RequestParam String gemPo, HttpServletRequest request) {
//	    	setDatabaseContextFromHeader(request);
//	    	dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
//	        DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));
//	        System.out.println("Current DB set to: " + request.getHeader("X-DB-Name"));
////	        return ResponseEntity.ok(poService.getAllPurchaseOrders());
//	        
//	        
//	        System.out.println("Received PO Number is"+gemPo);
//	        List<String> referenceNumbers =
//	        		productRepo.findDistinctReferenceNumbersByPO(gemPo);
//
//	        return ResponseEntity.ok(Map.of(
//	                "referenceNumbers",      referenceNumbers
//	             
//	        ));
//	    }
//	    
//	    
	    @GetMapping("/get-all-vendor-po-numbers-poc")
	    public ResponseEntity<?> getAllReferenceNumbersByPOEDD(
	            @RequestParam String poNumber,
	            @RequestParam String vendorId,
	            HttpServletRequest request) {

	        setDatabaseContextFromHeader(request);
	        dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
	        DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));

	        System.out.println("Current DB: " + request.getHeader("X-DB-Name"));
	        System.out.println("Received PO Number: " + poNumber);
	        System.out.println("Vendor ID: " + vendorId);

	        // UPDATED REPO CALL — pass both values
	        List<String> referenceNumbers = 
	                generatePoRepo.findVendorPoNumberPocByVendor(poNumber, vendorId);

	        referenceNumbers.forEach(System.out::println);

	        return ResponseEntity.ok(Map.of(
	                "referenceNumbers", referenceNumbers
	        ));
	    }

	    
	    @GetMapping("/get-all-vendor-po-numbers-invoice-eway")
	    public ResponseEntity<?>  getAllReferenceNumbersByPOInvoiceEway(@RequestParam String poNumber, HttpServletRequest request) {
	    	setDatabaseContextFromHeader(request);
	    	dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
	        DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));
	        System.out.println("Current DB set to: " + request.getHeader("X-DB-Name"));
//	        return ResponseEntity.ok(poService.getAllPurchaseOrders());
	        
	        
	        System.out.println("Received PO Number is SHUBham"+poNumber);
	        List<String> referenceNumbers =
//	        		generatePoRepo.findVendorPoNumberInvoiceEway(poNumber);
	        generatePoRepo.findVendorPoNumberInvoiceEwayNew(poNumber);

	        referenceNumbers.forEach(System.out::println);
	        
	        
	        return ResponseEntity.ok(Map.of(
	                "referenceNumbers",      referenceNumbers
	             
	        ));
	    }
	    
	    
	    @GetMapping("/get-all-customer-po-numbers-invoice-eway")
	    public ResponseEntity<?>  getAllCustomerPoNumbersByPOInvoiceEway(HttpServletRequest request) {
	    	setDatabaseContextFromHeader(request);
	    	dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
	        DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));
	        System.out.println("Current DB set to: " + request.getHeader("X-DB-Name"));
//	        return ResponseEntity.ok(poService.getAllPurchaseOrders());
	        
	        
	        
	        List<String> poNumbers =
	        		generatePoRepo.findCustomerPoNumberInvoiceEway();

	        poNumbers.forEach(System.out::println);
	        
	        
	        return ResponseEntity.ok(Map.of(
	                "poNumbers",      poNumbers
	             
	        ));
	    }
//	    
	    @GetMapping("/items-by-vendor-po-no")
	    public ResponseEntity<?> getItemsByVendorPoNumber(@RequestParam String vendorPoNumber,HttpServletRequest request) {
	    	setDatabaseContextFromHeader(request);
	    	dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
	        DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));
	        System.out.println("Current DB set to: " + request.getHeader("X-DB-Name"));
	        
	        
//	        Optional<GeneratePo> optionalProduct = Optional.ofNullable(generatePoRepo.findByVendorPoNumber(vendorPoNumber));
//
//	        
//	        if (optionalProduct.isPresent()) {
//	            List<GeneratePoProduct> items = optionalProduct.get().getItems();
//	            System.out.println("items values");
//	            
//	            items.forEach(System.out::println);
//	            return ResponseEntity.ok(items);
//	        } else {
//	            return ResponseEntity.status(HttpStatus.NOT_FOUND)
//	                    .body("Generated PO Product not found for referenceNo: " + vendorPoNumber);
//	        }
//	        
//	        
	    
//	        if (gpo == null) {
//	            return ResponseEntity.status(HttpStatus.NOT_FOUND)
//	                    .body("Generated PO not found for vendorPoNumber: " + vendorPoNumber);
//	        }
//
//	        gpo.getItems().forEach(g->{
//	        	System.out.println( gpo.getItems());
//	        	});
////	        GeneratePoItemsEddPageDto items = new GeneratePoItemsEddPageDto(
////	                gpo.getVendorPoNumber(),
////	                gpo.getItems(),
////	        );
//	        List<GeneratePoProduct> items = gpo.getItems();
//	        return ResponseEntity.ok(items);
	        
	        
//	        ===================
	        GeneratePo gpo = generatePoRepo.findByVendorPoNumber(vendorPoNumber);
	        List<GeneratePoItemsEddPageDto.GeneratePoProductDto> dtoItems = gpo.getItems()
	                .stream()
	                .map(p -> {
	                    GeneratePoItemsEddPageDto.GeneratePoProductDto dto = new GeneratePoItemsEddPageDto.GeneratePoProductDto();
	                    dto.setItemId(p.getItemId());
	                    dto.setDescription(p.getDescription());
	                    dto.setPartNo(p.getPartNo());
	                    dto.setModelNo(p.getModelNo());
	                    dto.setOem(p.getOem());  // You can map only required OEM fields if needed
	                    dto.setItemType(p.getItemType());
	                    dto.setQty(p.getQty());
	                    dto.setUnitPrice(p.getUnitPrice());
	                    dto.setTotalPrice(p.getTotalPrice());
	                    dto.setAddDate(p.getAddDate());
	                    dto.setEddDate(p.getEddDate());
	                    dto.setEddQty(p.getEddQty());
	                    dto.setAddQty(p.getAddQty());
	                    dto.setAddQtyAccepted(p.getAddQtyAccepted());
	                    dto.setAddQtyRejected(p.getAddQtyRejected());
	                    return dto;
	                }).toList();

	            // Wrap in DTO
	            GeneratePoItemsEddPageDto responseDto = new GeneratePoItemsEddPageDto();
	            responseDto.setVendorPoNumber(gpo.getVendor().getName());
	            responseDto.setItems(dtoItems);

	            return ResponseEntity.ok(responseDto);
	        
	    }
	    
	    
	    @GetMapping("/load-all-items-of-vendor-po-invoice")
	    public ResponseEntity<?> getAllItemsOfVendorPoInvoice(HttpServletRequest request) {
	    	setDatabaseContextFromHeader(request);
	    	dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
	        DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));
	        System.out.println("Current DB set to: " + request.getHeader("X-DB-Name"));
	        
	                
	        
//	        ===================
//	        GeneratePo gpo = generatePoRepo.findByVendorPoNumber(vendorPoNumber);
	        
//	        List<GeneratePoItemsEddPageDto.GeneratePoProductDto> dtoItems = gpo.getItems()
//	                .stream()
//	                .map(p -> {
//	                    GeneratePoItemsEddPageDto.GeneratePoProductDto dto = new GeneratePoItemsEddPageDto.GeneratePoProductDto();
//	                    dto.setItemId(p.getItemId());
//	                    dto.setDescription(p.getDescription());
//	                    dto.setPartNo(p.getPartNo());
//	                    dto.setModelNo(p.getModelNo());
//	                    dto.setOem(p.getOem());  // You can map only required OEM fields if needed
//	                    dto.setItemType(p.getItemType());
//	                    dto.setQty(p.getQty());
//	                    dto.setUnitPrice(p.getUnitPrice());
//	                    dto.setTotalPrice(p.getTotalPrice());
//	                    dto.setAddDate(p.getAddDate());
//	                    dto.setEddDate(p.getEddDate());
//	                    dto.setEddQty(p.getEddQty());
//	                    dto.setAddQty(p.getAddQty());
//	                    dto.setAddQtyAccepted(p.getAddQtyAccepted());
//	                    dto.setAddQtyRejected(p.getAddQtyRejected());
//	                    return dto;
//	                }).toList();

	            // Wrap in DTO
//	            GeneratePoItemsEddPageDto responseDto = new GeneratePoItemsEddPageDto();
//	            responseDto.setVendorPoNumber(gpo.getVendor().getName());
//	            responseDto.setItems(dtoItems);
	            
	           
//	        	List<VendorPoInvoice> vpi=vendorPoInvoiceRepository.findAll();

//	            return ResponseEntity.ok(responseDto);
//	            return ResponseEntity.ok(vpi);
//	            return vpi.stream().map(this::convertToDto).collect(Collectors.toList());
	            
	            
	            List<VendorPoInvoiceDTO> dtos = vendorPoInvoiceService.getAllInvoices();
	            return ResponseEntity.ok(dtos);
	    }
	    
//	    
//	    
//	   
//	    
//	    
//	    
//	  	
//	    @GetMapping("/po-unique-distributors")
////	    @Transactional
////	    public List<GeneratePoProductViewDTO> distributorList(HttpServletRequest request) {
//	    	  public ResponseEntity<List<AfterGeneratePoProductViewDTO>> distributorList(HttpServletRequest request) {
//	    	System.out.println("coming till here for all disti");
//	    	
//	    	setDatabaseContextFromHeader(request);
//	    	dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
//	        DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));
//	        System.out.println("Current DB set to: " + request.getHeader("X-DB-Name"));
//	    	System.out.println("coming till here from amc distri list");
//	    	 return ResponseEntity.ok(poService.getAllPurchaseOrdersAfterPoGenerate());
//	    }
//	    
//	    @GetMapping("/po-unique-distributors/issue-po-challan")
////	    @Transactional
////	    public List<GeneratePoProductViewDTO> distributorList(HttpServletRequest request) {
//	    	  public ResponseEntity<List<AfterGeneratePoProductViewDTO>> distributorListIssuePoChallan(HttpServletRequest request) {
//	    	System.out.println("coming till here for all disti");
//	    	
//	    	setDatabaseContextFromHeader(request);
//	    	dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
//	        DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));
//	        System.out.println("Current DB set to: " + request.getHeader("X-DB-Name"));
//	    	System.out.println("coming till here from amc distri list");
//	    	 return ResponseEntity.ok(poService.getAllPurchaseOrdersAfterPoGenerateIssuePoChallan());
//	    }
//	    @Autowired
//	    private GeneratePoProductRepository generatepoRepository;
//	    
//	    @GetMapping("/print-some-previous-code/{poId}")
//	    public ResponseEntity<byte[]> printPurchaseOrder(@PathVariable Long poId, HttpServletRequest request) throws Exception {
//	        // 1. Set DB context
//	        String dbName = request.getHeader("X-DB-Name");
//	        dataSourceConfig.registerNewDataSource(dbName);
//	        DatabaseContextHolder.setCurrentDb(dbName);
//
//	        System.out.println("Current DB set to: " + dbName);
//
//	        // 2. Fetch PO
//	        GeneratedPoProduct po = generatepoRepository.findById(poId)
//	                .orElseThrow(() -> new RuntimeException("Purchase Order not found with ID: " + poId));
//
//	        // 3. Prepare parameters
//	        Map<String, Object> parameters = new HashMap<>();
////	        parameters.put("referenceNo", po.getReferenceNo());
////	        parameters.put("referenceNo", po.getReferenceNo());
//            parameters.put("parameter1", "Reference No"+po.getReferenceNo());
////            parameters.put("distributorName", po.getDistributorName());
//            parameters.put("parameter2", po.getDistributorName());
////            parameters.put("gemPoNumber", po.getGemPo());
//            parameters.put("parameter3", po.getGemPo());
////            parameters.put("totalAmount", po.getTotal());
//            parameters.put("parameter4", po.getTotal());
////            parameters.put("gst", po.getGst());
//            parameters.put("parameter5", po.getGst());
////            parameters.put("gstAmount", po.getGstAmount());
//            parameters.put("parameter6", po.getGstAmount());
////            parameters.put("grandTotal", po.getGrandTotal());
//            parameters.put("parameter7", po.getGrandTotal());
////            parameters.put("note", po.getNote());
//            parameters.put("parameter8", po.getNote());
//
//	        // 4. DataSource for items (IMPORTANT)
//	        JRBeanCollectionDataSource itemsDataSource = new JRBeanCollectionDataSource(po.getItems()); // must be a list
//	        parameters.put("ItemDataSource", itemsDataSource);  // match this with your .jrxml field name
//
//	        // 5. Load and fill reportC:\Ignitia_ERP_Files\Print\Purchase_Order
//	        InputStream jasperStream = new ClassPathResource("/reports/Purchase_Order.jasper").getInputStream();
////	        InputStream jasperStream = new ClassPathResource("C://Ignitia_ERP_Files/Print/Purchase_Order/Purhchase_order.jasper").getInputStream();
////	        InputStream jasperStream = new FileInputStream("C:\\Ignitia_ERP_Files\\Print\\Purchase_Order\\Purhchase_order.jasper");
//	        JasperPrint jasperPrint = JasperFillManager.fillReport(jasperStream, parameters, new JREmptyDataSource());
//
//	        // 6. Export to PDF
//	        byte[] pdfBytes = JasperExportManager.exportReportToPdf(jasperPrint);
//
//	        // 7. Prepare response
//	     // ✅ Correct Response with headers
//	        HttpHeaders headers1 = new HttpHeaders();
//	        headers1.setContentType(MediaType.APPLICATION_PDF);
//	        headers1.setContentDisposition(ContentDisposition.builder("inline")
//	                .filename("purchase_order_" + poId + ".pdf")
//	                .build());
//
//	        return new ResponseEntity<>(pdfBytes, headers1, HttpStatus.OK);
//	    }
//	    
//	    
//	    
	    @PostMapping("/files/upload")
	    public Map<String, String> uploadPdf(@RequestParam MultipartFile file) throws IOException {
	        if (file.isEmpty() || !"application/pdf".equals(file.getContentType())) {
	            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "PDF only");
	        }
	 
	      
	   // TODO externalise
	        Files.createDirectories(FilePathConstants.rootFilesUpload);

	        String safeName = System.currentTimeMillis() + "__" +
	                          StringUtils.cleanPath(file.getOriginalFilename());
	        Path dest = FilePathConstants.rootFilesUpload.resolve(safeName);
	        file.transferTo(dest);

	        // The FE only needs the absolute path string
	        return Map.of("path", dest.toString());
	    }
	    
	    @GetMapping("/fetch-distributors-poc")
	    public List<Map<String, Object>> getVendorsForPoc(HttpServletRequest request) {
	        setDatabaseContextFromHeader(request);
	        dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
	        DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));
	        System.out.println("Current DB set to: " + request.getHeader("X-DB-Name"));

	        return generatePoService.getAllVendorsNamesWithId();
	    }
	    
	    @GetMapping("/get-all-po-numbers-poc")
	    public ResponseEntity<?> getAllDistributorsPO(
//	            @RequestParam String gemPo,
	            @RequestParam String vendor,
	            HttpServletRequest requestHttp) {
	    	

	        setDatabaseContextFromHeader(requestHttp);
	        dataSourceConfig.registerNewDataSource(requestHttp.getHeader("X-DB-Name"));
	        DatabaseContextHolder.setCurrentDb(requestHttp.getHeader("X-DB-Name"));

	        List<String> poNumberList =
//	                issuedPoChallanRepository.findDistinctDistributors();
//	        issuedPoChallanRepository.findGemByDistributor(distributor);
	        		generatePoRepo.findPoNumberByVendor(vendor);

	        poNumberList.forEach(System.out::println);
	        return ResponseEntity.ok(Map.of(
//	                "issuedPo",      referenceNo,
	                "po_numbers",    poNumberList
	        ));
	    }
	    
	    
	    @Transactional
	    @PutMapping("/request-cancellation")
	    public ResponseEntity<?> requestCancellation(@RequestParam String vendorPoNumber,
	    		@RequestParam(required = false) String cancelReason,
	    		@RequestParam(required = false) String cancelUserName,
	                                                 HttpServletRequest requestHttp) {
	        try {
	        	
	        	
	        	System.out.println("Vendor po number "+vendorPoNumber);
	            // ✅ Set database dynamically from header
	            setDatabaseContextFromHeader(requestHttp);
	            dataSourceConfig.registerNewDataSource(requestHttp.getHeader("X-DB-Name"));
	            DatabaseContextHolder.setCurrentDb(requestHttp.getHeader("X-DB-Name"));

	            System.out.println("Current DB set to: " + requestHttp.getHeader("X-DB-Name"));
	            System.out.println("=== Cancelling Vendor PO Number for the selected Distributor ===");

	            if (vendorPoNumber == null || vendorPoNumber.isBlank()) {
	                System.err.println("ERROR: Vendor PO Number is missing");
	                return ResponseEntity.badRequest().body("Vendor PO Number is required.");
	            }

	            GeneratePo gpo = generatePoRepo.findByVendorPoNumber(vendorPoNumber);
//	            String analysisId="";
	            AtomicReference<String> analysisId = new AtomicReference<>("");

	            if (gpo == null) {
	                System.err.println("ERROR: No GeneratePo found for vendorPoNumber = " + vendorPoNumber);
	                return ResponseEntity.status(HttpStatus.NOT_FOUND)
	                        .body("No GeneratePo found for vendorPoNumber: " + vendorPoNumber);
	            }

	            boolean entered=false;
	            // ✅ Set genStatus = null for related AnalysisPoProduct items
	            if (gpo.getItems() != null && !gpo.getItems().isEmpty()) {
	                gpo.getItems().forEach(item -> {
	                	
	                    String analysisProductItemId = item.getAnalysisProductItemId().getItemId();
	                    System.out.println("AnalysisPoProduct IDS"+analysisProductItemId);

	                    analysisPoProductRepository.findById(analysisProductItemId).ifPresent(analysisItem -> {
	                        analysisItem.setGenStatus(null);
	                        analysisPoProductRepository.save(analysisItem);
	                       System.out.println("updating analysis id status ");
//	                       analysisId=analysisItem.getAnalysisPO().getAnalysisId();
	                       analysisId.set(analysisItem.getAnalysisPO().getAnalysisId());
	                    });
	                });
	            }
	            analysisPoRepository.findById(analysisId.get()).ifPresent(analysis -> {
                    analysis.setGenStatus("S");
                    analysisPoRepository.save(analysis);
                   System.out.println("updating analysis id status ");
//                   analysisId=analysisItem.getAnalysisPO().getAnalysisId();

                });

	            gpo.setStatus("cancelled");
	            gpo.setCancelReason(cancelReason);
	            gpo.setCancelUserName(cancelUserName);
	            System.out.println("✅ Vendor PO [" + vendorPoNumber + "] cancellation request processed successfully.");
	            System.out.println("✅ CANCEL REASON [" + cancelReason + "] cancellation request processed successfully.");
	            System.out.println("✅ CANCEL USER NAME[" + cancelUserName + "] cancellation request processed successfully.");
	            return ResponseEntity.ok("Vendor PO cancellation request processed successfully.");

	        } catch (Exception e) {
	            e.printStackTrace();
	            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
	                    .body("Error while processing cancellation request: " + e.getMessage());
	        }
	    }
	    
	    
}

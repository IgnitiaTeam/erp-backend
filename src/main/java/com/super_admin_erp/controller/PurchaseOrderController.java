package com.super_admin_erp.controller;

import java.io.File;
import java.io.IOException;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.time.LocalDate;
import java.util.Collections;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.super_admin_erp.config.DataSourceConfig;
import com.super_admin_erp.config.DatabaseContextHolder;
import com.super_admin_erp.config.FilePathConstants;
import com.super_admin_erp.dto.ApiResponsePO;
import com.super_admin_erp.dto.ApiResponsePurchaseOrder;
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
import com.super_admin_erp.exceptions.DuplicateFieldException;
import com.super_admin_erp.interfaces.PoNumberWithTypeQuery;
import com.super_admin_erp.model.FinancialYear;
import com.super_admin_erp.model.PurchaseOrder;
import com.super_admin_erp.repository.PurchaseOrderRepository;
import com.super_admin_erp.service.FinancialYearService;
import com.super_admin_erp.service.PurchaseOrderReportService;
import com.super_admin_erp.service.PurchaseOrderService;

import jakarta.servlet.http.HttpServletRequest;

@RestController
@RequestMapping("/api/purchase-order")
public class PurchaseOrderController extends BaseController {
	
	@Autowired
    private DataSourceConfig dataSourceConfig;

////	//	local
//	    private final String UPLOAD_DIR = "C:/tempUploads/";
//	    private final String RFP_DIR = "C:/tempUploads/";
//	    private final String BID_DIR = "C:/tempUploads/";
//	    private static final Path ALLOWED_ROOT = Paths.get("C:/tempUploads").toAbsolutePath().normalize();
//	    
//// 	    server
//	    private final String UPLOAD_DIR = "/home/agray/Desktop/tempUploads/";
//	    private final String RFP_DIR =    "/home/agray/Desktop/tempUploads/" ;
//	    private final String BID_DIR = "/home/agray/Desktop/tempUploads/" ;
//	    private static final Path ALLOWED_ROOT = Paths.get("/home/agray/Desktop/tempUploads/").toAbsolutePath().normalize();
	    
	    
	   
//	  
	    
	    
	    @Autowired
	    private PurchaseOrderService service;
	    @Autowired
	    
	    private PurchaseOrderReportService reportService;
	    
	    @Autowired
	    private PurchaseOrderRepository purchaseOrderRepository;
	    @PostMapping("/upload")
	    public UploadPdfResponse uploadPdf(@RequestParam("file") MultipartFile file, @RequestParam("poType") String poType ,HttpServletRequest request) throws IOException {
	        
	    	String filePath = FilePathConstants.UPLOAD_DIR + file.getOriginalFilename();
	    	System.out.println("filePath----"+filePath);
	    	System.out.println("filePath----"+filePath);
	    	
	        Files.copy(file.getInputStream(), Paths.get(filePath), StandardCopyOption.REPLACE_EXISTING);
	        return service.processPdf(filePath,poType);
	    }

	    
//	    @PostMapping("/save")
//	    public ResponseEntity<ApiResponsePO> save(@RequestBody PurchaseOrderDto dto, @RequestParam("poType") String poType, @RequestParam("editFlag") String editFlag ,HttpServletRequest request) {
//	    	
//	    	
//	        
//	    	try {
//	            setDatabaseContextFromHeader(request);
//	            dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
//	            DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));
//	            System.out.println("poTYPE"+poType);
//	          
//	            System.out.println("edit Flag "+editFlag);
//	            
//	            ApiResponsePO body=null ;
//	            if(editFlag.equalsIgnoreCase("false"))
//	            {
//	            body = service.savePurchaseOrder(dto, poType);
////	            return ResponseEntity.ok(body);
//	            }
//	            else if(editFlag.equalsIgnoreCase("true"))
//	            {
////	            	dto.getProductDetails().forEach(po_item_row ->{
////	            		System.out.println("item description"+po_item_row.getDescription());
////	            		System.out.println("item description"+po_item_row.getQuantity());
////	            	});
//	            	
////	            	directly prinitng 
//	            	System.out.println("Dto In Controller"+dto);
//	            	
////	            	dto.getProductDetails().forEach(po_item_row -> {
//	            		dto.getAmcDetails().forEach(po_item_row -> {
//	            	    for (Field field : po_item_row.getClass().getDeclaredFields()) {
//	            	        field.setAccessible(true); // allow private field access
//	            	        try {
//	            	            System.out.println(field.getName() + " = " + field.get(po_item_row));
//	            	        } catch (IllegalAccessException e) {
//	            	            e.printStackTrace();
//	            	        }
//	            	    }
//	            	});
//	            	body = service.updatePurchaseOrder(dto, poType);
////	            	return ResponseEntity.ok(body);
//	            }
//	            return ResponseEntity.ok(body);
//	            
//
//	        } catch (DuplicateFieldException dup) {
//	            return ResponseEntity.status(HttpStatus.CONFLICT)
//	                                 .body(new ApiResponsePO(false, dup.getMessage()));
//
//	        } catch (Exception ex) {
//	            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
//	                                 .body(new ApiResponsePO(false, "Something went wrong"));
//	        }
//	       
//	    }
	    
	    
	    
	    @PostMapping("/save")
	    public ResponseEntity<ApiResponsePO> save(
	            @RequestBody PurchaseOrderDto dto,
	            @RequestParam("poType") String poType,
	            @RequestParam("editFlag") String editFlag,
	            HttpServletRequest request) {

	        try {
	            setDatabaseContextFromHeader(request);
	            dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
	            DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));

	            ApiResponsePO body = null;

	            if (editFlag.equalsIgnoreCase("false")) {
	                body = service.savePurchaseOrder(dto, poType);
	            } else if (editFlag.equalsIgnoreCase("true")) {
	                body = service.updatePurchaseOrder(dto, poType);
	            }

	            return ResponseEntity.ok(body);

	        } 
	        catch (DuplicateFieldException dup) {
	            return ResponseEntity.status(HttpStatus.CONFLICT)
	                    .body(new ApiResponsePO(false, dup.getMessage()));
	        } 
	        catch (DataIntegrityViolationException dive) {
	            // ✅ Catch FK constraint errors specifically
	            String message = dive.getRootCause() != null
	                    ? dive.getRootCause().getMessage()
	                    : dive.getMessage();

	            // Optional: Clean message for clarity
	            if (message != null && message.contains("violates foreign key constraint")) {
	                message = "Cannot delete PO item because it is linked with Analysis Product data.";
	            }

	            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
	                    .body(new ApiResponsePO(false, message));
	        } 
	        catch (Exception ex) {
	            ex.printStackTrace();
	            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
	                    .body(new ApiResponsePO(false, ex.getMessage() != null ? ex.getMessage() : "Something went wrong"));
	        }
	    }
	    
	    
	    @PostMapping("/saveCombined")
//	    public ResponseEntity<String> save(@RequestBody List<PoAnalysisRecevingDTO> details,HttpServletRequest request) {
	    	public ResponseEntity<String> saveCombined(@RequestBody PurchaseOrderCombinedDTO details,HttpServletRequest request) throws Exception {
	    	setDatabaseContextFromHeader(request);
	    	dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
	        DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));
	        System.out.println("Current DB set to: " + request.getHeader("X-DB-Name"));
	        // access request.getPoType(), request.getProducts()
//	        String poType= poRepository.getTypeByPoNumber(details.getPoNumber());
//	        System.out.println("getting Type"+poType);
	        
	        service.savePurchaseOrderCombined(details);
	        return ResponseEntity.ok("Saved successfully");
	        
	        
	    }
	    
	    
	    
	    @GetMapping("/all")
	    public List<PurchaseOrder> getAllPurchaseOrders(HttpServletRequest request) {
	    	setDatabaseContextFromHeader(request);
	    	dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
	        DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));
	        System.out.println("Current DB set to: ssssssssssssssss " + request.getHeader("X-DB-Name"));
	       
	        List<PurchaseOrder> orders = purchaseOrderRepository.findAll();

	        // Print each PurchaseOrder using System.out.println
	        for (PurchaseOrder order : orders) {
	            System.out.println("Shubhammmmmmmmmmm"+order);
	        }
	        return purchaseOrderRepository.findAll();
	    }

	 // Get all PO Numbers for dropdown
	    @GetMapping("/all-po-numbers")
	    public ApiResponsePurchaseOrder getAllPoNumbers(HttpServletRequest request) {
	    	setDatabaseContextFromHeader(request);
	    	dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
	        DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));
	        System.out.println("Current DB set to: " + request.getHeader("X-DB-Name"));
	        List<String> poNumbers = service.getAllPoNumbers();
	        return new ApiResponsePurchaseOrder(true, "PO Numbers fetched", poNumbers);
	    }
	    
	 // Get all PO Numbers for dropdown with po number and po type
	    @GetMapping("/all-po-numbers-with-types")
	    public ApiResponsePurchaseOrder getAllPoNumbersWithType(HttpServletRequest request) {
	        setDatabaseContextFromHeader(request);
	        dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
	        DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));
	        System.out.println("Current DB set to: " + request.getHeader("X-DB-Name"));

	        List<PoNumberWithTypeQuery> poNumbers = service.getAllPoNumbersWithType();
	        return new ApiResponsePurchaseOrder(true, "PO Numbers fetched", poNumbers);
	    }
	    
	    
	    
//	    getting po for product, product+amc
	    @GetMapping("/all-po-numbers-product")
	    public ApiResponsePurchaseOrder getAllPoNumbersProduct(HttpServletRequest request) {
	    	setDatabaseContextFromHeader(request);
	    	dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
	        DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));
	        System.out.println("Current DB set to: " + request.getHeader("X-DB-Name"));
	        List<String> poNumbers = service.getPoNumbersProduct();
	        
	        poNumbers.forEach(System.out::print);
	        return new ApiResponsePurchaseOrder(true, "PO Numbers fetched", poNumbers);
	    }
	    
	    
	    @GetMapping("/all-po-numbers-product-analysed")
	    public ApiResponsePurchaseOrder getAllPoNumbersProductAnalysed(HttpServletRequest request) {
	    	setDatabaseContextFromHeader(request);
	    	dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
	        DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));
	        System.out.println("Current DB set to: " + request.getHeader("X-DB-Name"));
	        List<String> poNumbers = service.getPoNumbersProductAnalysed();
	        
	        poNumbers.forEach(System.out::print);
	        return new ApiResponsePurchaseOrder(true, "PO Numbers fetched", poNumbers);
	    }
	    
//	 gettting po for amc, product+amc    
	    @GetMapping("/all-po-numbers-amc")
	    public ApiResponsePurchaseOrder getAllPoNumbersAMC(HttpServletRequest request) {
	    	setDatabaseContextFromHeader(request);
	    	dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
	        DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));
	        System.out.println("Current DB set to: " + request.getHeader("X-DB-Name"));
	        List<String> poNumbers = service.getPoNumbersAmc();
	        poNumbers.forEach(System.out::print);
	        return new ApiResponsePurchaseOrder(true, "PO Numbers fetched", poNumbers);
	    }



	    // Get details by PO Number
	    
	    
	    @GetMapping("/by-po-number/{poNumber}")
	    public ApiResponsePurchaseOrder getByPoNumber11(@PathVariable String poNumber,HttpServletRequest request) {
	    	setDatabaseContextFromHeader(request);
	    	dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
	        DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));
	        System.out.println("Current DB set to: " + request.getHeader("X-DB-Name"));
	        System.out.println("XXXXXXXXXXXXPO NUMBER"+poNumber);
	        System.out.println("XXXXXXXXXXXXPO NUMBER"+poNumber);
	        System.out.println("XXXXXXXXXXXXPO NUMBER"+poNumber);
	        System.out.println("XXXXXXXXXXXXPO NUMBER"+poNumber);
	        System.out.println("XXXXXXXXXXXXPO NUMBER"+poNumber);
	        System.out.println("XXXXXXXXXXXXPO NUMBER"+poNumber);
	        PurchaseOrderDto dto = service.getByPoNumber(poNumber);
	        return new ApiResponsePurchaseOrder(true, "Data fetched", dto);
	    }
	    
	    
//	    @GetMapping("/by-organisation-ministry/{organisationMinistry}")
//	    public ApiResponsePurchaseOrder getByOrganisationMinistry(@PathVariable String organisationMinistry,HttpServletRequest request) {
//	    	setDatabaseContextFromHeader(request);
//	    	dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
//	        DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));
//	        System.out.println("Current DB set to: " + request.getHeader("X-DB-Name"));
//	        PurchaseOrderDto dto = service.getByOrganisationMinistry(organisationMinistry);
//	        return new ApiResponsePurchaseOrder(true, "Data fetched", dto);
//	    }
	    
	    
	    
//		 26-08-2025 commented 12:50PM
//	    @GetMapping("/searchmodel")
//	    public List<PurchaseOrderViewDto> searchByModel(@RequestParam String model,HttpServletRequest request) {
//	    	setDatabaseContextFromHeader(request);
//	    	dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
//	        DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));
//	        System.out.println("Current DB set to: " + request.getHeader("X-DB-Name"));
//	        return service.searchByModel(model);
//	    }
//		 26-08-2025 commented 12:50PM 
//	    @GetMapping("/searchbrand")
//	    public List<PurchaseOrderViewDto> searchByBrand(@RequestParam("brand") String model,HttpServletRequest request) {
//	    	setDatabaseContextFromHeader(request);
//	    	dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
//	        DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));
//	        System.out.println("Current DB set to: " + request.getHeader("X-DB-Name"));
//	        
//	        return service.searchByBrand(model);
//	    }
	    
	    
//	    @GetMapping("/searchAll")
//	    public List<PurchaseOrderViewDto> searchByAll(@RequestParam("model") String model
//	    											,@RequestParam("brand") String brand
//	    											,@RequestParam("productName") String productName)
//	    {
//	    	return service.searchByBrand(model);
//	    }
	    
	    
//		 26-08-2025 commented 12:50PM
//	    @GetMapping("/searchAll")
//	    public List<PurchaseOrderViewDto> searchAll(
//	    			@RequestParam(required = false) String model,
//	    			@RequestParam(required = false) String brand,
//	    			@RequestParam(required = false) String productName,
//	    			@RequestParam(required = false) String fromDate,
//	    			@RequestParam(required = false) String toDate, HttpServletRequest request) {
//	    	setDatabaseContextFromHeader(request);
//	    	dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
//	        DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));
//	        System.out.println("Current DB set to: " + request.getHeader("X-DB-Name"));
//    return service.searchByAll(model, brand, productName, fromDate, toDate);
//}

	    private String emptyToNull(String s){
	        return (s == null || s.trim().isEmpty()) ? null : s.trim();
	    }
	    
	    @GetMapping("/searchAllFields")
	    public List<PurchaseOrderViewDto> searchAll(
	    			@RequestParam(required = false) String model,
	    			@RequestParam(required = false) String brand,
	    			@RequestParam(required = false) String productName,
	    			@RequestParam(required = false) String poNumber,
	    			@RequestParam(required = false) String fromDate,
	    			@RequestParam(required = false) String toDate,HttpServletRequest request
	    			) {
	    	setDatabaseContextFromHeader(request);
	    	dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
	        DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));
	        System.out.println("Current DB set to: " + request.getHeader("X-DB-Name"));
	    
	    	System.out.println("controller fromdate"+fromDate);
	    	System.out.println("controller todate"+toDate);
	    	
//	    	   model       = emptyToNull(model);
//	    	    brand       = emptyToNull(brand);
//	    	    productName = emptyToNull(productName);
//	    	    poNumber    = emptyToNull(poNumber);
//	    	    fromDate    = emptyToNull(fromDate);
//	    	    toDate      = emptyToNull(toDate);

    return service.searchByAllFields(model, brand, productName,poNumber,fromDate,toDate );
}
//	    26-08-2025 commented 12:50PM
	    @GetMapping("/searchAllFieldsGem")
//						    public List<PurchaseOrderViewDtoSno> searchAllFieldsGem( 
//						    		public List<PoAnalysisFetchPoOrderDTO> searchAllFieldsGem( 
						    				public List<PoAnalysisFetchPoOrderNewDto> searchAllFieldsGem( 
						    		@RequestParam(required = false) String poNumber,HttpServletRequest request)
	    {
	    	setDatabaseContextFromHeader(request);
	    	dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
	        DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));
	        System.out.println("Current DB set to: " + request.getHeader("X-DB-Name"));
	    
	    	System.out.println("PO NUMBER FROM LINE ITME BUFURCATION "+poNumber);
    return service.searchByAllFieldsGem(poNumber);
}
	    
//	    [[[[[[[[[[[[[[[[[[[[[Nikhil; new code on dec 30]]]]]]]]]]]]]]]]]]]]]
	    @GetMapping("/job-work")
	    public List<PoJobWorkDto> getJobWorkByPoNumber(
	            @RequestParam String poNumber,
	            HttpServletRequest request) {

	        setDatabaseContextFromHeader(request);
	        dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
	        DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));
	        System.out.println("Current DB set to: " + request.getHeader("X-DB-Name"));

	        System.out.println("Fetching Job Work for PO Number: " + poNumber);
	        return service.getJobWorkDetailsByPoNumber(poNumber);
	    }
//[[[[[[[[[[[[[code end]]]]]]]]]]]]]	    
	    @GetMapping("/searchAllFieldsGemCombine")
//	    public List<PurchaseOrderViewDtoSno> searchAllFieldsGem( 
//	    		public List<PoAnalysisFetchPoOrderDTO> searchAllFieldsGem( 
	    				public List<PoAnalysisFetchPoOrderNewDto> searchAllFieldsGemCombine( 
	    		@RequestParam(required = false) String poNumber,HttpServletRequest request)
{
setDatabaseContextFromHeader(request);
dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));
System.out.println("Current DB set to: " + request.getHeader("X-DB-Name"));

System.out.println("PO NUMBER FROM LINE ITME BUFURCATION "+poNumber);
return service.searchByAllFieldsGemCombine(poNumber);
}
	    
	    @GetMapping("/searchAllFieldsGemUpdate")
//	    public List<PurchaseOrderViewDtoSno> searchAllFieldsGem( 
//	    		public List<PoAnalysisFetchPoOrderDTO> searchAllFieldsGem( 
	    				public List<PoAnalysisUpdateFetchPoOrderNewDto> searchAllFieldsGemUpdate( 
	    		@RequestParam(required = false) String poNumber,HttpServletRequest request)
{
setDatabaseContextFromHeader(request);
dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));
System.out.println("Current DB set to: " + request.getHeader("X-DB-Name"));

System.out.println("PO NUMBER FROM LINE ITME BUFURCATION "+poNumber);
return service.searchByAllFieldsGemUpdate(poNumber);
}
	    
	    @GetMapping("/searchAllFieldsGemMerge")
//	    public List<PurchaseOrderViewDtoSno> searchAllFieldsGem( 
//	    		public List<PoAnalysisFetchPoOrderDTO> searchAllFieldsGem( 
//	    				public List<PoAnalysisFetchPoOrderNewDto> searchAllFieldsGemMerge( 
	    						public List<PoAnalysisFetchPoOrderDTO> searchAllFieldsGemMerge( 
	    		@RequestParam(required = false) String poNumber,HttpServletRequest request)
{
setDatabaseContextFromHeader(request);
dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));
System.out.println("Current DB set to: " + request.getHeader("X-DB-Name"));

System.out.println("PO NUMBER FROM LINE ITME BUFURCATION "+poNumber);
return service.searchByAllFieldsGemMerge(poNumber);
}
	    
//	    26-08-2025 commented 12:50PM
	    @GetMapping("/searchAllFieldsGemAmc")
//	    public List<PurchaseOrderViewDtoSnoAmc> searchAllFieldsGemAmc(
	    		public List<PoAnalysisFetchPoOrderAMCDTO> searchAllFieldsGemAmc(
	    			@RequestParam(required = false) String poNumber,HttpServletRequest request
	    			) {
	    	setDatabaseContextFromHeader(request);
	    	dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
	        DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));
	        System.out.println("Current DB set to: " + request.getHeader("X-DB-Name"));
	    	System.out.println("PO NUMBER FROM AMC AMCLINE ITME BUFURCATION "+poNumber);
    return service.searchByAllFieldsGemAmc(poNumber);
}
	    
	    @GetMapping("/files/{folder}/{filename:.+}")
	    public ResponseEntity<Resource> downloadFile(
	            @PathVariable String folder,
	            @PathVariable String filename,
	            HttpServletRequest request) throws IOException {
	    	setDatabaseContextFromHeader(request);
	    	dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
	        DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));
	        System.out.println("Current DB set to: " + request.getHeader("X-DB-Name"));
	        Path filePath = Paths.get("uploads", folder, filename).normalize();
	        Resource resource = new UrlResource(filePath.toUri());

	        if (resource.exists()) {
	            String contentType = request.getServletContext().getMimeType(resource.getFile().getAbsolutePath());
	            if (contentType == null) {
	                contentType = "application/octet-stream";
	            }

	            return ResponseEntity.ok()
	                    .contentType(MediaType.parseMediaType(contentType))
	                    .header(HttpHeaders.CONTENT_DISPOSITION, "inline; filename=\"" + resource.getFilename() + "\"")
	                    .body(resource);
	        } else {
	            return ResponseEntity.notFound().build();
	        }
	    }

	    
	    @PostMapping("/upload/rfp")
	    public ResponseEntity<String> uploadRfp(@RequestParam("file") MultipartFile file,HttpServletRequest request) {
	    	
	    	setDatabaseContextFromHeader(request);
	    	dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
	        DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));
	        System.out.println("Current DB set to: " + request.getHeader("X-DB-Name"));System.out.println("coming in rfp");
	        return saveFile(file, FilePathConstants.RFP_DIR);
	    }

	    @PostMapping("/upload/po")
	    public ResponseEntity<String> uploadPO(@RequestParam("file") MultipartFile file,HttpServletRequest request) {
	    	
	    	setDatabaseContextFromHeader(request);
	    	dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
	        DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));
	        System.out.println("Current DB set to: " + request.getHeader("X-DB-Name"));System.out.println("coming in rfp");
	        return saveFile(file, FilePathConstants.PO_DIR);
	    }
	    @PostMapping("/upload/bid")
	    public ResponseEntity<String> uploadBid(@RequestParam("file") MultipartFile file,HttpServletRequest request) {
	    	setDatabaseContextFromHeader(request);
	    	dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
	        DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));
	        System.out.println("Current DB set to: " + request.getHeader("X-DB-Name"));
	    	System.out.println("coming in bid");
	    	return saveFile(file,FilePathConstants.BID_DIR);
	    }
	    @PostMapping("/upload/poConsignee")
	    public ResponseEntity<String> uploadPoConsignee(@RequestParam("file") MultipartFile file,HttpServletRequest request) {
	    	setDatabaseContextFromHeader(request);
	    	dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
	        DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));
	        System.out.println("Current DB set to: " + request.getHeader("X-DB-Name"));
	    	System.out.println("coming in bid");
	    
	    	return saveFile(file, FilePathConstants.BID_DIR);
	    }
	    
	    private ResponseEntity<String> saveFile(MultipartFile file, String folderPath) {
	        try {
	            String uploadDir = folderPath;
	            File dir = new File(uploadDir);

	            if (!dir.exists()) {
	                dir.mkdirs();
	            }

	            String filePath = uploadDir + File.separator + file.getOriginalFilename();
	            System.out.println("Uploading to: " + filePath);

	            file.transferTo(new File(filePath));

	            String relativePath = folderPath + file.getOriginalFilename();
	            return ResponseEntity.ok(relativePath);

	        } catch (Exception e) {
	            e.printStackTrace();
	            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
	                    .body("Upload failed: " + e.getMessage());
	        }
	    }
	    private ResponseEntity<String> saveFileBid(MultipartFile file, String folderPath) {
	        try {
//	            String uploadDir = System.getProperty("user.dir") + File.separator + folderPath;
	            String uploadDir = "/home/agray/Desktop/tempUploads/bid/";
	            File dir = new File(uploadDir);
	            if (!dir.exists()) dir.mkdirs();

	            String filePath = uploadDir + File.separator + file.getOriginalFilename();
	            file.transferTo(new File(filePath));

	            // Return relative path (to be stored in DB)
	            String relativePath = folderPath + file.getOriginalFilename();
	            return ResponseEntity.ok(relativePath);

	        } catch (IOException e) {
	            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Upload failed");
	        }
	    }
	    
	 // Fixed root we allow (change to your own folder)


	    @GetMapping("/download-file")
	    public ResponseEntity<Resource> download(@RequestParam("path") String rawPath) throws IOException {

	        // 1. Decode the URL‑encoded path
	        String decoded = URLDecoder.decode(rawPath, StandardCharsets.UTF_8);

	        // 2. Normalise -> prevents ../../ tricks
	        Path target = Paths.get(decoded).toAbsolutePath().normalize();

	        // 3. Security: must stay inside ALLOWED_ROOT
	        if (!target.startsWith(FilePathConstants.ALLOWED_ROOT)) {
	            return ResponseEntity.status(403).body(null); // forbidden
	        }
	        if (!Files.exists(target) || Files.isDirectory(target)) {
	            return ResponseEntity.notFound().build();
	        }

	        // 4. Build Resource
	        Resource resource = new UrlResource(target.toUri());

	        // 5. Guess content type (default = generic binary)
	        String contentType = Files.probeContentType(target);
	        if (!StringUtils.hasText(contentType)) {
	            contentType = MediaType.APPLICATION_OCTET_STREAM_VALUE;
	        }

	        // 6. Stream as "attachment" -> forces browser download
	        return ResponseEntity.ok()
	                .contentType(MediaType.parseMediaType(contentType))
	                .header(HttpHeaders.CONTENT_DISPOSITION,
	                        "attachment; filename=\"" + target.getFileName().toString() + "\"")
	                .body(resource);
	    }
	    
	    @GetMapping("/next-id")
	    public ResponseEntity<Long> nextId(HttpServletRequest req) {
	        setDatabaseContextFromHeader(req);
	        dataSourceConfig.registerNewDataSource(req.getHeader("X-DB-Name"));
	        DatabaseContextHolder.setCurrentDb(req.getHeader("X-DB-Name"));

	        return ResponseEntity.ok(service.getNextId());
//	        return ResponseEntity.ok(Map.of(
////	                "issuedPo",      referenceNo,
//	                "distributorsList",    distributorsList
//	        ));
	    }
	    
//	    from pdi controller for sending data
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
//	        List<String> distributorsList =
//	                issuedPoChallanRepository.findDistinctDistributors();
//
//	        distributorsList.forEach(System.out::println);
//	        return ResponseEntity.ok(Map.of(
////	                "issuedPo",      referenceNo,
//	                "distributorsList",    distributorsList
//	        ));
//	    }
	    

	    /* === 2. Single record by id (for Prev/Next buttons) */
	    @GetMapping("/{id}")
	    public ResponseEntity<PurchaseOrderDto> byId(@PathVariable String id,
	                                                 HttpServletRequest req) {
	        setDatabaseContextFromHeader(req);
	        dataSourceConfig.registerNewDataSource(req.getHeader("X-DB-Name"));
	        DatabaseContextHolder.setCurrentDb(req.getHeader("X-DB-Name"));

	        return ResponseEntity.ok(service.getById(id));
	    }
	    
	    
	    @GetMapping("/GemPoDetails")
	    public ResponseEntity<PurchaseOrderDto> byGemPo(@RequestParam("gemPo") String gemPo,
	                                                 HttpServletRequest req) {
	    	 System.out.println("shubham GEM PO DETAILS");
	        setDatabaseContextFromHeader(req);
	        dataSourceConfig.registerNewDataSource(req.getHeader("X-DB-Name"));
	        DatabaseContextHolder.setCurrentDb(req.getHeader("X-DB-Name"));

	       
	        return ResponseEntity.ok(service.getbyGemPo(gemPo));
	    }
	    
	    
	    @GetMapping("/search")
	    public ResponseEntity<?> searchPurchaseOrders(
	            @RequestParam(required = false) String poNumber,
	            @RequestParam(required = false) String productName,
	            @RequestParam(required = false) String model,
	            @RequestParam(required = false) String brand,
	            @RequestParam(required = false) String description,
	            @RequestParam(required = false) String buyerAddress,
	            @RequestParam(required = false) String buyerContact,
	            @RequestParam(required = false) String fromDate,
	            @RequestParam(required = false) String toDate,
	            HttpServletRequest request
	    ) {
//	        setDatabaseContextFromHeader(request);
//	        return ResponseEntity.ok(service.finalSearchPurchaseOrders(poNumber, productName, model, brand,
//	                description, buyerAddress, buyerContact, fromDate, toDate));
	        
	        
	    	 try {
	    	        setDatabaseContextFromHeader(request);

	    	        List<PurchaseOrder> list = service.finalSearchPurchaseOrders(
	    	            poNumber, productName, model, brand, description, buyerAddress, buyerContact, fromDate, toDate
	    	        );

	    	        list.forEach(System.out::println);
	    	        return ResponseEntity.ok(list); // ✅ Always return List<PurchaseOrder>

	    	    } catch (Exception e) {
	    	        e.printStackTrace();
	    	        // Return empty list still as 200, OR send proper error
	    	        return ResponseEntity.ok(Collections.emptyList());  // Not ideal, but avoids Angular error
	    	    }
	    }

//	    @DeleteMapping("/{id}")
	    @DeleteMapping("/delete")
//	    public ResponseEntity<?> deletePO(@PathVariable String id, HttpServletRequest request) {
	   	public ResponseEntity<?> deletePO(@RequestParam String poNumber, HttpServletRequest request) {
	        setDatabaseContextFromHeader(request);
	        System.out.println("coming iside delte");
	        System.out.println("ID to be deleted"+poNumber);
	        service.deleteById(poNumber);
//	        return ResponseEntity.ok("Deleted");
//	        return ResponseEntity.ok(Map.of("message", "PO deleted successfully"));
	        return ResponseEntity.ok(Map.of("Delete",    "DEleted"));
	    }
	    
	    
	    
	    
	    @GetMapping("/by-ponumber/{poNumber}")
	    public ResponseEntity<PurchaseOrderDto> getByPoNumber(@PathVariable String poNumber, HttpServletRequest request) {
	        setDatabaseContextFromHeader(request);
//	        dataSourceConfig.registerNewDataSource(request);
	        System.out.println("Current DB set to: " + request.getHeader("X-DB-Name"));
	        System.out.println("ZZZZZZZZZZZZZZZZZZzPO NUMBER"+poNumber);
	        System.out.println("ZZZZZZZZZZZZZZZZZZzPO NUMBER"+poNumber);
	        System.out.println("ZZZZZZZZZZZZZZZZZZzPO NUMBER"+poNumber);
	        PurchaseOrderDto dto = service.getByPoNumber(poNumber);
	        return ResponseEntity.ok(dto);
	    }
	    
//	    @GetMapping("/by-ponumber/all-details/{poNumber}")
	    @GetMapping("/by-ponumber/all-details")
//	    public ResponseEntity<PurchaseOrderAllDto> getByPoNumberAllDetails(@PathVariable String poNumber, HttpServletRequest request) {
	    	public ResponseEntity<PurchaseOrderAllDto> getByPoNumberAllDetails(@RequestParam String poNumber, HttpServletRequest request) {
	        setDatabaseContextFromHeader(request);
//	        dataSourceConfig.registerNewDataSource(request);
	        System.out.println("Current DB set to: " + request.getHeader("X-DB-Name"));
	        System.out.println("ZZZZZZZZZZZZZZZZZZzPO NUMBER"+poNumber);
	        System.out.println("ZZZZZZZZZZZZZZZZZZzPO NUMBER"+poNumber);
	        System.out.println("ZZZZZZZZZZZZZZZZZZzPO NUMBER"+poNumber);
	        PurchaseOrderAllDto dto = service.getByPoNumberNewdto(poNumber);
	        return ResponseEntity.ok(dto);
	    }
	    
//	    new reports functions 28-08-2025
	    @Autowired
	    private FinancialYearService fyService;
	    @GetMapping("/financial-years")
	    public List<FinancialYear> financialYears(HttpServletRequest request) {
	    	System.out.println("+++++++++++getting fincnacil years");
	    	setDatabaseContextFromHeader(request);
	    	dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
	        DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));
	        System.out.println("Current DB set to: " + request.getHeader("X-DB-Name")); 
	        return fyService.getAll();
	    }
	    
	    //report functions
	    @GetMapping("/purchase-orders")
	    public List<PurchaseOrderReportRow> listByFY(
	            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
	            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate,
	            HttpServletRequest request
	            
	    ) {
	    	setDatabaseContextFromHeader(request);
	    	dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
	        DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));
	        System.out.println("Current DB set to: " + request.getHeader("X-DB-Name")); 
	        System.out.println("list BY FINANCIAL YEAR" + request.getHeader("X-DB-Name")); 
	        System.out.println("FY STart data"+startDate+"END DATE"+endDate);
	        return reportService.getByDateRange(startDate, endDate);
	    }

//	    @GetMapping("/purchase-orders/search")
//	    public List<PurchaseOrderReportRow> search(
//	            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
//	            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate,
//	            @RequestParam(required = false) String poNumber,
//	            @RequestParam(required = false) String customerName,
//	            @RequestParam(required = false) String customerDepartment,
//	            @RequestParam(required = false) String customerType,
//	            @RequestParam(required = false) String poType,
//	            @RequestParam(required = false) String itemDescription,
//	            @RequestParam(required = false) String amcDescription,
//	            @RequestParam(required = false) String consigneeName, 
//	            HttpServletRequest request
//	    ) {
//	    	setDatabaseContextFromHeader(request);
//	    	dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
//	        DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));
//	        System.out.println("Current DB set to: " + request.getHeader("X-DB-Name")); 
//	        return reportService.search(startDate, endDate, poNumber, customerName, customerDepartment,
//	                customerType, poType, itemDescription, amcDescription, consigneeName);
//	    }
	    
	    @GetMapping("/purchase-orders/search")
	    public List<PurchaseOrderReportRow> search(
	            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
	            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate,
	            @RequestParam(required = false) String poNumber,
	            @RequestParam(required = false) String customerName,
	            @RequestParam(required = false) String customerDepartment,
	            @RequestParam(required = false) String customerType,
	            @RequestParam(required = false) String poType,
	            @RequestParam(required = false) String itemDescription,
	            @RequestParam(required = false) String amcDescription,
	            @RequestParam(required = false) String consigneeName, 
	            HttpServletRequest request
	    ) {
	    	setDatabaseContextFromHeader(request);
	    	dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
	        DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));
	        System.out.println("Current DB set to: " + request.getHeader("X-DB-Name")); 
	        return reportService.search(startDate, endDate, poNumber, customerName, customerDepartment,
	                customerType, poType, itemDescription, amcDescription);
	    }
	    
	    
	    @GetMapping("/by-fy")
	    public ResponseEntity<List<PurchaseOrderReportRow>> getPurchaseOrdersByFinancialYear(
	            @RequestParam("startDate") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
	            @RequestParam("endDate") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate,
	            HttpServletRequest request) {

	    	setDatabaseContextFromHeader(request);
	    	dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
	        DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));
	        System.out.println("Current DB set to: " + request.getHeader("X-DB-Name"));
	        
	        List<PurchaseOrderReportRow> report = service.getReportByFinancialYear(startDate, endDate);
	        return ResponseEntity.ok(report);
	    }
	    
	    @GetMapping("/search/cust-with-item")
	    public ResponseEntity<List<PurchaseOrderReportRow>> searchPurchaseOrders(
	            @RequestParam(required = false) String poNumber,
	            @RequestParam(required = false) String poType,
	            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
	            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate,
	            @RequestParam(required = false) String customerName,
	            @RequestParam(required = false) String customerDepartment,
	            @RequestParam(required = false) String itemDescription,
	            @RequestParam(required = false) String amcDescription) {

	        List<PurchaseOrderReportRow> result =
	                service.searchPurchaseOrders(poNumber, poType, startDate, endDate,
	                        customerName, customerDepartment, itemDescription, amcDescription);

	        return ResponseEntity.ok(result);
	    }
	    
	    
	    @GetMapping("/user-home-operations-data")
	    public String getMethodName(HttpServletRequest request ) {
	    	setDatabaseContextFromHeader(request);
	    	dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
	        DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));
	        
	        int total_pending_pos=0;
	        
	        
	    	return new String();
	    }
	    
	    // NIkhil new code
	    @GetMapping("/by-customer/{customerId}")
	    public ResponseEntity<List<PoNumberWithTypeQuery>> getPoNumbersByCustomerId(
	            @PathVariable String customerId, 
	            HttpServletRequest request) {
	    	
	    	// 1. Set Database Context (CRITICAL for multi-tenancy)
	        setDatabaseContextFromHeader(request);
	        dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
	        DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));
	        
	        System.out.println("Current DB set to: " + request.getHeader("X-DB-Name"));
	        System.out.println("Fetching PO numbers directly via Repository for Customer ID: " + customerId);
	     
	        try {
	            // 2. Direct Repository Call (Assuming findByCustomerId exists)
	            List<PoNumberWithTypeQuery> poList = purchaseOrderRepository.findPoDetailsByCustomerId(customerId);
	            
	            if (poList.isEmpty()) {
	                return ResponseEntity.ok(Collections.emptyList());
	            }
	            return ResponseEntity.ok(poList);
	            
	        } catch (Exception e) {
	            System.err.println("Error fetching PO numbers for customer " + customerId + ": " + e.getMessage());
	            // Return 500 status on failure
	            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
	        }
	    }
	    
//	  [[[[[[[[[[[[[[[[[[[[new delete code 24 jan 2026]]]]]]]]]]]]]]]]]]]]
	    
	 // ✅ DELETE PRODUCT ITEM (po_item)
	    @DeleteMapping("/po/product/{poItemId}")
	    public ResponseEntity<String> deletePoProductItem(
	            @PathVariable String poItemId,
	            HttpServletRequest request) {

	        setDatabaseContextFromHeader(request);
	        dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
	        DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));

	        String msg = service.deletePoProductItem(poItemId);

	        // ✅ If analysed message, return 409 conflict
	        if (msg.toLowerCase().contains("already analysed")) {
	            return ResponseEntity.status(409).body(msg);
	        }

	        return ResponseEntity.ok(msg);
	    }


	    // ✅ DELETE AMC ITEM (po_item_amc)
	    @DeleteMapping("/po/amc/{poItemId}")
	    public ResponseEntity<String> deletePoAmcItem(
	            @PathVariable String poItemId,
	            HttpServletRequest request) {

	        setDatabaseContextFromHeader(request);
	        dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
	        DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));

	        System.out.println("Deleting AMC PO Item: " + poItemId);

	        service.deletePoAmcItem(poItemId);

	        return ResponseEntity.ok("AMC item deleted successfully");
	    }


	    // ✅ DELETE JOB WORK (po_job_work)
	    @DeleteMapping("/po/job-work/{poJobWorkId}")
	    public ResponseEntity<String> deletePoJobWork(
	            @PathVariable String poJobWorkId,
	            HttpServletRequest request) {

	        setDatabaseContextFromHeader(request);
	        dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
	        DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));

	        String msg = service.deletePoJobWork(poJobWorkId);

	        if (msg.toLowerCase().contains("already analysed")) {
	            return ResponseEntity.status(409).body(msg);
	        }

	        return ResponseEntity.ok(msg);
	    }

//	    [[[[[[[[[[[[[[[[[[[[[[new code 27 jan 2026]]]]]]]]]]]]]]]]]]]]]]
	    
	   

	    @GetMapping("/jobwork/{poNumber}")
	    public List<PoJobWorkDto> getJobWorkByPoNumberAnalysis(
	            @PathVariable String poNumber,
	            HttpServletRequest request
	    ) {
	        setDatabaseContextFromHeader(request);
	        dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
	        DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));

	        return service.getJobWorkByPoNumber(poNumber);
	    }


}

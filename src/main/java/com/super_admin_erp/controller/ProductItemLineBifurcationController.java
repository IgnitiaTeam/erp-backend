package com.super_admin_erp.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.super_admin_erp.config.DataSourceConfig;
import com.super_admin_erp.config.DatabaseContextHolder;
import com.super_admin_erp.dto.ApiResponse;
import com.super_admin_erp.dto.PoAnalysisRecevingDTO;
import com.super_admin_erp.dto.PoAnalysisUpdatingDTO;
import com.super_admin_erp.model.AnalysisPo;
import com.super_admin_erp.repository.AnalysisPoRepository;
import com.super_admin_erp.repository.ProductItemLineBifurcationRepository;
import com.super_admin_erp.repository.PurchaseOrderRepository;
import com.super_admin_erp.service.ProductItemLineBifurcationService;

import jakarta.servlet.http.HttpServletRequest;

@RestController
@RequestMapping("/api/product-bifurcation")
public class ProductItemLineBifurcationController  extends BaseController {

	@Autowired
    private DataSourceConfig dataSourceConfig;
	 private final ProductItemLineBifurcationService service;
	 
	 @Autowired
	    private ProductItemLineBifurcationRepository repository;
	 
	 @Autowired
	 private PurchaseOrderRepository poRepository;

	    public ProductItemLineBifurcationController(ProductItemLineBifurcationService service) {
	        this.service = service;
	    }


	    
	    @PostMapping("/save")
//	    public ResponseEntity<String> save(@RequestBody List<PoAnalysisRecevingDTO> details,HttpServletRequest request) {
	    	public ResponseEntity<String> save(@RequestBody PoAnalysisRecevingDTO details,HttpServletRequest request) {
	    	setDatabaseContextFromHeader(request);
	    	dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
	        DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));
	        System.out.println("Current DB set to: " + request.getHeader("X-DB-Name"));
	        // access request.getPoType(), request.getProducts()
	        String poType= poRepository.getTypeByPoNumber(details.getPoNumber());
	        System.out.println("getting Type"+poType);
	        
	        service.saveAnalysis(details,poType);
	        return ResponseEntity.ok("Saved successfully");
	    }
	    
	    
	    
	    
	   
	    
//	    @PostMapping("/update-product")
////	    public ResponseEntity<String> save(@RequestBody List<PoAnalysisRecevingDTO> details,HttpServletRequest request) {
//	    	public ResponseEntity<String> updateAnalysisProduct(@RequestBody PoAnalysisUpdatingDTO details,HttpServletRequest request) {
//	    	setDatabaseContextFromHeader(request);
//	    	dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
//	        DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));
//	        System.out.println("Current DB set to: " + request.getHeader("X-DB-Name"));
//	        // access request.getPoType(), request.getProducts()
//	        String poType= poRepository.getTypeByPoNumber(details.getPoNumber());
//	   
//	        System.out.println("getting Type"+poType);
//	        
//	        
//	        service.updateAnalysis(details,poType);
//	        
//	       
//	     
////	    	service.saveAll(items);
//	        return ResponseEntity.ok("Saved successfully");
//	    }
	    
//	    @PostMapping("/update-amc")
////	    public ResponseEntity<String> save(@RequestBody List<PoAnalysisRecevingDTO> details,HttpServletRequest request) {
//	    	public ResponseEntity<String> updateAnalysisAmc(@RequestBody PoAnalysisUpdatingDTO details,HttpServletRequest request) {
//	    	setDatabaseContextFromHeader(request);
//	    	dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
//	        DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));
//	        System.out.println("Current DB set to: " + request.getHeader("X-DB-Name"));
//	        // access request.getPoType(), request.getProducts()
//	        String poType= poRepository.getTypeByPoNumber(details.getPoNumber());
//	   
//	        System.out.println("getting Type"+poType);
//	        
//	        
//	        service.updateAnalysis(details,poType);
//	        
//	       
//	     
////	    	service.saveAll(items);
//	        return ResponseEntity.ok("Saved successfully");
//	    }
	    
//	    @PostMapping("/update-project")
////	    public ResponseEntity<String> save(@RequestBody List<PoAnalysisRecevingDTO> details,HttpServletRequest request) {
//	    	public ResponseEntity<String> updateAnalysisProject(@RequestBody PoAnalysisUpdatingDTO details,HttpServletRequest request) {
//	    	setDatabaseContextFromHeader(request);
//	    	dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
//	        DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));
//	        System.out.println("Current DB set to: " + request.getHeader("X-DB-Name"));
//	        // access request.getPoType(), request.getProducts()
//	        String poType= poRepository.getTypeByPoNumber(details.getPoNumber());
//	   
//	        System.out.println("getting Type"+poType);
//	        
//	        
//	        service.updateAnalysisProject(details,poType);
//	        
//	       
//	     
////	    	service.saveAll(items);
//	        return ResponseEntity.ok("Saved successfully");
//	    }
//	    
//	    commented 8:50 AM 3-9-25
//	    @GetMapping("/by-gem")
//	    public ResponseEntity<List<PoAnalysis>> getByGemNumber(@RequestParam String gemNumber,HttpServletRequest request) {
//	    	setDatabaseContextFromHeader(request);
//	    	dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
//	        DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));
//	        System.out.println("Current DB set to: " + request.getHeader("X-DB-Name"));
//	        return ResponseEntity.ok(repository.findByPoNumber(gemNumber));
//	    }

//	    commented 8:50 AM 3-9-25
//	    @GetMapping("/by-distributor")
//	    public ResponseEntity<List<PoAnalysis>> getByDistributor(@RequestParam String distributor,HttpServletRequest request) {
//	       
//	    	setDatabaseContextFromHeader(request);
//	    	dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
//	        DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));
//	        System.out.println("Current DB set to: " + request.getHeader("X-DB-Name"));
//	    	return ResponseEntity.ok(repository.findByVendor(distributor));
//	    }
	    
	    
	    
//	    commented 8:50 AM 3-9-25
//	    @GetMapping("/distributors")
//	    public ResponseEntity<List<String>> getAllDistributors(HttpServletRequest request) {
//	    	setDatabaseContextFromHeader(request);
//	    	dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
//	        DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));
//	        System.out.println("Current DB set to: " + request.getHeader("X-DB-Name"));
//	        return ResponseEntity.ok(repository.findDistinctDistributors());
//	    }

//	    @GetMapping("/all")
//	    public ResponseEntity<List<PoAnalysis>> getAll(HttpServletRequest request) {
//	    	setDatabaseContextFromHeader(request);
//	    	dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
//	        DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));
//	        System.out.println("Current DB set to: " + request.getHeader("X-DB-Name"));
//	        return ResponseEntity.ok(repository.findAll());
//	    }
	    
//	    @GetMapping("/get-all-analysis-list")
//	    public List<String> getAllAnalysisList(  HttpServletRequest request) {
//	        setDatabaseContextFromHeader(request);
//	        dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
//	        DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));
////        
////	        List<String> analysisList=deliveryChallanReceiptService.getDeliveryChallanNosByPo(po);
//	        List<String> analysisList=service.getDeliveryChallanNosByPo(po);
//	        
//	        return analysisList;
//	    }

	    @GetMapping("/get-all-analysis-list")
		 public List<Map<String, Object>> getAllAnalysisList(HttpServletRequest request)
	    {
		     setDatabaseContextFromHeader(request);
		     dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
		     DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));
		     
		     return service.getAnalysisIdWithPoNumber();
		 }
	    @GetMapping("/get-all-analysis-list-with-customers")
		 public List<Map<String, Object>> getAllAnalysisListWithCustomers(HttpServletRequest request)
	    {
		     setDatabaseContextFromHeader(request);
		     dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
		     DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));
		     return service.getAnalysisIdWithPoNumberWithCustomers();
		 }
	    
	    @GetMapping("/get-all-analysis-list-with-customers-with-category")
		 public List<Map<String, Object>> getAllAnalysisListWithCustomersWithCategory( @RequestParam String status ,HttpServletRequest request)
	    {
	    	
		     setDatabaseContextFromHeader(request);
		     dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
		     DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));
		     return service.getAnalysisIdWithPoNumberWithCustomersWithCategory(status); 
		     
		 }
	    
	    
//	    commented 8:50 AM 3-9-25
//	    @GetMapping("/allGems")
////	    public ResponseEntity<List<String>> getAllGems() {
//	    	public ResponseEntity<ApiResponse> getAllGems(HttpServletRequest request) {
//	    	setDatabaseContextFromHeader(request);
//	    	dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
//	        DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));
//	        System.out.println("Current DB set to: " + request.getHeader("X-DB-Name"));
//	    	
////	        return ResponseEntity.ok(repository.findDistinctGems());
//	    	 List<String> poNumbers = repository.findDistinctGems();
//	    	 
//
//	         ApiResponse response = new ApiResponse("success", "PO numbers fetched successfully", poNumbers);
//	         
//	         return ResponseEntity.ok(response);
//	    	
//	    	
//	    	
//	    	
////	        return ResponseEntity.ok(repository.findDistinctGems());
//	    }
	    
	    @GetMapping("/get-all-po-numbers")
	    public ResponseEntity<ApiResponse> getAllPoNumbersAnalysed(HttpServletRequest request) {
	    	setDatabaseContextFromHeader(request);
	    	dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
	        DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));
	    			 List<Object[]> rows = repository.getPoNumbersPoType();

	    			    List<Map<String, Object>> poNumbers = rows.stream()
	    			        .map(r -> Map.of("poNumber", r[0], "poType", r[1]))
	    			        .toList();

	         ApiResponse response = new ApiResponse("success", "PO numbers fetched successfully", poNumbers);
	         
	         return ResponseEntity.ok(response);

	    }


//	    @GetMapping("/get-vendors-product/{poNumber}")
	    @GetMapping("/get-vendors-product")
//	    public ResponseEntity<ApiResponse> getAllVendors(@PathVariable String poNumber,HttpServletRequest request) {
	    	public ResponseEntity<ApiResponse> getAllVendors(@RequestParam String poNumber,HttpServletRequest request) {
	    	setDatabaseContextFromHeader(request);
	    	dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
	        DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));
	        List<Object[]> rows = repository.findVendorsByPoNumberProduct(poNumber);

	        List<Map<String, Object>> vendors = rows.stream()
	            .map(r -> Map.of("vendorId", r[0], "vendorName", r[1]))
	            .toList();

	         ApiResponse response = new ApiResponse("success", "PO numbers fetched successfully", vendors);
	         
	         return ResponseEntity.ok(response);

	    }
	    
//	    @GetMapping("/get-vendors-amc/{poNumber}")
	    @GetMapping("/get-vendors-amc")
//	    public ResponseEntity<ApiResponse> getAllVendorsAmc(@PathVariable String poNumber,HttpServletRequest request) {
	    	public ResponseEntity<ApiResponse> getAllVendorsAmc(@RequestParam String poNumber,HttpServletRequest request) {
	    	setDatabaseContextFromHeader(request);
	    	dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
	        DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));
	        List<Object[]> rows = repository.findVendorsByPoNumberAmc(poNumber);

	        List<Map<String, Object>> vendors = rows.stream()
	            .map(r -> Map.of("vendorId", r[0], "vendorName", r[1]))
	            .toList();

	         ApiResponse response = new ApiResponse("success", "PO numbers fetched successfully", vendors);
	         
	         return ResponseEntity.ok(response);

	    }
	    
//	    @GetMapping("/get-vendors-project/{poNumber}")
	    @GetMapping("/get-vendors-project")
//	    public ResponseEntity<ApiResponse> getAllVendorspeoject(@PathVariable String poNumber,HttpServletRequest request) {
	    	public ResponseEntity<ApiResponse> getAllVendorspeoject(@RequestParam String poNumber,HttpServletRequest request) {
	    	setDatabaseContextFromHeader(request);
	    	dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
	        DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));
	        List<Object[]> rows = repository.findVendorsByPoNumberProject(poNumber);

	        List<Map<String, Object>> vendors = rows.stream()
	            .map(r -> Map.of("vendorId", r[0], "vendorName", r[1]))
	            .toList();

	         ApiResponse response = new ApiResponse("success", "PO numbers fetched successfully", vendors);
	         
	         return ResponseEntity.ok(response);

	    }
	    
	    
	    
//	    @GetMapping("/get-all-detailTableDataProduct/{analysisId}")
//	    public List<String> getAllDeliveryChallanNos( @PathVariable String analysisId, HttpServletRequest request) {
//	        setDatabaseContextFromHeader(request);
//	        dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
//	        DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));
////        
//	        List<String> deliveryChallanNos=deliveryChallanReceiptService.getDeliveryChallanNosByPo(po);
//	        
//	        return deliveryChallanNos;
//	    }
	    
	    
	    @GetMapping("/get-all-detailTableDataProduct/{analysisId}")
		 public List<Map<String, Object>> getAlldetailTableDataProduct( @PathVariable String analysisId, HttpServletRequest request)
	    {
		     setDatabaseContextFromHeader(request);
		     dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
		     DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));
		     
		     return service.getAlldetailAnalysisProduct(analysisId);
		 }
	    
	    @GetMapping("/get-all-detailTableDataAmc/{analysisId}")
		 public List<Map<String, Object>> getAlldetailTableDataAmc( @PathVariable String analysisId, HttpServletRequest request)
	    {
		     setDatabaseContextFromHeader(request);
		     dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
		     DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));
		     
		     return service.getAlldetailAnalysisAmc(analysisId);
		 }
	    
//	    commented 8:50 AM 3-9-25
//	    @GetMapping("/allGemsGenerate")
////	    public ResponseEntity<List<String>> getAllGems() {
//	    	public ResponseEntity<ApiResponse> getAllGemsGenerate(HttpServletRequest request) {
//	    	setDatabaseContextFromHeader(request);
//	    	dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
//	        DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));
//	        System.out.println("Current DB set to: " + request.getHeader("X-DB-Name"));
//	    	
//	        System.out.println("jjjjjjjjjjasodhsdoifugasdighsldgasdbgnasbdliugbasdliaysdgdfhasdlgi");
//	        
//	        
////	        return ResponseEntity.ok(repository.findDistinctGems());
//	    	 List<String> poNumbers = repository.findGemNosWhereGeneratedIsNull();
//
//	         ApiResponse response = new ApiResponse("success", "PO numbers fetched successfully", poNumbers);
//	         
//	         return ResponseEntity.ok(response);
//	    	
//	    	
//	    	
//	    	
////	        return ResponseEntity.ok(repository.findDistinctGems());
//	    }
	    
//	    commented 8:50 AM 3-9-25
//	    @GetMapping("/details/{vendorId}/{poNumber}")
////	    public ResponseEntity<List<ProductItemLineBifurcation>> getAllDetails(@RequestParam String distributor ,@RequestParam String gemNumber) {
////	    	public ResponseEntity<List<PoAnalysis>> getAllDetails(@PathVariable String distributor ,@PathVariable String gemNumber,HttpServletRequest request) {
//	    	public ResponseEntity<List<AnalysisPoProduct>> getAllDetails(@PathVariable String vendorId ,@PathVariable String poNumber,HttpServletRequest request) {
//	    	 System.out.println("Vendor ID: " + vendorId+ ", PO Number: " + poNumber);
//	    	 setDatabaseContextFromHeader(request);
//		    	dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
//		        DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));
//		        System.out.println("Current DB set to: " + request.getHeader("X-DB-Name"));
//		        
//		        List<AnalysisPoProduct> products = service.getProductsByPoAndVendor(poNumber, vendorId);
//
//	    	 return ResponseEntity.ok(products);
//	    }
	    
//	    @GetMapping("/get-products/{poNumber}/{vendorId}")
	    @GetMapping("/get-products")
//	    public ResponseEntity<ApiResponse> getProductsByPoAndVendor(@PathVariable String poNumber,@PathVariable String vendorId,HttpServletRequest request) 
	    public ResponseEntity<ApiResponse> getProductsByPoAndVendor(@RequestParam String poNumber,@RequestParam String vendorId,HttpServletRequest request) 
	    {

	        setDatabaseContextFromHeader(request);

//	        List<AnalysisPoProduct> products = service.getProductsByPoAndVendor(poNumber, vendorId);
	        List<Map<String, Object>> products = service.getProductsByPoAndVendor(poNumber, vendorId);

	        ApiResponse response = new ApiResponse("success", "Products fetched successfully", products);
	        return ResponseEntity.ok(response);
	    }
	    
//	    @GetMapping("/get-amc/{poNumber}/{vendorId}")
	    @GetMapping("/get-amc")
	    public ResponseEntity<ApiResponse> getAmcByPoAndVendor(
	            @RequestParam String poNumber,
	            @RequestParam String vendorId,
	            HttpServletRequest request) {

	        setDatabaseContextFromHeader(request);

//	        List<AnalysisPoProduct> products = service.getProductsByPoAndVendor(poNumber, vendorId);
	        List<Map<String, Object>> amcs = service.getAmcByPoAndVendor(poNumber, vendorId);

	        ApiResponse response = new ApiResponse("success", "Amc fetched successfully", amcs);
	        return ResponseEntity.ok(response);
	    }
	    
//	    @GetMapping("/get-project/{poNumber}/{vendorId}")
	    @GetMapping("/get-project")
	    public ResponseEntity<ApiResponse> getItemsByPoAndVendor(
	            @RequestParam String poNumber,
	            @RequestParam String vendorId,
	            HttpServletRequest request) {

	        setDatabaseContextFromHeader(request);

	        List<Map<String, Object>> items = service.getAllItemsByPoAndVendor(poNumber, vendorId);

	        ApiResponse response = new ApiResponse("success", "Items fetched successfully", items);
	        return ResponseEntity.ok(response);
	    }
	    
	    
//	    commented 8:50 AM 3-9-25
//	    @PutMapping("/update")
//	    public ResponseEntity<String> updateItems(@RequestBody List<ProductLineItemBifurcationDTO> items, HttpServletRequest request) {
//	        setDatabaseContextFromHeader(request);
//	        dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
//	        DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));
//	        System.out.println("Current DB set to: " + request.getHeader("X-DB-Name"));
//
//	        service.saveAll(items); // assuming saveAll handles both create and update
//	        return ResponseEntity.ok("Updated successfully");
//	    }
	    
	    
//	    [[[[[[[[[[[[[[[[NIkhil new code]]]]]]]]]]]]]]]]
	    
	    @PutMapping("/update-product")
	    public ResponseEntity<String> updateAnalysisProduct(
	            @RequestBody PoAnalysisUpdatingDTO details,
	            HttpServletRequest request) {

	        setDatabaseContextFromHeader(request);
	        dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
	        DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));

	        String poNumber = details.getPoNumber();
	        if (poNumber == null || poNumber.trim().isEmpty()) {
	            return ResponseEntity.badRequest().body("Error: PO Number is missing or empty");
	        }

	        String poType = poRepository.getTypeByPoNumber(poNumber.trim());
	        if (poType == null || poType.trim().isEmpty()) {
	            return ResponseEntity.badRequest().body("Error: PO type not found for " + poNumber);
	        }

	        service.upsertProductAnalysis(details, poType.trim());
	        return ResponseEntity.ok("Products updated successfully");
	    }
	    
	    @DeleteMapping("/product/{itemId}")
	    public ResponseEntity<String> deleteAnalysisProduct(
	            @PathVariable String itemId,
	            HttpServletRequest request) {

	        // Set DB context (same pattern as other APIs)
	        setDatabaseContextFromHeader(request);
	        dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
	        DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));

	        System.out.println("Deleting AnalysisPoProduct with itemId: " + itemId);

	        service.deleteAnalysisProduct(itemId);

	        return ResponseEntity.ok("Analysis product deleted successfully");
	    }
	    
	    
//	    [[[[[[[[[[[[[[[[[[[new amc analysis update code 23 jan 2026]]]]]]]]]]]]]]]]]]]
	    
	    @PutMapping("/update-amc")
	    public ResponseEntity<String> updateAnalysisAmc(
	            @RequestBody PoAnalysisUpdatingDTO details,
	            HttpServletRequest request) {

	        // ✅ DB Switch (Multi-tenant)
	        setDatabaseContextFromHeader(request);
	        dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
	        DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));

	        // ✅ Validate PO Number
	        String poNumber = details.getPoNumber();
	        if (poNumber == null || poNumber.trim().isEmpty()) {
	            return ResponseEntity.badRequest().body("Error: PO Number is missing or empty");
	        }

	        // ✅ Fetch PO Type
	        String poType = poRepository.getTypeByPoNumber(poNumber.trim());
	        if (poType == null || poType.trim().isEmpty()) {
	            return ResponseEntity.badRequest().body("Error: PO type not found for " + poNumber);
	        }

	        // ✅ AMC check (avoid calling AMC update for Product/Project)
	        if (!poType.trim().equalsIgnoreCase("Amc")) {
	            return ResponseEntity.badRequest()
	                    .body("Error: This endpoint supports only AMC PO type. Found: " + poType);
	        }

	        // ✅ Call AMC Upsert Service
	        service.upsertAmcAnalysis(details);

	        return ResponseEntity.ok("AMC updated successfully");
	    }


	    @DeleteMapping("/amc/{itemId}")
	    public ResponseEntity<String> deleteAnalysisAmc(
	            @PathVariable String itemId,
	            HttpServletRequest request) {

	        // ✅ Set DB context (same pattern)
	        setDatabaseContextFromHeader(request);
	        dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
	        DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));

	        System.out.println("Deleting AnalysisPoAmc with itemId: " + itemId);

	        service.deleteAnalysisAmc(itemId);

	        return ResponseEntity.ok("Analysis AMC deleted successfully");
	    }

//	    [[[[[[[[[[[[[[[[new code 27 jan 2026]]]]]]]]]]]]]]]]
	    
	    @PutMapping("/update-project")
	    public ResponseEntity<String> updateAnalysisProject(
	            @RequestBody PoAnalysisUpdatingDTO details,
	            HttpServletRequest request) {

	        setDatabaseContextFromHeader(request);
	        dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
	        DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));

	        String poNumber = details.getPoNumber();
	        if (poNumber == null || poNumber.trim().isEmpty()) {
	            return ResponseEntity.badRequest().body("Error: PO Number is missing or empty");
	        }

	        String poType = poRepository.getTypeByPoNumber(poNumber.trim());
	        if (poType == null || poType.trim().isEmpty()) {
	            return ResponseEntity.badRequest().body("Error: PO type not found for " + poNumber);
	        }

	        service.upsertProjectAnalysis(details, poType.trim());

	        return ResponseEntity.ok("Project updated successfully");
	    }


	    @GetMapping("/get-all-detailTableDataJobWork/{analysisId}")
	    public List<Map<String, Object>> getAllDetailTableDataJobWork(
	            @PathVariable String analysisId,
	            HttpServletRequest request
	    ) {
	        setDatabaseContextFromHeader(request);
	        dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
	        DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));

	        return service.getAllDetailAnalysisJobWork(analysisId);
	    }
	    
	    
//	    [[[[[[[[[[[[[[[[[[new code]]]]]]]]]]]]]]]]]]
	    
	    @Autowired
	    private AnalysisPoRepository analysisPoRepository;
	    
	    @GetMapping("/get-po/{analysisId}")
	    public ResponseEntity<?> getPoByAnalysis(@PathVariable String analysisId) {

	        AnalysisPo analysis = analysisPoRepository.findById(analysisId)
	                .orElseThrow(() -> new RuntimeException("Analysis not found"));

	        return ResponseEntity.ok(Map.of(
	                "poNumber", analysis.getPoNumber().getPoNumber()
	        ));
	    }
}

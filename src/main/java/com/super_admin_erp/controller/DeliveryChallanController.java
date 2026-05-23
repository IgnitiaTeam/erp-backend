package com.super_admin_erp.controller;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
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
import com.super_admin_erp.dto.DeliveryChallanDTO;
import com.super_admin_erp.dto.DeliveryChallanInfoDTO;
import com.super_admin_erp.dto.GeneratePoViewDto;
import com.super_admin_erp.model.CustomerOfficeMaster;
import com.super_admin_erp.model.DeliveryChallan;
import com.super_admin_erp.model.FinancialYear;
import com.super_admin_erp.model.GeneratePo;
import com.super_admin_erp.model.Stock;
import com.super_admin_erp.model.UserMenu;
import com.super_admin_erp.repository.DeliveryChallanRepository;
import com.super_admin_erp.repository.FinancialYearRepository;
import com.super_admin_erp.repository.StockRepository;
import com.super_admin_erp.service.DeliveryChallanReportService;
import com.super_admin_erp.service.DeliveryChallanService;
import com.super_admin_erp.service.StockService;

import jakarta.servlet.http.HttpServletRequest;

import org.springframework.http.ContentDisposition;
import org.springframework.http.HttpHeaders;

@RestController
@RequestMapping("/api/delivery-challan")
public class DeliveryChallanController extends BaseController{
//	        
	 @Autowired
	    private DataSourceConfig dataSourceConfig;
	 
//
	 @Autowired private DeliveryChallanService deliveryChallanService;
	 
	 @Autowired private StockRepository stockRepository;
	 
	 @Autowired private StockService stockService;
	 
	 @Autowired private FinancialYearRepository financialYearRepository;
	 
	 @Autowired
	 private DeliveryChallanRepository deliveryChallanRepository;
	 
	 @Autowired
	 private DeliveryChallanReportService deliveryChallanReportService;
	 
	 
//
//	 
//	 @PostMapping("/saveORignal")
//	 public ResponseEntity<byte[]> saveChallan(@RequestBody DeliveryChallanDTO dto, HttpServletRequest request) {
//	     setDatabaseContextFromHeader(request);
//	     dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
//	     DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));
//
//	     try {
//	         byte[] pdf = service.saveChallanAndGenerateReport(dto);
//
//	         HttpHeaders headers = new HttpHeaders();
//	         headers.setContentType(MediaType.APPLICATION_PDF);
//	         headers.setContentDisposition(ContentDisposition.builder("inline")
//	                 .filename("DeliveryChallan.pdf")
//	                 .build());
//
//	         return new ResponseEntity<>(pdf, headers, HttpStatus.OK);
//	     } catch (Exception e) {
//	         throw new RuntimeException("Error generating challan PDF: " + e.getMessage(), e);
//	     }
//	 }
//	 
//	 
//	 
//	 
//	 @PostMapping("/save")      //  POST /api/delivery-challan
//	    public ResponseEntity<String> createChallan(@RequestBody DeliveryChallanDTO dto,
//	                                              HttpServletRequest request) throws Exception {
//
//	        setDatabaseContextFromHeader(request);
//	        dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
//	        DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));
//
//	        String id = deliveryChallanService.saveChallan(dto);   //  <-- new service method
//	        return ResponseEntity.status(HttpStatus.CREATED).body(id);
//	    }
	 
	 
	//[[[[[[[[[[[[[[[[nikhil new code]]]]]]]]]]]]]]]]-21-Nov-2025
		 @PostMapping("/save")      //  POST /api/delivery-challan
		    public ResponseEntity<String> createChallan(@RequestBody DeliveryChallanDTO dto,
		                                              HttpServletRequest request) throws Exception {

		        setDatabaseContextFromHeader(request);
		        dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
		        DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));

		        String id = deliveryChallanService.saveChallan(dto);   //  <-- new service method
		        return ResponseEntity.status(HttpStatus.CREATED).body(id);
		    }
	 
	 
	 @PutMapping("/update-dc")      //  POST /api/delivery-challan
	    public ResponseEntity<String> updateChallan(@RequestBody DeliveryChallanDTO dto,
	                                              HttpServletRequest request) throws Exception {

	        setDatabaseContextFromHeader(request);
	        dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
	        DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));

	        String id = deliveryChallanService.updateChallan(dto);   //  <-- new service method
	        return ResponseEntity.status(HttpStatus.CREATED).body(id);
	    }
	 
//	 
//	 /** 2. PRINT ONLY – returns the PDF for an existing challan id */
//	    @GetMapping("/{id}/print")                      //  GET /api/delivery-challan/{id}/print
	    @GetMapping("/print")                      //  GET /api/delivery-challan/{id}/print
//	    public ResponseEntity<byte[]> printChallan(@PathVariable String id,HttpServletRequest request) throws Exception {
	    	public ResponseEntity<byte[]> printChallan(@RequestParam String challanId,HttpServletRequest request) throws Exception {

	        setDatabaseContextFromHeader(request);
	        dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
	        DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));

	        byte[] pdf = deliveryChallanService.generateChallanPdf(challanId);  //  <-- new service method

	        HttpHeaders headers = new HttpHeaders();
	        headers.setContentType(MediaType.APPLICATION_PDF);
	        headers.setContentDisposition(ContentDisposition
	                                      .inline()
	                                      .filename("DeliveryChallan_" + challanId + ".pdf")
	                                      .build());

	        return new ResponseEntity<>(pdf, headers, HttpStatus.OK);
	    }
//	 
	    
	    @GetMapping("/print-dc")                      //  GET /api/delivery-challan/{id}/print
	    public ResponseEntity<byte[]> printChallanDc(@RequestParam String id,
	                                               HttpServletRequest request) throws Exception {

	        setDatabaseContextFromHeader(request);
	        dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
	        DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));

	        byte[] pdf = deliveryChallanService.generateChallanPdf(id);  //  <-- new service method

	        HttpHeaders headers = new HttpHeaders();
	        headers.setContentType(MediaType.APPLICATION_PDF);
	        headers.setContentDisposition(ContentDisposition
	                                      .inline()
	                                      .filename("DeliveryChallan_" + id + ".pdf")
	                                      .build());

	        return new ResponseEntity<>(pdf, headers, HttpStatus.OK);
	    }
//
//	    @GetMapping("/next-number" )
//	    @GetMapping(value = "/next-number", produces = MediaType.TEXT_PLAIN_VALUE)
//	    public ResponseEntity<String> getNextNumber(HttpServletRequest request) {
//	    	System.out.println("coming till next-numberssssss");
//	        setDatabaseContextFromHeader(request);
//	        dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
//	        DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));
//	        System.out.println("printing the next chalan number "+deliveryChallanService.getNextChallanNo());
//	        return ResponseEntity.ok(deliveryChallanService.getNextChallanNo());
//	    }
	    
	    
//	    @GetMapping(value = "/next-deliveryChallan-number", produces = MediaType.TEXT_PLAIN_VALUE)
	    @GetMapping(value = "/next-deliveryChallan-number")
	    public ResponseEntity<Map<String, String>> getNextVendorPoNumber( @RequestParam String selectedYearId, HttpServletRequest request) {
	    	System.out.println("coming till next-numberssssss");
	        setDatabaseContextFromHeader(request);
	        dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
	        DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));
	      
	        
	        
	        FinancialYear fYear = financialYearRepository.findById(selectedYearId)
	                .orElseThrow(() -> new RuntimeException("Invalid Financial Year"));

	        String newDeliveryChallanNo = deliveryChallanService.getNextDeliveryChallanNo(fYear);

	        Map<String, String> response = new HashMap<>();
	        response.put("deliveryChallanNo", newDeliveryChallanNo);

	        return ResponseEntity.ok(response);

	    }
//
//	    @GetMapping("/distributors")
//	    public List<String> getUniqueDistributors(HttpServletRequest request) {
//	        setDatabaseContextFromHeader(request);
//	        dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
//	        DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));
//
//	        return stockRepository.findDistinctDistributors();
//	    }
	    

		  @GetMapping("/fetch-distributors-delivery-challan")
		    public List<Map<String, Object>> getVendorsForDeliveyChallan(HttpServletRequest request) {
		        setDatabaseContextFromHeader(request);
		        dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
		        DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));
		        System.out.println("Current DB set to: " + request.getHeader("X-DB-Name"));

		        return stockService.getAllVendorsNamesWithIdForDeliveryChallan();
		    }
	    
		  
		  @GetMapping("/get-all-po-numbers-delivery-challan")
		    public ResponseEntity<?> getAllDistributorsDeliveryChallan(
//		            @RequestParam String gemPo,
		            @RequestParam String vendor,
		            HttpServletRequest requestHttp) {
		    	

		        setDatabaseContextFromHeader(requestHttp);
		        dataSourceConfig.registerNewDataSource(requestHttp.getHeader("X-DB-Name"));
		        DatabaseContextHolder.setCurrentDb(requestHttp.getHeader("X-DB-Name"));

		        System.out.println("selected distributor ki value dekhko "+vendor);
		        
		        List<String> poNumberList =
//		                issuedPoChallanRepository.findDistinctDistributors();
//		        issuedPoChallanRepository.findGemByDistributor(distributor);
		        		stockRepository.findPoNumberByVendor(vendor);

		        poNumberList.forEach(System.out::println);
		        return ResponseEntity.ok(Map.of(
//		                "issuedPo",      referenceNo,
		                "po_numbers",    poNumberList
		        ));
		    }
		  
		  @GetMapping("/get-all-po-numbers-distinct-dc")
		    public ResponseEntity<?> getAllDistributorsDistinctsDeliveryChallan(HttpServletRequest requestHttp) {
		    	

		        setDatabaseContextFromHeader(requestHttp);
		        dataSourceConfig.registerNewDataSource(requestHttp.getHeader("X-DB-Name"));
		        DatabaseContextHolder.setCurrentDb(requestHttp.getHeader("X-DB-Name"));
		        
//		        
//		        List<String> poNumbersDc=stockRepository.findAllReceivedPoNumbers();
		        List<String> poNumbersDc=stockRepository.findAllPoNumbersIncomplete();
//		        List<String> poNumbersDc=stockRepository.findAllPoNumbersDistinctStockAndServiceStockIncomplete();
		        
//		        

//		        poNumberList.forEach(System.out::println);
		        return ResponseEntity.ok(Map.of(
//		                "issuedPo",      referenceNo,
		                "po_numbers",    poNumbersDc
		        ));
		    }
		  
	    
//
//	    @GetMapping("/po/by-distributor/{distributor}")
//	    public List<Map<String, Object>> getPoByDistributor(@PathVariable String distributor, HttpServletRequest request) {
//	        setDatabaseContextFromHeader(request);
//	        dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
//	        DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));
//
//	        List<Stock> stocks = stockRepository.findByDistributor(distributor);
//	        List<Map<String, Object>> result = new ArrayList<>();
//
//	        Set<String> issuedSet = new HashSet<>();
//	        Set<String> receivedSet = new HashSet<>();
//
//	        for (Stock s : stocks) {
//	            if (s.getIssuedPo() != null && issuedSet.add(s.getIssuedPo())) {
//	                result.add(Map.of("poNumber", s.getIssuedPo(), "type", "ISSUED"));
//	            }
//	            if (s.getReceivedPo() != null && receivedSet.add(s.getReceivedPo())) {
//	                result.add(Map.of("poNumber", s.getReceivedPo(), "type", "RECEIVED"));
//	            }
//	        }
//
//	        return result;
//	    }
//
////	    @GetMapping("/po/{po}/items")
////	    public List<Stock> getItemsByPo(@PathVariable String po, HttpServletRequest request) {
////	        setDatabaseContextFromHeader(request);
////	        dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
////	        DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));
////
////	        return stockRepository.findByReceivedPo(po);
////	    }
////	
//	   
////	    new code for above
//	    @GetMapping("/po/{po}/items")
//	    public List<Map<String, Object>> getItemsByPo(@PathVariable String po, HttpServletRequest request) {
//	        setDatabaseContextFromHeader(request);
//	        dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
//	        DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));
//
//	        return service.getStockItemsWithOrderedQty(po);
//	    }	
//	    
//	    
//	    @GetMapping("/po/{po}/serial-hsn")

		  
//		  [[[[[[[[[shubham-before]]]]]]]]]
//		  @GetMapping("/po/serial-hsn")
//	    public List<Map<String, Object>> getSerialsAndHsn(@RequestParam String poNumber, HttpServletRequest request) {
//	        setDatabaseContextFromHeader(request);
//	        dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
//	        DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));
////shubham
//	        return deliveryChallanService.getSerialsAndHsnByPo(poNumber);
//
////	        return service.getSerialsHsnQtyByPo(po);
//	    }
	    
	    
//	    [[[[[[[[[[[[NIKHIL]]]]]]]]]]]]
	    @GetMapping("/po/serial-hsn")
		  public Map<String, Object> getSerialsAndHsn(
		          @RequestParam String poNumber,
		          HttpServletRequest request) {

		      // DB switching
		      setDatabaseContextFromHeader(request);
		      dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
		      DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));

		      // 1️⃣ Fetch the PO item list (includes customerId)
		      List<Map<String, Object>> items = deliveryChallanService.getSerialsAndHsnByPo(poNumber);

		      // 2️⃣ Extract customerId (string)
		      String customerId = null;
		      if (!items.isEmpty() && items.get(0).get("customerId") != null) {
		          customerId = items.get(0).get("customerId").toString();
		      }

		      // 3️⃣ Fetch all customer office addresses
		      List<CustomerOfficeMaster> offices = new ArrayList<>();
		      if (customerId != null) {
		          offices = deliveryChallanService.getCustomerOfficesByCustomerId(customerId);
		      }

		      // 4️⃣ Prepare combined response
		      Map<String, Object> response = new HashMap<>();
		      response.put("items", items);
		      response.put("customerId", customerId);
		      response.put("customerOffices", offices);

		      return response;
		  }
	    
	    
	    
	    
//	    @GetMapping("get-by-dcNo")
//	    public List<Map<String, Object>> getDcByDcNo(@RequestParam String poNumber, HttpServletRequest request) {
//	        setDatabaseContextFromHeader(request);
//	        dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
//	        DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));
////shubham
//	        return deliveryChallanService.getDe(poNumber);
//
////	        return service.getSerialsHsnQtyByPo(po);
//	    }
	    
	    
//	    
//	    
////	    nikhil code srat
//	    
//	    //Nikhil
//	    @Autowired
//	    private DeliveryChallanRepository deliveryRepo;
//	    
//
////		@GetMapping("/all")
////		public List<DeliveryChallan> getAllChallans(HttpServletRequest request) {
////		    System.out.println("Fetching all challans...");
////		
////		    setDatabaseContextFromHeader(request);
////		    dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
////		    DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));
////		
////		    List<DeliveryChallan> challans = deliveryRepo.findAll();
////		    System.out.println("Challans found: " + challans.size());
////		
////		    return challans;
////		}
//
//		 @GetMapping("/all")
//		    public List<Map<String, Object>> getAllChallans(HttpServletRequest request) {
//		        System.out.println("Fetching all challans...");
//
//		        // multi-tenant DB setup
//		        setDatabaseContextFromHeader(request);
//		        dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
//		        DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));
//
//		        List<Map<String, Object>> challans = service.getAllChallansForView();
//		        System.out.println("Challans found: " + challans.size());
//
//		        return challans;
//		    }
//
////		    private void setDatabaseContextFromHeader(HttpServletRequest request) {
////		        String dbName = request.getHeader("X-DB-Name");
////		        if (dbName == null || dbName.isEmpty()) {
////		            throw new RuntimeException("Missing X-DB-Name header");
////		        }
//
//		// ✅ 1. Get Challan by ID (with items)
//		    @GetMapping("/{id}")
//		    public ResponseEntity<DeliveryChallan> getChallanById(@PathVariable Long id) {
//		        DeliveryChallan challan = service.getChallanById(id);
//		        if (challan != null) {
//		            return ResponseEntity.ok(challan);
//		        } else {
//		            return ResponseEntity.notFound().build();
//		        }
//		    }
//
//		    // ✅ 2. Update challan (metadata + items)
//		    @PutMapping("/{id}")
//		    public ResponseEntity<DeliveryChallan> updateChallan(
//		            @PathVariable Long id,
//		            @RequestBody DeliveryChallan challanData
//		    ) {
//		        DeliveryChallan updated = service.updateChallan(id, challanData);
//		        if (updated != null) {
//		            return ResponseEntity.ok(updated);
//		        } else {
//		            return ResponseEntity.notFound().build();
//		        }
//		    }
//
//		    // ✅ 3. Get distinct Received POs
//		    @GetMapping("/received-pos")
//		    public ResponseEntity<List<String>> getReceivedPoNumbers() {
//		        List<String> poNumbers = service.getAllReceivedPoNumbers();
//		        return ResponseEntity.ok(poNumbers);
//		    }
//	    
////	    nikhil code ends
//	    
//		    
		    @GetMapping("/po-list")
		    public ResponseEntity<List<String>> getAllReceivedPoNumbers(HttpServletRequest request) {
		        // Set dynamic DB context
		        setDatabaseContextFromHeader(request);

		        List<String> poNumbers = deliveryChallanService.getAllReceivedPoNumbers();
		        return ResponseEntity.ok(poNumbers);
		    }
//		    
		    @GetMapping("/po/{poNumber}/challans")
		    public ResponseEntity<List<String>> getChallanNosByPo(@PathVariable String poNumber) {
		        List<DeliveryChallan> challans = deliveryChallanService.findByReceivedPo(poNumber);
		        List<String> challanNos = challans.stream()
		                                          .map(DeliveryChallan::getChallanNo)
		                                          .toList();
		        return ResponseEntity.ok(challanNos);
		    }
//		    
//		    //nikhil 
//		    @GetMapping("/received-po-list")
//		    public ResponseEntity<?> getReceivedPoList(HttpServletRequest request) {
//		        setDatabaseContextFromHeader(request);
//		        dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
//		        DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));
//
//		        List<String> poList = deliveryRepo.findDistinctReceivedPoNumbers();
//		        return ResponseEntity.ok(Map.of("poList", poList));
//		    }
//		    
//		    @GetMapping("/challan/{challanNo}/items")
		    @GetMapping("/challan/fetch-serialno-and-items")
		    public ResponseEntity<List<DeliveryChallanInfoDTO>> getChallanDetails(
//		            @PathVariable String challanNo,
		    		  @RequestParam String challanNo,
		            HttpServletRequest request) {

		        setDatabaseContextFromHeader(request);
		        dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
		        DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));

		        List<DeliveryChallanInfoDTO> list = deliveryChallanService.getChallanItemsWithDistrict(challanNo);
		        return ResponseEntity.ok(list);
		    }
//
//		    @GetMapping("/{challanNo}/address")
		    @GetMapping("/get-address")
//		    public ResponseEntity<Map<String, String>> getAddressByChallanNo(@PathVariable String challanNo) {
		    	public ResponseEntity<Map<String, String>> getAddressByChallanNo( @RequestParam String challanNo,HttpServletRequest request) {
		        DeliveryChallan challan = deliveryChallanRepository.findByChallanNo(challanNo);


		        setDatabaseContextFromHeader(request);
		        dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
		        DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));


		        
		        String address1="";
		        String address2="";
		        String district="";
		        String state="";
		        String pincode="";
		        
		        if(challan.getDeliveryType().equalsIgnoreCase("Other Address"))
		        {
		        	
//		        	address1=challan.getAddress1();
//		        	address2=challan.getAddress2();
//		        	district=challan.getDistrict();
//		        	state=challan.getState();
//		        	pincode=challan.getPincode();
		        }
		        else {
		        	address1=challan.getPoNumber().getCustomerOfficeId().getOfficeAddress1();
		        	address2=challan.getPoNumber().getCustomerOfficeId().getOfficeAddress2();
		        	district=challan.getPoNumber().getCustomerOfficeId().getOfficeDistrict();
		        	state=challan.getPoNumber().getCustomerOfficeId().getOfficeState();
		        	pincode="" +challan.getPoNumber().getCustomerOfficeId().getOfficePincode();
				}

		        Map<String, String> address = new HashMap<>();
		        address.put("address1", address1);
		        address.put("address2", address2);
		        address.put("district", district);
		        address.put("state", state);
		        address.put("pincode", pincode);

		        return ResponseEntity.ok(address);
		    }
//	    
		    
		 
		    
		    @GetMapping("/get-by-dc-no")
//		    public ResponseEntity<List<GeneratePoProductViewDTO>> viewAll(HttpServletRequest request) {
		    	public ResponseEntity<DeliveryChallanDTO> viewAll(@RequestParam String challanNo,HttpServletRequest request) {
		    	setDatabaseContextFromHeader(request);
		    	dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
		        DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));
		        System.out.println("Current DB set to: " + request.getHeader("X-DB-Name"));
//		        return ResponseEntity.ok(generatePoService.getAllPurchaseOrders());
//		        return ResponseEntity.ok(deliveryChallanService.getAllDeliveryChallan());
		        return ResponseEntity.ok(deliveryChallanService.getSingleDeliveryChallan(challanNo));
		    }
		    
		    
		    @GetMapping("/view-all")
//		    public ResponseEntity<List<GeneratePoProductViewDTO>> viewAll(HttpServletRequest request) {
		    	public ResponseEntity<List<DeliveryChallanDTO>> viewAll(HttpServletRequest request) {
		    	setDatabaseContextFromHeader(request);
		    	dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
		        DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));
		        System.out.println("Current DB set to: " + request.getHeader("X-DB-Name"));
//		        return ResponseEntity.ok(generatePoService.getAllPurchaseOrders());
		        return ResponseEntity.ok(deliveryChallanService.getAllDeliveryChallan());
		    }
		    
		    @GetMapping("/print-delivery-challan")
		    public ResponseEntity<byte[]> printGeneratedPurchaseOrder(
//		            @PathVariable String id,
		    		  @RequestParam String challanNo,
		            HttpServletRequest requestHttp) throws Exception {
//		    	String vendorPoNumber = payload.get("vendorPoNumber");
		    	System.out.println("prinintgggggDDDDDDCCCCCCCC"+challanNo);
		        /* 1️⃣  DB‑switching (unchanged) */
		        setDatabaseContextFromHeader(requestHttp);
		        dataSourceConfig.registerNewDataSource(requestHttp.getHeader("X-DB-Name"));
		        DatabaseContextHolder.setCurrentDb(requestHttp.getHeader("X-DB-Name"));

		        /* 2️⃣  fetch the PO as before */
//		        DeliveryChallan dc = deliveryChallanRepository.findById(challanNo)
//		                .orElseThrow(() -> new RuntimeException("Purchase Order not found with ID: " + challanNo));
//		        
		        
		        byte[] dcPdf =deliveryChallanReportService.generateChallanReport(challanNo);

		        /* 3️⃣  build ONE merged PDF */
//		        byte[] mergedPdf = generatePoService.buildMergedPoPdf(po);

		        /* 4️⃣  stream it back */
		        HttpHeaders headers = new HttpHeaders();
		        headers.setContentType(MediaType.APPLICATION_PDF);
		        headers.setContentDisposition(ContentDisposition
		                .builder("inline")
		                .filename("dc_order_" + challanNo + ".pdf")
		                .build());

		        return new ResponseEntity<>(dcPdf, headers, HttpStatus.OK);
		    }
		    
		    
		    @DeleteMapping("/delete")
//		    public ResponseEntity<?> deletePO(@PathVariable String id, HttpServletRequest request) {
		   	public ResponseEntity<?> deletePO(@RequestParam String challanNo, HttpServletRequest request) {
		        setDatabaseContextFromHeader(request);
		        System.out.println("coming iside delte");
		        System.out.println("ID to be deleted"+challanNo);
		        deliveryChallanService.deleteByChallanNo(challanNo);
//		        return ResponseEntity.ok("Deleted");
//		        return ResponseEntity.ok(Map.of("message", "PO deleted successfully"));
		        return ResponseEntity.ok(Map.of("Delete",    "DEleted"));
		    }
	    
}

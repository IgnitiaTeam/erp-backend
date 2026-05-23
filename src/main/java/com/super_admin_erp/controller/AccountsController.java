package com.super_admin_erp.controller;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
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
import com.super_admin_erp.dto.AccountsRequestDto;
import com.super_admin_erp.model.Accounts;
import com.super_admin_erp.model.BillingPo;
import com.super_admin_erp.model.PurchaseOrder;
import com.super_admin_erp.model.UserCompany;
import com.super_admin_erp.repository.AccountsRepository;
import com.super_admin_erp.repository.BillingPoRepository;
import com.super_admin_erp.repository.DeliveryChallanRepository;
import com.super_admin_erp.repository.PurchaseOrderRepository;
import com.super_admin_erp.repository.UserCompanyRepository;
import com.super_admin_erp.service.AccountsService;

import jakarta.servlet.http.HttpServletRequest;

@RestController
@RequestMapping("/api/accounts")
public class AccountsController  extends BaseController {

	@Autowired
    private DataSourceConfig dataSourceConfig;
	
	@Autowired
	private PurchaseOrderRepository purchaseOrderRepository;
	
	@Autowired
	private AccountsRepository accountsRepository;
	
	@Autowired
	private AccountsService accountsService;
	
	@Autowired
	private DeliveryChallanRepository deliveryChallanRepository;
	
	@Autowired
	private UserCompanyRepository userCompanyRepository;
	
	@GetMapping("/get-all-poNumbers-Dc")
    public ResponseEntity<?> getAllDistributorsPO(HttpServletRequest requestHttp)
	{
            setDatabaseContextFromHeader(requestHttp);
        dataSourceConfig.registerNewDataSource(requestHttp.getHeader("X-DB-Name"));
        DatabaseContextHolder.setCurrentDb(requestHttp.getHeader("X-DB-Name"));
        
        List<String> poNumberList =deliveryChallanRepository.findAllReceivedPoNumbers();
        		

        poNumberList.forEach(System.out::println);
        return ResponseEntity.ok(Map.of(
//                "issuedPo",      referenceNo,
                "poNumberList",    poNumberList
        ));
    }
	@GetMapping("/get-all-poNumbers-by-custId-Dc")
	public ResponseEntity<?> getAllDistributorsPOByCusotmerId(@RequestParam String customerId,HttpServletRequest requestHttp)
	{
		setDatabaseContextFromHeader(requestHttp);
		dataSourceConfig.registerNewDataSource(requestHttp.getHeader("X-DB-Name"));
		DatabaseContextHolder.setCurrentDb(requestHttp.getHeader("X-DB-Name"));
		
		String custId=customerId;
		System.out.println("getting customer id from front end "+custId);
		
//		List<String> poNumberList =deliveryChallanRepository.findAllReceivedPoNumbers();
		
		List<String> poNumberList = billingPoRepository.findAll().stream()
	            .filter(dc -> dc.getPoNumber() != null 
	                       && dc.getPoNumber().getCustomer().getCustomerID() != null 
	                       && customerId.equals(dc.getPoNumber().getCustomer().getCustomerID()))
	            .map(dc -> dc.getPoNumber().getPoNumber())
	            .distinct()
	            .toList();
		
		poNumberList.forEach(System.out::println);
		return ResponseEntity.ok(Map.of(
//                "issuedPo",      referenceNo,
				"poNumberList",    poNumberList
				));
	}
	
	@GetMapping("/get-all-poNumbers-customersNames-Dc")
    public ResponseEntity<?> getAllDistributorsCustomerNamesPO(HttpServletRequest requestHttp)
	{
            setDatabaseContextFromHeader(requestHttp);
        dataSourceConfig.registerNewDataSource(requestHttp.getHeader("X-DB-Name"));
        DatabaseContextHolder.setCurrentDb(requestHttp.getHeader("X-DB-Name"));
        
//        List<String> poNumberList =deliveryChallanRepository.findAllReceivedPoNumbers();
        List<Object[]> results = billingPoRepository.findAllCustomersWithIds();

        List<Map<String, Object>> response = results.stream()
                .map(row -> Map.of(
                    "customerId", row[0],
                    "customerName", row[1]
                ))
                .toList();
        
//        poNumberList.forEach(System.out::println);
//        return ResponseEntity.ok(Map.of(
////                "issuedPo",      referenceNo,
//                "poNumberList",    poNumberList
//        ));
        
        return ResponseEntity.ok(response);
    }
	
	
	
//	 @GetMapping("/poNumber-details")
//	    public Optional<PurchaseOrder> getPoNumberDetails(@RequestParam String poNumber,HttpServletRequest request) {
//	    System.out.println("hi shubham");	
//		 setDatabaseContextFromHeader(request);
//	    	dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
//	        DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));
//	        System.out.println("Current DB set to: " + request.getHeader("X-DB-Name"));
//	       
//	        
//	        System.out.println(purchaseOrderRepository.findByPoNumber(poNumber));
////	        purchaseOrderRepository.findByPoNumber(poNumber)
//	        return purchaseOrderRepository.findByPoNumber(poNumber);
//	    }
	 
	 @GetMapping("/poNumber-po-details")
	 public ResponseEntity<Map<String, Object>> getPurchaseOrdersDetails(
	         @RequestParam String poNumber, HttpServletRequest request) {

	     setDatabaseContextFromHeader(request);
	     dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
	     DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));

	     PurchaseOrder po = purchaseOrderRepository.findByPoNumber(poNumber)
	             .orElseThrow(() -> new RuntimeException("PO not found"));

	     Map<String, Object> response = new LinkedHashMap<>();
	     response.put("poNumber", po.getPoNumber());
	     response.put("poDate", po.getPoDate() != null ? po.getPoDate().toString() : null);
	     String customerName=po.getCustomer().getCustomerName();
	     String customerAddress="Address: "+po.getCustomer().getCustomerAddress1()+","+
	    		 				po.getCustomer().getCustomerAddress2()+", "+"\n"+
	    		 				"State: "+po.getCustomer().getCustomerState()+","+
	    		 				"District: "+po.getCustomer().getCustomerDistrict()+","+"\n"+
	    		 				"Email: "+po.getCustomer().getCustomerEmail()+","+
	    		 				"Contact: "+po.getCustomer().getCustomerContact();
	     String customerState=po.getCustomer().getCustomerState();
//	     String totalValue=po.getTotal();
	     double totalValue=po.getTotAmtWithTax();
	     String customerId=po.getCustomer().getCustomerID();
	     
	     UserCompany uc=userCompanyRepository.findFirstByOrderByIdAsc();
	     String companyState=uc.getRegisteredOfficeState();
	     
	     String taxType=po.getTaxType();	     

	     response.put("poType", po.getPoType());
	     response.put("customerName", customerName);
	     response.put("customerAddress", customerAddress);
	     response.put("customerState", customerState);
	     response.put("totalValue", totalValue);
	     response.put("companyState", companyState);
	     response.put("customerId", customerId);
	     response.put("taxType", taxType);
	    
	     

	     return ResponseEntity.ok(response);
	 }
	 
	 
	 
	 @GetMapping("/poNumber-accounts-po-data")
	    public ResponseEntity<?> getBillingPoByPoNumber(
	            @RequestParam("poNumber") String poNumber,
	            HttpServletRequest requestHttp) {

	        // 🔹 handle dynamic DB selection (if you use X-DB-Name header)
	    	 setDatabaseContextFromHeader(requestHttp);
	        // setDatabaseContextFromHeader(request); // if you already have this utility

//	        List<BillingPo> result = billingPoService.getBillingPoDataByPoNumber(poNumber);
	        List<Accounts> result=accountsService.getAccountsPoDataByPoNumber(poNumber);

	        if (result.isEmpty()) {
	            return ResponseEntity.noContent().build();
	        }

	        return ResponseEntity.ok(result);
	    }
	 
	 @GetMapping("/received-po-details")
public ResponseEntity<Map<String, Object>> getPurchaseOrdersDetailsFromAccounts(
        @RequestParam String poNumber, HttpServletRequest request) {

    setDatabaseContextFromHeader(request);
    dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
    DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));

    PurchaseOrder po = purchaseOrderRepository.findByPoNumber(poNumber)
            .orElseThrow(() -> new RuntimeException("PO not found"));

    String orderTaxType = po.getTaxType();

    List<BillingPo> bpo = billingPoRepository.findByPoNumber(poNumber);

    double totalAmtWithTaxSum = bpo.stream()
            .map(BillingPo::getTotalAmtWithTax)
            .filter(Objects::nonNull)
            .mapToDouble(Double::doubleValue)
            .sum();

    double totalTaxableAmt = bpo.stream()
            .map(BillingPo::getTotalTaxableAmt)
            .filter(Objects::nonNull)
            .mapToDouble(Double::doubleValue)
            .sum();

    // ✅ NEW: Fetch voucher numbers from BillingPo table
    List<String> voucherNos = bpo.stream()
            .map(BillingPo::getVoucherNo)  // ✅ must exist in BillingPo entity
            .filter(Objects::nonNull)
            .distinct()
            .collect(Collectors.toList());

    String orderValue = po.getTotal();

    List<Accounts> accList = accountsRepository.findByPoNumber(po);

    double totalReceivedAmt = accList.stream()
            .mapToDouble(a -> a.getTotalEffectivePayment() != 0 ? a.getTotalEffectivePayment() : 0.0)
            .sum();

    double totalBalanceAmt = accList.stream()
            .mapToDouble(a -> a.getBalanceAmount() != 0 ? a.getBalanceAmount() : 0.0)
            .sum();

    Map<String, Object> response = new LinkedHashMap<>();
    response.put("poNumber", poNumber);
    response.put("orderValue", orderValue);
    response.put("totalReceivedAmt", totalReceivedAmt);
    response.put("totalBalanceAmt", totalBalanceAmt);

    response.put("totalAmtWithTaxSum", totalAmtWithTaxSum);
    response.put("totalTaxableAmt", totalTaxableAmt);
    response.put("orderTaxType", orderTaxType);

    // ✅ NEW response field
    response.put("voucherNos", voucherNos);

    return ResponseEntity.ok(response);
}

	 
	 
	 
	 @GetMapping("/poNumber-accounts-data")
	    public ResponseEntity<?> getAccountsPoByPoNumber(
	            @RequestParam("poNumber") String poNumber,
	            HttpServletRequest requestHttp) {

	        // 🔹 handle dynamic DB selection (if you use X-DB-Name header)
	    	 setDatabaseContextFromHeader(requestHttp);
	        // setDatabaseContextFromHeader(request); // if you already have this utility

	        List<Accounts> result = accountsService.getAccountsPoDataByPoNumber(poNumber);

	        if (result.isEmpty()) {
	            return ResponseEntity.noContent().build();
	        }

	        return ResponseEntity.ok(result);
	    }
	 
	 
	 @Autowired
	 private BillingPoRepository billingPoRepository;
	 
//	 @GetMapping("/received-billing-details")
////	    public ResponseEntity<BillingPo> getBillingDetails(@RequestParam String poNumber,HttpServletRequest request) {
//		 public ResponseEntity<?> getBillingDetails(@RequestParam String poNumber,HttpServletRequest request) {
//	    System.out.println("hi shubham");	
//		 setDatabaseContextFromHeader(request);
//	    	dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
//	        DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));
//	        System.out.println("Current DB set to: " + request.getHeader("X-DB-Name"));
//	       
//	        
//	        System.out.println(purchaseOrderRepository.findByPoNumber(poNumber));
////	        purchaseOrderRepository.findByPoNumber(poNumber)
////	        return purchaseOrderRepository.findByPoNumber(poNumber);
//	        System.out.println();
//	        Optional<BillingPo> bp= billingPoRepository.findByInvoiceNo(poNumber);
////	        System.out.println("Billing Invoice No"+bp.get)
//	        bp.ifPresentOrElse(
//	        	    billing -> System.out.println("Billing Invoice No " + billing.getInvoiceNo()),
//	        	    () -> System.out.println("No billing record found for PO: " + poNumber)
//	        	);
////	        return billingPoRepository.findByInvoiceNo(poNumber);
//
//	        if (bp.isPresent()) {
//	            return ResponseEntity.ok(bp.get()); // ✅ return actual entity, not Optional
//	        } else {
//	            return ResponseEntity.status(HttpStatus.NOT_FOUND)
//	                    .body(Map.of("error", "No billing record found for PO: " + poNumber));
//	        }
//	    }
	 
//	 @PostMapping("/save")
//	    public ResponseEntity<?> saveAccounts(@RequestBody AccountsRequestDto request ,HttpServletRequest requesthttp) {
//	    	setDatabaseContextFromHeader(requesthttp);
//	    	dataSourceConfig.registerNewDataSource(requesthttp.getHeader("X-DB-Name"));
//	        DatabaseContextHolder.setCurrentDb(requesthttp.getHeader("X-DB-Name"));
//	        System.out.println("Current DB set to: " + requesthttp.getHeader("X-DB-Name"));
//
//	        
//	     accountsService.save(request);
//
//	        return ResponseEntity.ok(Map.of("message", "Saved.."));       
//	    }
	 
	 @PostMapping("/save")
	 public ResponseEntity<?> saveAccounts(@RequestBody AccountsRequestDto request, HttpServletRequest requesthttp) {
	     try {
	         setDatabaseContextFromHeader(requesthttp);
	         dataSourceConfig.registerNewDataSource(requesthttp.getHeader("X-DB-Name"));
	         DatabaseContextHolder.setCurrentDb(requesthttp.getHeader("X-DB-Name"));

	         accountsService.save(request);
	         return ResponseEntity.ok(Map.of("message", "Saved"));
	     } catch (RuntimeException e) {
	         return ResponseEntity.status(HttpStatus.CONFLICT)
	                 .body(Map.of("error", e.getMessage()));
	     } catch (Exception e) {
	         return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
	                 .body(Map.of("error", "Failed to save billing data"));
	     }
	 }
	 
	 @GetMapping("/get-all")
	    public List<Accounts> getAllAccountsDetails(HttpServletRequest request) {
	   
		 setDatabaseContextFromHeader(request);
	    	dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
	        DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));
	        System.out.println("Current DB set to: " + request.getHeader("X-DB-Name"));
	       
	        
	      
//	        purchaseOrderRepository.findByPoNumber(poNumber)
	        return accountsRepository.findAll();
	    }
	 
	 @PutMapping("/update/{accountId}")
	 public ResponseEntity<?> updateAccount(
	         @PathVariable String accountId,
	         @RequestBody AccountsRequestDto request,
	         HttpServletRequest httpRequest) {

	     setDatabaseContextFromHeader(httpRequest);
	     dataSourceConfig.registerNewDataSource(httpRequest.getHeader("X-DB-Name"));
	     DatabaseContextHolder.setCurrentDb(httpRequest.getHeader("X-DB-Name"));

	     accountsService.update(accountId, request);
	     return ResponseEntity.ok("Updated Successfully");
	 }

	 @DeleteMapping("/delete/{accountId}")
	 public ResponseEntity<String> deleteAccount(
	         @PathVariable String accountId,
	         HttpServletRequest request) {

	     setDatabaseContextFromHeader(request);
	     dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
	     DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));

	     accountsService.delete(accountId);

	     return ResponseEntity.ok("Deleted Successfully");
	 }

	 
	
}

package com.super_admin_erp.controller;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicInteger;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.super_admin_erp.config.DataSourceConfig;
import com.super_admin_erp.config.DatabaseContextHolder;
import com.super_admin_erp.config.FilePathConstants;
import com.super_admin_erp.dto.BillingPoRequestDTO;
import com.super_admin_erp.model.BillingPo;
import com.super_admin_erp.model.BillingPoItem;
import com.super_admin_erp.model.CustomerMaster;
import com.super_admin_erp.model.PurchaseOrder;
import com.super_admin_erp.model.UserCompany;
import com.super_admin_erp.repository.AccountsRepository;
import com.super_admin_erp.repository.BillingPoItemRepository;
import com.super_admin_erp.repository.BillingPoRepository;
import com.super_admin_erp.repository.CustomerMasterRepository;
import com.super_admin_erp.repository.PurchaseOrderRepository;
import com.super_admin_erp.repository.UserCompanyRepository;
import com.super_admin_erp.service.BillingPoService;

import jakarta.servlet.http.HttpServletRequest;
@RestController
@RequestMapping("/api/billing-po")
public class BillingPoController extends BaseController{


	@Autowired
    private DataSourceConfig dataSourceConfig;
	
	@Autowired
	private BillingPoRepository billingPoRepository;

	@Autowired
	private BillingPoItemRepository billingPoItemRepository;
	
	@Autowired
	private CustomerMasterRepository customerMasterRepository;
	
	@Autowired
	private PurchaseOrderRepository purchaseOrderRepository;
	
	@Autowired
	private UserCompanyRepository userCompanyRepository;
	
	
	@Autowired
	private BillingPoService billingPoService;
	
	@Autowired
	private AccountsRepository accountsRepository;

	
	
	

	
//	 @PostMapping("/save-all")
	@PostMapping(value = "/save-all", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
//		public ResponseEntity<?>  saveFullBillingPo(@RequestPart("data") String jsonData,
//                @RequestPart(name = "invoiceFile", required = false) MultipartFile invoiceFile ,@RequestBody BillingPoRequestDTO dto,HttpServletRequest requesthttp) throws IOException {
	public ResponseEntity<?> saveFullBillingPo(
		    @RequestPart("data") BillingPoRequestDTO dto,
		    @RequestPart(name = "invoiceFile", required = false) MultipartFile invoiceFile,
		    HttpServletRequest requesthttp
		) throws IOException {
		 setDatabaseContextFromHeader(requesthttp);
	    	dataSourceConfig.registerNewDataSource(requesthttp.getHeader("X-DB-Name"));
	        DatabaseContextHolder.setCurrentDb(requesthttp.getHeader("X-DB-Name"));
	        System.out.println("Current DB set to: " + requesthttp.getHeader("X-DB-Name"));
		 // Save main BillingPo
	        
	        
	        
	        Optional<BillingPo> existingPo = billingPoRepository.findById(dto.getVoucherNumber());
	        if (existingPo.isPresent()) {
	            return ResponseEntity.status(HttpStatus.CONFLICT)
	                    .body(Map.of("message", "Voucher Number already exists"));
	        }
	        BillingPo billingPo = new BillingPo();
	        billingPo.setVoucherNo(dto.getVoucherNumber());
	        billingPo.setPaymentDate(dto.getPaymentDate());
	        
	        Optional<CustomerMaster> optionalCustomer = customerMasterRepository.findById(dto.getCustomerId());
            if (optionalCustomer.isPresent()) {
                CustomerMaster customer1 = optionalCustomer.get();
                billingPo.setCustomerId(customer1);
            } else {
//                throw new RuntimeException("Customer not found with ID: " + dto.getCustomerId());
            	System.out.println("CUstomer ID NOT FOUND");
            }

            PurchaseOrder po_number=purchaseOrderRepository.findByPoNumber(dto.getPoNumber())
                   		.orElseThrow(()-> new RuntimeException("Purchase Order not found"+dto.getPoNumber()));
                   
                 
           	    billingPo.setPoNumber(po_number);
           	    
           	  
       	   
           	 if (invoiceFile != null && !invoiceFile.isEmpty()) {
           		billingPo.setBillPath(storeFile(invoiceFile, "invoices"));
             }
           	 
           	 
       	     
            
	     
	        billingPo.setTotalOrderedVal(dto.getGrossTotal());
	        
	        billingPo.setTotalBalanceVal(dto.getBalanceAmount());
	        
	        billingPo.setParticulars(dto.getParticulars());
	        
	        
	        billingPo.setInvoiceDate(dto.getInvoiceDate());
	        
	        billingPo.setTotalIgst(dto.getTotalIgstValue());
	        billingPo.setTotalCgst(dto.getTotalCgstValue());
	        billingPo.setTotalSgst(dto.getTotalSgstValue());
	        
	        
	        billingPo.setTotalTaxableAmt(dto.getTotalTaxableValue());
	        billingPo.setTotalTax(dto.getTotalTaxes());
	        billingPo.setTotalAmtWithTax(dto.getTotAmtWithTaxes());
	        
	        

	        BillingPo savedPo = billingPoRepository.save(billingPo);

	        // Save all related items
	        String lastId = billingPoItemRepository.findLastBillingPoItemId();
			    int startId  = (lastId != null) ? Integer.parseInt(lastId.substring(2)) + 1 : 1;
			    AtomicInteger nextId = new AtomicInteger(startId);
			    
	        for (BillingPoRequestDTO.BillingPoItemDTO itemDto : dto.getItems()) {
	            BillingPoItem item = new BillingPoItem();
	            item.setBillingPo(savedPo);
	            

	            

	            String billingPoItemid = "VI" + nextId.getAndIncrement();

	            item.setItemId(billingPoItemid);
	            
//	            item.setTaxPer(itemDto.getTaxPer());
	            item.setTaxPer(itemDto.getRate());
	            item.setTaxableValue(itemDto.getTaxableValue());
	            item.setIgst(itemDto.getIgst());
	            item.setCgst(itemDto.getCgst());
	            item.setSgst(itemDto.getSgst());
	            item.setTotalTax(itemDto.getTotalTax());
//	            item.setTotalAmtWithTax(itemDto.getTotalAmtWithTax());
	            item.setTotalAmtWithTax(itemDto.getTotalTaxAndAmount());
	            item.setTaxType(itemDto.getTaxType());
	            item.setTaxMode(itemDto.getTaxMode());

	            billingPoItemRepository.save(item);
	        }

//	        return ResponseEntity.status(HttpStatus.CREATED).body("Billing PO and items saved successfully");
	        return ResponseEntity.ok(Map.of("message", "Inspection Saved.."));
	    }
	
	private String storeFile(MultipartFile file, String subFolder) throws IOException {
        try {
	        File dir = new File(FilePathConstants.BILLING_DIR);
	        if (!dir.exists()) dir.mkdirs();

	        String filename = System.currentTimeMillis() + "_" + "" + "_" + file.getOriginalFilename();
//	        Path path = Paths.get(UPLOAD_DIR + filename);
	        Path path = Paths.get(FilePathConstants.BILLING_DIR+ filename);
	        Files.write(path, file.getBytes());

	        // Return relative path to be stored in DB
//	        return UPLOAD_DIR + filename;
	        return FilePathConstants.BILLING_DIR + filename;

	    } catch (IOException e) {
	        throw new RuntimeException("File upload failed: " + e.getMessage());
	    }
	}
	
	
	
	


 
	
//	 @PostMapping("/save-all")
////	    public ResponseEntity<String> saveFullBillingPo(@RequestBody BillingPoRequestDTO dto) {
//	 public ResponseEntity<?>  saveFullBillingPo(@RequestBody BillingPoRequestDTO dto,HttpServletRequest requesthttp) {
//		 
//		 setDatabaseContextFromHeader(requesthttp);
//		 dataSourceConfig.registerNewDataSource(requesthttp.getHeader("X-DB-Name"));
//		 DatabaseContextHolder.setCurrentDb(requesthttp.getHeader("X-DB-Name"));
//		 System.out.println("Current DB set to: " + requesthttp.getHeader("X-DB-Name"));
//		 // Save main BillingPo
//		 
//		 
//		 
//		 Optional<BillingPo> existingPo = billingPoRepository.findById(dto.getVoucherNumber());
//		 if (existingPo.isPresent()) {
//			 return ResponseEntity.status(HttpStatus.CONFLICT)
//					 .body(Map.of("message", "Voucher Number already exists"));
//		 }
//		 BillingPo billingPo = new BillingPo();
//		 billingPo.setVoucherNo(dto.getVoucherNumber());
//		 billingPo.setPaymentDate(dto.getPaymentDate());
//		 
//		 Optional<CustomerMaster> optionalCustomer = customerMasterRepository.findById(dto.getCustomerId());
//		 if (optionalCustomer.isPresent()) {
//			 CustomerMaster customer1 = optionalCustomer.get();
//			 billingPo.setCustomerId(customer1);
//		 } else {
////                throw new RuntimeException("Customer not found with ID: " + dto.getCustomerId());
//			 System.out.println("CUstomer ID NOT FOUND");
//		 }
//		 
//		 PurchaseOrder po_number=purchaseOrderRepository.findByPoNumber(dto.getPoNumber())
//				 .orElseThrow(()-> new RuntimeException("Purchase Order not found"+dto.getPoNumber()));
//		 
//		 
//		 billingPo.setPoNumber(po_number);
//		 
//		 
//		 
//		 
//		 
//		 
//		 
//		 billingPo.setTotalOrderedVal(dto.getGrossTotal());
//		 
//		 billingPo.setTotalBalanceVal(dto.getBalanceAmount());
//		 
//		 billingPo.setParticulars(dto.getParticulars());
//		 
//		 
//		 billingPo.setInvoiceDate(dto.getInvoiceDate());
//		 
//		 billingPo.setTotalIgst(dto.getTotalIgstValue());
//		 billingPo.setTotalCgst(dto.getTotalCgstValue());
//		 billingPo.setTotalSgst(dto.getTotalSgstValue());
//		 
//		 
//		 billingPo.setTotalTaxableAmt(dto.getTotalTaxableValue());
//		 billingPo.setTotalTax(dto.getTotalTaxes());
//		 billingPo.setTotalAmtWithTax(dto.getTotAmtWithTaxes());
//		 
//		 
//		 
//		 BillingPo savedPo = billingPoRepository.save(billingPo);
//		 
//		 // Save all related items
//		 String lastId = billingPoItemRepository.findLastBillingPoItemId();
//		 int startId  = (lastId != null) ? Integer.parseInt(lastId.substring(2)) + 1 : 1;
//		 AtomicInteger nextId = new AtomicInteger(startId);
//		 
//		 for (BillingPoRequestDTO.BillingPoItemDTO itemDto : dto.getItems()) {
//			 BillingPoItem item = new BillingPoItem();
//			 item.setBillingPo(savedPo);
//			 
//			 
//			 
//			 
//			 String billingPoItemid = "VI" + nextId.getAndIncrement();
//			 
//			 item.setItemId(billingPoItemid);
//			 
////	            item.setTaxPer(itemDto.getTaxPer());
//			 item.setTaxPer(itemDto.getRate());
//			 item.setTaxableValue(itemDto.getTaxableValue());
//			 item.setIgst(itemDto.getIgst());
//			 item.setCgst(itemDto.getCgst());
//			 item.setSgst(itemDto.getSgst());
//			 item.setTotalTax(itemDto.getTotalTax());
////	            item.setTotalAmtWithTax(itemDto.getTotalAmtWithTax());
//			 item.setTotalAmtWithTax(itemDto.getTotalTaxAndAmount());
//			 item.setTaxType(itemDto.getTaxType());
//			 item.setTaxMode(itemDto.getTaxMode());
//			 
//			 billingPoItemRepository.save(item);
//		 }
//		 
////	        return ResponseEntity.status(HttpStatus.CREATED).body("Billing PO and items saved successfully");
//		 return ResponseEntity.ok(Map.of("message", "Inspection Saved.."));
//	 }
//	 

	    @GetMapping("/get-all-vouchers")
	    public ResponseEntity<?> getAllVouchersNumbers(
	            HttpServletRequest requestHttp) {
	    	

	        setDatabaseContextFromHeader(requestHttp);
	        dataSourceConfig.registerNewDataSource(requestHttp.getHeader("X-DB-Name"));
	        DatabaseContextHolder.setCurrentDb(requestHttp.getHeader("X-DB-Name"));

	        
//	        List<String> vouchersList =billingPoRepository.findAllVoucherList();
	        List<String> vouchersList =billingPoRepository.findAll()
	                .stream()
	                .map(BillingPo::getVoucherNo)   // extract only voucherNo
	                .toList();                      // Java 16+ (use .collect(Collectors.toList()) for <16)

	        System.out.println("Printing vouchers numbers");
	        vouchersList.forEach(System.out::println);
	        System.out.println("printing vouchers numbers");
	        vouchersList.forEach(System.out::println);

	        
	        return ResponseEntity.ok(Map.of(
	                "vouchersList",  vouchersList
	        ));
	    }

	    
//	    @GetMapping("/get-edit-invoice-bill")
////		 public ResponseEntity<Map<String, Object>> getVoucherNoDetailsEdit(
//				 public ResponseEntity<Map<String, Object>> getVoucherNoDetailsEdit(
//		         @RequestParam String voucherNo, HttpServletRequest request) {
//
//		     setDatabaseContextFromHeader(request);
//		     dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
//		     DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));
//		     
//		     BillingPo bp=billingPoRepository.findById(voucherNo).orElse(null);
//
//		     Map<String, Object> response = new LinkedHashMap<>();
////		     response.put("poNumber", po.getPoNumber());
////		     response.put("poDate", po.getPoDate() != null ? po.getPoDate().toString() : null);
//		     String poNumber=bp.getPoNumber().getPoNumber();
//		     String customerName=bp.getCustomerId().getCustomerName();
//		     String totalBillValue=""+bp.getTotalOrderedVal();
//		     String customerId=bp.getCustomerId().getCustomerID();
//		     
//		     UserCompany uc=userCompanyRepository.findFirstByOrderByIdAsc();
//       	     String companyState=uc.getRegisteredOfficeState();
//       	     
//       	     String taxType="";
//       	     
//       	     String customerState=bp.getCustomerId().getCustomerState();
//       	     if(companyState.equalsIgnoreCase(customerState))
//       	     {
//       	    	 taxType="SGST_CGST";
//       	     }
//       	     else {
//       	    	 taxType="IGST";
//			}
//		
//		     
//
//		     response.put("poNumber", poNumber);
//		     response.put("customerName", customerName);
//		     response.put("totalBillValue", totalBillValue);
//		     response.put("customerId", customerId);
//		     response.put("taxType", taxType);
//		    
//		     
//
//		     return ResponseEntity.ok(response);
//		 }
	    
	    
//	    @GetMapping("/get-edit-invoice-bill")
//	    public BillingPo getBillingInvoiceDetails(@RequestParam("voucherNo") String voucherNo, HttpServletRequest request) {
//	    	  setDatabaseContextFromHeader(request);
//			     dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
//			     DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));
//			     
//	        return billingPoService.getBillingDetailsByVoucher(voucherNo);
//	    }
	    
	    @GetMapping("/get-edit-invoice-bill")
	    public ResponseEntity<?> getEditInvoice(
	            @RequestParam String voucherNo,
	            HttpServletRequest request) {

	        setDatabaseContextFromHeader(request);

	        if(accountsRepository.existsByBillingPo_VoucherNo(voucherNo)){
	            return ResponseEntity
	                    .status(HttpStatus.CONFLICT)
	                    .body("Invoice locked — payment already received");
	        }

	        BillingPo bill = billingPoRepository.findById(voucherNo)
	                .orElseThrow(() -> new RuntimeException("Invoice not found"));

	        return ResponseEntity.ok(bill);
	    }

//	    
	    
	    
	    
	    @GetMapping("/voucher-no-details")
		 public ResponseEntity<Map<String, Object>> getVoucherNoDetails(
		         @RequestParam String voucherNo, HttpServletRequest request) {

		     setDatabaseContextFromHeader(request);
		     dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
		     DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));

//		     PurchaseOrder po = purchaseOrderRepository.findByPoNumber(poNumber)
//		             .orElseThrow(() -> new RuntimeException("PO not found"));
//		     
		     BillingPo bp=billingPoRepository.findById(voucherNo).orElse(null);

		     Map<String, Object> response = new LinkedHashMap<>();
//		     response.put("poNumber", po.getPoNumber());
//		     response.put("poDate", po.getPoDate() != null ? po.getPoDate().toString() : null);
		     String poNumber=bp.getPoNumber().getPoNumber();
		     String customerName=bp.getCustomerId().getCustomerName();
		     String totalBillValue=""+bp.getTotalOrderedVal();
		     String customerId=bp.getCustomerId().getCustomerID();
		     
		     UserCompany uc=userCompanyRepository.findFirstByOrderByIdAsc();
      	     String companyState=uc.getRegisteredOfficeState();
      	     
      	     String taxType="";
      	     
      	     String customerState=bp.getCustomerId().getCustomerState();
      	     if(companyState.equalsIgnoreCase(customerState))
      	     {
      	    	 taxType="SGST_CGST";
      	     }
      	     else {
      	    	 taxType="IGST";
			}
		     
		     
//		     String customerName=po.getCustomer().getCustomerName();
//		     String customerAddress="Address: "+po.getCustomer().getCustomerAddress1()+","+
//		    		 				po.getCustomer().getCustomerAddress2()+", "+"\n"+
//		    		 				"State: "+po.getCustomer().getCustomerState()+","+
//		    		 				"District: "+po.getCustomer().getCustomerDistrict()+","+"\n"+
//		    		 				"Email: "+po.getCustomer().getCustomerEmail()+","+
//		    		 				"Contact: "+po.getCustomer().getCustomerContact();
//		     String customerState=po.getCustomer().getCustomerState();
//		     String totalValue=po.getTotal();
//		     String customerId=po.getCustomer().getCustomerID();
//		     
//		     UserCompany uc=userCompanyRepository.findFirstByOrderByIdAsc();
//		     String companyState=uc.getRegisteredOfficeState();
		     
		     

		     response.put("poNumber", poNumber);
		     response.put("customerName", customerName);
		     response.put("totalBillValue", totalBillValue);
		     response.put("customerId", customerId);
		     response.put("taxType", taxType);
		    
		     

		     return ResponseEntity.ok(response);
		 }
//	    
	    
	    
//	    @GetMapping("/get-all-po-numbers")
//	    public ResponseEntity<?> getAllPoNumbers(
//	    		@RequestParam String voucherNumber,
//	            HttpServletRequest requestHttp) {
//	    	
//
//	        setDatabaseContextFromHeader(requestHttp);
//	        dataSourceConfig.registerNewDataSource(requestHttp.getHeader("X-DB-Name"));
//	        DatabaseContextHolder.setCurrentDb(requestHttp.getHeader("X-DB-Name"));
//
//	        System.out.println("voucher number getting from fe "+voucherNumber);
//	        
//	        List<String> poNumberList =billingPoRepository.findPoNumberByVoucherNo(voucherNumber);
//	        
//	        System.out.println("printing vouchers numbers");
//	        poNumberList.forEach(System.out::println);
//
//	        
//	        return ResponseEntity.ok(Map.of(
//	                "poNumberList",  poNumberList
//	        ));
//	    }

	    
	    @GetMapping("/get-all")
	    public ResponseEntity<?> getAllBillingPos(HttpServletRequest requestHttp) {
	        setDatabaseContextFromHeader(requestHttp);
	        dataSourceConfig.registerNewDataSource(requestHttp.getHeader("X-DB-Name"));
	        DatabaseContextHolder.setCurrentDb(requestHttp.getHeader("X-DB-Name"));

	        List<BillingPo> billingPos = billingPoRepository.findAll();

	        return ResponseEntity.ok(billingPos);
	    }
	    
	    
	    @GetMapping("/poNumber-billing-po-data")
	    public ResponseEntity<?> getBillingPoByPoNumber(
	            @RequestParam("poNumber") String poNumber,
	            HttpServletRequest requestHttp) {

	        // 🔹 handle dynamic DB selection (if you use X-DB-Name header)
	    	 setDatabaseContextFromHeader(requestHttp);
	        // setDatabaseContextFromHeader(request); // if you already have this utility

	        List<BillingPo> result = billingPoService.getBillingPoDataByPoNumber(poNumber);

	        if (result.isEmpty()) {
	            return ResponseEntity.noContent().build();
	        }

	        return ResponseEntity.ok(result);
	    }
	    
	    
//	    @DeleteMapping("/delete-invoice-bill")
//	    @Transactional
//	    public ResponseEntity<String> deleteBillInvoice(
//	            @RequestParam String voucherNo,
//	            HttpServletRequest request) {
//
//	        setDatabaseContextFromHeader(request);
//	        dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
//	        DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));
//
//	        billingPoService.deleteInvoiceBill(voucherNo);
//	        return ResponseEntity.ok("Invoice deleted successfully with ID: " + voucherNo);
//	    }

	    
	    @DeleteMapping("/delete-invoice-bill")
	    public ResponseEntity<?> deleteInvoice(
	            @RequestParam String voucherNo,
	            HttpServletRequest request) {

	        setDatabaseContextFromHeader(request);

	        if(accountsRepository.existsByBillingPo_VoucherNo(voucherNo)){
	            return ResponseEntity
	                    .status(HttpStatus.CONFLICT)
	                    .body("Cannot delete — payment exists");
	        }

	        billingPoRepository.deleteById(voucherNo);

	        return ResponseEntity.ok("Invoice deleted");
	    }
	    
	    @PutMapping(
	    	    value = "/update-invoice-bill",
	    	    consumes = MediaType.MULTIPART_FORM_DATA_VALUE
	    	)
	    	public ResponseEntity<?> updateInvoiceBill(
	    	        @RequestPart("data") String data,
	    	        @RequestPart(value = "invoiceFile", required = false) MultipartFile invoiceFile,
	    	        HttpServletRequest request) {

	    	    try {

	    	        // ================= TENANT CONTEXT =================
	    	        setDatabaseContextFromHeader(request);
	    	        String dbName = request.getHeader("X-DB-Name");

	    	        dataSourceConfig.registerNewDataSource(dbName);
	    	        DatabaseContextHolder.setCurrentDb(dbName);

	    	        // ================= VALIDATE DATA =================
	    	        if (data == null || data.isBlank()) {
	    	            return ResponseEntity.badRequest()
	    	                    .body("Request payload missing");
	    	        }

	    	        // ================= JSON → DTO =================
	    	        ObjectMapper mapper = new ObjectMapper();
	    	        mapper.findAndRegisterModules(); // Handles dates safely

	    	        BillingPoRequestDTO dto =
	    	                mapper.readValue(data, BillingPoRequestDTO.class);

	    	        // ================= SERVICE CALL =================
	    	        billingPoService.updateInvoice(dto, invoiceFile);

	    	        return ResponseEntity.ok("Invoice updated successfully");

	    	    }
	    	    // 🔒 BUSINESS RULE — PAYMENT LOCK
	    	    catch (IllegalStateException ex) {
	    	        return ResponseEntity.status(HttpStatus.CONFLICT)
	    	                .body(ex.getMessage());
	    	    }
	    	    // ❌ BAD INPUT JSON
	    	    catch (JsonProcessingException ex) {
	    	        ex.printStackTrace();
	    	        return ResponseEntity.badRequest()
	    	                .body("Invalid invoice data format");
	    	    }
	    	    // ❌ FILE / IO ERROR
	    	    catch (IOException ex) {
	    	        ex.printStackTrace();
	    	        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
	    	                .body("File processing failed");
	    	    }
	    	    // ❌ UNKNOWN ERROR
	    	    catch (Exception ex) {
	    	        ex.printStackTrace();
	    	        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
	    	                .body("Update failed");
	    	    }
	    	}


}

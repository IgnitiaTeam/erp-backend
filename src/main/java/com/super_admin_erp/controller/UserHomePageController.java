package com.super_admin_erp.controller;

import java.sql.Date;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.super_admin_erp.config.DataSourceConfig;
import com.super_admin_erp.config.DatabaseContextHolder;
import com.super_admin_erp.dto.AllPendingPosDataDto;
import com.super_admin_erp.dto.AnalysisPoReportDto;
import com.super_admin_erp.dto.BillingReportDTOReport;
import com.super_admin_erp.dto.PoEddMaxEddDateDto;
import com.super_admin_erp.dto.PoStatusReport;
import com.super_admin_erp.dto.PurchaseOrderDTO_OverReport;
import com.super_admin_erp.dto.UnChallanedPoDTO;
import com.super_admin_erp.dto.UnIssuedPoDTO;
import com.super_admin_erp.dto.UnIssuedPoDTO_IF;
import com.super_admin_erp.dto.UnReceiptPosDTO;
import com.super_admin_erp.model.GeneratePo;
import com.super_admin_erp.model.GeneratePoProduct;
import com.super_admin_erp.model.PurchaseOrder;
import com.super_admin_erp.repository.GeneratePoProductRepository;
import com.super_admin_erp.repository.GeneratePoRepository;
import com.super_admin_erp.repository.PurchaseOrderRepository;
import com.super_admin_erp.service.HomePageService;

import jakarta.servlet.http.HttpServletRequest;

@RestController
@RequestMapping("/api/user-home")
public class UserHomePageController extends BaseController {

	@Autowired
    private DataSourceConfig dataSourceConfig;
	
	@Autowired
	private PurchaseOrderRepository purchaseOrderRepository;
	
	@Autowired
	private  GeneratePoRepository generatePoRepository;
	
	@Autowired
	private GeneratePoProductRepository generatePoProductRepository;
	
	
	
	
	
	@Autowired
	private HomePageService homePageService;
	
	
//	@GetMapping("/total-pending-pos")
//	public int getTotalPendingPos(HttpServletRequest request) {
//		setDatabaseContextFromHeader(request);
//    	dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
//        DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));
//        int pending_counts= purchaseOrderRepository.countAllPendingPos();
//        
//        return pending_counts;
//	}
	
//	[[[[[[[[[[[[[[[[[[new code 04 feb]]]]]]]]]]]]]]]]]]
	
	@GetMapping("/total-pending-pos")
	public int getTotalPendingPos( @RequestParam String displayName,HttpServletRequest request) {
		setDatabaseContextFromHeader(request);
    	dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
        DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));
        int pending_counts= purchaseOrderRepository.countAllPendingPos(displayName);
        
        return pending_counts;
	}
	
	//>>>>>>>>>>>>>Monika<<<<<<<<<<<<<<<<<<<<<<<<<<<<<
//	@GetMapping("/un-receipt-pos-list")
//	public List<UnReceiptPosDTO> getUnReceiptPosList1(HttpServletRequest request) {
//	    System.out.println("========== Fetching UN-RECEIPT POs ==========");
//
//	    setDatabaseContextFromHeader(request);
//	    dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
//	    DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));
//
//	    // ✅ Fetches UN-RECEIPT POs ordered by max EDD date
//	    List<PurchaseOrder> unReceiptPosList = purchaseOrderRepository.fetchUnReceiptPos();
//
//	    System.out.println("Fetched " + unReceiptPosList.size() + " un-receipt POs");
//	   
//	    List<UnReceiptPosDTO> unReceiptPosDTOList = unReceiptPosList.stream()
//	        .map(po -> {
//	            // Calculate pending since in days
//	            long pendingSince = ChronoUnit.DAYS.between(po.getPoDate(), LocalDate.now());
//
//	            // Get customer name and location
//	            String customerName = po.getCustomer() != null ? po.getCustomer().getCustomerName() : "N/A";
//	            String customerDistrict = po.getCustomer() != null ? po.getCustomer().getCustomerDistrict() : "N/A";
//	            String customerLocation = po.getCustomerOfficeId() != null ?
//	                po.getCustomerOfficeId().getCustomerLocation() : "N/A";
//
//	            // ✅ Calculate max EDD date from all vendor POs and products
//	            LocalDate maxEddDate = calculateMaxEddDate1(po);
//
//	            System.out.println("PO: " + po.getPoNumber() + " | Status: " + po.getStatus() +
//	                             " | Customer: " + customerName + " | Max EDD: " + maxEddDate);
//
//	            // Create and return DTO 
//	            return new UnReceiptPosDTO(
//	                po.getPoNumber(),
//	                po.getPoDate(),
//	                po.getEndDate(),
//	                maxEddDate,  
//	                customerName,
//	                customerDistrict,
//	                pendingSince,
//	                po.getPoUploadPath()
//	            );
//	        })
//	        .collect(Collectors.toList());
//
//	    System.out.println("Total records returned: " + unReceiptPosDTOList.size());
//
//	    return unReceiptPosDTOList;
//	}
	
//	[[[[[[[[[[[[[[[[[[[[[[[new code 04 feb]]]]]]]]]]]]]]]]]]]]]]]
	
	@GetMapping("/un-receipt-pos-list")
	public List<UnReceiptPosDTO> getUnReceiptPosList1(@RequestParam String displayName,HttpServletRequest request) {
	    System.out.println("========== Fetching UN-RECEIPT POs ==========");

	    setDatabaseContextFromHeader(request);
	    dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
	    DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));

	    // ✅ Fetches UN-RECEIPT POs ordered by max EDD date
	    List<UnIssuedPoDTO_IF> unReceiptPosList = purchaseOrderRepository.fetchUnReceiptPos(displayName);

	    System.out.println("Fetched " + unReceiptPosList.size() + " un-receipt POs");
	   
	    List<UnReceiptPosDTO> unReceiptPosDTOList = unReceiptPosList.stream()
	        .map(po -> {
	            // Calculate pending since in days
	            long pendingSince = ChronoUnit.DAYS.between(po.getPoDate(), LocalDate.now());

	            // Get customer name and location
	            String customerName = po.getCustomerName() != null ? po.getCustomerName() : "N/A";
	            String customerDistrict = po.getCustomerName() != null ? po.getCustomerDistrict() : "N/A";
	           // String customerLocation = po.getCustomerOfficeId() != null ?  po.getCustomerOfficeId().getCustomerLocation() : "N/A";

	            // ✅ Calculate max EDD date from all vendor POs and products
	            LocalDate maxEddDate = calculateMaxEddDate1(po);

	            

	            // Create and return DTO 
	            return new UnReceiptPosDTO(
	                po.getPoNumber(),
	                po.getPoDate(),
	                po.getEndDate(),
	                maxEddDate,  
	                customerName,
	                customerDistrict,
	                pendingSince,
	                po.getViewPdf()
	            );
	        })
	        .collect(Collectors.toList());

	    System.out.println("Total records returned: " + unReceiptPosDTOList.size());

	    return unReceiptPosDTOList;
	}
	
	private LocalDate calculateMaxEddDate1(UnIssuedPoDTO_IF po) {
		// TODO Auto-generated method stub
		return null;
	}
//	@GetMapping("/total-un-issued-pos")
//	public long getTotalUnIssuedPos(HttpServletRequest request) {
//		setDatabaseContextFromHeader(request);
//    	dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
//        DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));
//        long  pending_counts_un_issued_pos= purchaseOrderRepository.countAmcPosWhereMoveToIsNull();
//        
//        return pending_counts_un_issued_pos;
//	}
//	[[[[[[[[[[[[[[new code 04 feb 26]]]]]]]]]]]]]]
	
	@GetMapping("/total-un-issued-pos")
	public long getTotalUnIssuedPos( @RequestParam String displayName,HttpServletRequest request) {
		setDatabaseContextFromHeader(request);
    	dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
        DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));
        long  pending_counts_un_issued_pos= purchaseOrderRepository.countAmcPosWhereMoveToIsNull(displayName);
        
        return pending_counts_un_issued_pos;
	}
	
//	@GetMapping("/total-awaiting-receipt-pos")
//	public long getTotalAwaitingReceiptPos(HttpServletRequest request) {
//		setDatabaseContextFromHeader(request);
//    	dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
//        DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));
//        long pending_counts_awaiting_receipts= purchaseOrderRepository.countAllAwaitingReceiptsPos();
//        
//        return pending_counts_awaiting_receipts;
//	}
//	
//	
//	@GetMapping("/total-un-challaned-receipts")
//	public long getTotalUnChallanedReceiptsPos(HttpServletRequest request) {
//
//	    setDatabaseContextFromHeader(request);
//	    dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
//	    DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));
//
//	    long pendingCounts = purchaseOrderRepository.countPendingPosWhereEddIsNull();
//	    return pendingCounts;
//	}
//
//	
//	
//	@GetMapping("/all-pending-pos-data")
//	public List<AllPendingPosDataDto> getAllPendingPosDataDto(HttpServletRequest request)
//	{setDatabaseContextFromHeader(request);
//	dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
//    DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));
//		return purchaseOrderRepository.allPendingPosDataDtos();
//		
//	}
	
//	[[[[[[[[[[[[[[[[new code 04 feb]]]]]]]]]]]]]]]]
	
	@GetMapping("/total-awaiting-receipt-pos")
	public long getTotalAwaitingReceiptPos( @RequestParam String displayName,HttpServletRequest request) {
		setDatabaseContextFromHeader(request);
    	dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
        DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));
        long pending_counts_awaiting_receipts= purchaseOrderRepository.countAllAwaitingReceiptsPos(displayName);
        
        return pending_counts_awaiting_receipts;
	}
	@GetMapping("/total-un-challaned-receipts")
	public long getTotalUnChallanedReceiptsPos(@RequestParam String displayName,HttpServletRequest request) {

	    setDatabaseContextFromHeader(request);
	    dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
	    DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));
	    
	    System.out.println("displayNameg--etTotalUnChallanedReceiptsPos"+displayName);

	    long pendingCounts = purchaseOrderRepository.countPendingPosWhereEddIsNull(displayName);
	    return pendingCounts;
	}

	
	
	@GetMapping("/all-pending-pos-data")
	public List<AllPendingPosDataDto> getAllPendingPosDataDto(@RequestParam String displayName,HttpServletRequest request)
	{setDatabaseContextFromHeader(request);
	dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
    DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));
		return purchaseOrderRepository.allPendingPosDataDtos(displayName);
		
	}
	
	
	
//	@GetMapping("/all-completed-pos-data")
//	public List<AllPendingPosDataDto> getAllCompletedPosDataDto(HttpServletRequest request)
//	{setDatabaseContextFromHeader(request);
//	dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
//    DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));
//		return purchaseOrderRepository.allCompletedPosDataDtos();
//		
//	}
//	
//	
//	
//	@GetMapping("/get-po-expiring-in-next-week")
//	public List<String> getPoExpiringInNextWeek(HttpServletRequest request) {
//		setDatabaseContextFromHeader(request);
//    	dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
//        DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));
//        List<String> po_expiring_next_week= purchaseOrderRepository.findPoNumbersExpiringNextWeek();
//        
//        return po_expiring_next_week;
//	}
//	
//	@GetMapping("/get-po-expired")
//	public List<String> getPoExpired(HttpServletRequest request) {
//		setDatabaseContextFromHeader(request);
//    	dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
//        DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));
//        List<String> po_expired= purchaseOrderRepository.findPoNumbersExpired();
//        
//        return po_expired;
//	}
	
	
//	[[[[[[[[[[[[[[[[[[new code 04 feb 2026]]]]]]]]]]]]]]]]]]
	
	@GetMapping("/all-completed-pos-data")
	public List<AllPendingPosDataDto> getAllCompletedPosDataDto(@RequestParam String displayName,HttpServletRequest request)
	{setDatabaseContextFromHeader(request);
	dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
    DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));
		return purchaseOrderRepository.allCompletedPosDataDtos(displayName);
		
	}
	
	
	
	@GetMapping("/get-po-expiring-in-next-week")
	public List<String> getPoExpiringInNextWeek(@RequestParam String displayName,HttpServletRequest request) {
		setDatabaseContextFromHeader(request);
    	dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
        DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));
        List<String> po_expiring_next_week= purchaseOrderRepository.findPoNumbersExpiringNextWeek(displayName);
        
        return po_expiring_next_week;
	}
	
	@GetMapping("/get-po-expired")
	public List<String> getPoExpired(@RequestParam String displayName,HttpServletRequest request) {
		setDatabaseContextFromHeader(request);
    	dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
        DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));
        List<String> po_expired= purchaseOrderRepository.findPoNumbersExpired(displayName);
        
        return po_expired;
    	}
        
//	
//	@GetMapping("/get-edd-expiring-next-week")
//	public List<String> getMaxEddDateExpiringNextWeek(HttpServletRequest request) {
//	    setDatabaseContextFromHeader(request);
//	    dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
//	    DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));
//
//	    List<Object[]> results = generatePoProductRepository.findDistinctPoNumberWithMaxEddDate();
//
//	    LocalDate today = LocalDate.now();
//	    LocalDate nextWeek = today.plusDays(7);
//
//	    // filter: only POs whose max EDD falls in the next 7 days
//	    return results.stream()
//	            .filter(row -> row[1] != null)
//	            .filter(row -> {
//	                LocalDate maxEdd = ((Date) row[1]).toLocalDate();
//	                return !maxEdd.isBefore(today) && !maxEdd.isAfter(nextWeek);
//	            })
//	            .map(row -> (String) row[0]) // return only po_number
//	            .toList();
//	}
	
	@GetMapping("/get-edd-expiring-next-week")
	public List<PoEddMaxEddDateDto> getMaxEddDateExpiringNextWeek(HttpServletRequest request) {
	    setDatabaseContextFromHeader(request);
	    dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
	    DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));

	    List<Object[]> results = generatePoProductRepository.findDistinctPoNumberWithMaxEddDate();

	    LocalDate today = LocalDate.now();
	    LocalDate nextWeek = today.plusDays(7);

	    List<PoEddMaxEddDateDto> response = results.stream()
	            .filter(row -> row[1] != null)
	            .map((Object[] row) -> {
	                String poNumber = (String) row[0];
	                LocalDate maxEdd = ((Date) row[1]).toLocalDate();
	                return new PoEddMaxEddDateDto(poNumber, maxEdd);
	            })
	            .filter(dto -> !dto.getMaxEddDate().isBefore(today) && !dto.getMaxEddDate().isAfter(nextWeek))
	            .collect(Collectors.toList());   // instead of .toList() (better compatibility)
	    
	    return response;
	}
	
	
	
//	=========DRILLDOWNS=====================
	
//	=========DRILLDOWNS Pending=====================
	 @GetMapping("/get-all-EddPendingPosData")
	 public List<Map<String, Object>> getAllEddPendingPosData( @RequestParam String poNumber, HttpServletRequest request)
    {
	     setDatabaseContextFromHeader(request);
	     dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
	     DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));
	     System.out.println("getAllEddPendingPosData po Number"+poNumber);
	     return homePageService.getAllEddPendingPosData(poNumber);
	 }
	
	 @GetMapping("/get-all-AddPendingPosData")
	 public List<Map<String, Object>> getAllAddPendingPosData( @RequestParam String poNumber,@RequestParam String vendorPoNumber, HttpServletRequest request)
    {
	     setDatabaseContextFromHeader(request);
	     dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
	     DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));
	     
	     System.out.println("getAllAddPendingPosData po Number"+poNumber);
	     System.out.println("getAllAddPendingPosData vendorPoNumber Number"+vendorPoNumber);
	     return homePageService.getAllAddPendingPosData(poNumber,vendorPoNumber);
	 }
	 
	 @GetMapping("/get-all-InspectionPendingPosData")
	 public List<Map<String, Object>> getAllInspectionPendingPosData( @RequestParam String vendorPoNumber, @RequestParam String invoiceNo,  HttpServletRequest request)
    {
	     setDatabaseContextFromHeader(request);
	     dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
	     DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));
	     System.out.println("getAllInspectionPendingPosData vendorPoNumber Number"+vendorPoNumber);
	     System.out.println("getAllInspectionPendingPosData vendorPoNumber Number INVOICE NO"+invoiceNo);
	     
	     return homePageService.getAllInspectionPendingPosData(vendorPoNumber,invoiceNo);
	 }
	 
	 @GetMapping("/get-all-DcPendingPosData")
	 public List<Map<String, Object>> getAllDcPendingPosData( @RequestParam String poNumber, HttpServletRequest request)
    {
	     setDatabaseContextFromHeader(request);
	     dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
	     DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));
	     System.out.println("getAllDcPendingPosData po Number"+poNumber);
	     return homePageService.getAllDcPendingPosData(poNumber);
	 }
//	=======================DRILDOWN Pending END===================
	 
//+++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++
	 
//		=======================DRILDOWN Completed Start===================	 
	 @GetMapping("/get-all-EddCompletedPosData")
	 public List<Map<String, Object>> getAllEddCompletedPosData( @RequestParam String poNumber, HttpServletRequest request)
    {
	     setDatabaseContextFromHeader(request);
	     dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
	     DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));
	     System.out.println("getAllEddCompletedPosData po Number"+poNumber);
	     return homePageService.getAllEddCompletedPosData(poNumber);
	 }
	
	 @GetMapping("/get-all-AddCompletedPosData")
	 public List<Map<String, Object>> getAllAddCompletedPosData( @RequestParam String poNumber,@RequestParam String vendorPoNumber, HttpServletRequest request)
    {
	     setDatabaseContextFromHeader(request);
	     dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
	     DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));
	     System.out.println("getAllAddCompletedPosData po Number"+poNumber+"vendorPoNumber"+vendorPoNumber);
	     return homePageService.getAllAddCompletedPosData(poNumber,vendorPoNumber);
	 }
	 
	 @GetMapping("/get-all-InspectionCompletedPosData")
	 public List<Map<String, Object>> getAllInspectionCompletedPosData( @RequestParam String poNumber, @RequestParam String invoiceNo, HttpServletRequest request)
    {
	     setDatabaseContextFromHeader(request);
	     dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
	     DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));
	     System.out.println("getAllInspectionCompletedPosData po Number"+poNumber);
	     return homePageService.getAllInspectionCompletedPosData(poNumber,invoiceNo);
	 }
	 
	 @GetMapping("/get-all-DcCompletedPosData")
	 public List<Map<String, Object>> getAllDcCompletedPosData( @RequestParam String poNumber, HttpServletRequest request)
    {
	     setDatabaseContextFromHeader(request);
	     dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
	     DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));
	     System.out.println("getAllDcCompletedPosData po Number"+poNumber);
	     return homePageService.getAllDcCompletedPosData(poNumber);
	 }
	 
	 
	 
//		=======================DRILDOWN Completed END===================		 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
//	public List<Map<String, Object>> getAlldetailAnalysisProduct(String analysisId) {
//        List<Object[]> results = analysisPoRepository.findAnalysisProductItemDetails(analysisId);
//
//        List<Map<String, Object>> detailAnalysisProductList = new ArrayList<>();
//
//        for (Object[] row : results) {
//            Map<String, Object> map = new HashMap<>();
//            map.put("itemId", row[0]);
//            map.put("description", row[1]);
//            map.put("itemType", row[2]);
//            map.put("modelNo", row[3]);
//            map.put("partNo", row[4]);
//            map.put("qty", row[5]);
//            map.put("sno", row[6]);
//            map.put("unitPrice", row[7]);
//            map.put("totalPrice", row[8]);
//            map.put("oemID", row[9]);
//            map.put("poItemId", row[10]);
//            map.put("vendorId", row[11]);
//            detailAnalysisProductList.add(map);
//        }
//
//        return detailAnalysisProductList;
//    }
	 
//	 >>>>>>>>monika 20 jan 2026>>>>>>>>>>>>>>>>>

//	 @GetMapping("/un-issued-pos")
//		public List<UnIssuedPoDTO> getUnIssuedPos(HttpServletRequest request) {
//		    System.out.println("========== getUnIssuedPos API called ==========");
//
//		    setDatabaseContextFromHeader(request);
//		    dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
//		    DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));
//
//		    // Fetch unissued POs from repository
//		    List<PurchaseOrder> unissuedPOs = purchaseOrderRepository.findAllUnIssuedPos();
//
//		    // Convert to DTO
//		    List<UnIssuedPoDTO> unissuedPosList = unissuedPOs.stream()
//		        .map(po -> {
//		            // Calculate pending since in days
//		            long pendingSince = ChronoUnit.DAYS.between(po.getPoDate(), LocalDate.now());
//
//		            // Get customer name and district
//		            String customerName = po.getCustomer() != null ? po.getCustomer().getCustomerName() : "N/A";
//		            String customerDistrict = po.getCustomer() != null ? po.getCustomer().getCustomerDistrict() : "N/A";
//
//		            // Create and return DTO
//		            return new UnIssuedPoDTO(
//		                po.getPoNumber(),
//		                po.getPoDate(),
//		                po.getEndDate(),
//		                customerName,
//		                customerDistrict,
//		                pendingSince,
//		                po.getPoUploadPath()
//		            );
//		        })
//		        .collect(Collectors.toList());
//
//		    System.out.println("Total records fetched: " + (unissuedPosList != null ? unissuedPosList.size() : 0));
//
//		    return unissuedPosList;
//		}
//	 [[[[[[[[[[[[[[[new code 04 feb ]]]]]]]]]]]]]]]
	 
	 @Transactional(readOnly = true)
	 @GetMapping("/un-issued-pos")
		public List<UnIssuedPoDTO> getUnIssuedPos(@RequestParam String displayName,HttpServletRequest request) {
		    System.out.println("========== getUnIssuedPos API called ==========");

		    setDatabaseContextFromHeader(request);
		    dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
		    DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));
            System.out.println("displayName---"+displayName);
		    // Fetch unissued POs from repository
		    List<UnIssuedPoDTO_IF> unissuedPOs = purchaseOrderRepository.findAllUnIssuedPos(displayName);
            System.out.println("unissuedPOs-----"+unissuedPOs.size());
		    // Convert to DTO
		    List<UnIssuedPoDTO> unissuedPosList = unissuedPOs.stream()
		        .map(po -> {
		            // Calculate pending since in days
		            long pendingSince = po.getPendingSince();

		            // Get customer name and district
		            String customerName = po.getCustomerName() != null ? po.getCustomerName() : "N/A";
		            String customerDistrict = po.getCustomerDistrict() != null ? po.getCustomerDistrict() : "N/A";

		            // Create and return DTO
		            return new UnIssuedPoDTO(
		                po.getPoNumber(),
		                po.getPoDate(),
		                po.getEndDate(),
		                customerName,
		                customerDistrict,
		                pendingSince,
		                po.getViewPdf()
		            );
		        })
		        .collect(Collectors.toList());

		    System.out.println("Total records fetched: " + (unissuedPosList != null ? unissuedPosList.size() : 0));

		    return unissuedPosList;
		}
	 
		//>>>>>>>>>>>>>>>>>MMMMM>>>>>>>>>
//		@GetMapping("/un-receipt-pos-list")
//		public List<UnReceiptPosDTO> getUnReceiptPosList(HttpServletRequest request) {
//		    System.out.println("========== Fetching UN-RECEIPT POs ==========");
//
//		    setDatabaseContextFromHeader(request);
//		    dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
//		    DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));
//
//		    // ✅ Fetches UN-RECEIPT POs ordered by max EDD date
//		    List<PurchaseOrder> unReceiptPosList = purchaseOrderRepository.fetchUnReceiptPos();
//
//		    System.out.println("Fetched " + unReceiptPosList.size() + " un-receipt POs");
//		   
//		    List<UnReceiptPosDTO> unReceiptPosDTOList = unReceiptPosList.stream()
//		        .map(po -> {
//		            // Calculate pending since in days
//		            long pendingSince = ChronoUnit.DAYS.between(po.getPoDate(), LocalDate.now());
//
//		            // Get customer name and location
//		            String customerName = po.getCustomer() != null ? po.getCustomer().getCustomerName() : "N/A";
//		            String customerDistrict = po.getCustomer() != null ? po.getCustomer().getCustomerDistrict() : "N/A";
//		            String customerLocation = po.getCustomerOfficeId() != null ?
//		                po.getCustomerOfficeId().getCustomerLocation() : "N/A";
//
//		            // ✅ Calculate max EDD date from all vendor POs and products
//		            LocalDate maxEddDate = calculateMaxEddDate1(po);
//
//		            System.out.println("PO: " + po.getPoNumber() + " | Status: " + po.getStatus() +
//		                             " | Customer: " + customerName + " | Max EDD: " + maxEddDate);
//
//		            // Create and return DTO
//		            return new UnReceiptPosDTO(
//		                po.getPoNumber(),
//		                po.getPoDate(),
//		                po.getEndDate(),
//		                maxEddDate,  
//		                customerName,
//		                customerDistrict,
//		                pendingSince,
//		                po.getPoUploadPath()
//		            );
//		        })
//		        .collect(Collectors.toList());
//
//		    System.out.println("Total records returned: " + unReceiptPosDTOList.size());
//
//		    return unReceiptPosDTOList;
//		}

		// ✅ Helper method to calculate max EDD date
		// Helper method to calculate max EDD date
		private LocalDate calculateMaxEddDate(PurchaseOrder po) {
		    try {
		        // Get all GeneratePo entities for this PO
		        List<GeneratePo> generatePos = generatePoRepository.findByPoNumber(po);

		        if (generatePos == null || generatePos.isEmpty()) {
		            return null;
		        }

		        // Find max EDD date across all vendor POs and their products
		        LocalDate maxDate = null;
		        
		        for (GeneratePo gp : generatePos) {
		            if (gp.getItems() != null) {
		                for (GeneratePoProduct item : gp.getItems()) {
		                    if (item.getEddDate() != null) {
		                        LocalDate eddDate = item.getEddDate().toLocalDate();
		                        if (maxDate == null || eddDate.isAfter(maxDate)) {
		                            maxDate = eddDate;
		                        }
		                    }
		                }
		            }
		        }
		        
		        return maxDate;
		    } catch (Exception e) {
		        System.err.println("Error calculating max EDD: " + e.getMessage());
		        return null;
		    }
		}
	//>>>>>>>>>>>>>>>>>>>>>>>>>>>>Monika>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>
//		@GetMapping("/un-challaned-pos")
//		public List<UnChallanedPoDTO> getUnChallanedPos(HttpServletRequest request) {
//		    System.out.println("========== getUnChallanedPos API called ==========");
//
//		    setDatabaseContextFromHeader(request);
//		    dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
//		    DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));
//
//		    // Fetch un-challaned POs from repository
//		    List<PurchaseOrder> unchallanedPOs = purchaseOrderRepository.findAllUnChallanedPos();
//
//		    // Convert to DTO
//		    List<UnChallanedPoDTO> unchallanedPosList = unchallanedPOs.stream()
//		        .map(po -> {
//		            // Calculate pending since in days
//		            long pendingSince = ChronoUnit.DAYS.between(po.getPoDate(), LocalDate.now());
//
//		            // Get customer name and district
//		            String customerName = po.getCustomer() != null ? po.getCustomer().getCustomerName() : "N/A";
//		            String customerDistrict = po.getCustomer() != null ? po.getCustomer().getCustomerDistrict() : "N/A";
//
//		            // Create and return DTO
//		            return new UnChallanedPoDTO(
//		                po.getPoNumber(),
//		                po.getPoDate(),
//		                po.getEndDate(),
//		                customerName,
//		                customerDistrict,
//		                pendingSince,
//		                po.getPoUploadPath()
//		            );
//		        })
//		        .collect(Collectors.toList());
//
//		    System.out.println("Total records fetched: " + (unchallanedPosList != null ? unchallanedPosList.size() : 0));
//
//		    return unchallanedPosList;
//		}
		
//		[[[[[[[[[[[[[[[[[new code 04 feb 26]]]]]]]]]]]]]]]]]
		
		@GetMapping("/un-challaned-pos")
		public List<UnChallanedPoDTO> getUnChallanedPos(@RequestParam String displayName,HttpServletRequest request) {
		    System.out.println("========== getUnChallanedPos API called ==========");

		    setDatabaseContextFromHeader(request);
		    dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
		    DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));

		    // Fetch un-challaned POs from repository
		    List<UnIssuedPoDTO_IF> unchallanedPOs = purchaseOrderRepository.findAllUnChallanedPos(displayName);

		    // Convert to DTO
		    List<UnChallanedPoDTO> unchallanedPosList = unchallanedPOs.stream()
		        .map(po -> {
		            // Calculate pending since in days
		            long pendingSince = po.getPendingSince();

		            // Get customer name and district
		            String customerName = po.getCustomerName() != null ? po.getCustomerName() : "N/A";
		            String customerDistrict = po.getCustomerDistrict() != null ? po.getCustomerDistrict() : "N/A";

		            // Create and return DTO
		            return new UnChallanedPoDTO(
		                po.getPoNumber(),
		                po.getPoDate(),
		                po.getEndDate(),
		                customerName,
		                customerDistrict,
		                pendingSince,
		                po.getViewPdf()
		            );
		        })
		        .collect(Collectors.toList());

		    System.out.println("Total records fetched: " + (unchallanedPosList != null ? unchallanedPosList.size() : 0));

		    return unchallanedPosList;
		}
		
		//>>>>>>>>>>>>>>>>>>>>>>>>>>>>Rajeev>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>
		 @Transactional(readOnly = true)
		 @GetMapping("/overall-report")
			public List<PurchaseOrderDTO_OverReport> getPurchaseOrdersByFinancialYear(@RequestParam String displayName,HttpServletRequest request) {
			    System.out.println("========== getPurchaseOrdersByFinancialYear=========");

			    setDatabaseContextFromHeader(request);
			    dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
			    DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));
	       
	
			    List<PurchaseOrderDTO_OverReport> overallrepo = purchaseOrderRepository.findByFinancialYear(displayName);
	            System.out.println("unissuedPOs-----"+overallrepo.size());
			

			    return overallrepo;
			}
			
			 @Transactional(readOnly = true)
			 @GetMapping("/billing-report")
				public List<BillingReportDTOReport> getbillingReportByFinancialYear(@RequestParam String displayName,HttpServletRequest request) {
				    System.out.println("========== getPurchaseOrdersByFinancialYear=========");

				    setDatabaseContextFromHeader(request);
				    dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
				    DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));
		       
		
				    List<BillingReportDTOReport> billingrepo = purchaseOrderRepository.billingReportByFinancialYear(displayName);
		            System.out.println("unissuedPOs-----"+billingrepo.size());
				

				    return billingrepo;
				}
			 
			 @Transactional(readOnly = true)
			 @GetMapping("/pending-analysis-po")
				public List<AnalysisPoReportDto> getPendingAnalysisPoByFinancialYear(@RequestParam String displayName,HttpServletRequest request) {
				    System.out.println("========== getPurchaseOrdersByFinancialYear=========");

				    setDatabaseContextFromHeader(request);
				    dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
				    DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));
		       
		
				    List<AnalysisPoReportDto> pendingAnalysispo = purchaseOrderRepository.pendingAnalysisPoByFinancialYear(displayName);
		            System.out.println("unissuedPOs-----"+pendingAnalysispo.size());
				

				    return pendingAnalysispo;
				}
			 
				@GetMapping("/total-pending-analysis-po")
				public long getTotalPendingAnalysisPoByFinancialYear(@RequestParam String displayName,HttpServletRequest request) {

				    setDatabaseContextFromHeader(request);
				    dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
				    DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));
				    
				    System.out.println("displayNameg--etTotalUnChallanedReceiptsPos"+displayName);

				    long pendingCounts = purchaseOrderRepository.countPendingAnalysisPo(displayName);
				    return pendingCounts;
				}

				
				 @GetMapping("/po-status-report")
					public List<PoStatusReport> getPoStatusReportByFinancialYear(@RequestParam String displayName,HttpServletRequest request) {
					    System.out.println("========== getPoStatusReportByFinancialYear=========");

					    setDatabaseContextFromHeader(request);
					    dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
					    DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));
			       
				
					    List<PoStatusReport> postatusData = purchaseOrderRepository.poStatusReportByFinancialYear(displayName);
			            System.out.println("unissuedPOs-----"+postatusData.size());
					

					    return postatusData;
					}
}

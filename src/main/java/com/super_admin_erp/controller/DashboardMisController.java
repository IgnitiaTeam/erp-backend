package com.super_admin_erp.controller;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.super_admin_erp.config.DataSourceConfig;
import com.super_admin_erp.config.DatabaseContextHolder;
import com.super_admin_erp.dto.BillingPaymentPendingDetailsDto;
import com.super_admin_erp.dto.ExceptionDelaysDTO;
import com.super_admin_erp.dto.VendorOrdersPendingDetailsDto;
import com.super_admin_erp.model.FinancialYear;
import com.super_admin_erp.model.PurchaseOrder;
import com.super_admin_erp.repository.AccountsRepository;
import com.super_admin_erp.repository.DashboardMisRepository;
import com.super_admin_erp.repository.EmdDepositRepository;
import com.super_admin_erp.repository.FinancialYearRepository;
import com.super_admin_erp.repository.SecurityDepositRepository;
import com.super_admin_erp.repository.VendorPoInvoiceItemRepository;

import jakarta.servlet.http.HttpServletRequest;

@RestController
@RequestMapping("/api/dashboard-mis")
public class DashboardMisController  extends BaseController{
//
//
	 @Autowired
	    private DataSourceConfig dataSourceConfig;
	 
	 @Autowired
	 private DashboardMisRepository dashboardMisRepository;
	 
	 @Autowired VendorPoInvoiceItemRepository vendorPoInvoiceItemRepository;
//	
//	 
//	 @GetMapping("/get-counts-issued")
//	    public ResponseEntity<?> getCountsIssued(@RequestParam String selectedYear,String selectedYearBack,
//
//	            HttpServletRequest requestHttp) {
//	    	
//		 	System.out.println("selected year "+selectedYear);
//		 	System.out.println("selected year back"+selectedYearBack);
//	        setDatabaseContextFromHeader(requestHttp);
//	        dataSourceConfig.registerNewDataSource(requestHttp.getHeader("X-DB-Name"));
//	        DatabaseContextHolder.setCurrentDb(requestHttp.getHeader("X-DB-Name"));
//
//
////	        int received_count=dashboardMisRepository.countNoOfReceivedPO();
//	        int received_count=dashboardMisRepository.countNoOfReceivedPOByYear(selectedYear);
//	        
////	        int issued_count=dashboardMisRepository.countNoOfIssuedPO();
//	        int selectedYr=Integer.parseInt(selectedYear);
//	        int issued_count=dashboardMisRepository.countNoOfIssuedPOByYear(selectedYr);
//	        
////	        int inspected_count=dashboardMisRepository.countNoOfInspectedPO();
//	        int inspected_partial_count=dashboardMisRepository.countNoOfInspectedPartialPOByYear(selectedYr);
//	        int inspected_full_count=dashboardMisRepository.countNoOfInspectedFullPOByYear(selectedYr);
//	        
////	        int challan_count=dashboardMisRepository.countNoOfChallanPO();
//	        int challan_count=dashboardMisRepository.countNoOfChallanPOByYear(selectedYr);
//	        
//	        int supply_count=dashboardMisRepository.receivedSupplyCount();
//	        int services_count=dashboardMisRepository.receivedServicesCount();
////	        int network_count=dashboardMisRepository.receivedNetworkCount();
//	        
//	    
//	        
//	        
//	        System.out.println("issued po count"+issued_count);
//	        return ResponseEntity.ok(Map.of(
////	                "issuedPo",      referenceNo,
//	        		   "receivedCounts",    received_count,
//	        		   "issuedCounts",issued_count,
//	        		   "inspectedpartialCounts",inspected_partial_count,
//	        		   "inspectedfullCounts",inspected_full_count,
//	        		   "challansCounts",challan_count,
//	        		   "supplyCounts",supply_count,
//	        		   "servicesCounts",services_count
//	        ));
//	    }
//	 
//	 
//	 @GetMapping("/get-in-process-order-amounts")
//	    public ResponseEntity<?> getInProcessOrderAmounts(@RequestParam String year,String nextYear,
//
//	            HttpServletRequest requestHttp) {
//	    	System.out.println("XXXXXXXXXXXXXXXXXX------------X");
//		
//	        setDatabaseContextFromHeader(requestHttp);
//	        dataSourceConfig.registerNewDataSource(requestHttp.getHeader("X-DB-Name"));
//	        DatabaseContextHolder.setCurrentDb(requestHttp.getHeader("X-DB-Name"));
//
//
////	       
//	        
////	        ========================
//	        int y1=Integer.parseInt(year);
//	        int y2=Integer.parseInt(nextYear); 
//	        LocalDate fromLocalDate = LocalDate.of(y1, 4, 1);
//            LocalDate toLocalDate = LocalDate.of( y2, 3, 31);
//            Date fromDate = java.sql.Date.valueOf(fromLocalDate);
//            Date toDate = java.sql.Date.valueOf(toLocalDate);
//         // formatter
//            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
//            String fromDateStr = fromLocalDate.format(formatter); // "01-1-2022"
//            String toDateStr = toLocalDate.format(formatter);     // "01-3-2023"
//            System.out.println("From datae"+fromDate);
//            System.out.println("To datae"+toDate);
//            LocalDate parsedFromLocalDate = LocalDate.parse(fromDateStr, formatter);
//            LocalDate parsedToLocalDate = LocalDate.parse(toDateStr, formatter);
//
//            // Step 4: Convert to java.sql.Date
//            Date fromDatee = java.sql.Date.valueOf(parsedFromLocalDate);
//            Date toDateee = java.sql.Date.valueOf(parsedToLocalDate);
//            
//           Double itemTotal = dashboardMisRepository.sumItemTotalPrice(fromDate, toDate);
////            Double itemTotal = dashboardMisRepository.sumItemTotalPrice(fromDatee, toDateee);
//            Double amcTotal = dashboardMisRepository.sumAmcPrice(fromDate, toDate);
//            
//            System.out.println("item Toatl"+itemTotal);
//            System.out.println("amc total"+amcTotal);
//
//            double safeItemTotal = itemTotal != null ? itemTotal : 0.0;
//            double safeAmcTotal = amcTotal != null ? amcTotal : 0.0;
//            
//            double purchase_order_amount=safeItemTotal+safeAmcTotal;
////            ============================================================================
////            =====================================================================
//            
//            
//            // April 1st to December 31st of the selected year
//            LocalDate fromApr = LocalDate.of(Integer.parseInt(year), 4, 1);
//            LocalDate toDec = LocalDate.of(Integer.parseInt(year), 12, 31);
//
//            // January 1st to March 31st of the next year
//            LocalDate fromJan = LocalDate.of(Integer.parseInt(nextYear), 1, 1);
//            LocalDate toMar = LocalDate.of(Integer.parseInt(nextYear), 3, 31);
//            Date fromAprDate = java.sql.Date.valueOf(fromApr);
//            Date toDecDate = java.sql.Date.valueOf(toDec);
//            Date fromJanDate = java.sql.Date.valueOf(fromJan);
//            Date toMarDate = java.sql.Date.valueOf(toMar);
//            Double aprToDecTotal = dashboardMisRepository.sumTotalFromAprilToDec(fromAprDate, toDecDate);
//            Double janToMarTotal = dashboardMisRepository.sumTotalFromJanToMar(fromJanDate, toMarDate);
//
//	        double safeResult_issued_amount = (aprToDecTotal != null ? aprToDecTotal : 0.0)
//	                                          + (janToMarTotal != null ? janToMarTotal : 0.0);
//	        
//	        
//	        
//	        String startDate = year + "-04-01";
//	        String endDate = nextYear + "-03-31";
//
//	        Double totalAmountChallanDelivery = dashboardMisRepository.getChallanTotalAmountBetweenDates(startDate, endDate);
//            double safe_challanAmount=totalAmountChallanDelivery != null ? totalAmountChallanDelivery : 0.0;
//	        
//	      
//	        return ResponseEntity.ok(Map.of(
////	                "issuedPo",      referenceNo,
//	        		   "receivedAmount",    purchase_order_amount,
//	        		   "issuedAmount",safeResult_issued_amount,
//	        		   "challanAmount",safe_challanAmount
//	        		  
//	        ));
//	    }
//	 
	 
//	 commented on 10-1-2025
//	 @GetMapping("/get-counts-issued-amounts")
//	    public ResponseEntity<?> getCountsIssuedAmounts(@RequestParam String selectedYearId,String nextYear,
//	            HttpServletRequest requestHttp) {
//	
//	        setDatabaseContextFromHeader(requestHttp);
//	        dataSourceConfig.registerNewDataSource(requestHttp.getHeader("X-DB-Name"));
//	        DatabaseContextHolder.setCurrentDb(requestHttp.getHeader("X-DB-Name"));
//
//	        FinancialYear fy=financialYearRepository.findById(selectedYearId).orElse(null);
//	        System.out.println("Financial year found"+fy.getFyId());
//
//	        
//	        
//	        Double challanAmount = dashboardMisRepository.countNoOfChallanPOByYearAmount(
//	                fy.getStartDate(), fy.getEndDate());
//	        
//
//	        double safeResultChallanAmount = challanAmount != null ? challanAmount : 0.0;
////	   ================================================
//	     // 🟣 New Logic — Financial year sum of 'total' from GeneratedPoProduct
//	      
//	       
//	      
//
////            Double aprToDecTotal = dashboardMisRepository.sumTotalFromAprilToDec(fromAprDate, toDecDate);
////            Double janToMarTotal = dashboardMisRepository.sumTotalFromJanToMar(fromJanDate, toMarDate);
//
//	        Double issuedAmount = dashboardMisRepository.countNoOfIssuedPOByYearAmount(
//	                fy.getStartDate(), fy.getEndDate());
//	        double safeResult_issued_amount = issuedAmount != null ? issuedAmount : 0.0;
//	        
//	        
//	        Double receivedAmount = dashboardMisRepository.countNoOfReceivedVendorPOByYearAmount(
//	                fy.getStartDate(), fy.getEndDate());
//	        double safeResult_received_amount = issuedAmount != null ? issuedAmount : 0.0;
////	        now for distribuor challan invoice received
//	        // 🗓 Financial year date range: 01-Apr-{year} to 31-Mar-{nextYear}
//	    
//	        
//	        // 🔶 NEW: Distributed Invoice Amount
////	        Double dist_invoice_amount = dashboardMisRepository.getTotalInvoiceAmountByFinancialYear(fy.getStartDate(), fy.getEndDate());
////	        double safeResult_invoice_amount = dist_invoice_amount != null ? dist_invoice_amount : 0.0;
//
////	        VendorPoInvoice= vendorPoInvoiceItemRepository.findBy
////	        Double vendorInvoiceReceivedAmounts=
//	        
//	        
//	     // 🔷 NEW: EDD-based sum of totalPrice where addDate IS NULL
////	        Double eddBasedItemAmount = dashboardMisRepository.getTotalPriceByEddDateAndAddDateNull(fy.getStartDate(), fy.getEndDate());
////	        double distiInProcessAmount = eddBasedItemAmount != null ? eddBasedItemAmount : 0.0;
//	        double distiInProcessAmount = 00.0;
//	        
//	        return ResponseEntity.ok(Map.of(
//	        		  "issuedAmount",safeResult_issued_amount,
////	        		   "receivedAmount",    safeResult_invoice_amount,
//	        		   "receivedAmount",    safeResult_received_amount,
//	        		 
//	        		   "inProcessAmount",distiInProcessAmount
//	        ));
//	    }
	 
//	 backup 15-09-
//	 @GetMapping("/get-counts-issued-amounts")
//	    public ResponseEntity<?> getCountsIssuedAmounts(@RequestParam String selectedYearId,String nextYear,
//	            HttpServletRequest requestHttp) {
//	
//	        setDatabaseContextFromHeader(requestHttp);
//	        dataSourceConfig.registerNewDataSource(requestHttp.getHeader("X-DB-Name"));
//	        DatabaseContextHolder.setCurrentDb(requestHttp.getHeader("X-DB-Name"));
//
//	        FinancialYear fy=financialYearRepository.findById(selectedYearId).orElse(null);
//	        System.out.println("Financial year found"+fy.getFyId());
//	        
//	        
////	        int selectedYr=Integer.parseInt(year);
////	        int nextYr = Integer.parseInt(nextYear);
//
//	        
//	        
//	        
//	        
//	        Double  challan_amount=dashboardMisRepository.countNoOfChallanPOByYearAmount(fy.getStartDate(),fy.getEndDate());
//	        double safeResult_challan_amount = challan_amount != null ? challan_amount : 0.0;
//
////	   ================================================
//	     // 🟣 New Logic — Financial year sum of 'total' from GeneratedPoProduct
//	      
//	        // April 1st to December 31st of the selected year
//         LocalDate fromApr = LocalDate.of(Integer.parseInt(year), 4, 1);
//         LocalDate toDec = LocalDate.of(Integer.parseInt(year), 12, 31);
//
//         // January 1st to March 31st of the next year
//         LocalDate fromJan = LocalDate.of(Integer.parseInt(nextYear), 1, 1);
//         LocalDate toMar = LocalDate.of(Integer.parseInt(nextYear), 3, 31);
//
//         Date fromAprDate = java.sql.Date.valueOf(fromApr);
//         Date toDecDate = java.sql.Date.valueOf(toDec);
//
//         Date fromJanDate = java.sql.Date.valueOf(fromJan);
//         Date toMarDate = java.sql.Date.valueOf(toMar);
//	        
//	        
//	        
//	      
//
//         Double aprToDecTotal = dashboardMisRepository.sumTotalFromAprilToDec(fromAprDate, toDecDate);
//         Double janToMarTotal = dashboardMisRepository.sumTotalFromJanToMar(fromJanDate, toMarDate);
//
//	        double safeResult_issued_amount = (aprToDecTotal != null ? aprToDecTotal : 0.0)
//	                                          + (janToMarTotal != null ? janToMarTotal : 0.0);
//	        
//	        
////	        now for distribuor challan invoice received
//	        // 🗓 Financial year date range: 01-Apr-{year} to 31-Mar-{nextYear}
//	        LocalDate startDate = LocalDate.of(selectedYr, 4, 1);
//	        LocalDate endDate = LocalDate.of(nextYr, 3, 31);
//	        Date from = java.sql.Date.valueOf(startDate);
//	        Date to = java.sql.Date.valueOf(endDate);
//	        
//	        // 🔶 NEW: Distributed Invoice Amount
//	        Double dist_invoice_amount = dashboardMisRepository.getTotalInvoiceAmountByFinancialYear(from, to);
//	        double safeResult_invoice_amount = dist_invoice_amount != null ? dist_invoice_amount : 0.0;
//
//	        
//	        LocalDate fyStart = LocalDate.of(selectedYr, 4, 1);
//	        LocalDate fyEnd = LocalDate.of(nextYr, 3, 31);
//	        Date eddFrom = java.sql.Date.valueOf(fyStart);
//	        Date eddTo = java.sql.Date.valueOf(fyEnd);
//	     // 🔷 NEW: EDD-based sum of totalPrice where addDate IS NULL
//	        Double eddBasedItemAmount = dashboardMisRepository.getTotalPriceByEddDateAndAddDateNull(eddFrom, eddTo);
//	        double distiInProcessAmount = eddBasedItemAmount != null ? eddBasedItemAmount : 0.0;
//	        
//	        return ResponseEntity.ok(Map.of(
//	        		  "issuedAmount",safeResult_issued_amount,
//	        		   "receivedAmount",    safeResult_invoice_amount,
//	        		 
//	        		   "inProcessAmount",distiInProcessAmount
//	        ));
//	    }
//	 
//	 
//	 @GetMapping("/get-order-category")
//	 public ResponseEntity<?> getOrderCategory(@RequestParam String selectedYear,String nextYear,
//			 
//			 HttpServletRequest requestHttp) {
//		 
//		 System.out.println("selected year "+selectedYear);
//		 System.out.println("selected year back"+nextYear);
//		 setDatabaseContextFromHeader(requestHttp);
//		 dataSourceConfig.registerNewDataSource(requestHttp.getHeader("X-DB-Name"));
//		 DatabaseContextHolder.setCurrentDb(requestHttp.getHeader("X-DB-Name"));
//		 
//		 
//		 
////	        int supply=dashboardMisRepository.countNoOfSupply(selectedYear);
//		 int supply=dashboardMisRepository.countNoOfSupplyForFinancialYear(selectedYear,nextYear);
//		 
//		 
////	        int received_count=dashboardMisRepository.countNoOfReceivedPOByYear(selectedYear);
//		 
//		 int services=dashboardMisRepository.countNoOfServicesForFinancialYear(selectedYear,nextYear);
//		 System.out.println("xxx Services"+services);
////	        int issued_count=dashboardMisRepository.countNoOfIssuedPOByYear(selectedYear);
//		 
////	        int subscriptions=dashboardMisRepository.countNoOfSubscriptionForFinancialYear(selectedYear,nextYear);
////	        int subscriptions=dashboardMisRepository.countNoOfProjectForFinancialYear(selectedYear,nextYear);
//		 int project=0;
//		 
////	        int inspected_count=dashboardMisRepository.countNoOfInspectedPOByYear(selectedYear);
//		 
////	        int network=dashboardMisRepository.countNoOfNetworkForFinancialYear(selectedYear,nextYear);
//		 int network=0;
//		 
//		 
////	        int challan_count=dashboardMisRepository.countNoOfChallanPOByYear(selectedYear);
//		 
////	        int supplyAMC=dashboardMisRepository.countNoOfSupplyAMCForFinancialYear(selectedYear,nextYear);
//		 int supplyAMC=0;
//		 System.out.println("xxx supply + AMC "+supplyAMC);
//		 
//		 
//		 
//		 
//		 
//		 
//		 return ResponseEntity.ok(Map.of(
//				 "supply",    supply,
//				 "services",services,
//				 "subcription",subscriptions,
//				 "network",network,
//				 "supplyAMC",supplyAMC
//				 
//				 ));
//	 }
////	 
	 @Autowired
	 private FinancialYearRepository financialYearRepository;
	 
	 @GetMapping("/get-order-category")
	 public ResponseEntity<?> getOrderCategory(
	         @RequestParam String selectedYearId,
	         HttpServletRequest requestHttp) {

	     System.out.println("Financial year received: " + selectedYearId);

	     // Multi-Tenant DB switching
	     setDatabaseContextFromHeader(requestHttp);
	     dataSourceConfig.registerNewDataSource(requestHttp.getHeader("X-DB-Name"));
	     DatabaseContextHolder.setCurrentDb(requestHttp.getHeader("X-DB-Name"));

	     // Fetch FY
	     FinancialYear fy = financialYearRepository.findById(selectedYearId).orElse(null);
	     if (fy == null) {
	         return ResponseEntity.badRequest().body("Invalid financial year");
	     }

	     LocalDate start = fy.getStartDate();
	     LocalDate end   = fy.getEndDate();

	     System.out.println("Financial Year Start: " + start + ", End: " + end);

	     // ---- COUNTS ----
	     int productCount = dashboardMisRepository.countNoOfProductsForFinancialYear(start, end);
	     int amcCount     = dashboardMisRepository.countNoOfServicesForFinancialYear(start, end);
	     int projectCount = dashboardMisRepository.countNoOfProjectForFinancialYear(start, end);

	     // ---- SUMS (null-safe) ----
	     Double productSumObj = dashboardMisRepository.sumofTotalAmtWithTaxProduct(start, end);
	     Double amcSumObj     = dashboardMisRepository.sumofTotalAmtWithTaxAMC(start, end);
	     Double projectSumObj = dashboardMisRepository.sumofTotalAmtWithTaxProject(start, end);

	     double productSum = (productSumObj == null) ? 0.0 : productSumObj;
	     double amcSum     = (amcSumObj == null) ? 0.0 : amcSumObj;
	     double projectSum = (projectSumObj == null) ? 0.0 : projectSumObj;

	     System.out.println("PRODUCT SUM = " + productSum);
	     System.out.println("AMC SUM     = " + amcSum);
	     System.out.println("PROJECT SUM = " + projectSum);

	     // FINAL RESPONSE
	     return ResponseEntity.ok(Map.of(
	         "products", productCount,
	         "services", amcCount,
	         "project", projectCount,

	         "productSum", productSum,
	         "amcSum", amcSum,
	         "projectSum", projectSum
	     ));
	 }

//	 
//	 
//	 /* ───── PO counts per month (one calendar year) ───── */
//	    @GetMapping("/po-monthly")
//	    public ResponseEntity<?> poMonthly(@RequestParam int year,
//	    		HttpServletRequest requestHttp) {
//
//	    	 setDatabaseContextFromHeader(requestHttp);
//		        dataSourceConfig.registerNewDataSource(requestHttp.getHeader("X-DB-Name"));
//		        DatabaseContextHolder.setCurrentDb(requestHttp.getHeader("X-DB-Name"));
//
//		        System.out.println("Year"+year);
//		        
//	        List<MonthCount> raw = dashboardMisRepository.poPerMonth(year);
//
//	        /* build full 12‑month map with zero‑padding */
//	        Map<String, Long> result = IntStream.rangeClosed(1, 12)
//	                .mapToObj(m -> YearMonth.of(year, m).toString())   // "2025-01"
//	                .collect(Collectors.toMap(m -> m, m -> 0L, (a, b) -> a,
//	                                           LinkedHashMap::new));
//
//	        raw.forEach(mc -> result.put(mc.getMonth(), mc.getCnt()));
//
//	        return ResponseEntity.ok(result);   // {"2025-01":3,"2025-02":0,…}
//	    }
//	    
//	    @GetMapping("/po-monthly-amount")
//	    public ResponseEntity<?> poMonthlyAmount(@RequestParam int year,
//	    		 @RequestParam(defaultValue = "product") String type,
//	    		HttpServletRequest requestHttp) {
//
//	    	 setDatabaseContextFromHeader(requestHttp);
//		        dataSourceConfig.registerNewDataSource(requestHttp.getHeader("X-DB-Name"));
//		        DatabaseContextHolder.setCurrentDb(requestHttp.getHeader("X-DB-Name"));
//
//
//		        LocalDate from = LocalDate.of(year, 1, 1);
//		        LocalDate to   = LocalDate.of(year, 12, 31);
//
//		        List<MonthAmount> raw = "service".equalsIgnoreCase(type)
//		                ? dashboardMisRepository.serviceAmountPerMonth(from, to)
//		                : dashboardMisRepository.productAmountPerMonth(from, to);
//
//		        /* pad missing months with BigDecimal.ZERO exactly like before */
//		        Map<String, BigDecimal> result = IntStream.rangeClosed(1, 12)
//		            .mapToObj(m -> YearMonth.of(year, m).toString())
//		            .collect(Collectors.toMap(m -> m, m -> BigDecimal.ZERO,
//		                                      (a, b) -> a, LinkedHashMap::new));
//
//		        raw.forEach(ma -> result.put(ma.getMonth(), ma.getAmt()));
//
//		        return ResponseEntity.ok(result);
//	    }
//	    
//	    
//	    
	 @GetMapping("/po-monthly-amount-financial-year")
	 public ResponseEntity<?> poMonthlyAmountFinancialYear(
	         @RequestParam String selectedYearId,
	         @RequestParam(defaultValue = "product") String type,
	         HttpServletRequest requestHttp) {

	     // Multi-tenancy
	     setDatabaseContextFromHeader(requestHttp);
	     dataSourceConfig.registerNewDataSource(requestHttp.getHeader("X-DB-Name"));
	     DatabaseContextHolder.setCurrentDb(requestHttp.getHeader("X-DB-Name"));

	     // Fetch financial year
	     FinancialYear fy = financialYearRepository.findById(selectedYearId).orElse(null);
	     if (fy == null) {
	         return ResponseEntity.badRequest().body("Invalid financial year");
	     }

	     List<Object[]> rawRows = dashboardMisRepository.findPoAmountsByMonth(
	             fy.getStartDate(), fy.getEndDate());

	     Map<Integer, Double> monthAmounts = new LinkedHashMap<>();

	     for (Object[] row : rawRows) {
	         if (row == null || row.length < 2) continue;

	         // ----------- FIX: SAFE MONTH NUMBER PARSE -----------
	         Integer month = null;
	         if (row[0] instanceof BigDecimal) {
	             month = ((BigDecimal) row[0]).intValue();
	         } else if (row[0] instanceof Number) {
	             month = ((Number) row[0]).intValue();
	         }

	         if (month == null) continue;

	         // ----------- FIX: SAFE AMOUNT PARSE -----------
	         double amount = 0.0;
	         if (row[1] instanceof BigDecimal) {
	             amount = ((BigDecimal) row[1]).doubleValue();
	         } else if (row[1] instanceof Number) {
	             amount = ((Number) row[1]).doubleValue();
	         } else if (row[1] != null) {
	             try {
	                 amount = Double.parseDouble(row[1].toString());
	             } catch (Exception ignored) {}
	         }

	         monthAmounts.put(month, amount);
	     }

	     // Final output Apr → Mar
	     int[] monthsAprToMar = {4,5,6,7,8,9,10,11,12,1,2,3};

	     List<Map<String, Object>> finalResponse = new ArrayList<>();
	     for (int m : monthsAprToMar) {
	         finalResponse.add(Map.of(
	                 "month", m,
	                 "totalAmount", monthAmounts.getOrDefault(m, 0.0)
	         ));
	     }

	     return ResponseEntity.ok(finalResponse);
	 }

	    
//	    @GetMapping("/po-amounts-by-month-fy")
//	    public List<MonthAmount> getPoAmountsByMonth(
//	            @RequestParam("startDate") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
//	            @RequestParam("endDate") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate) {
//
//	        List<Object[]> results = dashboardMisRepository.findPoAmountsByMonth(startDate, endDate);
//
//	        return results.stream()
//	                .map(obj -> new MonthAmountDto(
//	                        ((Number) obj[0]).intValue(),   // month
//	                        ((Number) obj[1]).doubleValue() // totalAmount
//	                ))
//	                .toList();
//	    }
//	    
//	    @GetMapping("/po-monthly-amount-financial-year-remaining-months")
//	    public ResponseEntity<?> poMonthlyAmountFinancialYearRemainingMonths(@RequestParam int nextyear,
//	    		 @RequestParam(defaultValue = "product") String type,
//	    		HttpServletRequest requestHttp) {
//
//	    	 setDatabaseContextFromHeader(requestHttp);
//		        dataSourceConfig.registerNewDataSource(requestHttp.getHeader("X-DB-Name"));
//		        DatabaseContextHolder.setCurrentDb(requestHttp.getHeader("X-DB-Name"));
//
//
//		        LocalDate from = LocalDate.of(nextyear, 1, 1);
//		        LocalDate to   = LocalDate.of(nextyear, 3, 31);
//
//		        List<MonthAmount> raw = "service".equalsIgnoreCase(type)
//		                ? dashboardMisRepository.serviceAmountPerMonth(from, to)
//		                : dashboardMisRepository.productAmountPerMonth(from, to);
//
//		        /* pad missing months with BigDecimal.ZERO exactly like before */
//		        Map<String, BigDecimal> result = IntStream.rangeClosed(1, 3)
//		            .mapToObj(m -> YearMonth.of(nextyear, m).toString())
//		            .collect(Collectors.toMap(m -> m, m -> BigDecimal.ZERO,
//		                                      (a, b) -> a, LinkedHashMap::new));
//
//		        raw.forEach(ma -> result.put(ma.getMonth(), ma.getAmt()));
//
//		        return ResponseEntity.ok(result);
//	    }
//	    
//	    
	    @GetMapping("/po-monthly-counts-financial-year")
//	    public ResponseEntity<?> poMonthlyCounts(@RequestParam int year,
	    		public ResponseEntity<?> poMonthlyCounts(@RequestParam String selectedYearId,
	    		HttpServletRequest requestHttp) {
	    	
	    	System.out.println("getting at at at /po-monthly-counts-financial-year");
	    	 
	    	 setDatabaseContextFromHeader(requestHttp);
		        dataSourceConfig.registerNewDataSource(requestHttp.getHeader("X-DB-Name"));
		        DatabaseContextHolder.setCurrentDb(requestHttp.getHeader("X-DB-Name"));
		        FinancialYear fy=financialYearRepository.findById(selectedYearId).orElse(null);
//		        System.out.println("Year"+year);
		    
//		        fy.getStartDate(),fy.getEndDate()
//	        List<MonthCount> raw = dashboardMisRepository.poPerMonth(year);

	        /* build full 12‑month map with zero‑padding */
//	        Map<String, Long> result = IntStream.rangeClosed(3, 12)
//	                .mapToObj(m -> YearMonth.of(year, m).toString())   // "2025-01"
//	                .collect(Collectors.toMap(m -> m, m -> 0L, (a, b) -> a,
//	                                           LinkedHashMap::new));
//
//	        raw.forEach(mc -> result.put(mc.getMonth(), mc.getCnt()));

//	        return ResponseEntity.ok(result);   // {"2025-01":3,"2025-02":0,…}
		        
		        
		        
		        
		        // fetch raw counts
		        List<Object[]> raw = dashboardMisRepository.findPoCountsByMonth(
		                fy.getStartDate(), fy.getEndDate());

		     // map month → count
		        Map<Integer, Long> monthCounts = new HashMap<>();
		        for (Object[] row : raw) {
		            Integer month = (Integer) row[0];
		            Long count = (Long) row[1];
		            monthCounts.put(month, count);
		        }
		     // build response for April → March
		        List<MonthCount> result = new ArrayList<>();
		        LocalDate start = fy.getStartDate();
		        for (int i = 0; i < 12; i++) {
		            int month = start.plusMonths(i).getMonthValue();
		            result.add(new MonthCount(month, monthCounts.getOrDefault(month, 0L)));
		        }

		        return ResponseEntity.ok(result);
		        
		        
	    }
//	    @GetMapping("/po-monthly-counts-financial-year-remaining-months")
//	    public ResponseEntity<?> poMonthlyCountsRemainingMonths(@RequestParam int previousYearNext,
//	    		HttpServletRequest requestHttp) {
//
//	    	 setDatabaseContextFromHeader(requestHttp);
//		        dataSourceConfig.registerNewDataSource(requestHttp.getHeader("X-DB-Name"));
//		        DatabaseContextHolder.setCurrentDb(requestHttp.getHeader("X-DB-Name"));
//
//		        System.out.println("Year"+previousYearNext);
//		        
//	        List<MonthCount> raw = dashboardMisRepository.poPerMonth(previousYearNext);
//
//	        /* build full 12‑month map with zero‑padding */
//	        Map<String, Long> result = IntStream.rangeClosed(1, 3)
//	                .mapToObj(m -> YearMonth.of(previousYearNext, m).toString())   // "2025-01"
//	                .collect(Collectors.toMap(m -> m, m -> 0L, (a, b) -> a,
//	                                           LinkedHashMap::new));
//
//	        raw.forEach(mc -> result.put(mc.getMonth(), mc.getCnt()));
//
//	        return ResponseEntity.ok(result);   // {"2025-01":3,"2025-02":0,…}
//	    }
//	    
//	    
//	    
//	    @GetMapping("/edd-upcoming")
//	    public ResponseEntity<?> getUpcomingEddItems(HttpServletRequest requestHttp) {
//
//	        setDatabaseContextFromHeader(requestHttp);
//	        dataSourceConfig.registerNewDataSource(requestHttp.getHeader("X-DB-Name"));
//	        DatabaseContextHolder.setCurrentDb(requestHttp.getHeader("X-DB-Name"));
//
//	        // Date Range: today to next 7 days
//	        LocalDate today = LocalDate.now();
//	        LocalDate nextWeek = today.plusDays(7);
//
//	        Date start = java.sql.Date.valueOf(today);
//	        Date end = java.sql.Date.valueOf(nextWeek);
//
//	        List<PoEddItemDTO> upcomingItems = dashboardMisRepository.findItemsWithEddDateBetween(start, end);
//
//	        return ResponseEntity.ok(upcomingItems);
//	    }
//	    
//	    
////	    @GetMapping("/items-inspection-partial")
////	    public ResponseEntity<?> getItemsWithPartialInspection(HttpServletRequest requestHttp) {
////
////	        setDatabaseContextFromHeader(requestHttp);
////	        dataSourceConfig.registerNewDataSource(requestHttp.getHeader("X-DB-Name"));
////	        DatabaseContextHolder.setCurrentDb(requestHttp.getHeader("X-DB-Name"));
////
////	        List<PartialInspectionItemDTOMIS> items = dashboardMisRepository.findPartialInspectionItemDetails();
////
////	        return ResponseEntity.ok(items);
////	    }
//	    
//	    
//	    @Autowired
//	    private InspectionRepository inspectionRepository;
//	    
//	    @Autowired
//	    private GeneratePoProductRepository generatedPoProductRepository;
//	    
//	    @Autowired
//	    private PurchaseOrderRepository purchaseOrderRepository;
//	    
//	    
//	    @GetMapping("/partial-inspection-summary")
//	    public ResponseEntity<?> getPartialInspectionSummary(HttpServletRequest requestHttp) {
//	    	
//	    	System.out.println("Paatial inspection summary getting inside");
//
//	        setDatabaseContextFromHeader(requestHttp);
//	        dataSourceConfig.registerNewDataSource(requestHttp.getHeader("X-DB-Name"));
//	        DatabaseContextHolder.setCurrentDb(requestHttp.getHeader("X-DB-Name"));
//
//	        List<GeneratedPoProduct> partialProducts = generatedPoProductRepository.findByInspectionStatus("Partial");
//	        List<PartialInspectionSummaryDTOMIS> responseList = new ArrayList<>();
//
//	        for (GeneratedPoProduct gpo : partialProducts) {
//	            String gemPo = gpo.getGemPo();
//	            PurchaseOrder po = purchaseOrderRepository.findByPoNumber(gemPo).orElse(null);
//
//	            if (po == null) continue;
//
//	            String poType = po.getPoType();
//	            String orgName = po.getOrgName();
//	            String poNumber = po.getPoNumber();
//
//	            int numberOfItems = 0;
//	            int quantityOrdered = 0;
//	            double orderValue = 0.0;
//
//	            if (poType.equalsIgnoreCase("Product") || poType.equalsIgnoreCase("Product+AMC")) {
//	                for (PoItem item : po.getProductDetails()) {
//	                    try {
////	                        quantityOrdered += Integer.parseInt(item.getQuantity());
//	                        quantityOrdered += safeParseInt(item.getQuantity());
////	                        orderValue += Double.parseDouble(item.getTotalPrice());
//	                        orderValue += safeParseDouble(item.getTotalPrice());
//	                        numberOfItems++;
//	                    } catch (Exception ignored) {}
//	                }
//	            }
//
//	            if (poType.equalsIgnoreCase("AMC") || poType.equalsIgnoreCase("Product+AMC")) {
//	                for (PoItemAmc amc : po.getAmcDetails()) {
//	                    try {
////	                        int qty = Integer.parseInt(amc.getQuantity());
//	                        int qty = safeParseInt(amc.getQuantity());
////	                        double price = Double.parseDouble(amc.getUnitPrice());
//	                        double price = safeParseDouble(amc.getUnitPrice());
//	                        quantityOrdered += qty;
//	                        orderValue += qty * price;
//	                        numberOfItems++;
//	                    } catch (Exception ignored) {}
//	                }
//	            }
//
//	            responseList.add(new PartialInspectionSummaryDTOMIS(
//	                    poNumber,
//	                    orgName,
//	                    numberOfItems,
//	                    quantityOrdered,
//	                    orderValue
//	            ));
//	        }
//
//	        return ResponseEntity.ok(responseList);
//	    }
//	    
//	 // Utility method to safely parse double from comma-separated strings
//	    private double safeParseDouble(String str) {
//	        try {
//	            return Double.parseDouble(str.replace(",", "").trim());
//	        } catch (Exception e) {
//	            return 0.0;
//	        }
//	    }
//
//	    private int safeParseInt(String str) {
//	        try {
//	            return Integer.parseInt(str.replace(",", "").trim());
//	        } catch (Exception e) {
//	            return 0;
//	        }
//	    }
	    
	    @GetMapping("/get-delivery-received-amounts")
//		 public ResponseEntity<?> getCountsIssuedAmounts(@RequestParam String selectedYearId, String nextYear,
				 public ResponseEntity<?> getCountsDeliveryAmount(@RequestParam String selectedYearId, 
		         HttpServletRequest requestHttp) {

		     setDatabaseContextFromHeader(requestHttp);
		     dataSourceConfig.registerNewDataSource(requestHttp.getHeader("X-DB-Name"));
		     DatabaseContextHolder.setCurrentDb(requestHttp.getHeader("X-DB-Name"));

		     FinancialYear fy = financialYearRepository.findById(selectedYearId).orElse(null);
		     if (fy == null) {
		         return ResponseEntity.notFound().build();
		     }
		     System.out.println("Financial year found" + fy.getFyId());
		  
		     Double deliveredAmount=dashboardMisRepository.countSumDeliveryChallanDateRange( fy.getStartDate(),fy.getEndDate()); 
		     
		
		     
		     Double receivedAmount = dashboardMisRepository.countSumReceivedPurchaseOrderByDateRange(
			         fy.getStartDate(), 
			         fy.getEndDate()
			     );
		     
	
		     
		     double safeDeliveredAmount = deliveredAmount != null ? deliveredAmount : 0;
		     double safeReceivedAmount = receivedAmount != null ? receivedAmount : 0;
		 
		     return ResponseEntity.ok(Map.of(
		    		
		    		 "deliveredAmount", safeDeliveredAmount,    
		    		 
		    	
		    		 "receivedAmount", safeReceivedAmount  
		    
		    		 ));
		 }
	    
	    
	    
	    
	    
	    
	    
	    
	    
	    
	    
	    @GetMapping("/get-counts-issued-amounts")
//		 public ResponseEntity<?> getCountsIssuedAmounts(@RequestParam String selectedYearId, String nextYear,
				 public ResponseEntity<?> getCountsIssuedAmounts(@RequestParam String selectedYearId, 
		         HttpServletRequest requestHttp) {

		     setDatabaseContextFromHeader(requestHttp);
		     dataSourceConfig.registerNewDataSource(requestHttp.getHeader("X-DB-Name"));
		     DatabaseContextHolder.setCurrentDb(requestHttp.getHeader("X-DB-Name"));

		     FinancialYear fy = financialYearRepository.findById(selectedYearId).orElse(null);
		     if (fy == null) {
		         return ResponseEntity.notFound().build();
		     }
		     System.out.println("Financial year found" + fy.getFyId());
		     
		     // --- 🛑 UPDATED LOGIC: Mixed Filtering 🛑 ---
		     
		     // 1. Get Placed Count (Orders Generated)
		     // FIX: Use the Financial Year ID (selectedYearId) for precise matching on the GeneratePo table.
		     // This assumes you have implemented: dashboardMisRepository.countGeneratedPosByFyId(String fyId)
		     
		     
//		     Long issuedCounts = dashboardMisRepository.countGeneratedPosByFyId(selectedYearId); 

		     
//		     Double issuedAmount=dashboardMisRepository.countSumGeneratedPosByFyId(selectedYearId); 
		     Double issuedAmount=dashboardMisRepository.countSumGeneratedPosByDateRange( fy.getStartDate(),fy.getEndDate()); 
		     
		     // 2. Get Received Count (Invoices Received)
		     // KEEP: Use the Date Range for the VendorPoInvoice table, as it lacks a direct fy_id link.
		     
		     
//		     Long receivedCounts = dashboardMisRepository.countReceivedInvoicesByDateRange(
//		         fy.getStartDate(), 
//		         fy.getEndDate()
//		     );
		     
		     Double receivedAmount = dashboardMisRepository.countSumReceivedPurchaseOrderByDateRange(
			         fy.getStartDate(), 
			         fy.getEndDate()
			     );
		     
		     // Null check and assignment 
//		     Long safeIssuedCounts = issuedCounts != null ? issuedCounts : 0L;
//		     Long safeReceivedCounts = receivedCounts != null ? receivedCounts : 0L;
		     
		     
		     double safeIssuedAmount = issuedAmount != null ? issuedAmount : 0;
		     double safeReceivedAmount = receivedAmount != null ? receivedAmount : 0;
		     
		     
		     // ----------------------------------------------------
		     
		     // Placeholder for the third slice (if still needed, otherwise set to 0)
		     Long distiInProcessCount = 0L; 
		     
		     // Return the counts to the frontend using the established keys
//		     return ResponseEntity.ok(Map.of(
//		           // Placed PO Count (Yellow slice)
//		           "issuedAmount", safeIssuedCounts,    
//		           
//		           // Received Invoice Count (Blue slice)
//		           "receivedAmount", safeReceivedCounts,  
//		           
//		           // Third slice placeholder
//		           "inProcessAmount", distiInProcessCount 
//		     ));
		     return ResponseEntity.ok(Map.of(
		    		 // Placed PO Count (Yellow slice)
		    		 "issuedAmount", safeIssuedAmount,    
		    		 
		    		 // Received Invoice Count (Blue slice)
		    		 "receivedAmount", safeReceivedAmount  
		    		 
		    		 // Third slice placeholder
//		    		 "inProcessAmount", distiInProcessCount 
		    		 ));
		 }
	    
	    
	    @GetMapping("/get-amounts-issued-delivered")
	    public ResponseEntity<?> getAmountsIssuedDelivered(@RequestParam String selectedYearId, String nextYear,
	            HttpServletRequest requestHttp) {

	        // --- Database Context Setup ---
	        setDatabaseContextFromHeader(requestHttp);
	        dataSourceConfig.registerNewDataSource(requestHttp.getHeader("X-DB-Name"));
	        DatabaseContextHolder.setCurrentDb(requestHttp.getHeader("X-DB-Name"));

	        FinancialYear fy = financialYearRepository.findById(selectedYearId).orElse(null);
	        if (fy == null) {
	            return ResponseEntity.notFound().build();
	        }
	        
	        // Get the start and end dates from the FinancialYear model
	        java.time.LocalDate startDate = fy.getStartDate();
	        java.time.LocalDate endDate = fy.getEndDate();
	        
	        // --- 🛑 LOGIC FOR PIE CHART 2 (AMOUNT SUMS) 🛑 ---
	        
	        // 1. Get Issued/Placed Amount (GeneratePo.total) - NOW FILTERED BY DATE
	        Double issuedAmount = dashboardMisRepository.sumIssuedPoAmountByDateRange(startDate, endDate); 

	        // 2. Get Delivered Amount (DeliveryChallan.enteredAmount) - FILTERED BY DATE
	        Double deliveredAmount = dashboardMisRepository.sumDeliveredChallanAmountByDateRange(startDate, endDate);
	        
	        // --- Null Check and Assignment ---
	        // SUM functions return null if no records are found.
	        Double safeIssuedAmount = issuedAmount != null ? issuedAmount : 0.0;
	        Double safeDeliveredAmount = deliveredAmount != null ? deliveredAmount : 0.0;
	        
	        // 3. Calculate Pending/In-Progress Amount (Issued - Delivered)
	        Double inProcessAmount = safeIssuedAmount - safeDeliveredAmount; 
	        
	        // Ensure in-process amount is not negative 
	        if (inProcessAmount < 0) {
	            inProcessAmount = 0.0;
	        }

	        // --- Return Response for Frontend ---
	        return ResponseEntity.ok(Map.of(
	              // Total amount of POs issued (from GeneratePo.total)
	              "issuedTotalAmount", safeIssuedAmount,    
	              
	              // Total amount delivered (from DeliveryChallan.enteredAmount)
	              "deliveredTotalAmount", safeDeliveredAmount,  
	              
	              // Total amount currently outstanding (Issued - Delivered)
	              "inProcessTotalAmount", inProcessAmount
	        ));
	    }
//	    [[[[[[[[[[[[[[[[[[new code]]]]]]]]]]]]]]]]]]

	   @GetMapping("/billing-monthly-amount")
public ResponseEntity<?> getBillingMonthlyAmount(
        @RequestParam String selectedYearId,
        HttpServletRequest requestHttp) {

    // -----------------------------
    // Multi-tenancy setup
    // -----------------------------
    setDatabaseContextFromHeader(requestHttp);
    dataSourceConfig.registerNewDataSource(requestHttp.getHeader("X-DB-Name"));
    DatabaseContextHolder.setCurrentDb(requestHttp.getHeader("X-DB-Name"));

    // -----------------------------
    // Fetch Selected FY
    // -----------------------------
    FinancialYear fy = financialYearRepository.findById(selectedYearId).orElse(null);
    if (fy == null) {
        return ResponseEntity.badRequest().body(Map.of("error", "Invalid financial year id"));
    }

    LocalDate start = fy.getStartDate();
    LocalDate end = fy.getEndDate();

    // -----------------------------
    // Find Previous FY
    // -----------------------------
    LocalDate expectedPrevEnd = start.minusDays(1);
    FinancialYear prevFy = financialYearRepository.findByEndDate(expectedPrevEnd).orElse(null);

    LocalDate prevStart = prevFy != null ? prevFy.getStartDate() : null;
    LocalDate prevEnd = prevFy != null ? prevFy.getEndDate() : null;

    // -----------------------------
    // Query monthly totals
    // -----------------------------
    List<Object[]> currentRows =
            dashboardMisRepository.findPoAmountsByMonth(start, end);

    List<Object[]> previousRows =
            (prevStart != null && prevEnd != null)
                    ? dashboardMisRepository.findPoAmountsByMonth(prevStart, prevEnd)
                    : List.of();

    // -----------------------------
    // Convert query result -> maps
    // -----------------------------
    Map<Integer, Double> currentMap = new HashMap<>();
    for (Object[] r : currentRows) {
        if (r == null || r.length < 2) continue;
        int month = ((Number) r[0]).intValue();
        double amt = ((Number) r[1]).doubleValue();
        currentMap.put(month, amt);
    }

    Map<Integer, Double> previousMap = new HashMap<>();
    for (Object[] r : previousRows) {
        if (r == null || r.length < 2) continue;
        int month = ((Number) r[0]).intValue();
        double amt = ((Number) r[1]).doubleValue();
        previousMap.put(month, amt);
    }

    // -----------------------------
    // Detect if running FY
    // -----------------------------
    LocalDate today = LocalDate.now();
    boolean isCurrentFY = !today.isBefore(start) && !today.isAfter(end);

    int currentCalendarMonth = today.getMonthValue();

    // Convert calendar month -> FY index
    int currentFyIndex = ((currentCalendarMonth - 4) + 12) % 12;

    // -----------------------------
    // Build cumulative response
    // APR -> MAR
    // -----------------------------
    int[] months = {4,5,6,7,8,9,10,11,12,1,2,3};

    List<Map<String,Object>> output = new ArrayList<>();

    double cumulativeCurrent = 0;
    double cumulativePrevious = 0;

    for (int i = 0; i < months.length; i++) {

        int m = months[i];

        double currAmt = currentMap.getOrDefault(m, 0.0);
        double prevAmt = previousMap.getOrDefault(m, 0.0);

        cumulativePrevious += prevAmt;

        Double currValue;

        // Stop future months only for running FY
        if (isCurrentFY && i > currentFyIndex) {
            currValue = null;
        } else {
            cumulativeCurrent += currAmt;
            currValue = cumulativeCurrent;
        }

        Map<String,Object> row = new HashMap<>();
        row.put("month", m);
        row.put("currentYearValue", currValue);
        row.put("previousYearValue", cumulativePrevious);

        output.add(row);
    }

    return ResponseEntity.ok(output);
}

	    
	    @Autowired
	    private EmdDepositRepository emdDepositRepository;
	    
	    @Autowired
	    private SecurityDepositRepository securityDepositRepository;

	    @GetMapping("/financial-details")
	    public ResponseEntity<?> getFinancialDetails(
	            @RequestParam String selectedYearId,
	            HttpServletRequest request) {

	        setDatabaseContextFromHeader(request);
	        dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
	        DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));

	        FinancialYear fy = financialYearRepository.findById(selectedYearId).orElse(null);
	        if (fy == null) {
	            return ResponseEntity.badRequest().body("Invalid financial year");
	        }

	        LocalDate start = fy.getStartDate();
	        LocalDate end = fy.getEndDate();

	        // ---- EMD ----
	        List<Object[]> emdList = emdDepositRepository.getEmdSummaryByDate(start, end);
	        Object[] emdRow = (!emdList.isEmpty()) ? emdList.get(0) : new Object[]{0, 0};

	        long emdTotal = extractLong(emdRow[0]);
	        double emdValue = extractDouble(emdRow[1]);

	        // ---- SECURITY ----
	        List<Object[]> secList = securityDepositRepository.getSecuritySummaryByDate(start, end);
	        Object[] secRow = (!secList.isEmpty()) ? secList.get(0) : new Object[]{0, 0};

	        long secTotal = extractLong(secRow[0]);
	        double secValue = extractDouble(secRow[1]);

	        // ---- PAYMENT ----
	        List<Object[]> paymentList =
	        		dashboardMisRepository.getPaymentSummaryByDate(start, end);

	        Object[] payRow = (!paymentList.isEmpty())
	                ? paymentList.get(0)
	                : new Object[]{0, 0};

	        long paymentTotal = extractLong(payRow[0]);
	        double paymentValue = extractDouble(payRow[1]);

	        Map<String, Object> response = Map.of(
	                "emd", Map.of(
	                        "total", emdTotal,
	                        "value", emdValue
	                ),
	                "security", Map.of(
	                        "total", secTotal,
	                        "value", secValue
	                ),
	                "payment", Map.of(
	                        "total", paymentTotal,
	                        "value", paymentValue
	                )
	        );

	        return ResponseEntity.ok(response);
	    }


	    /** -------------------------------
	     *   SAFE NUMBER EXTRACTORS
	     *  ------------------------------- */
	    private long toLong(Object[] arr, int index) {
	        if (arr == null || arr.length <= index || arr[index] == null) return 0;
	        try {
	            return ((Number) arr[index]).longValue();
	        } catch (Exception e) {
	            return Long.parseLong(arr[index].toString());
	        }
	    }

	    private double toDouble(Object[] arr, int index) {
	        if (arr == null || arr.length <= index || arr[index] == null) return 0.0;
	        try {
	            return ((Number) arr[index]).doubleValue();
	        } catch (Exception e) {
	            return Double.parseDouble(arr[index].toString());
	        }
	    }

	    private long extractLong(Object obj) {
	        if (obj == null) return 0;
	        if (obj instanceof Number) return ((Number) obj).longValue();
	        if (obj instanceof Object[] arr) return extractLong(arr.length > 0 ? arr[0] : null);
	        try { return Long.parseLong(obj.toString()); } catch (Exception e) { return 0; }
	    }

	    private double extractDouble(Object obj) {
	        if (obj == null) return 0;
	        if (obj instanceof Number) return ((Number) obj).doubleValue();
	        if (obj instanceof Object[] arr) return extractDouble(arr.length > 0 ? arr[0] : null);
	        try { return Double.parseDouble(obj.toString()); } catch (Exception e) { return 0; }
	    }

	    @Autowired
	    private AccountsRepository accountsRepository;
	    
	    @GetMapping("/deductions")
	    public ResponseEntity<?> getDeductions(
	            @RequestParam String selectedYearId,
	            HttpServletRequest request) {

	        // --- Multi-tenant DB Switching ---
	        setDatabaseContextFromHeader(request);
	        dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
	        DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));

	        // --- Validate FY ---
	        FinancialYear fy = financialYearRepository.findById(selectedYearId).orElse(null);
	        if (fy == null) {
	            return ResponseEntity.badRequest().body("Invalid financial year id");
	        }

	        java.sql.Date sqlStart = java.sql.Date.valueOf(fy.getStartDate());
	        java.sql.Date sqlEnd   = java.sql.Date.valueOf(fy.getEndDate());

	        // --- FIX: Repository returns List<Object[]> NOT Object[] ---
	        List<Object[]> result = accountsRepository.getDeductionsByFinancialYear(sqlStart, sqlEnd);

	        if (result == null || result.isEmpty()) {
	            return ResponseEntity.ok(Map.of(
	                    "billed", 0,
	                    "received", 0,
	                    "tds", 0,
	                    "gstTds", 0,
	                    "others", 0
	            ));
	        }

	        Object[] row = result.get(0);

	        System.out.println("DEDUCTIONS RAW ROW = " + Arrays.deepToString(row));

	        // --- Extract all values safely ---
	        double billed   = safeDouble(row[0]);
	        double received = safeDouble(row[1]);
	        double tds      = safeDouble(row[2]);
	        double gstTds   = safeDouble(row[3]);
	        double others   = safeDouble(row[4]);

	        Map<String, Object> response = Map.of(
	                "billed", billed,
	                "received", received,
	                "tds", tds,
	                "gstTds", gstTds,
	                "others", others
	        );

	        return ResponseEntity.ok(response);
	    }



	    private double safeDouble(Object obj) {
	        if (obj == null)
	            return 0.0;

	        // Case 1: Already a Number
	        if (obj instanceof Number)
	            return ((Number) obj).doubleValue();

	        // Case 2: Nested array (PostgreSQL edge case)
	        if (obj instanceof Object[]) {
	            Object[] arr = (Object[]) obj;
	            if (arr.length > 0)
	                return safeDouble(arr[0]);
	            return 0.0;
	        }

	        // Case 3: String fallback
	        try {
	            return Double.parseDouble(obj.toString());
	        } catch (Exception ex) {
	            return 0.0;
	        }
	    }

	    // NEW OVERLOAD
	    private double safeDouble(Object[] arr, int index) {
	        if (arr == null || arr.length <= index || arr[index] == null)
	            return 0.0;

	        return safeDouble(arr[index]);   // decode whatever type it is
	    }



	    
	    @GetMapping("/get-billing-payment-pending-counts")
	    public ResponseEntity<?> getBillingPaymentPendingCounts(
	            @RequestParam String selectedYearId,
	            HttpServletRequest requestHttp) {

	        // 1. Set database context for multi-tenant support
	        setDatabaseContextFromHeader(requestHttp);
	        dataSourceConfig.registerNewDataSource(requestHttp.getHeader("X-DB-Name"));
	        DatabaseContextHolder.setCurrentDb(requestHttp.getHeader("X-DB-Name"));

	        // 2. Fetch Financial Year
	        FinancialYear fy = financialYearRepository.findById(selectedYearId).orElse(null);
	        if (fy == null) {
	            return ResponseEntity.badRequest().body("Invalid financial year");
	        }

	        LocalDate start = fy.getStartDate();
	        LocalDate end   = fy.getEndDate();

	        // =========================
	        // BILLING PENDING (AGING)
	        // =========================
//	        Long billGt3 = dashboardMisRepository.countBillingPendingGreaterThanDays(start, end, 15);
	        Long billGt3 = dashboardMisRepository.countBillingPendingGreaterLesserThanDays(start, end, 3,7);
//	        Long billGt5 = dashboardMisRepository.countBillingPendingGreaterThanDays(start, end, 7);
	        Long billGt5 = dashboardMisRepository.countBillingPendingGreaterLesserThanDays(start, end, 7, 15);
	        Long billGt7 = dashboardMisRepository.countBillingPendingGreaterThanDays(start, end, 15);

	        // =========================
	        // PAYMENT PENDING (AGING)
	        // =========================
//	        Long payGt3 = dashboardMisRepository.countPaymentPendingGreaterThanDays(start, end, 30);
	        Long payGt3 = dashboardMisRepository.countPaymentPendingGreaterLesserThanDays(start, end, 30, 45);
//	        Long payGt5 = dashboardMisRepository.countPaymentPendingGreaterThanDays(start, end, 45);
	        Long payGt5 = dashboardMisRepository.countPaymentPendingGreaterLesserThanDays(start, end, 45, 90);
	        Long payGt7 = dashboardMisRepository.countPaymentPendingGreaterThanDays(start, end, 90);

	        // =========================
	        // RESPONSE
	        // =========================
	        return ResponseEntity.ok(Map.of(
	            "billingPending", Map.of(
	                "moreThan3Days", billGt3 != null ? billGt3 : 0L,
	                "moreThan5Days", billGt5 != null ? billGt5 : 0L,
	                "moreThan7Days", billGt7 != null ? billGt7 : 0L
	            ),
	            "paymentPending", Map.of(
	                "moreThan3Days", payGt3 != null ? payGt3 : 0L,
	                "moreThan5Days", payGt5 != null ? payGt5 : 0L,
	                "moreThan7Days", payGt7 != null ? payGt7 : 0L
	            )
	        ));
	    }

	    
	    
	    @GetMapping("/po-monthly-amount-linegraph")
	    public ResponseEntity<?> getLineGraphData(
	            @RequestParam String selectedYearId,
	            HttpServletRequest request) {

	        setDatabaseContextFromHeader(request);
	        dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
	        DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));

	        FinancialYear fy = financialYearRepository.findById(selectedYearId).orElse(null);
	        if (fy == null) return ResponseEntity.badRequest().body("Invalid FY");

	        // Current FY Range
	        LocalDate start = fy.getStartDate();
	        LocalDate end   = fy.getEndDate();

	        // Previous FY Range
	        FinancialYear prev = financialYearRepository.findPreviousFy(start);
	        LocalDate prevStart = (prev != null) ? prev.getStartDate() : null;
	        LocalDate prevEnd   = (prev != null) ? prev.getEndDate()   : null;

	        // Fetch data for both FYs
	        List<Object[]> currRows = dashboardMisRepository.findPoAmountsByMonth(start, end);
	        List<Object[]> prevRows = (prev != null)
	                ? dashboardMisRepository.findPoAmountsByMonth(prevStart, prevEnd)
	                : List.of();

	        Map<Integer, Double> currMap = new HashMap<>();
	        for (Object[] r : currRows) {
	            currMap.put(((Number) r[0]).intValue(), ((Number) r[1]).doubleValue());
	        }

	        Map<Integer, Double> prevMap = new HashMap<>();
	        for (Object[] r : prevRows) {
	            prevMap.put(((Number) r[0]).intValue(), ((Number) r[1]).doubleValue());
	        }

	        // Build cumulative response
	        int[] months = {4,5,6,7,8,9,10,11,12,1,2,3};
	        List<Map<String, Object>> output = new ArrayList<>();

	        double cumulativeCurr = 0;
	        double cumulativePrev = 0;

	        for (int m : months) {
	            cumulativeCurr += currMap.getOrDefault(m, 0.0);
	            cumulativePrev += prevMap.getOrDefault(m, 0.0);

	            output.add(
	                    Map.of(
	                            "month", m,
	                            "currentYearValue", cumulativeCurr,
	                            "previousYearValue", cumulativePrev
	                    )
	            );
	        }

	        return ResponseEntity.ok(output);
	    }

	  //>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>Monika2>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>
	    @GetMapping("/get-vendor-orders-pending-counts")
	    public ResponseEntity<?> getVendorOrdersPendingCounts(
	            @RequestParam String selectedYearId,
	            HttpServletRequest requestHttp) {

	        System.out.println("=== Get Vendor Orders Pending Counts Started ===");

	        try {
	            // 1. Set DB
	            String dbName = requestHttp.getHeader("X-DB-Name");
	            setDatabaseContextFromHeader(requestHttp);
	            dataSourceConfig.registerNewDataSource(dbName);
	            DatabaseContextHolder.setCurrentDb(dbName);
	            System.out.println("Using Database: " + dbName);

	            // 2. Get Financial Year
	            FinancialYear fy = financialYearRepository.findById(selectedYearId).orElse(null);

	            if (fy == null) {
	                System.out.println("❌ Invalid financial year ID: " + selectedYearId);
	                return ResponseEntity.badRequest().body("Invalid financial year");
	            }

	            LocalDate start = fy.getStartDate();
	            LocalDate end = fy.getEndDate();
	            System.out.println("Financial Year: " + start + " to " + end);

	            // 3. Fetch Counts
	            Long pendingUpload = dashboardMisRepository.countPendingUploadByDateRange(start, end);
	            Long pendingDelivery = dashboardMisRepository.countPendingDeliveryByDateRange(start, end);
	            Long deliveryPending = dashboardMisRepository.countDeliveryPendingByDateRange(start, end);
	            Long instllationPending = dashboardMisRepository.countChallanPoNotInItemLocationByDateRange(start, end);

	            // 4. Safe fallback (should not be needed since COALESCE added, but added as extra safety)
	            long uploadCount = pendingUpload != null ? pendingUpload : 0;
	            long deliveryCount = pendingDelivery != null ? pendingDelivery : 0;
	            long dcPendingCount = deliveryPending != null ? deliveryPending : 0;
	            long installationPendingCount = deliveryPending != null ? instllationPending : 0;

	            System.out.println("Counts → Upload: " + uploadCount +
	                               ", Pending Delivery: " + deliveryCount +
	                               ", DC Pending: " + dcPendingCount +
	                               ", Installation Pending: "+ installationPendingCount);

	            // 5. Return response
	            Map<String, Long> response = Map.of(
	                "pendingUploadCount", uploadCount,
	                "pendingDeliveryCount", deliveryCount,
	                "deliveryPendingCount", dcPendingCount,
	                "installationPendingCount",installationPendingCount            );

	            System.out.println("=== Completed Successfully ===");
	            return ResponseEntity.ok(response);

	        } catch (Exception e) {
	            System.out.println("❌ ERROR in getVendorOrdersPendingCounts");
	            e.printStackTrace();
	            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
	                    .body("Error fetching vendor pending counts: " + e.getMessage());
	        }
	    }
	    
	    
//	    >>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>monika 3>>>>>>>>>>>>>>>>>>>>>>>>>>>>
	    @GetMapping("/get-exception-delays")
	    public ResponseEntity<?> getExceptionDelays(
	            @RequestParam String selectedYearId,
	            HttpServletRequest requestHttp) {

	        System.out.println("=== Fetching Exception Delays for FY: " + selectedYearId + " ===");

	        try {
	            // 1️⃣ Set database context
	            setDatabaseContextFromHeader(requestHttp);

	            String dbName = requestHttp.getHeader("X-DB-Name");
	            if (dbName == null || dbName.isBlank()) {
	                return ResponseEntity.badRequest().body("Missing X-DB-Name header");
	            }

	            dataSourceConfig.registerNewDataSource(dbName);
	            DatabaseContextHolder.setCurrentDb(dbName);

	            // 2️⃣ Get Financial Year
	            FinancialYear fy = financialYearRepository.findById(selectedYearId).orElse(null);
	            if (fy == null) {
	                System.out.println("❌ Invalid financial year ID: " + selectedYearId);
	                return ResponseEntity.badRequest().body("Invalid financial year");
	            }

	            LocalDate startDate = fy.getStartDate();
	            LocalDate endDate = fy.getEndDate();
	            System.out.println("Financial Year Range: " + startDate + " to " + endDate);

	            // -------------------------
	            // 3️⃣ Vendor PO Generation Delay (DONE delay)
	            // -------------------------
	            Long vendorPo_3_5 = dashboardMisRepository.countVendorPoDelay3To5Days(startDate, endDate);
	            Long vendorPo_5_7 = dashboardMisRepository.countVendorPoDelay5To7Days(startDate, endDate);
	            Long vendorPo_GT7 = dashboardMisRepository.countVendorPoDelayMoreThan7Days(startDate, endDate);

	            // -------------------------
	            // 4️⃣ Supply Delay (NEW meaning: challan_date - po.end_date)
	            // -------------------------
	            Long supply_5_10 = dashboardMisRepository.countSupplyDelay5To10Days(startDate, endDate);
	            Long supply_10_15 = dashboardMisRepository.countSupplyDelay10To15Days(startDate, endDate);
	            Long supply_GT15 = dashboardMisRepository.countSupplyDelayMoreThan15Days(startDate, endDate);

	            // -------------------------
	            // 5️⃣ Payment Delay (DONE delay: receiving_date - invoice_date)
	            // -------------------------
	            Long payment_30_45 = dashboardMisRepository.countPaymentDelay30To45Days(startDate, endDate);
	            Long payment_45_60 = dashboardMisRepository.countPaymentDelay45To60Days(startDate, endDate);
	            Long payment_GT60 = dashboardMisRepository.countPaymentDelayMoreThan60Days(startDate, endDate);

	            // -------------------------
	            // 6️⃣ Receipt Delay (NEW meaning: add_date - edd_date) ✅ NO DISTINCT
	            // -------------------------
	            Long receipt_15_30 = dashboardMisRepository.countReceiptDelay15To30Days(startDate, endDate);
	            Long receipt_30_45 = dashboardMisRepository.countReceiptDelay30To45Days(startDate, endDate);
	            Long receipt_GT45 = dashboardMisRepository.countReceiptDelayMoreThan45Days(startDate, endDate);

	            // -------------------------
	            // 7️⃣ Null safety - default to 0
	            // -------------------------
	            ExceptionDelaysDTO dto = new ExceptionDelaysDTO(
	                    vendorPo_3_5 != null ? vendorPo_3_5 : 0L,
	                    vendorPo_5_7 != null ? vendorPo_5_7 : 0L,
	                    vendorPo_GT7 != null ? vendorPo_GT7 : 0L,

	                    supply_5_10 != null ? supply_5_10 : 0L,
	                    supply_10_15 != null ? supply_10_15 : 0L,
	                    supply_GT15 != null ? supply_GT15 : 0L,

	                    payment_30_45 != null ? payment_30_45 : 0L,
	                    payment_45_60 != null ? payment_45_60 : 0L,
	                    payment_GT60 != null ? payment_GT60 : 0L,

	                    receipt_15_30 != null ? receipt_15_30 : 0L,
	                    receipt_30_45 != null ? receipt_30_45 : 0L,
	                    receipt_GT45 != null ? receipt_GT45 : 0L
	            );

	            System.out.println("Exception Delays DTO: " + dto);
	            System.out.println("=== Successfully Fetched Exception Delays ===");

	            return ResponseEntity.ok(dto);

	        } catch (Exception e) {
	            System.out.println("❌ ERROR in getExceptionDelays: " + e.getMessage());
	            e.printStackTrace();
	            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
	                    .body("Error fetching exception delays: " + e.getMessage());
	        }
	    }

	    
	    
//	    [[[[[[[[[[[[[[[[[[[[[[new code on 19 jan 2026]]]]]]]]]]]]]]]]]]]]]]
	    
	    @GetMapping("/get-vendor-orders-pending-details")
	    public ResponseEntity<?> getVendorOrdersPendingDetails(
	            @RequestParam String selectedYearId,
	            @RequestParam String type,
	            HttpServletRequest requestHttp) {

	        System.out.println("=== Get Vendor Orders Pending Details Started ===");

	        try {
	            // 1️⃣ Set DB
	            String dbName = requestHttp.getHeader("X-DB-Name");
	            setDatabaseContextFromHeader(requestHttp);
	            dataSourceConfig.registerNewDataSource(dbName);
	            DatabaseContextHolder.setCurrentDb(dbName);
	            System.out.println("Using Database: " + dbName);

	            // 2️⃣ Get Financial Year
	            FinancialYear fy = financialYearRepository.findById(selectedYearId).orElse(null);
	            if (fy == null) {
	                System.out.println("❌ Invalid financial year ID: " + selectedYearId);
	                return ResponseEntity.badRequest().body("Invalid financial year");
	            }

	            LocalDate start = fy.getStartDate();
	            LocalDate end = fy.getEndDate();

	            System.out.println("Financial Year: " + start + " to " + end);
	            System.out.println("Requested Type: " + type);

	            // 3️⃣ Fetch Data Based on Type
	            List<VendorOrdersPendingDetailsDto> result;

	            switch (type) {

	                case "PENDING_UPLOAD":
	                    result = dashboardMisRepository
	                            .findPendingUploadDetailsByDateRange(start, end);
	                    break;

	                case "PENDING_DELIVERY":
	                    result = dashboardMisRepository
	                            .findPendingDeliveryDetailsByDateRange(start, end);
	                    break;

	                case "DELIVERY_PENDING":
	                    result = dashboardMisRepository
	                            .findDeliveryPendingDetailsByDateRange(start, end);
	                    break;

	                case "INSTALLATION_PENDING":
	                    result = dashboardMisRepository
	                            .findInstallationPendingDetailsByDateRange(start, end);
	                    break;

	                default:
	                    System.out.println("❌ Invalid type: " + type);
	                    return ResponseEntity.badRequest().body("Invalid type parameter");
	            }

	            System.out.println("Returned rows count: " + result.size());
	            System.out.println("=== Completed Successfully ===");

	            return ResponseEntity.ok(result);

	        } catch (Exception e) {
	            System.out.println("❌ ERROR in getVendorOrdersPendingDetails");
	            e.printStackTrace();
	            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
	                    .body("Error fetching vendor pending details: " + e.getMessage());
	        }
	    }
	    
	    
//	    [[[[[[[[[[[[new code 19 jan 2026]]]]]]]]]]]]
	    @GetMapping("/notifications")
	    public ResponseEntity<?> getNotifications(HttpServletRequest request) {

	        // 1️⃣ Validate DB header
	        String dbName = request.getHeader("X-DB-Name");
	        if (dbName == null || dbName.isBlank()) {
	            return ResponseEntity.badRequest().body("Missing X-DB-Name header");
	        }

	        // 2️⃣ Date window
	        LocalDate today = LocalDate.now();
	        LocalDate limitDate = today.plusDays(30);

	        // 3️⃣ Response container
	        List<Map<String, Object>> notifications = new ArrayList<>();

	        // 4️⃣ AMC notifications (service_end_date)
	        List<PurchaseOrder> amcPos =
	                dashboardMisRepository.findAmcEndingSoon(today, limitDate);

	        for (PurchaseOrder po : amcPos) {
	            if (po.getServiceEndDate() == null) continue;

	            long daysLeft = java.time.temporal.ChronoUnit.DAYS
	                    .between(today, po.getServiceEndDate());

	            notifications.add(Map.of(
	                    "message", "AMC PO " + po.getPoNumber()
	                            + " is expiring in " + daysLeft + " days",
	                    "type", "AMC",
	                    "poNumber", po.getPoNumber(),
	                    "targetDate", po.getServiceEndDate()
	            ));
	        }

	        // 5️⃣ PROJECT notifications (end_date + not in item_location)
	        List<PurchaseOrder> projectPos =
	                dashboardMisRepository.findProjectEndingSoonWithoutInstallation(
	                        today, limitDate
	                );

	        for (PurchaseOrder po : projectPos) {
	            if (po.getEndDate() == null) continue;

	            long daysLeft = java.time.temporal.ChronoUnit.DAYS
	                    .between(today, po.getEndDate());

	            notifications.add(Map.of(
	                    "message", "Project PO " + po.getPoNumber()
	                            + " installation pending (ending in "
	                            + daysLeft + " days)",
	                    "type", "INSTALL",
	                    "poNumber", po.getPoNumber(),
	                    "targetDate", po.getEndDate()
	            ));
	        }

	        // 6️⃣ Return
	        return ResponseEntity.ok(notifications);
	    }

//	    [[[[[[[[[[[[[[[[[[[[[[[[20 jan 2026]]]]]]]]]]]]]]]]]]]]]]]]
	    
	   @GetMapping("/get-billing-payment-pending-details")
public ResponseEntity<?> getBillingPaymentPendingDetails(
        @RequestParam String type,
        @RequestParam String selectedYearId,
        HttpServletRequest requestHttp) {

    setDatabaseContextFromHeader(requestHttp);
    dataSourceConfig.registerNewDataSource(requestHttp.getHeader("X-DB-Name"));
    DatabaseContextHolder.setCurrentDb(requestHttp.getHeader("X-DB-Name"));

    FinancialYear fy = financialYearRepository.findById(selectedYearId).orElse(null);
    if (fy == null) {
        return ResponseEntity.badRequest().body("Invalid financial year");
    }

    LocalDate start = fy.getStartDate();
    LocalDate end   = fy.getEndDate();

    List<BillingPaymentPendingDetailsDto> result;

    switch (type) {

        case "BILLING_3_7":
            result = dashboardMisRepository.findBillingPendingDetails_3_7_Days(start, end);
            break;

        case "BILLING_7_15":
            result = dashboardMisRepository.findBillingPendingDetails_7_15_Days(start, end);
            break;

        case "BILLING_GT_15":
            result = dashboardMisRepository.findBillingPendingDetails_GT_15_Days(start, end);
            break;

        case "PAYMENT_30_45":
            result = dashboardMisRepository.findPaymentPendingDetails_30_45_Days(start, end);
            break;

        case "PAYMENT_45_90":
            result = dashboardMisRepository.findPaymentPendingDetails_45_90_Days(start, end);
            break;

        case "PAYMENT_GT_90":
            result = dashboardMisRepository.findPaymentPendingDetails_GT_90_Days(start, end);
            break;

        default:
            return ResponseEntity.badRequest().body("Invalid billing/payment type");
    }

    return ResponseEntity.ok(result);
}


	    
	   @GetMapping("/get-exception-delay-details")
public ResponseEntity<?> getExceptionDelayDetails(
        @RequestParam String type,
        @RequestParam String selectedYearId,
        HttpServletRequest requestHttp) {

    System.out.println("=== Get Exception Delay Details Started ===");
    System.out.println("Requested Type: " + type);

    try {
        // 1️⃣ Set DB context
        setDatabaseContextFromHeader(requestHttp);
        dataSourceConfig.registerNewDataSource(requestHttp.getHeader("X-DB-Name"));
        DatabaseContextHolder.setCurrentDb(requestHttp.getHeader("X-DB-Name"));

        // 2️⃣ Financial Year
        FinancialYear fy = financialYearRepository.findById(selectedYearId).orElse(null);
        if (fy == null) {
            return ResponseEntity.badRequest().body("Invalid financial year");
        }

        LocalDate startDate = fy.getStartDate();
        LocalDate endDate   = fy.getEndDate();

        List<?> result;

        switch (type) {

            // -------------------------
            // Vendor PO Generation Delay
            // -------------------------
            case "EX_VENDOR_PO_5_10":
                result = dashboardMisRepository.findVendorPoDelayDetails_3_5_Days(startDate, endDate);
                break;

            case "EX_VENDOR_PO_10_15":
                result = dashboardMisRepository.findVendorPoDelayDetails_5_7_Days(startDate, endDate);
                break;

            case "EX_VENDOR_PO_GT_15":
                result = dashboardMisRepository.findVendorPoDelayDetails_MoreThan7Days(startDate, endDate);
                break;

            // -------------------------
            // Supply Delay
            // -------------------------
            case "EX_SUPPLY_5_10":
                result = dashboardMisRepository.findSupplyDelayDetails_5_10_Days(startDate, endDate);
                break;

            case "EX_SUPPLY_10_15":
                result = dashboardMisRepository.findSupplyDelayDetails_10_15_Days(startDate, endDate);
                break;

            case "EX_SUPPLY_GT_15":
                result = dashboardMisRepository.findSupplyDelayDetails_GT_15_Days(startDate, endDate);
                break;

            // -------------------------
            // Payment Delay ✅ (PaymentDelayDetailsDto)
            // -------------------------
            case "EX_PAYMENT_30_45":
                result = dashboardMisRepository.findPaymentDelayDetails_30_45_Days(startDate, endDate);
                break;

            case "EX_PAYMENT_45_60":
                result = dashboardMisRepository.findPaymentDelayDetails_45_60_Days(startDate, endDate);
                break;

            case "EX_PAYMENT_GT_60":
                result = dashboardMisRepository.findPaymentDelayDetails_GT_60_Days(startDate, endDate);
                break;

            // -------------------------
            // Receipt of Material Delay
            // -------------------------
            case "EX_RECEIPT_15_30":
                result = dashboardMisRepository.findReceiptDelayDetails_15_30_Days(startDate, endDate);
                break;

            case "EX_RECEIPT_30_45":
                result = dashboardMisRepository.findReceiptDelayDetails_30_45_Days(startDate, endDate);
                break;

            case "EX_RECEIPT_GT_45":
                result = dashboardMisRepository.findReceiptDelayDetails_GT_45_Days(startDate, endDate);
                break;

            default:
                System.out.println("❌ Invalid Exception Type: " + type);
                return ResponseEntity.badRequest().body("Invalid exception type");
        }

        System.out.println("Returned Rows: " + (result != null ? result.size() : 0));
        return ResponseEntity.ok(result);

    } catch (Exception e) {
        System.out.println("❌ ERROR in getExceptionDelayDetails");
        e.printStackTrace();
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body("Error fetching exception delay details: " + e.getMessage());
    }
}

	    
	    @GetMapping("/emd/details")
	    public ResponseEntity<?> getEmdDetails(
	            @RequestParam String selectedYearId,
	            HttpServletRequest request) {

	        setDatabaseContextFromHeader(request);
	        dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
	        DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));

	        FinancialYear fy = financialYearRepository
	                .findById(selectedYearId)
	                .orElse(null);

	        if (fy == null) {
	            return ResponseEntity.badRequest().body("Invalid financial year");
	        }

	        List<Object[]> rows = emdDepositRepository.getEmdDetailsByDate(
	                fy.getStartDate(),
	                fy.getEndDate()
	        );

	        // Map Object[] → JSON
	        List<Map<String, Object>> response = rows.stream().map(r -> {
	            Map<String, Object> map = new HashMap<>();
	            map.put("bidNo", r[0]);
	            map.put("bidDate", r[1]);
	            map.put("issuedDate", r[2]);
	            map.put("customerId", r[3]);
	            map.put("customerName", r[4]);
	            map.put("depositAmount", r[5]);
	            map.put("depositMode", r[6]);
	            map.put("instrumentId", r[7]);
	            return map;
	        }).toList();


	        return ResponseEntity.ok(response);
	    }

	    
	    @GetMapping("/security/details")
	    public ResponseEntity<?> getSecurityDetails(
	            @RequestParam String selectedYearId,
	            HttpServletRequest request) {

	        setDatabaseContextFromHeader(request);
	        dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
	        DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));

	        FinancialYear fy = financialYearRepository
	                .findById(selectedYearId)
	                .orElse(null);

	        if (fy == null) {
	            return ResponseEntity.badRequest().body("Invalid financial year");
	        }

	        List<Object[]> rows = securityDepositRepository.getSecurityDetailsByDate(
	                fy.getStartDate(),
	                fy.getEndDate()
	        );

	        List<Map<String, Object>> response = rows.stream().map(r -> {
	            Map<String, Object> map = new HashMap<>();
	            map.put("poNumber", r[0]);
	            map.put("instrumentId", r[1]);
	            map.put("issuedDate", r[2]);
	            map.put("customerId", r[3]);
	            map.put("customerName", r[4]);
	            map.put("depositAmount", r[5]);
	            map.put("depositMode", r[6]);
	            map.put("tenureDate", r[7]);
	            return map;
	        }).toList();


	        return ResponseEntity.ok(response);
	    }


	    @GetMapping("/get-order-category-details")
	    public ResponseEntity<?> getOrderCategoryDetails(
	            @RequestParam String type,
	            @RequestParam String selectedYearId,
	            HttpServletRequest requestHttp) {

	        setDatabaseContextFromHeader(requestHttp);
	        dataSourceConfig.registerNewDataSource(requestHttp.getHeader("X-DB-Name"));
	        DatabaseContextHolder.setCurrentDb(requestHttp.getHeader("X-DB-Name"));

	        FinancialYear fy = financialYearRepository.findById(selectedYearId).orElse(null);
	        if (fy == null) {
	            return ResponseEntity.badRequest().body("Invalid financial year");
	        }

	        String poType = switch (type) {
	            case "CATEGORY_PRODUCT" -> "Product";
	            case "CATEGORY_AMC" -> "AMC";
	            case "CATEGORY_PROJECT" -> "Project";
	            default -> null;
	        };

	        if (poType == null) {
	            return ResponseEntity.badRequest().body("Invalid category type");
	        }

	        List<Object[]> rows = dashboardMisRepository.findOrderCategoryDetails(poType, fy.getStartDate(), fy.getEndDate());

	        List<Map<String, Object>> response = rows.stream().map(r -> {
	            Map<String, Object> map = new HashMap<>();
	            map.put("poType", r[0]);
	            map.put("poNumber", r[1]);
	            map.put("amount", r[2]);
	            map.put("customerName", r[3]);
	            map.put("officeAddress1", r[4]);
	            map.put("officeAddress2", r[5]);
	            map.put("officeDistrict", r[6]);
	            map.put("officeState", r[7]);
	            map.put("officePincode", r[8]);
	            map.put("poDate", r[9]);
	            return map;
	        }).toList();

	        return ResponseEntity.ok(response);
	    }

//	    [[[[[[[[[[[[[[[[[[[new code 30 jan 2026]]]]]]]]]]]]]]]]]]]
	    
	    @GetMapping("/deductions/details")
	    public ResponseEntity<?> getDeductionsDetails(
	            @RequestParam String selectedYearId,
	            HttpServletRequest requestHttp) {

	        // ✅ Multi-Tenant DB switching
	        setDatabaseContextFromHeader(requestHttp);
	        dataSourceConfig.registerNewDataSource(requestHttp.getHeader("X-DB-Name"));
	        DatabaseContextHolder.setCurrentDb(requestHttp.getHeader("X-DB-Name"));

	        // ✅ Financial Year validation
	        FinancialYear fy = financialYearRepository.findById(selectedYearId).orElse(null);
	        if (fy == null) {
	            return ResponseEntity.badRequest().body("Invalid financial year");
	        }

	        // ✅ Repo Call
	        List<Object[]> rows = dashboardMisRepository.getDeductionsDetailsByFinancialYear(
	                fy.getStartDate(),
	                fy.getEndDate()
	        );

	        // ✅ Map response (null safe)
	        List<Map<String, Object>> response = rows.stream().map(r -> {
	            Map<String, Object> map = new HashMap<>();
	            map.put("poNumber", r[0]);
	            map.put("customerName", r[1]);
	            map.put("invoiceDate", r[2]);

	            map.put("billedAmount", r[3]);
	            map.put("receivedAmount", r[4]);
	            map.put("itTds", r[5]);
	            map.put("gstTds", r[6]);
	            map.put("otherDeduction", r[7]);
	            return map;
	        }).toList();

	        return ResponseEntity.ok(response);
	    }

//	    [[[[[[[[[[[[[[[[[[[[[[[new code 13 march 2026]]]]]]]]]]]]]]]]]]]]]]]
	    
	    @GetMapping("/notification-details")
	    public ResponseEntity<?> getNotificationDetails(
	            @RequestParam String poNumber,
	            @RequestParam String type,
	            HttpServletRequest request
	    ) {

	        // 1️⃣ DB context
	        String dbName = request.getHeader("X-DB-Name");
	        if (dbName == null || dbName.isBlank()) {
	            return ResponseEntity.badRequest().body("Missing X-DB-Name header");
	        }

	        setDatabaseContextFromHeader(request);
	        dataSourceConfig.registerNewDataSource(dbName);
	        DatabaseContextHolder.setCurrentDb(dbName);

	        // 2️⃣ Fetch details
	        List<Map<String, Object>> result =
	                dashboardMisRepository.getNotificationDetails(poNumber, type);

	        return ResponseEntity.ok(result);
	    }
	    
}

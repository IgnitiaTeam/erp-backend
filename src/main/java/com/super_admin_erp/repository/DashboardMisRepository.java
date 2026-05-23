package com.super_admin_erp.repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.super_admin_erp.dto.BillingPaymentPendingDetailsDto;
import com.super_admin_erp.dto.PaymentDelayDetailsDto;
import com.super_admin_erp.dto.ReceiptDelayDetailsDto;
import com.super_admin_erp.dto.SupplyDelayDetailsDto;
import com.super_admin_erp.dto.VendorOrderPendingDetailsDto;
import com.super_admin_erp.dto.VendorOrdersPendingDetailsDto;
import com.super_admin_erp.model.PurchaseOrder;

//public interface DashboardMisRepository extends JpaRepository<DashboardMis, Long>{
	public interface DashboardMisRepository extends JpaRepository<PurchaseOrder, String>{

		
		
		@Query("SELECT COUNT(po.vendorPoNumber) FROM GeneratePo po WHERE po.fyId.fyId = :fyId")
		Long countGeneratedPosByFyId(@Param("fyId") String fyId); 
		
//		@Query("SELECT SUM(po.grandTotal) FROM GeneratePo po WHERE po.fyId.fyId = :fyId")
		@Query("SELECT SUM(po.grandTotal) FROM GeneratePo po WHERE po.vendorPoDate BETWEEN :startDate AND :endDate")
		 Double countSumGeneratedPosByDateRange(@Param("startDate") java.time.LocalDate startDate,
                 @Param("endDate") java.time.LocalDate endDate);

		
		@Query("SELECT SUM(dc.enteredAmount) FROM DeliveryChallan dc WHERE dc.challanDate BETWEEN :startDate AND :endDate")
		 Double countSumDeliveryChallanDateRange(@Param("startDate") java.time.LocalDate startDate,
                @Param("endDate") java.time.LocalDate endDate);
		
	    // Query 2: Count of Received Invoices (from vendor_po_invoice)
	    // Filters on the 'invoiceReceivedDate' column using the financial year date range.
	    @Query("SELECT COUNT(inv.invoiceId) FROM VendorPoInvoice inv WHERE inv.invoiceReceivedDate BETWEEN :startDate AND :endDate")
	    Long countReceivedInvoicesByDateRange(@Param("startDate") java.time.LocalDate startDate,
	                                          @Param("endDate") java.time.LocalDate endDate);
	    
	    
	    @Query("SELECT SUM(po.totAmtWithTax) FROM PurchaseOrder po WHERE po.poDate BETWEEN :startDate AND :endDate")
	    Double countSumReceivedPurchaseOrderByDateRange(@Param("startDate") java.time.LocalDate startDate,
	                                          @Param("endDate") java.time.LocalDate endDate);
	    
	    @Query("SELECT SUM(po.total) FROM GeneratePo po WHERE po.vendorPoDate BETWEEN :startDate AND :endDate")
    	Double sumIssuedPoAmountByDateRange(@Param("startDate") java.time.LocalDate startDate,
    	                                    @Param("endDate") java.time.LocalDate endDate);

    	// Query 4: Sum of Delivered Challan Amount (DeliveryChallan.enteredAmount) filtered by date range
    	// This remains the same
    	@Query("SELECT SUM(dc.enteredAmount) FROM DeliveryChallan dc WHERE dc.challanDate BETWEEN :startDate AND :endDate")
    	Double sumDeliveredChallanAmountByDateRange(@Param("startDate") java.time.LocalDate startDate,
    	                                            @Param("endDate") java.time.LocalDate endDate);
// as told sir amount with taking dates
		
//
////	count supply amc subscriptions
//	@Query("SELECT COUNT(DISTINCT c.id) FROM PurchaseOrder c WHERE c.poType ='Product' and c.poDate LIKE %:year")
//    int  countNoOfSupply(@Param("year") String year);
//	@Query("SELECT COUNT(DISTINCT c.id) FROM PurchaseOrder c WHERE c.poType ='AMC' and c.poDate LIKE %:year")
//    int  countNoOfServices(@Param("year") String year);
//	@Query("SELECT COUNT(DISTINCT c.id) FROM PurchaseOrder c WHERE c.poType ='Subscription' and c.poDate LIKE %:year")
//    int  countNoOfSubscription(@Param("year") String year);
//	@Query("SELECT COUNT(DISTINCT c.id) FROM PurchaseOrder c WHERE c.poType ='Network' and c.poDate LIKE %:year")
//    int  countNoOfNetwork(@Param("year") String year);
//	@Query("SELECT COUNT(DISTINCT c.id) FROM PurchaseOrder c WHERE c.poType ='Product+AMC' and c.poDate LIKE %:year")
//    int  countNoOfSupplyAMC(@Param("year") String year);
//	
//	
//	@Query("SELECT COUNT(DISTINCT c.id) FROM PurchaseOrder c")
//    int  countNoOfReceivedPO();
//	
//	@Query("SELECT COUNT(DISTINCT c.id) FROM PurchaseOrder c WHERE c.poDate LIKE %:year")
//	int countNoOfReceivedPOByYear(@Param("year") String year);
//	
////	@Query("SELECT COUNT(DISTINCT c.id) FROM PurchaseOrder c WHERE c.poDate LIKE %:year")
////	int countNoOfReceivedPOByYearAmount(@Param("year") String year);
//	
//	@Query(
//		    value = """
//		        SELECT
//		            COALESCE(SUM(
//		                CASE 
//		                    WHEN po.potype = 'Product' THEN 
//		                        CAST(REPLACE(i.totalprice, ',', '') AS DOUBLE PRECISION)
//		                    WHEN po.potype = 'AMC' THEN 
//		                        CAST(REPLACE(amc.quantity, ',', '') AS DOUBLE PRECISION) *
//		                        CAST(REPLACE(amc.unitprice, ',', '') AS DOUBLE PRECISION)
//		                    WHEN po.potype = 'Product+AMC' THEN 
//		                        COALESCE(CAST(REPLACE(i.totalprice, ',', '') AS DOUBLE PRECISION), 0) + 
//		                        COALESCE(
//		                            CAST(REPLACE(amc.quantity, ',', '') AS DOUBLE PRECISION) *
//		                            CAST(REPLACE(amc.unitprice, ',', '') AS DOUBLE PRECISION),
//		                        0)
//		                    ELSE 0
//		                END
//		            ), 0) AS total_amount
//		        FROM purchase_orders po
//		        LEFT JOIN purchase_order_items i ON po.id = i.bidnumber
//		        LEFT JOIN purchase_order_item_amc amc ON po.id = amc.bidnumber
//		        WHERE po.podate LIKE %:year
//		        """,
//		    nativeQuery = true
//		)
//		Double getTotalAmountByPoTypeAndYear(@Param("year") String year);
//	
//	
//	
//	
//	
//	
//	@Query("SELECT COUNT(DISTINCT c.id) FROM GeneratedPoProduct c")
//    int  countNoOfIssuedPO();
////	@Query("SELECT COUNT(DISTINCT c.id) FROM GeneratedPoProduct c  WHERE c.issuedPoDate LIKE %:year")
////    int  countNoOfIssuedPOByYear(@Param("year") String year);
//	
//	@Query("SELECT COUNT(DISTINCT c.id) FROM GeneratedPoProduct c WHERE EXTRACT(YEAR FROM c.issuedPoDate) = :year")
//	int  countNoOfIssuedPOByYear(@Param("year") int year);
//	
//	
//	@Query("SELECT SUM(c.total) FROM GeneratedPoProduct c WHERE EXTRACT(YEAR FROM c.issuedPoDate) = :year")
//	Double  countNoOfIssuedPOByYearAmount(@Param("year") int year);
//	
//	
//	
//	@Query("SELECT COUNT(DISTINCT c.id) FROM Inspection c")
//	int  countNoOfInspectedPO(); 
//	@Query("SELECT COUNT(DISTINCT c.id) FROM GeneratedPoProduct c WHERE EXTRACT(YEAR FROM c.issuedPoDate) = :year AND c.inspectionStatus = 'Partial'")
//	int  countNoOfInspectedPartialPOByYear(@Param("year") int year);
//	
//	@Query("SELECT COUNT(DISTINCT c.id) FROM GeneratedPoProduct c WHERE EXTRACT(YEAR FROM c.issuedPoDate) = :year AND c.inspectionStatus = 'Done'")
//	int  countNoOfInspectedFullPOByYear(@Param("year") int year);
//	
//	@Query("SELECT COUNT(DISTINCT c.id) FROM DeliveryChallan c")
//	int  countNoOfChallanPO();
//	
//	@Query("SELECT COUNT(DISTINCT c.id) FROM DeliveryChallan c  WHERE EXTRACT(YEAR FROM c.challanDate) = :year")
//	int  countNoOfChallanPOByYear(@Param("year") int year);
//	
//	
//	@Query("SELECT SUM(c.totalAmount) FROM DeliveryChallan c  WHERE EXTRACT(YEAR FROM c.challanDate) = :year")
//	Double   countNoOfChallanPOByYearAmount(@Param("year") int year);
	
//	@Query("SELECT SUM(c.totalAmount) " +
			@Query("SELECT SUM(c.enteredAmount) " +
		       "FROM DeliveryChallan c " +
		       "WHERE c.challanDate BETWEEN :startDate AND :endDate")
		Double countNoOfChallanPOByYearAmount(@Param("startDate") LocalDate startDate,
		                                      @Param("endDate") LocalDate endDate);
			
			
			@Query("SELECT SUM(c.grandTotal) " +
				       "FROM GeneratePo c " +
				       "WHERE c.vendorPoDate BETWEEN :startDate AND :endDate")
				Double countNoOfIssuedPOByYearAmount(@Param("startDate") LocalDate startDate,
				                                      @Param("endDate") LocalDate endDate);
//	
			@Query("SELECT SUM(c.grandTotal) " +
				       "FROM GeneratePo c " +
				       "WHERE c.vendorPoDate BETWEEN :startDate AND :endDate")
				Double countNoOfReceivedVendorPOByYearAmount(@Param("startDate") LocalDate startDate,
				                                      @Param("endDate") LocalDate endDate);
			
//	@Query("SELECT COUNT(DISTINCT c.id) FROM PurchaseOrder c where c.poType='Product' ")
//	int  receivedSupplyCount();
//	
//	@Query("SELECT COUNT(DISTINCT c.id) FROM PurchaseOrder c where c.poType='AMC'")
//	int  receivedServicesCount();
//	
//	/* ----------  MONTH‑WISE COUNTS  ---------- */
//
//    /**
//     * Counts PurchaseOrders per calendar month inside the given date range.
//     * <p>
//     * The `po_date` column is stored as VARCHAR in “dd-MMM-yyyy” form,
//     * e.g. "04-sep-2024". We normalise the case, parse to a Date,
//     * then truncate to the first of the month and group.
//     */

	
	//	@Query(value =
//		       "SELECT to_char(date_trunc('month', " +
//		    	       "       to_date(initcap(podate), 'DD-Mon-YYYY')), 'YYYY-MM') AS month, " +
//		    	       "       COUNT(*) AS cnt " +
//		    	       "FROM purchase_orders " +
//		    	       "WHERE to_date(initcap(podate), 'DD-Mon-YYYY') BETWEEN :from AND :to " +
//		    	       "GROUP BY month " +
//		    	       "ORDER BY month",
//		    	       nativeQuery = true)
//		    	List<MonthCount> poPerMonth(@Param("from") LocalDate from,
//		    	                            @Param("to")   LocalDate to);
//	
//	@Query(value = """
//	        SELECT to_char(date_trunc('month', po_date), 'YYYY-MM') AS month,
//	               COUNT(*) AS cnt
//	        FROM purchase_order
//	        WHERE po_date BETWEEN :from AND :to
//	        GROUP BY month
//	        ORDER BY month
//	        """,
//	       nativeQuery = true)
//	List<MonthCount> poPerMonth(@Param("from") LocalDate from,
//	                            @Param("to")   LocalDate to);
	
	
	
	
//	/* ─────────  AMC “unit_price” summed per month  ───────── */
//	@Query(value =
//	       "SELECT to_char(date_trunc('month', " +
//	       "       to_date(initcap(p.podate), 'DD-Mon-YYYY')), 'YYYY-MM') AS month, " +
//	       "       SUM( regexp_replace(amc.unitprice , '[^0-9.]', '', 'g')::numeric ) AS amt " +
//	       "FROM purchase_orders p " +
//	       "JOIN purchase_order_item_amc amc ON amc.bidnumber = p.id " +   
//	       "WHERE to_date(initcap(p.podate), 'DD-Mon-YYYY') BETWEEN :from AND :to " +
//	       "GROUP BY month " +
//	       "ORDER BY month",
//	       nativeQuery = true)
//	List<MonthAmount> serviceAmountPerMonth(@Param("from") LocalDate from,
//	                                        @Param("to")   LocalDate to);
//
//
//	/* ─────────  Product “total_price” summed per month  ───────── */
//	@Query(value =
//	       "SELECT to_char(date_trunc('month', " +
//	       "       to_date(initcap(p.podate), 'DD-Mon-YYYY')), 'YYYY-MM') AS month, " +
//	       "       SUM( regexp_replace(it.totalprice , '[^0-9.]', '', 'g')::numeric ) AS amt " +
//	       "FROM purchase_orders p " +
//	       "JOIN purchase_order_items it ON it.bidnumber = p.id " +       
//	       "WHERE to_date(initcap(p.podate), 'DD-Mon-YYYY') BETWEEN :from AND :to " +
//	       "GROUP BY month " +
//	       "ORDER BY month",
//	       nativeQuery = true)
//	List<MonthAmount> productAmountPerMonth(@Param("from") LocalDate from,
//	                                        @Param("to")   LocalDate to);
//
//    /* Convenience overload – whole year in one call */
//    default List<MonthCount> poPerMonth(int year) {
//        LocalDate from = LocalDate.of(year, 1, 1);
//        LocalDate to   = LocalDate.of(year, 12, 31);
//        return poPerMonth(from, to);
//    }
	
//    
//    
//    
//    
//    @Query("SELECT i.partNo as partNo, i.eddDate as eddDate, i.qty as qty, p.referenceNo as referenceNo, p.gemPo as PoNumber " +
//    	       "FROM GeneratePoItem i JOIN i.poProduct p " +
//    	       "WHERE i.eddDate BETWEEN :start AND :end")
//    	List<PoEddItemDTO> findItemsWithEddDateBetween(@Param("start") Date start,
//    	                                                @Param("end") Date end);
//    
//    
////    @Query("SELECT new com.yourpackage.dto.PartialInspectionItemDTO(p.referenceNo, i.partNo, i.description, i.inspectionDate, i.qty) " +
////    	       "FROM GeneratePoItem i JOIN i.poProduct p WHERE p.inspectionStatus = 'partial'")
////    	List<PartialInspectionItemDTOMIS> findPartialInspectionItemDetails();
//    
//    
//  
//    @Query("""
//    	    SELECT COUNT(DISTINCT c.id)
//    	    FROM PurchaseOrder c
//    	    WHERE c.poType = 'Product'
//    	      AND (
//    	        ( 
//    	          c.poDate LIKE %:startYear% AND (
//    	            c.poDate LIKE '%-Apr-%' OR
//    	            c.poDate LIKE '%-May-%' OR
//    	            c.poDate LIKE '%-Jun-%' OR
//    	            c.poDate LIKE '%-Jul-%' OR
//    	            c.poDate LIKE '%-Aug-%' OR
//    	            c.poDate LIKE '%-Sep-%' OR
//    	            c.poDate LIKE '%-Oct-%' OR
//    	            c.poDate LIKE '%-Nov-%' OR
//    	            c.poDate LIKE '%-Dec-%'
//    	          )
//    	        )
//    	        OR
//    	        (
//    	          c.poDate LIKE %:nextYear% AND (
//    	            c.poDate LIKE '%-Jan-%' OR
//    	            c.poDate LIKE '%-Feb-%' OR
//    	            c.poDate LIKE '%-Mar-%'
//    	          )
//    	        )
//    	      )
//    	""")
//    	int countNoOfSupplyForFinancialYear(@Param("startYear") String startYear, @Param("nextYear") String nextYear);
//    
//    
//    @Query("""
//    	    SELECT COUNT(DISTINCT c.id)
//    	    FROM PurchaseOrder c
//    	    WHERE c.poType = 'AMC'
//    	      AND (
//    	        ( 
//    	          c.poDate LIKE %:startYear% AND (
//    	            c.poDate LIKE '%-Apr-%' OR
//    	            c.poDate LIKE '%-May-%' OR
//    	            c.poDate LIKE '%-Jun-%' OR
//    	            c.poDate LIKE '%-Jul-%' OR
//    	            c.poDate LIKE '%-Aug-%' OR
//    	            c.poDate LIKE '%-Sep-%' OR
//    	            c.poDate LIKE '%-Oct-%' OR
//    	            c.poDate LIKE '%-Nov-%' OR
//    	            c.poDate LIKE '%-Dec-%'
//    	          )
//    	        )
//    	        OR
//    	        (
//    	          c.poDate LIKE %:nextYear% AND (
//    	            c.poDate LIKE '%-Jan-%' OR
//    	            c.poDate LIKE '%-Feb-%' OR
//    	            c.poDate LIKE '%-Mar-%'
//    	          )
//    	        )
//    	      )
//    	""")
//    	int countNoOfServicesForFinancialYear(@Param("startYear") String startYear, @Param("nextYear") String nextYear);
//    
//
    @Query("""
    	       SELECT COUNT(DISTINCT c.poNumber)
    	       FROM PurchaseOrder c
    	       WHERE c.poType = 'Product'
    	         AND c.poDate BETWEEN :fromDate AND :toDate
    	       """)
    	int countNoOfProductsForFinancialYear(@Param("fromDate") LocalDate fromDate,
    	                                      @Param("toDate") LocalDate toDate);
    
    
    @Query("""
 	       SELECT COUNT(DISTINCT c.poNumber)
 	       FROM PurchaseOrder c
 	       WHERE c.poType = 'AMC'
 	         AND c.poDate BETWEEN :fromDate AND :toDate
 	       """)
 	int countNoOfServicesForFinancialYear(@Param("fromDate") LocalDate fromDate,
 	                                      @Param("toDate") LocalDate toDate);
    
    @Query("""
  	       SELECT COUNT(DISTINCT c.poNumber)
  	       FROM PurchaseOrder c
  	       WHERE c.poType = 'Project'
  	         AND c.poDate BETWEEN :fromDate AND :toDate
  	       """)
  	int countNoOfProjectForFinancialYear(@Param("fromDate") LocalDate fromDate,
  	                                      @Param("toDate") LocalDate toDate);
    
    
    
	@Query("""
			SELECT SUM(c.totAmtWithTax) 
		       FROM PurchaseOrder c 
		       WHERE c.poType = 'Project'
	  	       AND c.poDate BETWEEN :fromDate AND :toDate
	  	       """)
		Double sumofTotalAmtWithTaxProject(@Param("fromDate") LocalDate fromDate,
                  @Param("toDate") LocalDate toDate);
    
    
	@Query("""
			SELECT SUM(c.totAmtWithTax) 
		       FROM PurchaseOrder c 
		       WHERE c.poType = 'Product'
	  	       AND c.poDate BETWEEN :fromDate AND :toDate
	  	       """)
		Double sumofTotalAmtWithTaxProduct(@Param("fromDate") LocalDate fromDate,
                  @Param("toDate") LocalDate toDate);
    
	
	@Query("""
			SELECT SUM(c.totAmtWithTax) 
		       FROM PurchaseOrder c 
		       WHERE c.poType = 'AMC'
	  	       AND c.poDate BETWEEN :fromDate AND :toDate
	  	       """)
		Double sumofTotalAmtWithTaxAMC(@Param("fromDate") LocalDate fromDate,
                  @Param("toDate") LocalDate toDate);
    
	
    
//    @Query("""
//    	    SELECT COUNT(DISTINCT c.id)
//    	    FROM PurchaseOrder c
//    	    WHERE c.poType = 'Subscription'
//    	      AND (
//    	        ( 
//    	          c.poDate LIKE %:startYear% AND (
//    	            c.poDate LIKE '%-Apr-%' OR
//    	            c.poDate LIKE '%-May-%' OR
//    	            c.poDate LIKE '%-Jun-%' OR
//    	            c.poDate LIKE '%-Jul-%' OR
//    	            c.poDate LIKE '%-Aug-%' OR
//    	            c.poDate LIKE '%-Sep-%' OR
//    	            c.poDate LIKE '%-Oct-%' OR
//    	            c.poDate LIKE '%-Nov-%' OR
//    	            c.poDate LIKE '%-Dec-%'
//    	          )
//    	        )
//    	        OR
//    	        (
//    	          c.poDate LIKE %:nextYear% AND (
//    	            c.poDate LIKE '%-Jan-%' OR
//    	            c.poDate LIKE '%-Feb-%' OR
//    	            c.poDate LIKE '%-Mar-%'
//    	          )
//    	        )
//    	      )
//    	""")
//    	int countNoOfSubscriptionForFinancialYear(@Param("startYear") String startYear, @Param("nextYear") String nextYear);
//    
//
//
//    @Query("""
//    	    SELECT COUNT(DISTINCT c.id)
//    	    FROM PurchaseOrder c
//    	    WHERE c.poType = 'Network'
//    	      AND (
//    	        ( 
//    	          c.poDate LIKE %:startYear% AND (
//    	            c.poDate LIKE '%-Apr-%' OR
//    	            c.poDate LIKE '%-May-%' OR
//    	            c.poDate LIKE '%-Jun-%' OR
//    	            c.poDate LIKE '%-Jul-%' OR
//    	            c.poDate LIKE '%-Aug-%' OR
//    	            c.poDate LIKE '%-Sep-%' OR
//    	            c.poDate LIKE '%-Oct-%' OR
//    	            c.poDate LIKE '%-Nov-%' OR
//    	            c.poDate LIKE '%-Dec-%'
//    	          )
//    	        )
//    	        OR
//    	        (
//    	          c.poDate LIKE %:nextYear% AND (
//    	            c.poDate LIKE '%-Jan-%' OR
//    	            c.poDate LIKE '%-Feb-%' OR
//    	            c.poDate LIKE '%-Mar-%'
//    	          )
//    	        )
//    	      )
//    	""")
//    	int countNoOfNetworkForFinancialYear(@Param("startYear") String startYear, @Param("nextYear") String nextYear);
//    
//    
//
//    @Query("""
//    	    SELECT COUNT(DISTINCT c.id)
//    	    FROM PurchaseOrder c
//    	    WHERE c.poType = 'Network'
//    	      AND (
//    	        ( 
//    	          c.poDate LIKE %:startYear% AND (
//    	            c.poDate LIKE '%-Apr-%' OR
//    	            c.poDate LIKE '%-May-%' OR
//    	            c.poDate LIKE '%-Jun-%' OR
//    	            c.poDate LIKE '%-Jul-%' OR
//    	            c.poDate LIKE '%-Aug-%' OR
//    	            c.poDate LIKE '%-Sep-%' OR
//    	            c.poDate LIKE '%-Oct-%' OR
//    	            c.poDate LIKE '%-Nov-%' OR
//    	            c.poDate LIKE '%-Dec-%'
//    	          )
//    	        )
//    	        OR
//    	        (
//    	          c.poDate LIKE %:nextYear% AND (
//    	            c.poDate LIKE '%-Jan-%' OR
//    	            c.poDate LIKE '%-Feb-%' OR
//    	            c.poDate LIKE '%-Mar-%'
//    	          )
//    	        )
//    	      )
//    	""")
//    	int countNoOfSupplyAMCForFinancialYear(@Param("startYear") String startYear, @Param("nextYear") String nextYear);
//    
//	
//	
//   
//	
//    
//    
////    Distributor Order Issued 
//    @Query(value = "SELECT SUM(total) FROM generatedpoproduct " +
//            "WHERE issuedpodate BETWEEN :fromDate AND :toDate", nativeQuery = true)
//    Double sumTotalFromAprilToDec(@Param("fromDate") Date fromDate, @Param("toDate") Date toDate);
//
//    @Query(value = "SELECT SUM(total) FROM generatedpoproduct " +
//            "WHERE issuedpodate BETWEEN :fromDate AND :toDate", nativeQuery = true)
//    Double sumTotalFromJanToMar(@Param("fromDate") Date fromDate, @Param("toDate") Date toDate);
//    
//    
////    Distributor Order Received
//    @Query(value = """
//    	    SELECT COALESCE(SUM(gpi.totalprice), 0) 
//    	    FROM issuedpochallan ipc
//    	    JOIN issuedpochallanitem ipci ON ipci.issued_po_challan_id = ipc.id
//    	    JOIN generatepoitem gpi ON CAST(gpi.id AS CHAR) = ipci.itemidgpo
//    	    WHERE ipc.challandate BETWEEN :startDate AND :endDate
//    	""", nativeQuery = true)
//    	Double getTotalInvoiceAmountByFinancialYear(@Param("startDate") Date startDate, @Param("endDate") Date endDate);
//    
//    
////    Distibutor EDD in processing
//    @Query(value = """
//    	    SELECT COALESCE(SUM(gpi.totalprice), 0)
//    	    FROM generatepoitem gpi
//    	    WHERE gpi.edddate BETWEEN :start AND :end
//    	      AND gpi.adddate IS NULL
//    	""", nativeQuery = true)
//    	Double getTotalPriceByEddDateAndAddDateNull(@Param("start") Date start, @Param("end") Date end);
//    
//    
//    
////    Purchase_order
//    // 🟢 Sum of totalPrice from purchase_order_items
//    @Query(value = """
//        SELECT SUM(
//            CAST(REPLACE(poi.totalprice, ',', '') AS NUMERIC)
//        )
//        FROM purchase_orders po
//        JOIN purchase_order_items poi ON po.id = poi.bidnumber
//        WHERE to_date(po.podate, 'DD-Mon-YYYY') BETWEEN :fromDate AND :toDate
//    """, nativeQuery = true)  
//    Double sumItemTotalPrice(@Param("fromDate") Date fromDate, @Param("toDate") Date toDate);
//    
// // 🔵 Sum of quantity * unitPrice from purchase_order_item_amc
//    @Query(value = """
//        SELECT SUM(
//            CAST(REPLACE(amc.quantity, ',', '') AS NUMERIC) * 
//            CAST(REPLACE(amc.unitprice, ',', '') AS NUMERIC)
//        )
//        FROM purchase_orders po
//        JOIN purchase_order_item_amc amc ON po.id = amc.bidnumber
//        WHERE to_date(po.podate, 'DD-Mon-YYYY') BETWEEN :fromDate AND :toDate
//    """, nativeQuery = true)
//    Double sumAmcPrice(@Param("fromDate") Date fromDate, @Param("toDate") Date toDate);
//    
//    
////    delivery challan
//    @Query(value = "SELECT COALESCE(SUM(dc.totalamount), 0) FROM deliverychallan dc " +
//            "WHERE dc.challandate >= CAST(:startDate AS DATE) AND dc.challandate <= CAST(:endDate AS DATE)", nativeQuery = true)
//Double getChallanTotalAmountBetweenDates(@Param("startDate") String startDate,
//                                      @Param("endDate") String endDate);
//    
	
    
    
    
    
//    ============================new 
    
    @Query("SELECT MONTH(p.poDate) as month, COUNT(p) as count " +
    	       "FROM PurchaseOrder p " +
    	       "WHERE p.poDate BETWEEN :startDate AND :endDate " +
    	       "GROUP BY MONTH(p.poDate) " +
    	       "ORDER BY MONTH(p.poDate)")
    	List<Object[]> findPoCountsByMonth(@Param("startDate") LocalDate startDate,
    	                                   @Param("endDate") LocalDate endDate);

    	
//    	@Query("SELECT MONTH(p.poDate) as month, SUM(p.total) as totalAmount " +
//    		       "FROM PurchaseOrder p " +
//    		       "WHERE p.poDate BETWEEN :startDate AND :endDate " +
//    		       "GROUP BY MONTH(p.poDate) " +
//    		       "ORDER BY MONTH(p.poDate)")
//    		List<Object[]> findPoAmountsByMonth(@Param("startDate") LocalDate startDate,
//    		                                    @Param("endDate") LocalDate endDate);
    		
    		
    	@Query(value = """
    		    SELECT 
    		        EXTRACT(MONTH FROM p.po_date) AS month,
    		        CAST(SUM(p.tot_amt_with_tax) AS DOUBLE PRECISION) AS totalAmount
    		    FROM purchase_order p
    		    WHERE p.po_date BETWEEN :startDate AND :endDate
    		    GROUP BY EXTRACT(MONTH FROM p.po_date)
    		    ORDER BY EXTRACT(MONTH FROM p.po_date)
    		    """,
    		    nativeQuery = true)
    		List<Object[]> findPoAmountsByMonth(
    		        @Param("startDate") LocalDate startDate,
    		        @Param("endDate") LocalDate endDate);



    		
//    		@Query("SELECT FUNCTION('MONTH', p.poDate) as month, SUM(p.amount) as totalAmount " +
//    			       "FROM PurchaseOrder p " +
//    			       "WHERE p.poDate BETWEEN :startDate AND :endDate " +
//    			       "GROUP BY FUNCTION('MONTH', p.poDate) " +
//    			       "ORDER BY FUNCTION('MONTH', p.poDate)")
//    			List<Object[]> findPoAmountsByMonth(@Param("startDate") LocalDate startDate,
//    			                                    @Param("endDate") LocalDate endDate);
    		
    		@Query(value = 
    	    	    "SELECT COUNT(DISTINCT dc.po_number) " +
    	    	    "FROM delivery_challan dc " +
    	    	    "LEFT JOIN billing_po bp ON dc.po_number = bp.po_number " +
    	    	    "WHERE dc.challan_date BETWEEN :startDate AND :endDate " +
    	    	    "AND bp.po_number IS NULL",
    	    	    nativeQuery = true)
    	    	Long countBillingPendingByDateRange(@Param("startDate") LocalDate startDate,
    	    	                                     @Param("endDate") LocalDate endDate);


    	    	/**
    	    	 * Count Payment Pending Order
    	    	 * Logic: Billing exists but payment_date is NULL
    	    	 * 
    	    	 * @param startDate Financial year start date
    	    	 * @param endDate Financial year end date
    	    	 * @return Count of orders with billing done but payment pending
    	    	 */
    	    	@Query(value = 
    	    	    "SELECT COUNT(DISTINCT po_number) " +
    	    	    "FROM billing_po " +
    	    	    "WHERE invoice_date BETWEEN :startDate AND :endDate " +
    	    	    "AND payment_date IS NULL",
    	    	    nativeQuery = true)
    	    	Long countPaymentPendingByDateRange(@Param("startDate") LocalDate startDate,
    	    	                                     @Param("endDate") LocalDate endDate);
    	    	
    	    	
    	    	@Query(value =
    	        	    "SELECT COALESCE(COUNT(DISTINCT po.po_number), 0) " +
    	        	    "FROM purchase_order po " +
    	        	    "WHERE po.po_date BETWEEN :startDate AND :endDate " +
    	        	    "AND po.po_number NOT IN ( " +
    	        	    "    SELECT gp.po_number FROM generate_po gp WHERE gp.po_number IS NOT NULL " +
    	        	    "UNION SELECT p.po_number from purchase_order p where p.po_type='AMC' OR po.po_type='Project' and p.po_move_to is not null "+
    	        	    ")",
    	        	    nativeQuery = true)
    	        	Long countPendingUploadByDateRange(@Param("startDate") LocalDate startDate,
    	        	                                   @Param("endDate") LocalDate endDate);

    	        	/**
    	        	 * 2️⃣ Pending Delivery (EDD done, ADD not done)
    	        	 */
    	    	@Query(value = """
    	    		    SELECT COALESCE(COUNT(DISTINCT gp.po_number), 0)
    	    		    FROM generate_po_product gpp
    	    		    JOIN generate_po gp ON gp.vendor_po_number = gpp.vendor_po_number
    	    		    WHERE gp.vendor_po_date BETWEEN :startDate AND :endDate
    	    		    AND gpp.edd_date IS NOT NULL
    	    		    AND gpp.add_date IS NULL
    	    		""", nativeQuery = true)
    	    		Long countPendingDeliveryByDateRange(
    	    		        @Param("startDate") LocalDate startDate,
    	    		        @Param("endDate") LocalDate endDate
    	    		);


    	        	/**
    	        	 * 3️⃣ Delivery Pending (DC not created)
    	        	 */
    	        	@Query(value =
    	        	    "SELECT COALESCE(COUNT(DISTINCT gp.po_number), 0) " +
    	        	    "FROM vendor_po_invoice gp " +
    	        	    "LEFT JOIN delivery_challan dc ON dc.po_number = gp.po_number " +
    	        	    "WHERE gp.invoice_date BETWEEN :startDate AND :endDate " +
    	        	    "AND dc.po_number IS NULL",
    	        	    nativeQuery = true)
    	        	Long countDeliveryPendingByDateRange(@Param("startDate") LocalDate startDate,
    	        	                                     @Param("endDate") LocalDate endDate);
    	        	
    	        	
    	        	@Query(value = """
    	        		    SELECT COALESCE(COUNT(DISTINCT dc.po_number), 0)
    	        		    FROM delivery_challan dc
    	        		    WHERE dc.challan_date BETWEEN :startDate AND :endDate
    	        		    AND dc.po_number IS NOT NULL
    	        		    AND NOT EXISTS (
    	        		        SELECT 1
    	        		        FROM item_location il
    	        		        WHERE il.po_number = dc.po_number
    	        		    )
    	        		""", nativeQuery = true)
    	        		Long countChallanPoNotInItemLocationByDateRange(
    	        		        @Param("startDate") LocalDate startDate,
    	        		        @Param("endDate") LocalDate endDate
    	        		);

    	        	
    	        	///>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>.monika3>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>.
    	    		///// ============== EXCEPTION DELAYS - VENDOR PO GENERATION ==============

    	        	@Query(value = """
    	        		    SELECT COALESCE(COUNT(DISTINCT po.po_number), 0)
    	        		    FROM purchase_order po
    	        		    JOIN generate_po gp ON gp.po_number = po.po_number
    	        		    WHERE po.po_date BETWEEN :startDate AND :endDate
    	        		      AND gp.vendor_po_date IS NOT NULL
    	        		      AND (
    	        		            po.po_type IN ('Product','Project')
    	        		            OR (po.po_type = 'AMC' AND po.po_move_to IS NULL)
    	        		          )
    	        		      AND (gp.vendor_po_date - po.po_date) >= 3
    	        		      AND (gp.vendor_po_date - po.po_date) < 5
    	        		""", nativeQuery = true)
    	        		Long countVendorPoDelay3To5Days(
    	        		        @Param("startDate") LocalDate startDate,
    	        		        @Param("endDate") LocalDate endDate
    	        		);


    	        	@Query(value = """
    	        		    SELECT COALESCE(COUNT(DISTINCT po.po_number), 0)
    	        		    FROM purchase_order po
    	        		    JOIN generate_po gp ON gp.po_number = po.po_number
    	        		    WHERE po.po_date BETWEEN :startDate AND :endDate
    	        		      AND gp.vendor_po_date IS NOT NULL
    	        		      AND (
    	        		            po.po_type IN ('Product','Project')
    	        		            OR (po.po_type = 'AMC' AND po.po_move_to IS NULL)
    	        		          )
    	        		      AND (gp.vendor_po_date - po.po_date) >= 5
    	        		      AND (gp.vendor_po_date - po.po_date) < 7
    	        		""", nativeQuery = true)
    	        		Long countVendorPoDelay5To7Days(
    	        		        @Param("startDate") LocalDate startDate,
    	        		        @Param("endDate") LocalDate endDate
    	        		);


    	        	@Query(value = """
    	        		    SELECT COALESCE(COUNT(DISTINCT po.po_number), 0)
    	        		    FROM purchase_order po
    	        		    JOIN generate_po gp ON gp.po_number = po.po_number
    	        		    WHERE po.po_date BETWEEN :startDate AND :endDate
    	        		      AND gp.vendor_po_date IS NOT NULL
    	        		      AND (
    	        		            po.po_type IN ('Product','Project')
    	        		            OR (po.po_type = 'AMC' AND po.po_move_to IS NULL)
    	        		          )
    	        		      AND (gp.vendor_po_date - po.po_date) >= 7
    	        		""", nativeQuery = true)
    	        		Long countVendorPoDelayMoreThan7Days(
    	        		        @Param("startDate") LocalDate startDate,
    	        		        @Param("endDate") LocalDate endDate
    	        		);




    	    // ============== EXCEPTION DELAYS - SUPPLY ==============

    	        	@Query(value = """
    	        		    SELECT COALESCE(COUNT(DISTINCT po.po_number), 0)
    	        		    FROM purchase_order po
    	        		    JOIN delivery_challan dc
    	        		         ON dc.po_number = po.po_number
    	        		    WHERE po.end_date IS NOT NULL
    	        		      AND dc.challan_date IS NOT NULL
    	        		      AND po.po_date BETWEEN :startDate AND :endDate
    	        		      AND (dc.challan_date - po.end_date) >= 5
    	        		      AND (dc.challan_date - po.end_date) < 10
    	        		""", nativeQuery = true)
    	        		Long countSupplyDelay5To10Days(
    	        		        @Param("startDate") LocalDate startDate,
    	        		        @Param("endDate") LocalDate endDate
    	        		);


    	        	@Query(value = """
    	        		    SELECT COALESCE(COUNT(DISTINCT po.po_number), 0)
    	        		    FROM purchase_order po
    	        		    JOIN delivery_challan dc
    	        		         ON dc.po_number = po.po_number
    	        		    WHERE po.end_date IS NOT NULL
    	        		      AND dc.challan_date IS NOT NULL
    	        		      AND po.po_date BETWEEN :startDate AND :endDate
    	        		      AND (dc.challan_date - po.end_date) >= 10
    	        		      AND (dc.challan_date - po.end_date) < 15
    	        		""", nativeQuery = true)
    	        		Long countSupplyDelay10To15Days(
    	        		        @Param("startDate") LocalDate startDate,
    	        		        @Param("endDate") LocalDate endDate
    	        		);


    	        	@Query(value = """
    	        		    SELECT COALESCE(COUNT(DISTINCT po.po_number), 0)
    	        		    FROM purchase_order po
    	        		    JOIN delivery_challan dc
    	        		         ON dc.po_number = po.po_number
    	        		    WHERE po.end_date IS NOT NULL
    	        		      AND dc.challan_date IS NOT NULL
    	        		      AND po.po_date BETWEEN :startDate AND :endDate
    	        		      AND (dc.challan_date - po.end_date) >= 15
    	        		""", nativeQuery = true)
    	        		Long countSupplyDelayMoreThan15Days(
    	        		        @Param("startDate") LocalDate startDate,
    	        		        @Param("endDate") LocalDate endDate
    	        		);


    	    // ============== EXCEPTION DELAYS - PAYMENTS ==============

    	    @Query(value = """
    	    	    SELECT COALESCE(COUNT(DISTINCT bp.po_number), 0)
    	    	    FROM billing_po bp
    	    	    JOIN accounts a
    	    	           ON a.po_number = bp.po_number
    	    	    WHERE bp.invoice_date BETWEEN :startDate AND :endDate
    	    	      AND a.receiving_date IS NOT NULL
    	    	      AND (a.receiving_date - bp.invoice_date) >= 30
    	    	      AND (a.receiving_date - bp.invoice_date) < 45
    	    	""", nativeQuery = true)
    	    	Long countPaymentDelay30To45Days(
    	    	        @Param("startDate") LocalDate startDate,
    	    	        @Param("endDate") LocalDate endDate
    	    	);



    	    @Query(value = """
    	    	    SELECT COALESCE(COUNT(DISTINCT bp.po_number), 0)
    	    	    FROM billing_po bp
    	    	    JOIN accounts a
    	    	           ON a.po_number = bp.po_number
    	    	    WHERE bp.invoice_date BETWEEN :startDate AND :endDate
    	    	      AND a.receiving_date IS NOT NULL
    	    	      AND (a.receiving_date - bp.invoice_date) >= 45
    	    	      AND (a.receiving_date - bp.invoice_date) < 60
    	    	""", nativeQuery = true)
    	    	Long countPaymentDelay45To60Days(
    	    	        @Param("startDate") LocalDate startDate,
    	    	        @Param("endDate") LocalDate endDate
    	    	);


    	    @Query(value = """
    	    	    SELECT COALESCE(COUNT(DISTINCT bp.po_number), 0)
    	    	    FROM billing_po bp
    	    	    JOIN accounts a
    	    	           ON a.po_number = bp.po_number
    	    	    WHERE bp.invoice_date BETWEEN :startDate AND :endDate
    	    	      AND a.receiving_date IS NOT NULL
    	    	      AND (a.receiving_date - bp.invoice_date) >= 60
    	    	""", nativeQuery = true)
    	    	Long countPaymentDelayMoreThan60Days(
    	    	        @Param("startDate") LocalDate startDate,
    	    	        @Param("endDate") LocalDate endDate
    	    	);



    	    // ============== EXCEPTION DELAYS - RECEIPT OF MATERIAL ==============

    	    @Query(value = """
    	    	    SELECT COALESCE(COUNT(*), 0)
    	    	    FROM generate_po_product gpp
    	    	    WHERE gpp.edd_date IS NOT NULL
    	    	      AND gpp.add_date IS NOT NULL
    	    	      AND gpp.add_date BETWEEN :startDate AND :endDate
    	    	      AND (gpp.add_date - gpp.edd_date) >= 15
    	    	      AND (gpp.add_date - gpp.edd_date) < 30
    	    	""", nativeQuery = true)
    	    	Long countReceiptDelay15To30Days(
    	    	        @Param("startDate") LocalDate startDate,
    	    	        @Param("endDate") LocalDate endDate
    	    	);


    	    @Query(value = """
    	    	    SELECT COALESCE(COUNT(*), 0)
    	    	    FROM generate_po_product gpp
    	    	    WHERE gpp.edd_date IS NOT NULL
    	    	      AND gpp.add_date IS NOT NULL
    	    	      AND gpp.add_date BETWEEN :startDate AND :endDate
    	    	      AND (gpp.add_date - gpp.edd_date) >= 30
    	    	      AND (gpp.add_date - gpp.edd_date) < 45
    	    	""", nativeQuery = true)
    	    	Long countReceiptDelay30To45Days(
    	    	        @Param("startDate") LocalDate startDate,
    	    	        @Param("endDate") LocalDate endDate
    	    	);


    	    @Query(value = """
    	    	    SELECT COALESCE(COUNT(*), 0)
    	    	    FROM generate_po_product gpp
    	    	    WHERE gpp.edd_date IS NOT NULL
    	    	      AND gpp.add_date IS NOT NULL
    	    	      AND gpp.add_date BETWEEN :startDate AND :endDate
    	    	      AND (gpp.add_date - gpp.edd_date) >= 45
    	    	""", nativeQuery = true)
    	    	Long countReceiptDelayMoreThan45Days(
    	    	        @Param("startDate") LocalDate startDate,
    	    	        @Param("endDate") LocalDate endDate
    	    	);

    	    
    	    
//    	    @Query(value = """
//    	             SELECT sum(case when a.po_number is null then 1 else 0 end ) as totalCount,
// ((COALESCE(SUM(bp.total_amt_with_tax), 0)/1)-(COALESCE(SUM(a.total_effective_payment), 0)/1))::numeric(11,2) as totalValue
//			  FROM billing_po bp left join  accounts a on a.po_number=bp.po_number and receiving_date BETWEEN :startDate AND :endDate
//			  WHERE DATE(bp.invoice_date) BETWEEN :startDate AND :endDate
//    	        """, nativeQuery = true)
//    	        List<Object[]> getPaymentSummaryByDate(
//    	                @Param("startDate") LocalDate startDate,
//    	                @Param("endDate") LocalDate endDate
//    	        );
    	        @Query(value = """
    	            select count(po_number) as totalCount,sum(balance_amt)::numeric(11,2) as totalValue from (SELECT bp.po_number,a.po_number as po_number_ac  , sum(case when a.po_number is null then 1 else 0 end ) as totalCount,
		 SUM(COALESCE(bp.total_amt_with_tax,0)) as billed_amt , SUM(COALESCE(a.total_effective_payment,0)) as receive_amt,
		 SUM(COALESCE(bp.total_amt_with_tax,0)) - SUM(COALESCE(a.total_effective_payment,0)) as balance_amt
			   FROM billing_po bp left join  accounts a on a.po_number=bp.po_number and a.voucher_no=bp.voucher_no
			  WHERE DATE(bp.invoice_date) BETWEEN :startDate AND :endDate group by  bp.po_number,a.po_number)x where 
			  balance_amt>100
    	        """, nativeQuery = true)
    	        List<Object[]> getPaymentSummaryByDate(
    	        		@Param("startDate") LocalDate startDate,
    	        		@Param("endDate") LocalDate endDate
    	        		);
    	        
//    	        select count(po_number) as totalCount,sum(balance_amt)::numeric(11,2) as totalValue from (SELECT bp.po_number,a.po_number as po_number_ac  , sum(case when a.po_number is null then 1 else 0 end ) as totalCount,
//    			 SUM(COALESCE(bp.total_amt_with_tax,0)) as billed_amt , SUM(COALESCE(a.total_effective_payment,0)) as receive_amt,
//    			 SUM(COALESCE(bp.total_amt_with_tax,0)) - SUM(COALESCE(a.total_effective_payment,0)) as balance_amt
//    				   FROM billing_po bp left join  accounts a on a.po_number=bp.po_number and a.voucher_no=bp.voucher_no
//    				  WHERE DATE(bp.invoice_date) BETWEEN '2025-04-01' AND '2026-03-31' group by  bp.po_number,a.po_number)x where 
//    				  balance_amt>100
    	        
    	        @Query(value = """
    	        	    SELECT COALESCE(COUNT(DISTINCT dc.po_number), 0)
    	        	    FROM delivery_challan dc
    	        	    WHERE dc.challan_date BETWEEN :startDate AND :endDate
    	        	    AND (CURRENT_DATE - dc.challan_date) >= :days
    	        	    AND NOT EXISTS (
    	        	        SELECT 1
    	        	        FROM billing_po bp
    	        	        WHERE bp.po_number = dc.po_number
    	        	    )
    	        	""", nativeQuery = true)
    	        	Long countBillingPendingGreaterThanDays(
    	        	        @Param("startDate") LocalDate startDate,
    	        	        @Param("endDate") LocalDate endDate,
    	        	        @Param("days") int days
    	        	);
    	        
    	        @Query(value = """
    	        	    SELECT COALESCE(COUNT(DISTINCT dc.po_number), 0)
    	        	    FROM delivery_challan dc
    	        	    WHERE dc.challan_date BETWEEN :startDate AND :endDate
    	        	    AND (CURRENT_DATE - dc.challan_date) >= :days
    	        	    AND (CURRENT_DATE - dc.challan_date) < :days2
    	        	    AND NOT EXISTS (
    	        	        SELECT 1
    	        	        FROM billing_po bp
    	        	        WHERE bp.po_number = dc.po_number
    	        	    )
    	        	""", nativeQuery = true)
    	        	Long countBillingPendingGreaterLesserThanDays(
    	        	        @Param("startDate") LocalDate startDate,
    	        	        @Param("endDate") LocalDate endDate,
    	        	        @Param("days") int days,
    	        	        @Param("days2") int days2
    	        	);
    	        
    	        @Query(value = """
    	        	    SELECT COALESCE(COUNT(DISTINCT bp.po_number), 0)
    	        	    FROM billing_po bp
    	        	    WHERE bp.invoice_date BETWEEN :startDate AND :endDate
    	        	    AND (CURRENT_DATE - bp.invoice_date) >= :days
    	        	    AND NOT EXISTS (
    	        	        SELECT 1
    	        	        FROM accounts acc
    	        	        WHERE acc.po_number = bp.po_number
    	        	    )
    	        	""", nativeQuery = true)
    	        	Long countPaymentPendingGreaterThanDays(
    	        	        @Param("startDate") LocalDate startDate,
    	        	        @Param("endDate") LocalDate endDate,
    	        	        @Param("days") int days
    	        	);
    	        
    	        @Query(value = """
    	        	    SELECT COALESCE(COUNT(DISTINCT bp.po_number), 0)
    	        	    FROM billing_po bp
    	        	    WHERE bp.invoice_date BETWEEN :startDate AND :endDate
    	        	    AND (CURRENT_DATE - bp.invoice_date) >= :days
    	        	    AND (CURRENT_DATE - bp.invoice_date) < :days2
    	        	    AND NOT EXISTS (
    	        	        SELECT 1
    	        	        FROM accounts acc
    	        	        WHERE acc.po_number = bp.po_number
    	        	    )
    	        	""", nativeQuery = true)
    	        	Long countPaymentPendingGreaterLesserThanDays(
    	        	        @Param("startDate") LocalDate startDate,
    	        	        @Param("endDate") LocalDate endDate,
    	        	        @Param("days") int days,
    	        	        @Param("days2") int days2
    	        	);

//    	        [[[[[[[[[[[[[[[[[[new code on 19 jan 2026]]]]]]]]]]]]]]]]]]
    	        
    	        @Query(value = """
    	        	    SELECT DISTINCT
    	        	        po.po_type                      AS poType,
    	        	        po.po_number                    AS poNumber,
    	        	        po.po_date                      AS poDate,
    	        	        cm.customer_name                AS customerName,

    	        	        co.office_address1              AS officeAddress1,
    	        	        co.office_address2              AS officeAddress2,
    	        	        co.office_district              AS officeDistrict,
    	        	        co.office_state                 AS officeState,
    	        	        CAST(co.office_pincode AS TEXT) AS officePincode

    	        	    FROM purchase_order po
    	        	    LEFT JOIN customer_master cm
    	        	           ON cm.customer_id = po.customer_id
    	        	    LEFT JOIN customer_office_master co
    	        	           ON co.customer_office_id = po.customer_office_id

    	        	    WHERE po.po_date BETWEEN :startDate AND :endDate
    	        	      AND po.po_number NOT IN (
    	        	            SELECT gp.po_number
    	        	            FROM generate_po gp
    	        	            WHERE gp.po_number IS NOT NULL
    	        	            UNION
    	        	            SELECT p.po_number
    	        	            FROM purchase_order p
    	        	            WHERE p.po_type = 'AMC' OR po.po_type = 'Project' AND p.po_move_to IS NOT NULL
    	        	      )

    	        	    ORDER BY po.po_date DESC
    	        	""", nativeQuery = true)
    	        	List<VendorOrdersPendingDetailsDto> findPendingUploadDetailsByDateRange(
    	        	        @Param("startDate") LocalDate startDate,
    	        	        @Param("endDate") LocalDate endDate
    	        	);



    	        @Query(value = """
    	        	    SELECT DISTINCT
    	        	        po.po_type                      AS poType,
    	        	        po.po_number                    AS poNumber,
    	        	        po.po_date                      AS poDate,
    	        	        cm.customer_name                AS customerName,

    	        	        co.office_address1              AS officeAddress1,
    	        	        co.office_address2              AS officeAddress2,
    	        	        co.office_district              AS officeDistrict,
    	        	        co.office_state                 AS officeState,
    	        	        CAST(co.office_pincode AS TEXT) AS officePincode

    	        	    FROM generate_po_product gpp
    	        	    JOIN generate_po gp
    	        	         ON gp.vendor_po_number = gpp.vendor_po_number
    	        	    JOIN purchase_order po
    	        	         ON po.po_number = gp.po_number

    	        	    LEFT JOIN customer_master cm
    	        	         ON cm.customer_id = po.customer_id
    	        	    LEFT JOIN customer_office_master co
    	        	         ON co.customer_office_id = po.customer_office_id

    	        	    WHERE gp.vendor_po_date BETWEEN :startDate AND :endDate
    	        	      AND gpp.edd_date IS NOT NULL
    	        	      AND gpp.add_date IS NULL

    	        	    ORDER BY po.po_date DESC
    	        	""", nativeQuery = true)
    	        	List<VendorOrdersPendingDetailsDto> findPendingDeliveryDetailsByDateRange(
    	        	        @Param("startDate") LocalDate startDate,
    	        	        @Param("endDate") LocalDate endDate
    	        	);


    	        @Query(value = """
    	        	    SELECT DISTINCT
    	        	        po.po_type AS poType,
    	        	        po.po_number AS poNumber,
    	        	        po.po_date AS poDate,
    	        	        cm.customer_name AS customerName,
    	        	        co.office_address1 AS officeAddress1,
    	        	        co.office_address2 AS officeAddress2,
    	        	        co.office_district AS officeDistrict,
    	        	        co.office_state AS officeState,
    	        	        CAST(co.office_pincode AS TEXT) AS officePincode
    	        	    FROM vendor_po_invoice gp
    	        	    LEFT JOIN delivery_challan dc
    	        	           ON dc.po_number = gp.po_number
    	        	    JOIN purchase_order po
    	        	         ON po.po_number = gp.po_number
    	        	    LEFT JOIN customer_master cm ON cm.customer_id = po.customer_id
    	        	    LEFT JOIN customer_office_master co  ON co.customer_office_id = po.customer_office_id
    	        	    WHERE gp.invoice_date BETWEEN :startDate AND :endDate
    	        	      AND dc.po_number IS NULL
    	        	    ORDER BY po.po_date DESC
    	        	""", nativeQuery = true)
    	        	List<VendorOrdersPendingDetailsDto> findDeliveryPendingDetailsByDateRange(
    	        	        @Param("startDate") LocalDate startDate,
    	        	        @Param("endDate") LocalDate endDate
    	        	);



    	        @Query(value = """
    	        	    SELECT DISTINCT
    	        	        po.po_type                      AS poType,
    	        	        po.po_number                    AS poNumber,
    	        	        po.po_date                      AS poDate,
    	        	        cm.customer_name                AS customerName,

    	        	        co.office_address1              AS officeAddress1,
    	        	        co.office_address2              AS officeAddress2,
    	        	        co.office_district              AS officeDistrict,
    	        	        co.office_state                 AS officeState,
    	        	        CAST(co.office_pincode AS TEXT) AS officePincode

    	        	    FROM delivery_challan dc
    	        	    JOIN purchase_order po
    	        	         ON po.po_number = dc.po_number

    	        	    LEFT JOIN customer_master cm
    	        	         ON cm.customer_id = po.customer_id
    	        	    LEFT JOIN customer_office_master co
    	        	         ON co.customer_office_id = po.customer_office_id

    	        	    WHERE dc.challan_date BETWEEN :startDate AND :endDate
    	        	      AND dc.po_number IS NOT NULL
    	        	      AND NOT EXISTS (
    	        	          SELECT 1
    	        	          FROM item_location il
    	        	          WHERE il.po_number = dc.po_number
    	        	      )

    	        	    ORDER BY po.po_date DESC
    	        	""", nativeQuery = true)
    	        	List<VendorOrdersPendingDetailsDto> findInstallationPendingDetailsByDateRange(
    	        	        @Param("startDate") LocalDate startDate,
    	        	        @Param("endDate") LocalDate endDate
    	        	);


    	        @Query("""
    	                SELECT po
    	                FROM PurchaseOrder po
    	                WHERE po.poType = 'AMC'
    	                  AND po.serviceEndDate IS NOT NULL
    	                  AND po.serviceEndDate BETWEEN :today AND :limitDate
    	            """)
    	            List<PurchaseOrder> findAmcEndingSoon(
    	                    @Param("today") LocalDate today,
    	                    @Param("limitDate") LocalDate limitDate
    	            );

    	            // 🔔 PROJECT: end_date within next 30 days AND not in item_location
    	        @Query("""
    	        	    SELECT po
    	        	    FROM PurchaseOrder po
    	        	    WHERE po.poType = 'Project'
    	        	      AND po.endDate IS NOT NULL
    	        	      AND po.endDate BETWEEN :today AND :limitDate
    	        	      AND NOT EXISTS (
    	        	          SELECT 1
    	        	          FROM ItemLocation il
    	        	          WHERE il.id.poNumber = po.poNumber
    	        	      )
    	        	""")
    	        	List<PurchaseOrder> findProjectEndingSoonWithoutInstallation(
    	        	        @Param("today") LocalDate today,
    	        	        @Param("limitDate") LocalDate limitDate
    	        	);
    	        
//[[[[[[[[[[[[[[[[[[20 jan 2026]]]]]]]]]]]]]]]]]]
    	        
    	        @Query(value = """
    	        	    SELECT
    	        	        po.po_type                         AS poType,
    	        	        po.po_number                       AS poNumber,
    	        	        po.po_date                         AS poDate,
    	        	        cm.customer_name                   AS customerName,

    	        	        co.office_address1                 AS officeAddress1,
    	        	        co.office_address2                 AS officeAddress2,
    	        	        co.office_district                 AS officeDistrict,
    	        	        co.office_state                    AS officeState,
    	        	        CAST(co.office_pincode AS TEXT)    AS officePincode

    	        	    FROM delivery_challan dc
    	        	    JOIN purchase_order po
    	        	         ON po.po_number = dc.po_number
    	        	    LEFT JOIN customer_master cm
    	        	         ON cm.customer_id = po.customer_id
    	        	    LEFT JOIN customer_office_master co
    	        	         ON co.customer_office_id = po.customer_office_id

    	        	    WHERE dc.challan_date BETWEEN :startDate AND :endDate
    	        	      AND (CURRENT_DATE - dc.challan_date) >= 3
    	        	      AND (CURRENT_DATE - dc.challan_date) < 7
    	        	      AND NOT EXISTS (
    	        	          SELECT 1
    	        	          FROM billing_po bp
    	        	          WHERE bp.po_number = dc.po_number
    	        	      )

    	        	    ORDER BY dc.challan_date ASC
    	        	""", nativeQuery = true)
    	        	List<BillingPaymentPendingDetailsDto> findBillingPendingDetails_3_7_Days(
    	        	        @Param("startDate") LocalDate startDate,
    	        	        @Param("endDate") LocalDate endDate
    	        	);


    	        
    	        @Query(value = """
    	        	    SELECT
    	        	        po.po_type                         AS poType,
    	        	        po.po_number                       AS poNumber,
    	        	        po.po_date                         AS poDate,
    	        	        cm.customer_name                   AS customerName,

    	        	        co.office_address1                 AS officeAddress1,
    	        	        co.office_address2                 AS officeAddress2,
    	        	        co.office_district                 AS officeDistrict,
    	        	        co.office_state                    AS officeState,
    	        	        CAST(co.office_pincode AS TEXT)    AS officePincode

    	        	    FROM delivery_challan dc
    	        	    JOIN purchase_order po
    	        	         ON po.po_number = dc.po_number
    	        	    LEFT JOIN customer_master cm
    	        	         ON cm.customer_id = po.customer_id
    	        	    LEFT JOIN customer_office_master co
    	        	         ON co.customer_office_id = po.customer_office_id

    	        	    WHERE dc.challan_date BETWEEN :startDate AND :endDate
    	        	      AND (CURRENT_DATE - dc.challan_date) >= 7
    	        	      AND (CURRENT_DATE - dc.challan_date) < 15
    	        	      AND NOT EXISTS (
    	        	          SELECT 1
    	        	          FROM billing_po bp
    	        	          WHERE bp.po_number = dc.po_number
    	        	      )

    	        	    ORDER BY dc.challan_date ASC
    	        	""", nativeQuery = true)
    	        	List<BillingPaymentPendingDetailsDto> findBillingPendingDetails_7_15_Days(
    	        	        @Param("startDate") LocalDate startDate,
    	        	        @Param("endDate") LocalDate endDate
    	        	);


    	        @Query(value = """
    	        	    SELECT distinct
    	        	        po.po_type                         AS poType,
    	        	        po.po_number                       AS poNumber,
    	        	        po.po_date                         AS poDate,
    	        	        cm.customer_name                   AS customerName,

    	        	        co.office_address1                 AS officeAddress1,
    	        	        co.office_address2                 AS officeAddress2,
    	        	        co.office_district                 AS officeDistrict,
    	        	        co.office_state                    AS officeState,
    	        	        CAST(co.office_pincode AS TEXT)    AS officePincode
							

    	        	    FROM delivery_challan dc
    	        	    JOIN purchase_order po
    	        	         ON po.po_number = dc.po_number
    	        	    LEFT JOIN customer_master cm
    	        	         ON cm.customer_id = po.customer_id
    	        	    LEFT JOIN customer_office_master co
    	        	         ON co.customer_office_id = po.customer_office_id

    	        	    WHERE dc.challan_date BETWEEN '2025-04-01' AND '2026-03-31'
    	        	      AND (CURRENT_DATE - dc.challan_date) >= 15
    	        	      AND NOT EXISTS (
    	        	          SELECT 1
    	        	          FROM billing_po bp
    	        	          WHERE bp.po_number = dc.po_number
    	        	      )

    	        	   
    	        	""", nativeQuery = true)
    	        	List<BillingPaymentPendingDetailsDto> findBillingPendingDetails_GT_15_Days(
    	        	        @Param("startDate") LocalDate startDate,
    	        	        @Param("endDate") LocalDate endDate
    	        	);

    	        
    	        @Query(value = """
    	        	    SELECT
    	        	        po.po_type                         AS poType,
    	        	        po.po_number                       AS poNumber,
    	        	        po.po_date                         AS poDate,
    	        	        cm.customer_name                   AS customerName,

    	        	        co.office_address1                 AS officeAddress1,
    	        	        co.office_address2                 AS officeAddress2,
    	        	        co.office_district                 AS officeDistrict,
    	        	        co.office_state                    AS officeState,
    	        	        CAST(co.office_pincode AS TEXT)    AS officePincode

    	        	    FROM billing_po bp
    	        	    JOIN purchase_order po
    	        	         ON po.po_number = bp.po_number
    	        	    LEFT JOIN customer_master cm
    	        	         ON cm.customer_id = po.customer_id
    	        	    LEFT JOIN customer_office_master co
    	        	         ON co.customer_office_id = po.customer_office_id

    	        	    WHERE bp.invoice_date BETWEEN :startDate AND :endDate
    	        	      AND (CURRENT_DATE - bp.invoice_date) >= 30
    	        	      AND (CURRENT_DATE - bp.invoice_date) < 45
    	        	      AND NOT EXISTS (
    	        	          SELECT 1
    	        	          FROM accounts acc
    	        	          WHERE acc.po_number = bp.po_number
    	        	      )

    	        	    ORDER BY bp.invoice_date ASC
    	        	""", nativeQuery = true)
    	        	List<BillingPaymentPendingDetailsDto> findPaymentPendingDetails_30_45_Days(
    	        	        @Param("startDate") LocalDate startDate,
    	        	        @Param("endDate") LocalDate endDate
    	        	);


    	        
    	        @Query(value = """
    	        	    SELECT
    	        	        po.po_type                         AS poType,
    	        	        po.po_number                       AS poNumber,
    	        	        po.po_date                         AS poDate,
    	        	        cm.customer_name                   AS customerName,

    	        	        co.office_address1                 AS officeAddress1,
    	        	        co.office_address2                 AS officeAddress2,
    	        	        co.office_district                 AS officeDistrict,
    	        	        co.office_state                    AS officeState,
    	        	        CAST(co.office_pincode AS TEXT)    AS officePincode

    	        	    FROM billing_po bp
    	        	    JOIN purchase_order po
    	        	         ON po.po_number = bp.po_number
    	        	    LEFT JOIN customer_master cm
    	        	         ON cm.customer_id = po.customer_id
    	        	    LEFT JOIN customer_office_master co
    	        	         ON co.customer_office_id = po.customer_office_id

    	        	    WHERE bp.invoice_date BETWEEN :startDate AND :endDate
    	        	      AND (CURRENT_DATE - bp.invoice_date) >= 45
    	        	      AND (CURRENT_DATE - bp.invoice_date) < 90
    	        	      AND NOT EXISTS (
    	        	          SELECT 1
    	        	          FROM accounts acc
    	        	          WHERE acc.po_number = bp.po_number
    	        	      )

    	        	    ORDER BY bp.invoice_date ASC
    	        	""", nativeQuery = true)
    	        	List<BillingPaymentPendingDetailsDto> findPaymentPendingDetails_45_90_Days(
    	        	        @Param("startDate") LocalDate startDate,
    	        	        @Param("endDate") LocalDate endDate
    	        	);

    	        @Query(value = """
    	        	    SELECT DISTINCT ON (bp.po_number)
    	        	        po.po_type                         AS poType,
    	        	        po.po_number                       AS poNumber,
    	        	        po.po_date                         AS poDate,
    	        	        cm.customer_name                   AS customerName,

    	        	        co.office_address1                 AS officeAddress1,
    	        	        co.office_address2                 AS officeAddress2,
    	        	        co.office_district                 AS officeDistrict,
    	        	        co.office_state                    AS officeState,
    	        	        CAST(co.office_pincode AS TEXT)    AS officePincode

    	        	    FROM billing_po bp
    	        	    JOIN purchase_order po
    	        	         ON po.po_number = bp.po_number
    	        	    LEFT JOIN customer_master cm
    	        	         ON cm.customer_id = po.customer_id
    	        	    LEFT JOIN customer_office_master co
    	        	         ON co.customer_office_id = po.customer_office_id

    	        	    WHERE bp.invoice_date BETWEEN :startDate AND :endDate
    	        	      AND (CURRENT_DATE - bp.invoice_date) >= 90
    	        	      AND NOT EXISTS (
    	        	          SELECT 1
    	        	          FROM accounts acc
    	        	          WHERE acc.po_number = bp.po_number
    	        	      )

    	        	    ORDER BY bp.po_number, bp.invoice_date ASC
    	        	""", nativeQuery = true)
    	        	List<BillingPaymentPendingDetailsDto> findPaymentPendingDetails_GT_90_Days(
    	        	        @Param("startDate") LocalDate startDate,
    	        	        @Param("endDate") LocalDate endDate
    	        	);


    	        @Query(value = """
    	        	    SELECT DISTINCT ON (po.po_number)
    	        	        po.po_type                       AS poType,
    	        	        po.po_number                     AS poNumber,
    	        	        po.po_date                       AS poDate,          -- ✅ PO Date
    	        	        gp.vendor_po_date                AS vendorPoDate,    -- ✅ Vendor PO Date
    	        	        (gp.vendor_po_date - po.po_date) AS delayDays,       -- ✅ difference

    	        	        cm.customer_name                 AS customerName,

    	        	        co.office_address1               AS officeAddress1,
    	        	        co.office_address2               AS officeAddress2,
    	        	        co.office_district               AS officeDistrict,
    	        	        co.office_state                  AS officeState,
    	        	        CAST(co.office_pincode AS TEXT)  AS officePincode

    	        	    FROM purchase_order po
    	        	    JOIN generate_po gp
    	        	           ON gp.po_number = po.po_number
    	        	    LEFT JOIN customer_master cm
    	        	           ON cm.customer_id = po.customer_id
    	        	    LEFT JOIN customer_office_master co
    	        	           ON co.customer_office_id = po.customer_office_id

    	        	    WHERE po.po_date BETWEEN :startDate AND :endDate
    	        	      AND gp.vendor_po_date IS NOT NULL
    	        	      AND (
    	        	            po.po_type IN ('Product','Project')
    	        	            OR (po.po_type = 'AMC' AND po.po_move_to IS NULL)
    	        	          )
    	        	      AND (gp.vendor_po_date - po.po_date) >= 3
    	        	      AND (gp.vendor_po_date - po.po_date) < 5

    	        	    ORDER BY po.po_number, po.po_date ASC
    	        	""", nativeQuery = true)
    	        	List<VendorOrderPendingDetailsDto> findVendorPoDelayDetails_3_5_Days(
    	        	        @Param("startDate") LocalDate startDate,
    	        	        @Param("endDate") LocalDate endDate
    	        	);

    	        
    	        @Query(value = """
    	        	    SELECT DISTINCT ON (po.po_number)
    	        	        po.po_type                       AS poType,
    	        	        po.po_number                     AS poNumber,
    	        	        po.po_date                       AS poDate,          -- ✅ PO Date
    	        	        gp.vendor_po_date                AS vendorPoDate,    -- ✅ Vendor PO Date
    	        	        (gp.vendor_po_date - po.po_date) AS delayDays,       -- ✅ difference

    	        	        cm.customer_name                 AS customerName,

    	        	        co.office_address1               AS officeAddress1,
    	        	        co.office_address2               AS officeAddress2,
    	        	        co.office_district               AS officeDistrict,
    	        	        co.office_state                  AS officeState,
    	        	        CAST(co.office_pincode AS TEXT)  AS officePincode

    	        	    FROM purchase_order po
    	        	    JOIN generate_po gp
    	        	           ON gp.po_number = po.po_number
    	        	    LEFT JOIN customer_master cm
    	        	           ON cm.customer_id = po.customer_id
    	        	    LEFT JOIN customer_office_master co
    	        	           ON co.customer_office_id = po.customer_office_id

    	        	    WHERE po.po_date BETWEEN :startDate AND :endDate
    	        	      AND gp.vendor_po_date IS NOT NULL
    	        	      AND (
    	        	            po.po_type IN ('Product','Project')
    	        	            OR (po.po_type = 'AMC' AND po.po_move_to IS NULL)
    	        	          )
    	        	      AND (gp.vendor_po_date - po.po_date) >= 5
    	        	      AND (gp.vendor_po_date - po.po_date) < 7

    	        	    ORDER BY po.po_number, po.po_date ASC
    	        	""", nativeQuery = true)
    	        	List<VendorOrderPendingDetailsDto> findVendorPoDelayDetails_5_7_Days(
    	        	        @Param("startDate") LocalDate startDate,
    	        	        @Param("endDate") LocalDate endDate
    	        	);
    	        
    	        @Query(value = """
    	        	   SELECT DISTINCT ON (po.po_number)
    	        	        po.po_type                       AS poType,
    	        	        po.po_number                     AS poNumber,
    	        	        po.po_date                       AS poDate,          -- ✅ PO Date
    	        	        gp.vendor_po_date                AS vendorPoDate,    -- ✅ Vendor PO Date
    	        	        (gp.vendor_po_date - po.po_date) AS delayDays,       -- ✅ difference

    	        	        cm.customer_name                 AS customerName,

    	        	        co.office_address1               AS officeAddress1,
    	        	        co.office_address2               AS officeAddress2,
    	        	        co.office_district               AS officeDistrict,
    	        	        co.office_state                  AS officeState,
    	        	        CAST(co.office_pincode AS TEXT)  AS officePincode

    	        	    FROM purchase_order po
    	        	    JOIN generate_po gp
    	        	           ON gp.po_number = po.po_number
    	        	    LEFT JOIN customer_master cm
    	        	           ON cm.customer_id = po.customer_id
    	        	    LEFT JOIN customer_office_master co
    	        	           ON co.customer_office_id = po.customer_office_id

    	        	    WHERE po.po_date BETWEEN :startDate AND :endDate
    	        	      AND gp.vendor_po_date IS NOT NULL
    	        	      AND (
    	        	            po.po_type IN ('Product','Project')
    	        	            OR (po.po_type = 'AMC' AND po.po_move_to IS NULL)
    	        	          )
    	        	      AND (gp.vendor_po_date - po.po_date) >= 7	

    	        	    ORDER BY po.po_number, po.po_date ASC
    	        	""", nativeQuery = true)
    	        	List<VendorOrderPendingDetailsDto> findVendorPoDelayDetails_MoreThan7Days(
    	        	        @Param("startDate") LocalDate startDate,
    	        	        @Param("endDate") LocalDate endDate
    	        	);

    	        
    	        @Query(value = """
    	        	    SELECT DISTINCT ON (po.po_number)
    	        	        po.po_type                         AS poType,
    	        	        po.po_number                       AS poNumber,

    	        	        po.end_date                        AS endDate,
    	        	        dc.challan_date                    AS challanDate,
    	        	        (dc.challan_date - po.end_date)    AS delayDays,

    	        	        cm.customer_name                   AS customerName,

    	        	        co.office_address1                 AS officeAddress1,
    	        	        co.office_address2                 AS officeAddress2,
    	        	        co.office_district                 AS officeDistrict,
    	        	        co.office_state                    AS officeState,
    	        	        CAST(co.office_pincode AS TEXT)    AS officePincode

    	        	    FROM purchase_order po
    	        	    JOIN delivery_challan dc
    	        	         ON dc.po_number = po.po_number

    	        	    LEFT JOIN customer_master cm
    	        	         ON cm.customer_id = po.customer_id
    	        	    LEFT JOIN customer_office_master co
    	        	         ON co.customer_office_id = po.customer_office_id

    	        	    WHERE po.po_date BETWEEN :startDate AND :endDate
    	        	      AND po.end_date IS NOT NULL
    	        	      AND dc.challan_date IS NOT NULL
    	        	      AND (dc.challan_date - po.end_date) >= 5
    	        	      AND (dc.challan_date - po.end_date) < 10

    	        	    ORDER BY po.po_number, dc.challan_date DESC
    	        	""", nativeQuery = true)
    	        	List<SupplyDelayDetailsDto> findSupplyDelayDetails_5_10_Days(
    	        	        @Param("startDate") LocalDate startDate,
    	        	        @Param("endDate") LocalDate endDate
    	        	);


    	        @Query(value = """
    	        	    SELECT DISTINCT ON (po.po_number)
    	        	        po.po_type                         AS poType,
    	        	        po.po_number                       AS poNumber,

    	        	        po.end_date                        AS endDate,
    	        	        dc.challan_date                    AS challanDate,
    	        	        (dc.challan_date - po.end_date)    AS delayDays,

    	        	        cm.customer_name                   AS customerName,

    	        	        co.office_address1                 AS officeAddress1,
    	        	        co.office_address2                 AS officeAddress2,
    	        	        co.office_district                 AS officeDistrict,
    	        	        co.office_state                    AS officeState,
    	        	        CAST(co.office_pincode AS TEXT)    AS officePincode

    	        	    FROM purchase_order po
    	        	    JOIN delivery_challan dc
    	        	         ON dc.po_number = po.po_number

    	        	    LEFT JOIN customer_master cm
    	        	         ON cm.customer_id = po.customer_id
    	        	    LEFT JOIN customer_office_master co
    	        	         ON co.customer_office_id = po.customer_office_id

    	        	    WHERE po.po_date BETWEEN :startDate AND :endDate
    	        	      AND po.end_date IS NOT NULL
    	        	      AND dc.challan_date IS NOT NULL
    	        	      AND (dc.challan_date - po.end_date) >= 10
    	        	      AND (dc.challan_date - po.end_date) < 15

    	        	    ORDER BY po.po_number, dc.challan_date DESC
    	        	""", nativeQuery = true)
    	        	List<SupplyDelayDetailsDto> findSupplyDelayDetails_10_15_Days(
    	        	        @Param("startDate") LocalDate startDate,
    	        	        @Param("endDate") LocalDate endDate
    	        	);


    	        
    	        @Query(value = """
    	        	    SELECT DISTINCT ON (po.po_number)
    	        	        po.po_type                         AS poType,
    	        	        po.po_number                       AS poNumber,

    	        	        po.end_date                        AS endDate,
    	        	        dc.challan_date                    AS challanDate,
    	        	        (dc.challan_date - po.end_date)    AS delayDays,

    	        	        cm.customer_name                   AS customerName,

    	        	        co.office_address1                 AS officeAddress1,
    	        	        co.office_address2                 AS officeAddress2,
    	        	        co.office_district                 AS officeDistrict,
    	        	        co.office_state                    AS officeState,
    	        	        CAST(co.office_pincode AS TEXT)    AS officePincode

    	        	    FROM purchase_order po
    	        	    JOIN delivery_challan dc
    	        	         ON dc.po_number = po.po_number

    	        	    LEFT JOIN customer_master cm
    	        	         ON cm.customer_id = po.customer_id
    	        	    LEFT JOIN customer_office_master co
    	        	         ON co.customer_office_id = po.customer_office_id

    	        	    WHERE po.po_date BETWEEN :startDate AND :endDate
    	        	      AND po.end_date IS NOT NULL
    	        	      AND dc.challan_date IS NOT NULL
    	        	      AND (dc.challan_date - po.end_date) >= 15

    	        	    ORDER BY po.po_number, dc.challan_date DESC
    	        	""", nativeQuery = true)
    	        	List<SupplyDelayDetailsDto> findSupplyDelayDetails_GT_15_Days(
    	        	        @Param("startDate") LocalDate startDate,
    	        	        @Param("endDate") LocalDate endDate
    	        	);


    	        @Query(value = """
    	        	    SELECT DISTINCT ON (bp.po_number)
    	        	        po.po_type                          AS poType,
    	        	        po.po_number                        AS poNumber,
    	        	        bp.invoice_date                     AS invoiceDate,
    	        	        a.receiving_date                    AS receivingDate,
    	        	        (a.receiving_date - bp.invoice_date) AS delayDays,
    	        	        cm.customer_name                    AS customerName,

    	        	        co.office_address1                  AS officeAddress1,
    	        	        co.office_address2                  AS officeAddress2,
    	        	        co.office_district                  AS officeDistrict,
    	        	        co.office_state                     AS officeState,
    	        	        CAST(co.office_pincode AS TEXT)     AS officePincode

    	        	    FROM billing_po bp
    	        	    JOIN purchase_order po
    	        	         ON po.po_number = bp.po_number
    	        	    JOIN accounts a
    	        	         ON a.po_number = bp.po_number

    	        	    LEFT JOIN customer_master cm
    	        	         ON cm.customer_id = po.customer_id
    	        	    LEFT JOIN customer_office_master co
    	        	         ON co.customer_office_id = po.customer_office_id

    	        	    WHERE bp.invoice_date BETWEEN :startDate AND :endDate
    	        	      AND a.receiving_date IS NOT NULL
    	        	      AND (a.receiving_date - bp.invoice_date) >= 30
    	        	      AND (a.receiving_date - bp.invoice_date) < 45

    	        	    ORDER BY bp.po_number, bp.invoice_date ASC
    	        	""", nativeQuery = true)
    	        	List<PaymentDelayDetailsDto> findPaymentDelayDetails_30_45_Days(
    	        	        @Param("startDate") LocalDate startDate,
    	        	        @Param("endDate") LocalDate endDate
    	        	);
    	        
    	        @Query(value = """
    	        	    SELECT DISTINCT ON (bp.po_number)
    	        	        po.po_type                          AS poType,
    	        	        po.po_number                        AS poNumber,
    	        	        bp.invoice_date                     AS invoiceDate,
    	        	        a.receiving_date                    AS receivingDate,
    	        	        (a.receiving_date - bp.invoice_date) AS delayDays,
    	        	        cm.customer_name                    AS customerName,

    	        	        co.office_address1                  AS officeAddress1,
    	        	        co.office_address2                  AS officeAddress2,
    	        	        co.office_district                  AS officeDistrict,
    	        	        co.office_state                     AS officeState,
    	        	        CAST(co.office_pincode AS TEXT)     AS officePincode

    	        	    FROM billing_po bp
    	        	    JOIN purchase_order po
    	        	         ON po.po_number = bp.po_number
    	        	    JOIN accounts a
    	        	         ON a.po_number = bp.po_number

    	        	    LEFT JOIN customer_master cm
    	        	         ON cm.customer_id = po.customer_id
    	        	    LEFT JOIN customer_office_master co
    	        	         ON co.customer_office_id = po.customer_office_id

    	        	    WHERE bp.invoice_date BETWEEN :startDate AND :endDate
    	        	      AND a.receiving_date IS NOT NULL
    	        	      AND (a.receiving_date - bp.invoice_date) >= 45
    	        	      AND (a.receiving_date - bp.invoice_date) < 60

    	        	    ORDER BY bp.po_number, bp.invoice_date ASC
    	        	""", nativeQuery = true)
    	        	List<PaymentDelayDetailsDto> findPaymentDelayDetails_45_60_Days(
    	        	        @Param("startDate") LocalDate startDate,
    	        	        @Param("endDate") LocalDate endDate
    	        	);


    	        
    	        @Query(value = """
    	        	  SELECT DISTINCT ON (bp.po_number)
    	        	        po.po_type                          AS poType,
    	        	        po.po_number                        AS poNumber,
    	        	        bp.invoice_date                     AS invoiceDate,
    	        	        a.receiving_date                    AS receivingDate,
    	        	        (a.receiving_date - bp.invoice_date) AS delayDays,
    	        	        cm.customer_name                    AS customerName,

    	        	        co.office_address1                  AS officeAddress1,
    	        	        co.office_address2                  AS officeAddress2,
    	        	        co.office_district                  AS officeDistrict,
    	        	        co.office_state                     AS officeState,
    	        	        CAST(co.office_pincode AS TEXT)     AS officePincode

    	        	    FROM billing_po bp
    	        	    JOIN purchase_order po
    	        	         ON po.po_number = bp.po_number
    	        	    JOIN accounts a
    	        	         ON a.po_number = bp.po_number

    	        	    LEFT JOIN customer_master cm
    	        	         ON cm.customer_id = po.customer_id
    	        	    LEFT JOIN customer_office_master co
    	        	         ON co.customer_office_id = po.customer_office_id

    	        	    WHERE bp.invoice_date BETWEEN :startDate AND :endDate
    	        	      AND a.receiving_date IS NOT NULL
    	        	      AND (a.receiving_date - bp.invoice_date) >= 60

    	        	    ORDER BY bp.po_number, bp.invoice_date ASC
    	        	""", nativeQuery = true)
    	        	List<PaymentDelayDetailsDto> findPaymentDelayDetails_GT_60_Days(
    	        	        @Param("startDate") LocalDate startDate,
    	        	        @Param("endDate") LocalDate endDate
    	        	);

    	        
    	        @Query(value = """
    	        	    SELECT
    	        	        po.po_type                         AS poType,
    	        	        po.po_number                       AS poNumber,
    	        	        po.po_date                         AS poDate,

    	        	        gp.vendor_po_number                AS vendorPoNumber,

    	        	        gpp.item_id                        AS itemId,
    	        	        gpp.description                    AS description,
    	        	        gpp.qty                            AS qty,

    	        	        gpp.edd_date                       AS eddDate,
    	        	        gpp.add_date                       AS addDate,
    	        	        (gpp.add_date - gpp.edd_date)      AS delayDays,

    	        	        cm.customer_name                   AS customerName,

    	        	        co.office_address1                 AS officeAddress1,
    	        	        co.office_address2                 AS officeAddress2,
    	        	        co.office_district                 AS officeDistrict,
    	        	        co.office_state                    AS officeState,
    	        	        CAST(co.office_pincode AS TEXT)    AS officePincode

    	        	    FROM generate_po_product gpp
    	        	    JOIN generate_po gp
    	        	         ON gp.vendor_po_number = gpp.vendor_po_number
    	        	    JOIN purchase_order po
    	        	         ON po.po_number = gp.po_number

    	        	    LEFT JOIN customer_master cm
    	        	         ON cm.customer_id = po.customer_id
    	        	    LEFT JOIN customer_office_master co
    	        	         ON co.customer_office_id = po.customer_office_id

    	        	    WHERE gpp.edd_date IS NOT NULL
    	        	      AND gpp.add_date IS NOT NULL
    	        	      AND gpp.add_date BETWEEN :startDate AND :endDate
    	        	      AND (gpp.add_date - gpp.edd_date) >= 15
    	        	      AND (gpp.add_date - gpp.edd_date) < 30

    	        	    ORDER BY gpp.add_date ASC
    	        	""", nativeQuery = true)
    	        	List<ReceiptDelayDetailsDto> findReceiptDelayDetails_15_30_Days(
    	        	        @Param("startDate") LocalDate startDate,
    	        	        @Param("endDate") LocalDate endDate
    	        	);


    	        
    	        @Query(value = """
    	        	    SELECT
    	        	        po.po_type                         AS poType,
    	        	        po.po_number                       AS poNumber,
    	        	        po.po_date                         AS poDate,

    	        	        gp.vendor_po_number                AS vendorPoNumber,

    	        	        gpp.item_id                        AS itemId,
    	        	        gpp.description                    AS description,
    	        	        gpp.qty                            AS qty,

    	        	        gpp.edd_date                       AS eddDate,
    	        	        gpp.add_date                       AS addDate,
    	        	        (gpp.add_date - gpp.edd_date)      AS delayDays,

    	        	        cm.customer_name                   AS customerName,

    	        	        co.office_address1                 AS officeAddress1,
    	        	        co.office_address2                 AS officeAddress2,
    	        	        co.office_district                 AS officeDistrict,
    	        	        co.office_state                    AS officeState,
    	        	        CAST(co.office_pincode AS TEXT)    AS officePincode

    	        	    FROM generate_po_product gpp
    	        	    JOIN generate_po gp
    	        	         ON gp.vendor_po_number = gpp.vendor_po_number
    	        	    JOIN purchase_order po
    	        	         ON po.po_number = gp.po_number

    	        	    LEFT JOIN customer_master cm
    	        	         ON cm.customer_id = po.customer_id
    	        	    LEFT JOIN customer_office_master co
    	        	         ON co.customer_office_id = po.customer_office_id

    	        	    WHERE gpp.edd_date IS NOT NULL
    	        	      AND gpp.add_date IS NOT NULL
    	        	      AND gpp.add_date BETWEEN :startDate AND :endDate
    	        	      AND (gpp.add_date - gpp.edd_date) >= 30
    	        	      AND (gpp.add_date - gpp.edd_date) < 45

    	        	    ORDER BY gpp.add_date ASC
    	        	""", nativeQuery = true)
    	        	List<ReceiptDelayDetailsDto> findReceiptDelayDetails_30_45_Days(
    	        	        @Param("startDate") LocalDate startDate,
    	        	        @Param("endDate") LocalDate endDate
    	        	);
    	        
    	        @Query(value = """
    	        	    SELECT
    	        	        po.po_type                         AS poType,
    	        	        po.po_number                       AS poNumber,
    	        	        po.po_date                         AS poDate,

    	        	        gp.vendor_po_number                AS vendorPoNumber,

    	        	        gpp.item_id                        AS itemId,
    	        	        gpp.description                    AS description,
    	        	        gpp.qty                            AS qty,

    	        	        gpp.edd_date                       AS eddDate,
    	        	        gpp.add_date                       AS addDate,
    	        	        (gpp.add_date - gpp.edd_date)      AS delayDays,

    	        	        cm.customer_name                   AS customerName,

    	        	        co.office_address1                 AS officeAddress1,
    	        	        co.office_address2                 AS officeAddress2,
    	        	        co.office_district                 AS officeDistrict,
    	        	        co.office_state                    AS officeState,
    	        	        CAST(co.office_pincode AS TEXT)    AS officePincode

    	        	    FROM generate_po_product gpp
    	        	    JOIN generate_po gp
    	        	         ON gp.vendor_po_number = gpp.vendor_po_number
    	        	    JOIN purchase_order po
    	        	         ON po.po_number = gp.po_number

    	        	    LEFT JOIN customer_master cm
    	        	         ON cm.customer_id = po.customer_id
    	        	    LEFT JOIN customer_office_master co
    	        	         ON co.customer_office_id = po.customer_office_id

    	        	    WHERE gpp.edd_date IS NOT NULL
    	        	      AND gpp.add_date IS NOT NULL
    	        	      AND gpp.add_date BETWEEN :startDate AND :endDate
    	        	      AND (gpp.add_date - gpp.edd_date) >= 45

    	        	    ORDER BY gpp.add_date ASC
    	        	""", nativeQuery = true)
    	        	List<ReceiptDelayDetailsDto> findReceiptDelayDetails_GT_45_Days(
    	        	        @Param("startDate") LocalDate startDate,
    	        	        @Param("endDate") LocalDate endDate
    	        	);


//    	        [[[[[[[[[[[[[[[new code on 30 jan 2026]]]]]]]]]]]]]]]
    	        
    	        @Query(value = """
    	        	    SELECT
    	        	        po.po_type                      AS poType,
    	        	        po.po_number                    AS poNumber,
    	        	        COALESCE(po.tot_amt_with_tax,0)::numeric(10,2) 			AS amount,
    	        	        cm.customer_name                AS customerName,

    	        	        co.office_address1              AS officeAddress1,
    	        	        co.office_address2              AS officeAddress2,
    	        	        co.office_district              AS officeDistrict,
    	        	        co.office_state                 AS officeState,
    	        	        CAST(co.office_pincode AS TEXT) AS officePincode,

    	        	        po.po_date                      AS poDate

    	        	    FROM purchase_order po
    	        	    LEFT JOIN customer_master cm
    	        	         ON cm.customer_id = po.customer_id
    	        	    LEFT JOIN customer_office_master co
    	        	         ON co.customer_office_id = po.customer_office_id

    	        	    WHERE po.po_type = :poType
    	        	      AND po.po_date BETWEEN :startDate AND :endDate

    	        	    ORDER BY po.po_date DESC
    	        	""", nativeQuery = true)
    	        	List<Object[]> findOrderCategoryDetails(
    	        	        @Param("poType") String poType,
    	        	        @Param("startDate") LocalDate startDate,
    	        	        @Param("endDate") LocalDate endDate
    	        	);
    	        	
    	        	

//    	        	[[[[[[[[[[[[new code 30 jan 2026]]]]]]]]]]]
    	        	
//    	        	@Query(value = """
//    	        		    SELECT
//    	        		        po.po_number                         AS poNumber,
//    	        		        cm.customer_name                     AS customerName,
//    	        		        bp.invoice_date                      AS invoiceDate,
//
//    	        		        COALESCE(bp.total_amt_with_tax, 0)   AS billedAmount,
//    	        		        COALESCE(a.amount_received, 0)       AS receivedAmount,
//    	        		        COALESCE(a.it_tds, 0)                AS itTds,
//    	        		        COALESCE(a.gst_tds, 0)               AS gstTds,
//    	        		        COALESCE(a.other_deduction, 0)       AS otherDeduction
//
//    	        		    FROM billing_po bp
//    	        		    LEFT JOIN purchase_order po
//    	        		           ON po.po_number = bp.po_number
//    	        		    LEFT JOIN customer_master cm
//    	        		           ON cm.customer_id = po.customer_id
//    	        		    LEFT JOIN accounts a
//    	        		           ON a.po_number = bp.po_number 
//
//    	        		    WHERE DATE(bp.invoice_date) BETWEEN :startDate AND :endDate
//
//    	        		    ORDER BY bp.invoice_date DESC
//    	        		""", nativeQuery = true)
//    	        		List<Object[]> getDeductionsDetailsByFinancialYear(
//    	        		        @Param("startDate") LocalDate startDate,
//    	        		        @Param("endDate") LocalDate endDate
//    	        		);
    	        	
//    	        	[[[[[[[[[[[[[[[[[commented on 25 feb 2026]]]]]]]]]]]]]]]]]
//    	        	@Query(value = """
//    	        	       SELECT  po.po_number  AS poNumber,cm.customer_name  AS customerName,
//bp.invoice_date   AS invoiceDate,COALESCE(bp.total_amt_with_tax, 0)   AS billedAmount,
//sum(COALESCE(a.total_effective_payment, 0))  AS receivedAmount,sum(COALESCE(a.it_tds, 0)) AS itTds,
//sum(COALESCE(a.gst_tds, 0)) AS gstTds,sum(COALESCE(a.other_deduction, 0)) AS otherDeduction
//FROM billing_po bp LEFT JOIN purchase_order po ON po.po_number = bp.po_number
//LEFT JOIN customer_master cm ON cm.customer_id = po.customer_id
//LEFT JOIN accounts a ON a.po_number = bp.po_number and a.voucher_no=bp.voucher_no
//WHERE  DATE(bp.invoice_date) BETWEEN '2025-04-01' AND  '2026-03-31' 
//group by   po.po_number,cm.customer_name,
//bp.invoice_date,COALESCE(bp.total_amt_with_tax, 0) 
//ORDER BY bp.invoice_date DESC
//    	        	    """, nativeQuery = true)
//    	        	List<Object[]> getDeductionsDetailsByFinancialYear(
//    	        	        @Param("startDate") LocalDate startDate,
//    	        	        @Param("endDate") LocalDate endDate
//    	        	);
    	        	@Query(value = """

    	        			-- billing_po records
    	        			SELECT  
    	        			    po.po_number AS poNumber,
    	        			    cm.customer_name AS customerName,
    	        			    bp.invoice_date AS invoiceDate,
    	        			    COALESCE(bp.total_amt_with_tax, 0) AS billedAmount,

    	        			    SUM(COALESCE(a.total_effective_payment, 0)) AS receivedAmount,
    	        			    SUM(COALESCE(a.it_tds, 0)) AS itTds,
    	        			    SUM(COALESCE(a.gst_tds, 0)) AS gstTds,
    	        			    SUM(COALESCE(a.other_deduction, 0)) AS otherDeduction

    	        			FROM billing_po bp

    	        			LEFT JOIN purchase_order po 
    	        			    ON po.po_number = bp.po_number

    	        			LEFT JOIN customer_master cm 
    	        			    ON cm.customer_id = po.customer_id

    	        			LEFT JOIN accounts a 
    	        			    ON a.po_number = bp.po_number 
    	        			    AND a.voucher_no = bp.voucher_no

    	        			WHERE DATE(bp.invoice_date) BETWEEN :startDate AND :endDate

    	        			GROUP BY 
    	        			    po.po_number,
    	        			    cm.customer_name,
    	        			    bp.invoice_date,
    	        			    bp.total_amt_with_tax


    	        			UNION ALL


    	        			-- billing_cash records
    	        			SELECT  
    	        			    bc.particulars AS poNumber,   -- THIS IS THE CHANGE
    	        			    cm.customer_name AS customerName,
    	        			    bc.invoice_date AS invoiceDate,
    	        			    COALESCE(bc.total_amt_with_tax, 0) AS billedAmount,

    	        			    0 AS receivedAmount,
    	        			    0 AS itTds,
    	        			    0 AS gstTds,
    	        			    0 AS otherDeduction

    	        			FROM billing_cash bc

    	        			LEFT JOIN customer_master cm 
    	        			    ON cm.customer_id = bc.customer_id

    	        			WHERE DATE(bc.invoice_date) BETWEEN :startDate AND :endDate


    	        			ORDER BY invoiceDate DESC

    	        			""", nativeQuery = true)
    	        			List<Object[]> getDeductionsDetailsByFinancialYear(
    	        			        @Param("startDate") LocalDate startDate,
    	        			        @Param("endDate") LocalDate endDate
    	        			);
    	        			
//    	        		    [[[[[[[[[[[[[[[[[[[[[[[new code 13 march 2026]]]]]]]]]]]]]]]]]]]]]]]
    	        			
    	        			@Query("""
    	        					SELECT
    	        					    p.poType as poType,
    	        					    p.poNumber as poNumber,

    	        					    c.customerName as customerName,

    	        					    co.officeAddress1 as officeAddress1,
    	        					    co.officeAddress2 as officeAddress2,
    	        					    co.officeDistrict as officeDistrict,
    	        					    co.officeState as officeState,
    	        					    co.officePincode as officePincode,

    	        					    CASE
    	        					        WHEN :type = 'AMC' THEN p.serviceEndDate
    	        					        ELSE p.endDate
    	        					    END as date1,

    	        					    CASE
    	        					        WHEN :type = 'AMC' THEN (p.serviceEndDate - CURRENT_DATE)
    	        					        ELSE (p.endDate - CURRENT_DATE)
    	        					    END as delayDays

    	        					FROM PurchaseOrder p
    	        					LEFT JOIN p.customer c
    	        					LEFT JOIN p.customerOfficeId co

    	        					WHERE p.poNumber = :poNumber
    	        					""")
    	        					List<Map<String, Object>> getNotificationDetails(
    	        					        @Param("poNumber") String poNumber,
    	        					        @Param("type") String type
    	        					);
}

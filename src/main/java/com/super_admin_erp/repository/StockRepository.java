package com.super_admin_erp.repository;

import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.super_admin_erp.model.GeneratePoProduct;
import com.super_admin_erp.model.PurchaseOrder;
import com.super_admin_erp.model.Stock;
import com.super_admin_erp.model.StockId;
import com.super_admin_erp.model.VendorPoInvoiceSubItem;

public interface StockRepository extends JpaRepository<Stock, StockId> {
//	Stock findByPartNoAndOemAndDistributor(String partNo, String oem, String distributor);

	  @Query(value = "SELECT stock_id FROM stock ORDER BY CAST(SUBSTRING(stock_id FROM 2) AS INTEGER) DESC LIMIT 1", nativeQuery = true)
	  String findLastStockId();

//	Optional<Stock>  findByItemIdGpo(String itemIdGpo);
	Optional<Stock>  findByItemIdGpo(GeneratePoProduct gPoProduct);
	
	Optional<Stock> findByStockIdStockId(String stockId);
	
	
//	Optional<Stock>  findByVendorPoInvoiceSubItem(VendorPoInvoiceSubItem vendorPoInvoiceSubItem);
	
	
	  @Query("SELECT DISTINCT g.vendor.vendorId AS vendorId, g.vendor.name AS vendorName " +
	           "FROM Stock g")
	    List<Map<String, Object>> findDistinctVendorsForDeliveryChallan();
	  
	  
//	  @Query("select distinct c.poNumber.poNumber from Stock c where c.vendor.vendorId = :vendor")
	  @Query("select distinct c.stockId.poNumber from Stock c where c.vendor.vendorId = :vendor")
		 List<String> findPoNumberByVendor(@Param("vendor") String vendor);
	
	
//	 // Get unique distributor names
//    @Query("SELECT DISTINCT s.distributor FROM Stock s WHERE s.distributor IS NOT NULL")
//    List<String> findDistinctDistributors();

//    // Get all stock entries by distributor
//    List<Stock> findByDistributor(String distributor);

//    // Get all stock items by receivedPo (GEM PO)
//    List<Stock> findByReceivedPo(String receivedPo);
	  
//	  List<Stock> findByPoNumber(PurchaseOrder poNumber);
	  List<Stock> findByStockId_PoNumber(String poNumber);

//    // Optional: find by issued PO if needed later
//    List<Stock> findByIssuedPo(String issuedPo);
	  
//	  @Query("SELECT DISTINCT s.poNumber.poNumber FROM Stock s")
//	    List<String> findAllReceivedPoNumbers();
	  
	  @Query("SELECT DISTINCT s.stockId.poNumber FROM Stock s")
	  List<String> findAllReceivedPoNumbers();
	  
//	  @Query("SELECT s.poNumber.poNumber " +
	  
	  
			  @Query("SELECT s.stockId.poNumber " +
		       "FROM Stock s " +
		       "GROUP BY s.stockId.poNumber " +
		       "HAVING SUM(COALESCE(s.qtyOrdered,0)) > SUM(COALESCE(s.qtyDelivered,0))")
		List<String> findAllPoNumbersIncomplete();
			  
			  
//			  @Query("SELECT s.stockId.poNumber " +
//					  "FROM Stock s " +
//					  "GROUP BY s.stockId.poNumber " +
//					  "HAVING SUM(COALESCE(s.qtyReceived,0)) <> SUM(COALESCE(s.qtyDelivered,0))")
//			  List<String> findAllPoNumbersIncomplete();
//			  
//			  
			
			  
			  @Query(value = """
				        SELECT DISTINCT po_number FROM (
				            SELECT po_number
				            FROM stock
				            GROUP BY po_number
				            HAVING SUM(COALESCE(qty_received,0)) <> SUM(COALESCE(qty_delivered,0))

				            UNION

				            SELECT po_number
				            FROM service_stock
				            GROUP BY po_number
				            HAVING SUM(COALESCE(qty_received,0)) <> SUM(COALESCE(qty_delivered,0))
				        ) AS t
				        """, nativeQuery = true)
				List<String> findAllPoNumbersDistinctStockAndServiceStockIncomplete();
	  
	  @Query("SELECT COALESCE(SUM(a.qtyReceived), 0) FROM Stock a WHERE a.stockId.poNumber = :poNumber")
	  Long getTotalInspectedQty(@Param("poNumber") String poNumber);
	  
	  Stock findByItemIdGpo_ItemId(String itemId);
	  
	  
	  @Query("SELECT co.customerOfficeId " +
		       "FROM CustomerOfficeMaster co " +
		       "WHERE co.officeDistrict = :district " +
		       "AND co.customerOfficeId IN :officeIds")
		List<String> findOfficeIdsByDistrict(
		        @Param("district") String district,
		        @Param("officeIds") List<String> officeIds);

	  @Query("SELECT s FROM Stock s " +
		       "WHERE s.stockId.stockId = :stockId " +
		       "AND s.stockId.poNumber = :poNumber")
		Stock findStock(
		        @Param("stockId") String stockId,
		        @Param("poNumber") String poNumber);
}

package com.super_admin_erp.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.super_admin_erp.model.PurchaseOrder;
import com.super_admin_erp.model.Stock;
import com.super_admin_erp.model.StockItems;

public interface StockItemsRepository extends JpaRepository<StockItems, String>{

	Optional<StockItems> findByPartNoAndSerialNo(String partNo, String serialNo);
	
//	List<StockItems> findByStock_ReceivedPo(String receivedPo);
	
	 List<StockItems> findByStock(Stock stock);
	 
	 @Query(value = "SELECT stock_item_id FROM stock_items ORDER BY CAST(SUBSTRING(stock_item_id FROM 3) AS INTEGER) DESC LIMIT 1", nativeQuery = true)
	 String findLastStockItemId();
	 
	 
//	 @Query("SELECT si FROM StockItems si WHERE si.stock.poNumber.poNumber = :poNumber")
//	 @Query("SELECT si FROM StockItems si WHERE si.stock.stockId.poNumber = :poNumber")
//	    List<StockItems> findStockItemsByPoNumber(@Param("poNumber") PurchaseOrder po_number);
	 
	 
	 @Query("SELECT si FROM StockItems si WHERE si.stock.stockId.poNumber = :poNumber")
	    List<StockItems> findStockItemsByPoNumber(@Param("poNumber") String poNumber);

}

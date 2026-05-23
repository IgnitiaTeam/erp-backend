package com.super_admin_erp.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.super_admin_erp.model.ServiceStock;
import com.super_admin_erp.model.Stock;
import com.super_admin_erp.model.StockItemsService;



public interface StockItemsServiceRepository extends JpaRepository<StockItemsService, String>{

//Optional<ServiceStockItems> findByPartNoAndSerialNo(String partNo, String serialNo);


	Optional<StockItemsService> findByLicenseNo(String licenseNo);
	
//	List<StockItemsService> findByStock_ReceivedPo(String receivedPo);
	
	 List<StockItemsService> findByStock(Stock stock);
	 
	 @Query(value = "SELECT service_stock_item_id FROM service_stock_items ORDER BY CAST(SUBSTRING(service_stock_item_id FROM 3) AS INTEGER) DESC LIMIT 1", nativeQuery = true)
	 String findLastServiceStockItemId();
	 
	 
//	 @Query("SELECT ssi FROM ServiceStockItems ssi WHERE ssi.serviceStock.stockId.poNumber = :poNumber")
//	    List<ServiceStockItems> findServiceStockItemsByPoNumber(@Param("poNumber") String poNumber);\
	    
	    
	    @Query("SELECT ssi FROM StockItemsService ssi WHERE ssi.stock.stockId.poNumber = :poNumber")
	    List<StockItemsService> findServiceStockItemsByPoNumber(@Param("poNumber") String poNumber);
}

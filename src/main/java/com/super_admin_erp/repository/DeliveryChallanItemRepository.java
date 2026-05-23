package com.super_admin_erp.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.super_admin_erp.model.DeliveryChallanItem;
import com.super_admin_erp.model.GeneratePoProduct;

public interface DeliveryChallanItemRepository extends JpaRepository<DeliveryChallanItem, String> {
	List<DeliveryChallanItem> findByChallan_ChallanNo(String challanNo);
	
	 @Query(value = "SELECT item_id FROM delivery_challan_item ORDER BY CAST(SUBSTRING(item_id FROM 3) AS INTEGER) DESC LIMIT 1", nativeQuery = true)
	 String findLastDeliveryChallanItemId();

	 @Query("SELECT dcItem FROM DeliveryChallanItem dcItem WHERE dcItem.challan.poNumber.poNumber = :poNumber")
	    List<DeliveryChallanItem> findDeliveryChallanItemsByPoNumber(@Param("poNumber") String poNumber);
}

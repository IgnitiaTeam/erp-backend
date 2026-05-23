package com.super_admin_erp.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.super_admin_erp.model.GeneratePoProduct;
import com.super_admin_erp.model.Inspection;
import com.super_admin_erp.model.InspectionItems;
import com.super_admin_erp.model.PurchaseOrder;
import com.super_admin_erp.model.StockItems;
@Repository
public interface InspectionItemsRepository extends JpaRepository<InspectionItems, String> {
//	  Optional<Inspection> findByGemPoAndReferenceNumber(String gemPo, String referenceNumber);
	
	  @Query(value = "SELECT inspection_item_id FROM inspection_item ORDER BY CAST(SUBSTRING(inspection_item_id FROM 3) AS INTEGER) DESC LIMIT 1", nativeQuery = true)
	  String findLastInspectionItemId();

	  
	  @Query("SELECT ipi FROM InspectionItems ipi WHERE ipi.inspectionItems.poNumber = :poNumber")
	    List<InspectionItems> findInspectionItemsByPoNumber(@Param("poNumber") PurchaseOrder poNumber);
}

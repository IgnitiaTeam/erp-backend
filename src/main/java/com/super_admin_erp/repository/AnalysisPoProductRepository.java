package com.super_admin_erp.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.super_admin_erp.model.AnalysisPoProduct;

public interface AnalysisPoProductRepository extends JpaRepository<AnalysisPoProduct, String>{

	
	  @Query(value = "SELECT item_id FROM analysis_po_product ORDER BY CAST(SUBSTRING(item_id FROM 3) AS INTEGER) DESC LIMIT 1", nativeQuery = true)
String findLastAnalysisProductItemId();
	  
	  
		// For AnalysisPoProduct sum of qty by poNumber
	  @Query("SELECT COALESCE(SUM(a.qty), 0) FROM AnalysisPoProduct a WHERE a.analysisPO.poNumber.poNumber = :poNumber")
	  Long getTotalAnalysisQty(@Param("poNumber") String poNumber);
		 
		 
//		 Long sumQtyByAnalysisPO_AnalysisId(String analysisId);
		
	  
//	  new code
	  List<AnalysisPoProduct> findByAnalysisPO_AnalysisId(String analysisId);
	  
	  Optional<AnalysisPoProduct> 
	  findByAnalysisPO_AnalysisIdAndPoItem_PoItemId(String analysisId, String poItemId);

	  boolean existsByPoItem_PoItemId(String poItemId);


}

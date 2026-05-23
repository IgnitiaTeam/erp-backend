package com.super_admin_erp.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.super_admin_erp.model.GeneratePoProduct;
import com.super_admin_erp.model.PurchaseOrder;
import com.super_admin_erp.model.GeneratePo;

public interface GeneratePoProductRepository extends JpaRepository<GeneratePoProduct, String>{

//	 List<GeneratePoItem> findByPoProduct(GeneratedPoProduct poProduct);
//	 List<GeneratePoItem> findByPoProduct_GemPo(String gemPo);
	 
//	 List<GeneratePoItem> findByPoProduct_GemPo(String gemPo);
	
	  @Query(value = "SELECT item_id FROM generate_po_product ORDER BY CAST(SUBSTRING(item_id FROM 3) AS INTEGER) DESC LIMIT 1", nativeQuery = true)
	  String findLastProductItemId();
	  
	  
	  Optional<GeneratePoProduct>   findByItemId(String itemId);
	  
	  @Query("SELECT gpp FROM GeneratePoProduct gpp WHERE gpp.generatePoProduct.poNumber.poNumber = :poNumber")
	    List<GeneratePoProduct> findGeneratePoItemsByPoNumberString(@Param("poNumber") String poNumber);
	  
//	  @Query("SELECT gpp FROM GeneratePoProduct gpp WHERE gpp.generatePoProduct.poNumber.poNumber = :poNumber")
	  @Query("SELECT gpp FROM GeneratePoProduct gpp WHERE gpp.generatePoProduct.poNumber = :poNumber")
	    List<GeneratePoProduct> findGeneratePoItemsByPoNumber(@Param("poNumber") PurchaseOrder poNumber);
	  
	  // For GeneratePoProduct sum of addQty by poNumber (across all GeneratePo linked with poNumber)
	  @Query("SELECT COALESCE(SUM(gp.addQty), 0) " +
		       "FROM GeneratePoProduct gp " +
		       "JOIN gp.generatePoProduct g " +
		       "WHERE g.poNumber.poNumber = :poNumber")
		Long getTotalGenerateAddQty(@Param("poNumber") String poNumber);
	  
	  
	  @Query(value = """
		        SELECT g.po_number, MAX(p.edd_date) AS max_edd_date
		        FROM generate_po g
		        JOIN generate_po_product p 
		          ON g.vendor_po_number = p.vendor_po_number
		        GROUP BY g.po_number
		        """,
		       nativeQuery = true)
		List<Object[]> findDistinctPoNumberWithMaxEddDate();
	  
}

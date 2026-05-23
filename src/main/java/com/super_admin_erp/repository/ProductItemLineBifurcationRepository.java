package com.super_admin_erp.repository;

import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.super_admin_erp.model.AnalysisPo;



public interface ProductItemLineBifurcationRepository  extends JpaRepository<AnalysisPo, String>{

//	@Query("SELECT p.poNumber,p.poType from Analysis p")
//	List<String> getPoNumbersPoType();
	
//	@Query("SELECT p.poNumber, p.poType FROM AnalysisPo p")
//	List<Object[]> getPoNumbersPoType();
	
	
	@Query(value = """
		    SELECT a.po_number, p.po_type
		    FROM analysis_po a
		    JOIN purchase_order p ON a.po_number = p.po_number
		""", nativeQuery = true)
		List<Object[]> getPoNumbersPoTypeOrignalWorking(); // changed on 11-9-25
		
//		@Query(value = """
//			    SELECT a.po_number, p.po_type
//			    FROM analysis_po a
//			    JOIN purchase_order p ON a.po_number = p.po_number where a.gen_status='S' or a.gen_status IS NULL
//			""", nativeQuery = true)
//			List<Object[]> getPoNumbersPoType();
			@Query(value = """
			     select  distinct a.po_number, p.po_type from analysis_po a left join 
 analysis_po_product b on  a.analysis_id=b.analysis_id
  join purchase_order p ON a.po_number = p.po_number
  where   b.gen_status is null
			""", nativeQuery = true)
			List<Object[]> getPoNumbersPoType();
	
	
		
		@Query(value = """
			    SELECT DISTINCT v.vendor_id, v.name
			    FROM analysis_po ap
			    JOIN analysis_po_product prod ON ap.analysis_id = prod.analysis_id
			    JOIN vendor v ON prod.vendor_id = v.vendor_id
			    WHERE ap.po_number = :poNumber
			    UNION
			    SELECT DISTINCT v.vendor_id, v.name
			    FROM analysis_po ap
			    JOIN analysis_po_amc amc ON ap.analysis_id = amc.analysis_id
			    JOIN vendor v ON amc.vendor_id = v.vendor_id
			    WHERE ap.po_number = :poNumber
			""", nativeQuery = true)
			List<Object[]> findVendorsByPoNumberProject(@Param("poNumber") String poNumber);
			
			
			@Query(value = """
				    SELECT DISTINCT v.vendor_id, v.name
				    FROM analysis_po ap
				    JOIN analysis_po_product prod ON ap.analysis_id = prod.analysis_id
				    JOIN vendor v ON prod.vendor_id = v.vendor_id
				    WHERE ap.po_number = :poNumber
				""", nativeQuery = true)
				List<Object[]> findVendorsByPoNumberProduct(@Param("poNumber") String poNumber);
				
				@Query(value = """
					    SELECT DISTINCT v.vendor_id, v.name
					    FROM analysis_po ap
					    JOIN analysis_po_amc amc ON ap.analysis_id = amc.analysis_id
					    JOIN vendor v ON amc.vendor_id = v.vendor_id
					    WHERE ap.po_number = :poNumber
					""", nativeQuery = true)
					List<Object[]> findVendorsByPoNumberAmc(@Param("poNumber") String poNumber);
		
					
					 @Query(value = """
						        SELECT prod.* 
						        FROM analysis_po ap
						        JOIN analysis_po_product prod ON ap.analysis_id = prod.analysis_id
						        WHERE ap.po_number = :poNumber
						          AND prod.vendor_id = :vendorId
						    """, nativeQuery = true)
						    List<Map<String, Object>> findProductsByPoAndVendor(
						        @Param("poNumber") String poNumber,
						        @Param("vendorId") String vendorId
						    );
					 
					 @Query(value = """
						        SELECT prod.* 
						        FROM analysis_po ap
						        JOIN analysis_po_amc prod ON ap.analysis_id = prod.analysis_id
						        WHERE ap.po_number = :poNumber
						          AND prod.vendor_id = :vendorId
						    """, nativeQuery = true)
						    List<Map<String, Object>> findAmcByPoAndVendor(
						        @Param("poNumber") String poNumber,
						        @Param("vendorId") String vendorId
						    );
					 
					 
					 @Query(value = """
							    SELECT prod.item_id, prod.sno, prod.description, prod.part_no, prod.model_no,
							           prod.vendor_id, prod.oem_id, prod.item_type, prod.qty, 
							           prod.unit_price, prod.total_price, prod.generated, 
							           ap.analysis_id, 'PRODUCT' as source
							    FROM analysis_po ap
							    JOIN analysis_po_product prod ON ap.analysis_id = prod.analysis_id
							    WHERE ap.po_number = :poNumber
							      AND prod.vendor_id = :vendorId

							    UNION ALL

							    SELECT amc.item_id, amc.sno, amc.description, NULL as part_no, NULL as model_no,
							           amc.vendor_id, amc.oem_id, amc.item_type, amc.qty,
							           amc.start_date,amc.end_date,
							           amc.unit_price, amc.total_price, NULL as generated, 
							           ap.analysis_id, 'AMC' as source
							    FROM analysis_po ap
							    JOIN analysis_po_amc amc ON ap.analysis_id = amc.analysis_id
							    WHERE ap.po_number = :poNumber
							      AND amc.vendor_id = :vendorId
							""", nativeQuery = true)
							List<Map<String, Object>> findProjectByPoAndVendorFirst(
							        @Param("poNumber") String poNumber,
							        @Param("vendorId") String vendorId
							);
					 
		
					 @Query(value = """
							    SELECT prod.item_id, prod.sno, prod.description, prod.part_no, prod.model_no,
							           prod.vendor_id, prod.oem_id, prod.item_type, prod.qty,
							           NULL as start_date, NULL as end_date,
							           prod.unit_price, prod.total_price, prod.generated,
							           ap.analysis_id, 'PRODUCT' as source
							    FROM analysis_po ap
							    JOIN analysis_po_product prod ON ap.analysis_id = prod.analysis_id
							    WHERE ap.po_number = :poNumber
							      AND prod.vendor_id = :vendorId

							    UNION ALL

							    SELECT amc.item_id, amc.sno, amc.description, NULL as part_no, NULL as model_no,
							           amc.vendor_id, amc.oem_id, amc.item_type, amc.qty,
							           amc.start_date, amc.end_date,
							           amc.unit_price, amc.total_price, NULL as generated,
							           ap.analysis_id, 'AMC' as source
							    FROM analysis_po ap
							    JOIN analysis_po_amc amc ON ap.analysis_id = amc.analysis_id
							    WHERE ap.po_number = :poNumber
							      AND amc.vendor_id = :vendorId
							""", nativeQuery = true)
							List<Map<String, Object>> findProjectByPoAndVendor(
							        @Param("poNumber") String poNumber,
							        @Param("vendorId") String vendorId
							);
	//
////	List<ProductItemLineBifurcation> findByGemNumber(String gemNumber);
//
//	List<PoAnalysis> findByPoNumber(String gemNo);
//
////    List<ProductItemLineBifurcation> findByDistributor(String distributor);
//    List<PoAnalysis> findByVendor(String distributor);
//    
//    @Query("SELECT DISTINCT p.vendor FROM PoAnalysis p")
//    List<String> findDistinctDistributors();
//    
//    
//   
//    @Query("SELECT DISTINCT p.poNumber FROM PoAnalysis p")
//    List<String> findDistinctGems();
//    
//    
//    
//    @Query("""
//    	    SELECT DISTINCT p.poNumber
//    	    FROM PoAnalysis p
//    	    WHERE p.generated IS NULL 
//    	""")
//    	List<String> findGemNosWhereGeneratedIsNull();
//    
//    List<PoAnalysis> findbyVendorAndPoNumber(String distributor,String gemNo);
//    
//    Optional<PoAnalysis> findByPoNumberAndPartNo(String gemNo, String partNo);
//    
//    
//    PoAnalysis findByVendorAndPoNumberAndQtyAndDescription(String distributor,
//    		String gemNo, int qty,String description);
//    
////    List<ProductItemLineBifurcation> findByDistributorAndGemNoAndQtyAndSnoAndDescription(String distributor,
////    		String gemNo, int qty,int sno,String description);
//    
//    
//    
//    
//    
//    /** Finds the exact row you showed in the UI table */
//    Optional<PoAnalysis> findByDistributorAndGemNoAndIdAndSno(String distributor,String gemNo,Long id,Integer sno);
////    Optional<ProductItemLineBifurcation> findByGemNoAndSno(Long gemNo, Integer sno);
//    
//    
//
//    /** Bulk update fallback – handy for large orders */
//    
//    @Modifying
//    @Query("""
//           update ProductItemLineBifurcation b
//              set b.generated = 'YES'
//            where b.gemNo   = :gemNo
//              and b.distributor=:distributor
//              and b.id=:id
//              and b.sno=:sno
//           """)
//    int markGenerated(@Param("gemNo") String gemNo,
//                      @Param("sno")  Integer sno,
//                      @Param("distributor") String distributor,
//                      @Param("id") Long id);
	
	
	 @Query(value = "SELECT analyse_item_id FROM po_analysis ORDER BY CAST(SUBSTRING(analyse_item_id FROM 3) AS INTEGER) DESC LIMIT 1", nativeQuery = true)
	 String findLastAnalyseItemId();
	 
	
}

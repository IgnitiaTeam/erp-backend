package com.super_admin_erp.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.super_admin_erp.model.AnalysisPo;
import com.super_admin_erp.model.PurchaseOrder;

public interface AnalysisPoRepository extends JpaRepository<AnalysisPo, String>{
	 
	@Query(value = "SELECT analysis_id FROM analysis_po ORDER BY CAST(SUBSTRING(analysis_id FROM 2) AS INTEGER) DESC LIMIT 1", nativeQuery = true)
	String findLastAnalysisId();
	
	AnalysisPo findByPoNumber(PurchaseOrder poNumber);
	
	 @Query("SELECT a.analysisId, a.poNumber FROM AnalysisPo a ")
	 List<Object[]> findAnalysisIdWithPoNumber();
	 
//	 @Query("SELECT a.analysisId, a.poNumber,a.poNumber.cid FROM AnalysisPo a ")
//	 List<Object[]> findAnalysisIdWithPoNumberWithCustomers();
	 
	 @Query("""
			    SELECT 
			        a.analysisId, 
			        p,
			        c 
			    FROM 
			        AnalysisPo a 
			    JOIN a.poNumber p 
			    JOIN p.customer c
			""")
			List<Object[]> findAnalysisIdWithPoNumberWithCustomersOrignal100percentworking();
	
			@Query("""
				    SELECT 
				        a.analysisId, 
				        p,
				        c 
				    FROM 
				        AnalysisPo a 
				    JOIN a.poNumber p 
				    JOIN p.customer c
				    where a. genStatus IS NULL or a.genStatus='VPO S'
				""")
				List<Object[]> findAnalysisIdWithPoNumberWithCustomers();
				
//				==============PArtial Analyisis==============
				@Query("""
					    SELECT 
					        a.analysisId, 
					        p,
					        c 
					    FROM 
					        AnalysisPo a 
					    JOIN a.poNumber p 
					    JOIN p.customer c
					    where a. AnalysisStatus IS NULL or a.AnalysisStatus='S'
					""")
					List<Object[]> findAnalysisIdWithPoNumberWithCustomersPartialAnalysis();
//				=================Completed Analysis ================
					@Query("""
						    SELECT 
						        a.analysisId, 
						        p,
						        c 
						    FROM 
						        AnalysisPo a 
						    JOIN a.poNumber p 
						    JOIN p.customer c
						    where  a.AnalysisStatus='C'
						""")
						List<Object[]> findAnalysisIdWithPoNumberWithCustomersCompletedAnalysis();
//						=============Partial Generated========
						@Query("""
							    SELECT 
							        a.analysisId, 
							        p,
							        c 
							    FROM 
							        AnalysisPo a 
							    JOIN a.poNumber p 
							    JOIN p.customer c
							    where a. genStatus IS NULL or a.genStatus='S'
							""")
							List<Object[]> findAnalysisIdWithPoNumberWithCustomersPartialGenerated();

//							=============Completed Generated========
									@Query("""
										    SELECT 
										        a.analysisId, 
										        p,
										        c 
										    FROM 
										        AnalysisPo a 
										    JOIN a.poNumber p 
										    JOIN p.customer c
										    where  a.genStatus='C'
										""")
										List<Object[]> findAnalysisIdWithPoNumberWithCustomersCompletedGenerated();
							
							
				
		
			
//	 @Query("SELECT p.itemId,p.description,p.itemType,p.modelNo,p.partNo,p.qty,p.sno,p.unitPrice,p.totalPrice,"
//	 		+ "p.oemId,p.poItemId,p.vendorId from AnalysisPoProduct where ")
//	 List<Object[]> findAnalysisProductItemDetails(@Param("analysisId") String analysisId);
	 
	 
										
//										comeented for grandtotal at 22/10/25 at 16:18
//	 @Query("SELECT p.itemId, p.description, p.itemType, p.modelNo, p.partNo, p.qty, p.sno, p.unitPrice, p.totalPrice,p.taxPer,p.taxValue, " +
//		       "p.oem.oemId, p.poItem.poItemId, p.vendor.vendorId " +
//		       "FROM AnalysisPoProduct p " +
//		       "WHERE p.analysisPO.analysisId = :analysisId")
//		List<Object[]> findAnalysisProductItemDetails(@Param("analysisId") String analysisId);
										
										@Query("SELECT p.itemId, p.description, p.itemType, p.modelNo, p.partNo, p.qty, p.sno, p.unitPrice, p.totalPrice,p.taxPer,p.taxValue, " +
											       "p.oem.oemId, p.poItem.poItemId, p.vendor.vendorId,p.grandTotal,p.genStatus " +
											       "FROM AnalysisPoProduct p " +
											       "WHERE p.analysisPO.analysisId = :analysisId")
											List<Object[]> findAnalysisProductItemDetails(@Param("analysisId") String analysisId);
		
		 
//		 @Query("SELECT p.itemId, p.sno,p.description,p.startDate, p.endDate, p.isOwn,p.itemType,p.qty,p.unitPrice,p.totalPrice, " +
//			       "p.oem.oemId, p.poItem.poItemId, p.distributor.vendorId " +
//			       "FROM AnalysisPoAmc p " +
//			       "WHERE p.analysisPO.analysisId = :analysisId")
//			List<Object[]> findAnalysisAmcItemDetails(@Param("analysisId") String analysisId);
			
											@Query("""
												    SELECT p.itemId, p.sno, p.description, p.startDate, p.endDate, p.isOwn,
												           p.itemType, p.qty, p.unitPrice, p.totalPrice,
												           p.taxPer, p.taxValue, p.grandTotal,
												           p.oem.oemId, p.poItemAmc.poItemId, p.distributor.vendorId
												    FROM AnalysisPoAmc p
												    WHERE p.analysisPO.analysisId = :analysisId
												""")
												List<Object[]> findAnalysisAmcItemDetails(@Param("analysisId") String analysisId);

				
				
				@Query("SELECT a FROM AnalysisPo a WHERE a.poNumber.poNumber = :poNumber")
			    AnalysisPo findAnalysisIdByPoNumber(String poNumber);
				
				
				@Query("""
					       SELECT 
					            j.jobWorkId,
					            j.Sno,
					            j.description,
					            j.tentativeStartDate,
					            j.tentativeDate,
					            j.estimatedPrice,
					            j.poJobWork.poJobWorkId
					       FROM AnalysisJobWork j
					       WHERE j.analysisPO.analysisId = :analysisId
					       ORDER BY j.Sno ASC
					       """)
					List<Object[]> findAnalysisJobWorkItemDetails(@Param("analysisId") String analysisId);

					
					Optional<AnalysisPo> findByPoNumber_PoNumber(String poNumber);
}

package com.super_admin_erp.repository;

import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.super_admin_erp.model.FinancialYear;
import com.super_admin_erp.model.GeneratePo;
import com.super_admin_erp.model.PurchaseOrder;

public interface GeneratePoRepository extends JpaRepository<GeneratePo, String>{

//	@Query("SELECT COALESCE(MAX(g.id), 0) FROM GeneratedPoProduct g")
////	@Query("SELECT COUNT(g) FROM GeneratedPoProduct g")
//    Long findMaxId(); // This will return 0 if no record exists
//	
//	
//	GeneratedPoProduct findByGemPo(String gemPo);
////	List<GeneratedPoProduct> findByGemPo(String gemPo);
//	GeneratedPoProduct findByReferenceNo(String ref_no);
//	
//	List<GeneratedPoProduct> findByInspectionStatus(String status);
//	
//
//    @Query("select distinct c.referenceNo from GeneratedPoProduct c ")
//    List<String> findDistinctReferenceNumbers();
//    
//    @Query("select distinct c.referenceNo from GeneratedPoProduct c where c.gemPo=:gemPo ")
//    List<String> findDistinctReferenceNumbersByPO(String gemPo);
//    
//    
////    @Query("select distinct c.referenceNo from GeneratedPoProduct c where c.gemPo=:gemPo and eddDateStatus='Partial' ")
//    @Query("SELECT DISTINCT c.referenceNo FROM GeneratedPoProduct c WHERE c.gemPo = :gemPo AND (c.eddDateStatus = 'Partial' OR c.eddDateStatus IS NULL)")
//    List<String> findDistinctReferenceNumbersByPOEDD(String gemPo);
//    
////    Optional<GeneratedPoProduct> findByReferenceNo(String referenceNo);
//    
//    @Query("select distinct c.gemPo from GeneratedPoProduct c where c.distributorName =:distributor")
//    List<String> findGemByDistributor(String distributor);
//    
//    @Query("select distinct c.gemPo from GeneratedPoProduct c where c.distributorName =:distributor AND (c.addDateStatus = 'Partial' OR c.addDateStatus IS NULL)")
//    List<String> findGemByDistributoradd(String distributor);
////    GeneratedPoProduct findByReferenceNoAndGemPo(String referenceNo,String gemPo);    
//    
//    Optional<GeneratedPoProduct> findByReferenceNoAndGemPo(String referenceNo,String gemPo);    
//    
//    @Query("select distinct c.distributorName from GeneratedPoProduct c ")
//    List<String> findAllDistributors();
//    
	
	List<GeneratePo> findByPoNumber(PurchaseOrder poNumber);
	
	
	@Query(value = """
		    SELECT vendor_po_number 
		    FROM generate_po 
		    WHERE vendor_po_number LIKE '%ORD-%' 
		    ORDER BY CAST(SPLIT_PART(vendor_po_number, '-', 2) AS INTEGER) DESC 
		    LIMIT 1
		    """, nativeQuery = true)
		String findLastSerialSeriesBefore();
	
	@Query(value = """
		    SELECT vendor_po_number
		    FROM generate_po
		    WHERE vendor_po_number LIKE '%ORD-%'
		    ORDER BY CAST(REGEXP_REPLACE(vendor_po_number, '.*ORD-(\\d+)/.*', '\\1') AS INTEGER) DESC
		    LIMIT 1
		    """, nativeQuery = true)
		String findLastSerialSeriesBefore1();
	
	@Query(value = """
		    SELECT vendor_po_number
		    FROM generate_po
		    WHERE vendor_po_number LIKE '%ORD-%'
		    ORDER BY CAST(regexp_replace(vendor_po_number, '.*ORD-(\\d{3})/.*', '\\1') AS INTEGER) DESC
		    LIMIT 1
		    """, nativeQuery = true)
		String findLastSerialSeries();
	
	@Query(value = """
		    SELECT vendor_po_number
		    FROM generate_po
		    WHERE fy_id = :fyId
		      AND vendor_po_number LIKE '%ORD-%'
		    ORDER BY CAST(
		        regexp_replace(vendor_po_number, '.*ORD-(\\d{3})/.*', '\\1'
		    ) AS INTEGER) DESC
		    LIMIT 1
		    """, nativeQuery = true)
		String findLastSerialSeriesUsingFy(@Param("fyId") String fyId);
	
	
	@Query(value = """
		    SELECT DISTINCT
		        v.vendor_id,
		        v.name
		    FROM generate_po g
		    JOIN generate_po_product gp
		         ON g.vendor_po_number = gp.vendor_po_number
		    JOIN vendor v
		         ON v.vendor_id = g.vendor_id
		    WHERE gp.edd_date IS NULL
		""", nativeQuery = true)
		List<Object[]> findDistinctVendorsFromGeneratePo();

	

		@Query(value = """
		        SELECT DISTINCT g.po_number
		        FROM generate_po g
		        JOIN generate_po_product gp
		            ON g.vendor_po_number = gp.vendor_po_number
		        JOIN vendor v
		            ON v.vendor_id = g.vendor_id
		        WHERE v.vendor_id = :vendor
		        AND gp.edd_date IS NULL
		        """, nativeQuery = true)
		List<String> findPoNumberByVendor(@Param("vendor") String vendor);
	 
	 
	 
		GeneratePo findByVendorPoNumber(String vendorPoNumber);
		
		
//		@Query("SELECT  c.vendorPoNumber FROM GeneratePo c WHERE c.poNumber.poNumber = :poNumber AND (c.eddDateStatus = 'Partial' OR c.eddDateStatus IS NULL)")
		 
//		@Query("SELECT  c.vendorPoNumber FROM GeneratePo c WHERE c.poNumber.poNumber = :poNumber  ")
//	    List<String> findVendorPoNumberPoc(String poNumber);
		
		
		@Query("SELECT  DISTINCT c.vendorPoNumber FROM GeneratePo c WHERE c.poNumber.poNumber = :poNumber  AND (c.status='ES' OR c.status='ESAS' OR c.status='ESASIS' OR c.status IS NULL ) ")
	    List<String> findVendorPoNumberPoc(String poNumber);
		
		
		@Query("SELECT  DISTINCT c.vendorPoNumber FROM GeneratePo c WHERE c.poNumber.poNumber = :poNumber  AND (c.status='ES' "
				+ "OR c.status='EC' OR c.status='ESAS' OR c.status='ECAS' OR c.status='ESASIS' OR c.status='ECASIS' ) ")
	    List<String> findVendorPoNumberInvoiceEway(String poNumber);
		
		
		
		@Query("""
			       SELECT DISTINCT g.vendorPoNumber
			       FROM GeneratePo g
			       WHERE g.poNumber.poNumber = :poNumber
			         AND g.vendor.vendorId = :vendorId
			       """)
			List<String> findVendorPoNumberPocByVendor(
			        @Param("poNumber") String poNumber,
			        @Param("vendorId") String vendorId);

		
		
		@Query("""
			    SELECT DISTINCT gp.vendorPoNumber
			    FROM GeneratePo gp
			    WHERE gp.poNumber.poNumber = :poNumber
			      AND EXISTS (
			          SELECT 1
			          FROM GeneratePoProduct gpp
			          WHERE gpp.generatePoProduct.vendorPoNumber = gp.vendorPoNumber
			            AND (gpp.addQty IS NULL OR gpp.addQty < gpp.qty)
			      )
			""")
			List<String> findVendorPoNumberInvoiceEwayNew(@Param("poNumber") String poNumber);
		
		
		@Query("SELECT  DISTINCT c.poNumber.poNumber FROM GeneratePo c WHERE  (c.status='ES' "
				+ "OR c.status='EC' OR c.status='ESAS' OR c.status='ECAS' OR c.status='ESASIS' OR c.status='ECASIS' ) ")
	    List<String> findCustomerPoNumberInvoiceEwayOld();
		
		
		@Query("""
			    SELECT DISTINCT c.poNumber.poNumber
			    FROM GeneratePo c
			    WHERE c.status IN ('ES', 'EC', 'ESAS', 'ECAS', 'ESASIS', 'ECASIS')
			""")
			List<String> findCustomerPoNumberInvoiceEway();
//		[[[[[[[[[[[[status ECACIC removed]]]]]]]]]]]]
		
		@Query("""
			    SELECT DISTINCT c.poNumber.poNumber
			    FROM GeneratePo c
			    WHERE c.status IN ('ESAS', 'ECAS', 'ECAC', 'ESASIS', 'ECASIS', 'ECACIS')
			""")
			List<String> findCustomerPoNumberInspection();
		
		
		
		
		
		
//		===========================================Pending Home Page Data=========================================================================
		
//		@Query("SELECT gpo.vendorPoNumber,gpo.vendorPoDate,gpo.oem.name,gpo.vendor.name,gpo.invoicePath,gpo.status from GeneratePo gpo"
				@Query("SELECT gpo.vendorPoNumber,gpo.vendorPoDate,gpo.vendor.name,gpo.invoicePath,gpo.status"
						+ ",gpo.poNumber.poNumber from GeneratePo gpo"
				+ " WHERE gpo.poNumber.poNumber = :poNumber AND"
				+ " gpo.status IN ('ES','ESAS','ESASIS','ESASISDS',"
				+ "'EC','ECAS','ECASIS','ECASISDS','ECAC','ECACIS','ECACISDS','ECACIC','ECACICDS')")
		List<Object[]> findAllEddPendingPosData(@Param("poNumber") String poNumber);
		
//		@Query("""
//			    SELECT gpo.vendorPoNumber,
//			           gpo.vendorPoDate,
//			           oem.name,
//			           gpo.vendor.name,
//			           gpo.invoicePath,
//			           gpo.status
//			    FROM GeneratePo gpo
//			    JOIN gpo.items item
//			    JOIN item.oem oem
//			    WHERE gpo.poNumber.poNumber = :poNumber
//			      AND gpo.status IN ('ES','ESAS','ESASIS','ESASISDS')
//			""")
//			List<Object[]> findAllEddPendingPosData(@Param("poNumber") String poNumber);
		
		
		
		

		@Query("SELECT vpi.invoiceId,vpi.invoiceNo,vpi.billPath,vpi.status,vpi.invoiceDate,"
				+ "vpi.vendorPoNumber.vendorPoNumber from VendorPoInvoice vpi"
				+ " where vpi.poNumber.poNumber = :poNumber AND vpi.vendorPoNumber.vendorPoNumber = :vendorPoNumber AND"
				+ " vpi.status IN ('ESAS','ESASIS','ESASISDS',"
				+ "'ECAC','ECACIS','ECACISDS',"
				+ "'ECAS','ECASIS','ECASISDS')")
		List<Object[]> findAllAddPendingPosData(@Param("poNumber") String poNumber,@Param("vendorPoNumber") String vendorPoNumber);
		
		
		@Query("SELECT i.inspectionId,i.inspectionDate,i.inspectionPname,i.inspectionType,i.invoiceNo,i.status from Inspection i"
				+ " where i.vendorPoNumber.vendorPoNumber = :vendorPoNumber AND i.invoiceNo = :invoiceNo AND"
				+ " i.status IN ('IS')")
		List<Object[]> findAllInspectionPendingPosData(@Param("vendorPoNumber") String VendorPoNumber,@Param("invoiceNo") String invoiceNo);
		
		
		@Query("SELECT dc.challanNo,dc.challanDate,dc.deliveryType,dc.status from DeliveryChallan dc"
				+ " where dc.poNumber.poNumber = :poNumber AND"
				+ " dc.status IN ('DS')")
		List<Object[]> findAllDcPendingPosData(@Param("poNumber") String poNumber);
		
//		=========================Completed=================================================

		@Query("SELECT gpo.vendorPoNumber,gpo.vendorPoDate,gpo.vendor.name,gpo.invoicePath,gpo.status from GeneratePo gpo"
				+ " WHERE gpo.poNumber.poNumber = :poNumber AND"
				+ " gpo.status IN ('ECACICDC')")
		List<Object[]> findAllEddCompletedPosData(@Param("poNumber") String poNumber);

		@Query("SELECT vpi.invoiceId,vpi.invoiceNo,vpi.billPath,vpi.status from VendorPoInvoice vpi"
				+ " where vpi.poNumber.poNumber = :poNumber AND vpi.vendorPoNumber.vendorPoNumber = :vendorPoNumber AND"
				+ " vpi.status IN ('ECACICDC')")
		List<Object[]> findAllAddCompletedPosData(@Param("poNumber") String poNumber,@Param("vendorPoNumber") String vendorPoNumber);
		
		@Query("SELECT i.inspectionId,i.inspectionDate,i.inspectionType,i.invoiceNo,i.status from Inspection i"
				+ " where i.vendorPoNumber.vendorPoNumber = :vendorPoNumber AND i.invoiceNo = :invoiceNo AND"
				+ " i.status IN ('IC','IS')")
		List<Object[]> findAllInspectionCompletedPosData(@Param("vendorPoNumber") String vendorPoNumber,@Param("invoiceNo") String invoiceNo);
		
		@Query("SELECT dc.challanNo,dc.challanDate,dc.deliveryType,dc.status from DeliveryChallan dc"
				+ " where dc.poNumber.poNumber = :poNumber AND"
				+ " dc.status IN ('DC','DS')")
		List<Object[]> findAllDcCompletedPosData(@Param("poNumber") String poNumber);
		

//		[[[[[[[[[[[[[[[[new code Nikhil]]]]]]]]]]]]]]]]
		
//		List<GeneratePo> findByPoNumber(PurchaseOrder poNumber);
		@Query("SELECT g FROM GeneratePo g WHERE g.poNumber.poNumber = :poNumber")
	    List<GeneratePo> findByPoNumber(@Param("poNumber") String poNumber);
		
		
		boolean existsByVendorPoNumber(String vendorPoNumber);
		
		// 🔹 fetch generated PO by poNumber
		List<GeneratePo> findByPoNumber_PoNumber(String poNumber);
		
}

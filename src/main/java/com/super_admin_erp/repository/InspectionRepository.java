package com.super_admin_erp.repository;

import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.super_admin_erp.model.GeneratePo;
import com.super_admin_erp.model.Inspection;

@Repository
public interface InspectionRepository extends JpaRepository<Inspection, String> {

//	Inspection save(Inspection po);

//	Optional<Inspection> findByGemPoAndReferenceNumber(String gemPo, String referenceNumber);
	
//	Optional<Inspection> findByReferenceNumber(String referenceNumber);

//	 List<Inspection> findByGemPoAndReferenceNumber(String gemPo, String referenceNumber);
//	List<Inspection> findByGemPo(String gemPo);	
	  @Query(value = "SELECT inspection_id FROM inspection ORDER BY CAST(SUBSTRING(inspection_id FROM 2) AS INTEGER) DESC LIMIT 1", nativeQuery = true)
	  String findLastInspectionId();
	  
	  
	  
	  @Query("SELECT DISTINCT g.vendor.vendorId AS vendorId, g.vendor.name AS vendorName " +
	           "FROM VendorPoInvoice g")
	    List<Map<String, Object>> findDistinctVendorsForInspection();
	  
	  
	  
		 @Query("select distinct c.poNumber.poNumber from VendorPoInvoice c where c.vendor.vendorId = :vendor")
		 List<String> findPoNumberByVendor(@Param("vendor") String vendor);
		 
//		 @Query("SELECT  c.vendorPoNumber FROM VendorPoInvoice c WHERE c.poNumber.poNumber = :poNumber ")
//		    List<String> findVendorPoNumberInspection(String poNumber);
		 
//		 @Query("SELECT c.vendorPoNumber.vendorPoNumber FROM VendorPoInvoice c WHERE c.poNumber.poNumber = :poNumber")
//		 List<String> findVendorPoNumberInspection(@Param("poNumber") String poNumber);
//		
		 @Query("""
				    SELECT DISTINCT c.poNumber.poNumber
				    FROM GeneratePo c
				    WHERE c.status IN ('ESAS', 'ECAS', 'ECAC', 'ECASIS', 'ECACIS')
				      AND c.status NOT IN ('ECACIC','ESASIC','ECACICDC')
				""")
				List<String> findCustomerPoNumberInspection();

		 
		 @Query("SELECT  DISTINCT c.vendorPoNumber.vendorPoNumber FROM VendorPoInvoice c WHERE c.poNumber.poNumber = :poNumber"
		 		+ " AND (c.vendorPoNumber.status='ESAS' OR c.vendorPoNumber.status='ECAS' OR c.vendorPoNumber.status='ECAC' OR c.vendorPoNumber.status='ESASIS' OR c.vendorPoNumber.status='ECASIS' "
		 		+ "OR c.vendorPoNumber.status='ECACIS' )")
		 List<String> findVendorPoNumberInspection(@Param("poNumber") String poNumber);
		 
		 
		 
		 @Query("SELECT  c.invoiceNo FROM VendorPoInvoice c WHERE c.vendorPoNumber.vendorPoNumber = :vendorPoNumber ")
		    List<String> findInvoiceNosInspection(String vendorPoNumber);

//		 @Query("SELECT  c.invoiceNo,c.invoiceId FROM VendorPoInvoice c WHERE c.vendorPoNumber.vendorPoNumber = :vendorPoNumber ")
//		    List<String> findInvoiceNosInspectionWithInvoiceId(String vendorPoNumber);
		 
//		 @Query("SELECT c.invoiceId, c.invoiceNo FROM VendorPoInvoice c WHERE c.vendorPoNumber.vendorPoNumber = :vendorPoNumber")
//		 List<Object[]> findInvoiceNosInspectionWithInvoiceId(String vendorPoNumber);
		 
		 @Query("SELECT c.invoiceId, c.invoiceNo FROM VendorPoInvoice c WHERE c.vendorPoNumber.vendorPoNumber = :vendorPoNumber AND (c.status IS NULL OR c.status <> 'IC')")
		 List<Object[]> findInvoiceNosInspectionWithInvoiceId(String vendorPoNumber);
		 
		 
//		 @Query("SELECT i.status from Inspection i where c.vendorPoNumber= :vendorPoNumber")
//		 String inspectionStatus(String vendorPoNumber);
		 
		 @Query("""
				 SELECT new map(
				  i.inspectionId as inspectionId,
				  v.name as vendorName,
				  gp.vendorPoNumber as vendorPoNumber,
				  i.invoiceNo as invoiceNo,
				  i.inspectionDate as inspectionDate,
				  i.inspectionPname as inspectionPname,
				  i.inspectionType as inspectionType,
				  i.status as status
				 )
				 FROM Inspection i
				 LEFT JOIN i.vendor v
				 LEFT JOIN i.vendorPoNumber gp
				 WHERE i.poNumber.poNumber = :poNumber
				 """)
				 List<Map<String,Object>> findInspectionSummary(@Param("poNumber") String poNumber);
}

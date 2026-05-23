package com.super_admin_erp.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.super_admin_erp.dto.PoAnalysisFetchPoOrderAMCDTO;
import com.super_admin_erp.dto.PoAnalysisFetchPoOrderDTO;
import com.super_admin_erp.dto.PurchaseOrderViewDto;
import com.super_admin_erp.dto.PurchaseOrderViewDtoSno;
import com.super_admin_erp.dto.PurchaseOrderViewDtoSnoAmc;

import com.super_admin_erp.model.PoItemAmc;

public interface PurchaseOrderAmcRepository extends JpaRepository<PoItemAmc, String>{

//		Optional<PurchaseOrderItem> findByPoNumber(String poNumber);
	
//	26-08-2025 commented 12:50PM
//	 @Query("SELECT new com.super_admin_erp.dto.PurchaseOrderViewDto( " +
//	           "p.poNumber, p.poDate, p.organisationName,p.organisationType,p.organisationMinistry, p.buyerDesg ,"
//	           + "p.rfpNo,p.rfpFileUploadPath,p.rfpDate,p.bidNo,p.bidFileUploadPath,p.bidDate, p.buyerContact, " +
//	           "i.productName, i.brand,i.brandType,i.catalogueStatus,i.sellingAs, i.model, i.unit, i.quantity, i.unitPrice, i.totalPrice) " +
//	           "FROM PurchaseOrderItem i " +
//	           "JOIN i.purchaseOrder p " +
//	           "WHERE LOWER(i.model) LIKE LOWER(CONCAT('%', :model, '%'))")
//	    List<PurchaseOrderViewDto> findByModelContaining(@Param("model") String model);
	 
	 
//	26-08-2025 commented 12:50PM
//	 @Query("SELECT new com.super_admin_erp.dto.PurchaseOrderViewDto( " +
//	           "p.poNumber, p.poDate, p.organisationName,p.organisationType,p.organisationMinistry, p.buyerDesg,"
//	           + "p.rfpNo,p.rfpFileUploadPath,p.rfpDate,p.bidNo,p.bidFileUploadPath,p.bidDate, p.buyerContact, " +
//	           "i.productName, i.brand,i.brandType,i.catalogueStatus,i.sellingAs, i.model, i.unit, i.quantity, i.unitPrice, i.totalPrice) " +
//	           "FROM PurchaseOrderItem i " +
//	           "JOIN i.purchaseOrder p " +
////	           "WHERE LOWER(i.brand) LIKE LOWER(CONCAT('%', :brand, '%'))")
// "WHERE LOWER(i.brand) LIKE LOWER(CONCAT( :brand, '%'))")
//	    List<PurchaseOrderViewDto> findByBrandContaining(@Param("brand") String brand);
	 
	 
	
	 
//	 26-08-2025 commented 12:50PM
//	 @Query("SELECT new com.super_admin_erp.dto.PurchaseOrderViewDto( " +
//	            "p.poNumber, p.poDate, p.organisationName, p.organisationType, p.organisationMinistry, " +
//	            "p.buyerDesg,"
//	            + "p.rfpNo,p.rfpFileUploadPath,p.rfpDate,p.bidNo,p.bidFileUploadPath,p.bidDate, p.buyerContact, " +
//	            "i.productName, i.brand, i.brandType, i.catalogueStatus, i.sellingAs, i.model, " +
//	            "i.unit, i.quantity, i.unitPrice, i.totalPrice) " +
//	            "FROM PurchaseOrderItem i " +
//	            "JOIN i.purchaseOrder p")
//	 List<PurchaseOrderViewDto> searchByAll(
//		        @Param("model") String model,
//		        @Param("brand") String brand,
//		        @Param("productName") String productName,
//		        @Param("fromDate") String fromDate,
//		        @Param("toDate") String toDate);
	 
	 
	
	 
	 
	 
	 
//	 Perfectly working dont touch
//			@Query(value = """
//				    SELECT 
//				        p.poNumber AS poNumber,
//				        p.poDate AS poDate,
//				        p.organisationName AS organisationName,
//				        p.organisationType AS organisationType,
//				        p.organisationMinistry AS organisationMinistry,
//				        p.buyerDesg AS buyerDesg,
//				        p.buyerContact AS buyerContact,
//				        i.productName AS productName,
//				        i.brand AS brand,
//				        i.brandType AS brandType,
//				        i.catalogueStatus AS catalogueStatus,
//				        i.sellingAs AS sellingAs,
//				        i.model AS model,
//				        i.unit AS unit,
//				        i.quantity AS quantity,
//				        i.unitPrice AS unitPrice,
//				        i.totalPrice AS totalPrice
//				    FROM purchase_order_items i
//				    JOIN purchase_orders p ON i.bidnumber = p.id
//				    WHERE 
//				        (:model IS NULL OR LOWER(i.model) LIKE LOWER(CONCAT('%', :model, '%')))
//				        AND (:brand IS NULL OR LOWER(i.brand) LIKE LOWER(CONCAT('%', :brand, '%')))
//				        AND (:productName IS NULL OR LOWER(i.productName) LIKE LOWER(CONCAT('%', :productName, '%')))
//				        AND (:poNumber IS NULL OR LOWER(p.poNumber) LIKE LOWER(CONCAT('%', :poNumber, '%')))
//				        AND (:fromDate IS NULL OR TO_DATE(TRIM(p.poDate), 'DD-Mon-YYYY') >= TO_DATE(:fromDate, 'DD-MM-YYYY'))
//				        AND (:toDate IS NULL OR TO_DATE(TRIM(p.poDate), 'DD-Mon-YYYY') <= TO_DATE(:toDate, 'DD-MM-YYYY'))
//			        
//				    """, nativeQuery = true)
//				List<PurchaseOrderViewDto> searchByAllFields(
//				    @Param("model") String model,
//				    @Param("brand") String brand,
//				    @Param("productName") String productName,
//				    @Param("poNumber") String poNumber,
//				    @Param("fromDate") String fromDate,
//				    @Param("toDate") String toDate
//				);
//			 Perfectly working dont touch ends here
	 
	 
//	26-08-2025 commented 12:50PM
//	 @Query(value = """
//			    SELECT  
//			        p.poNumber AS poNumber,
//			        p.poDate AS poDate,
//			        p.organisationName AS organisationName,
//			        p.organisationType AS organisationType,
//			        p.organisationMinistry AS organisationMinistry,
//			        p.buyerDesg AS buyerDesg,
//			        p.rfpno as rfpNo,
//			        p.rfpfileuploadpath as rfpFileUploadPath,
//			        p.rfpdate as rfpDate,
//			        p.bidno as bidNo,
//			        p.bidfileuploadpath as bidFileUploadPath,
//			        p.biddate as bidDate,
//			        p.buyerContact AS buyerContact,
//			        i.productName AS productName,
//			        i.brand AS brand,
//			        i.brandType AS brandType,
//			        i.catalogueStatus AS catalogueStatus,
//			        i.sellingAs AS sellingAs,
//			        i.model AS model,
//			        i.unit AS unit,
//			        i.quantity AS quantity,
//			        i.unitPrice AS unitPrice,
//			        i.totalPrice AS totalPrice
//			    FROM purchase_order_items i
//			    JOIN purchase_orders p ON i.bidnumber = p.id
//			    WHERE 
//			        (:model IS NULL OR LOWER(i.model) LIKE LOWER(CONCAT('%', :model, '%')))
//			        AND (:brand IS NULL OR LOWER(i.brand) LIKE LOWER(CONCAT('%', :brand, '%')))
//			        AND (:productName IS NULL OR LOWER(i.productName) LIKE LOWER(CONCAT('%', :productName, '%')))
//			        AND (:poNumber IS NULL OR LOWER(p.poNumber) LIKE LOWER(CONCAT('%', :poNumber, '%')))
//			        AND (:fromDate IS NULL OR TO_DATE(TRIM(p.poDate), 'DD-Mon-YYYY') >= TO_DATE(:fromDate, 'DD-MM-YYYY'))
//			        AND (:toDate IS NULL OR TO_DATE(TRIM(p.poDate), 'DD-Mon-YYYY') <= TO_DATE(:toDate, 'DD-MM-YYYY'))
//		        
//			    """, nativeQuery = true)
//			List<PurchaseOrderViewDto> searchByAllFields(
//			    @Param("model") String model,
//			    @Param("brand") String brand,
//			    @Param("productName") String productName,
//			    @Param("poNumber") String poNumber,
//			    @Param("fromDate") String fromDate,
//			    @Param("toDate") String toDate
//			);
			
//	 @Query(value = """
//			    SELECT 
//			    	 
//			        p.poNumber AS poNumber,
//			        p.poDate AS poDate,
//			        p.organisationName AS organisationName,
//			        p.organisationType AS organisationType,
//			        p.organisationMinistry AS organisationMinistry,
//			        p.buyerDesg AS buyerDesg,
//			        p.rfpno as rfpNo,
//			        p.rfpfileuploadpath as rfpFileUploadPath,
//			        p.rfpdate as rfpDate,
//			        p.bidno as bidNo,
//			        p.bidfileuploadpath as bidFileUploadPath,
//			        p.biddate as bidDate,
//			        p.buyerContact AS buyerContact,
//			        i.productName AS productName,
//			        i.brand AS brand,
//			        i.brandType AS brandType,
//			        i.catalogueStatus AS catalogueStatus,
//			        i.sellingAs AS sellingAs,
//			        i.model AS model,
//			        i.unit AS unit,
//			        i.quantity AS quantity,
//			        i.unitPrice AS unitPrice,
//			        i.totalPrice AS totalPrice,
//			        i.sno AS sno
//			    FROM purchase_order_items i
//			    JOIN purchase_orders p ON i.bidnumber = p.id
//			    WHERE 
//			        (:poNumber IS NULL OR LOWER(p.poNumber) LIKE LOWER(CONCAT('%', :poNumber, '%')))
//			   
//			    """, nativeQuery = true)
//			List<PurchaseOrderViewDtoSnoAmc> searchByAllFieldsGemAmc(
//			    @Param("poNumber") String poNumber
//			);
	 
	 

	 
	 
	 @Query(value = """
			    SELECT 
			    	 
			        p.po_number AS poNumber,
			        p.po_date AS poDate,
			        p.rfp_no as rfpNo,
			        p.rfp_upload_path as rfpFileUploadPath,
			        p.rfp_date as rfpDate,
			        p.bid_no as bidNo,
			        p.bid_upload_path as bidFileUploadPath,
			        p.bid_date as bidDate,
			        p.service_start_date as serviceStartDate,
			        p.service_end_date as serviceEndDate,
			        c.customer_name as customerName,
			        c.customer_type as customerType,
			        i.po_item_id as poItemId,
			        i.sno as sno,
			        i.description as description,
			        i.quantity as quantity,
			        i.unit_price as unitPrice
			    FROM po_item_amc i
			    JOIN purchase_order p ON i.po_number = p.po_number
			    JOIN customer_master c ON p.customer_id = c.customer_id
			    WHERE 
			        (:poNumber IS NULL OR LOWER(p.po_number) LIKE LOWER(CONCAT('%', :poNumber, '%')))
			   
			    """, nativeQuery = true)
			List<PoAnalysisFetchPoOrderAMCDTO> searchByAllFieldsGemAmcNew(
			    @Param("poNumber") String poNumber
			);
	 
	 
	 
	 
//	 working perfect for line item bifurcation details show
//	 @Query(value = """
//			    SELECT 
//			    	 
//			        p.poNumber AS poNumber,
//			        p.poDate AS poDate,
//			        p.organisationName AS organisationName,
//			        p.organisationType AS organisationType,
//			        p.organisationMinistry AS organisationMinistry,
//			        p.buyerDesg AS buyerDesg,
//			        p.rfpno as rfpNo,
//			        p.rfpfileuploadpath as rfpFileUploadPath,
//			        p.rfpdate as rfpDate,
//			        p.bidno as bidNo,
//			        p.bidfileuploadpath as bidFileUploadPath,
//			        p.biddate as bidDate,
//			        p.buyerContact AS buyerContact,
//			        i.productName AS productName,
//			        i.brand AS brand,
//			        i.brandType AS brandType,
//			        i.catalogueStatus AS catalogueStatus,
//			        i.sellingAs AS sellingAs,
//			        i.model AS model,
//			        i.unit AS unit,
//			        i.quantity AS quantity,
//			        i.unitPrice AS unitPrice,
//			        i.totalPrice AS totalPrice,
//			        i.sno AS sno
//			    FROM purchase_order_items i
//			    JOIN purchase_orders p ON i.bidnumber = p.id
//			    WHERE 
//			        (:poNumber IS NULL OR LOWER(p.poNumber) LIKE LOWER(CONCAT('%', :poNumber, '%')))
//			   
//			    """, nativeQuery = true)
//			List<PurchaseOrderViewDtoSno> searchByAllFieldsGem(
//			    @Param("poNumber") String poNumber
//			);
	
//	@Query(value = "SELECT po_item_id FROM po_item_amc ORDER BY po_item_id DESC LIMIT 1", nativeQuery = true)
//    String findLastPoAmcItemId();
	
	@Query(value = "SELECT po_item_id FROM po_item_amc ORDER BY CAST(SUBSTRING(po_item_id FROM 3) AS INTEGER) DESC LIMIT 1", nativeQuery = true)
String findLastPoAmcItemId();
	
	@Query(value = """
		    SELECT po_item_id
		    FROM po_item_amc
		    WHERE po_item_id LIKE CONCAT(:poNumber, '%')
		    ORDER BY CAST(SUBSTRING(po_item_id FROM LENGTH(:poNumber) + 1) AS INTEGER) DESC
		    LIMIT 1
		""", nativeQuery = true)
		String findLastPoItemAmcId(@Param("poNumber") String poNumber);

	List<PoItemAmc> findByPurchaseOrder_PoNumber(String poNumber);
			
}



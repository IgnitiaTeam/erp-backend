package com.super_admin_erp.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.super_admin_erp.dto.PoAnalysisFetchPoOrderDTO;
import com.super_admin_erp.dto.PoAnalysisFetchPoOrderNewDto;
import com.super_admin_erp.dto.PoAnalysisUpdateFetchPoOrderNewDto;
import com.super_admin_erp.dto.PurchaseOrderViewDto;
import com.super_admin_erp.dto.PurchaseOrderViewDtoSno;
import com.super_admin_erp.model.PoItem;

public interface PurchaseOrderItemRepository extends JpaRepository<PoItem, String>{

//		Optional<PurchaseOrderItem> findByPoNumber(String poNumber);

//	26-08-2025 commented 12:50PM
//	 @Query("SELECT new com.super_admin_erp.dto.PurchaseOrderViewDto( " +
//	           "p.poNumber, p.poDate, p.orgName,p.orgType,p.orgMinistry, p.buyerDesg ,"
//	           + "p.rfpNo,p.rfpFileUploadPath,p.rfpDate,p.bidNo,p.bidFileUploadPath,p.bidDate, p.buyerContact, " +
//	           "i.productName, i.brand,i.brandType,i.catalogueStatus,i.sellingAs, i.model, i.unit, i.quantity, i.unitPrice, i.totalPrice) " +
//	           "FROM PurchaseOrderItem i " +
//	           "JOIN i.purchaseOrder p " +
//	           "WHERE LOWER(i.model) LIKE LOWER(CONCAT('%', :model, '%'))")
//	    List<PurchaseOrderViewDto> findByModelContaining(@Param("model") String model);
	 
	 
//	 26-08-2025 commented 12:50PM
//	 @Query("SELECT new com.super_admin_erp.dto.PurchaseOrderViewDto( " +
//	           "p.poNumber, p.poDate, p.organisationName,p.organisationType,p.organisationMinistry, p.buyerDesg,"
//	           + "p.rfpNo,p.rfpFileUploadPath,p.rfpDate,p.bidNo,p.bidFileUploadPath,p.bidDate, p.buyerContact, " +
//	           "i.productName, i.brand,i.brandType,i.catalogueStatus,i.sellingAs, i.model, i.unit, i.quantity, i.unitPrice, i.totalPrice) " +
//	           "FROM PurchaseOrderItem i " +
//	           "JOIN i.purchaseOrder p " +
////	           "WHERE LOWER(i.brand) LIKE LOWER(CONCAT('%', :brand, '%'))")
// "WHERE LOWER(i.brand) LIKE LOWER(CONCAT( :brand, '%'))")
//	    List<PurchaseOrderViewDto> findByBrandContaining(@Param("brand") String brand);
	 
	 
	
	 
//	26-08-2025 commented 12:50PM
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
	 
	 
//	 SHUBHAM ORIGNAL VIEW PO
//	 26-08-2025 commented 12:50PM
//	@Query(value = """
//			    SELECT  
//			        p.po_number AS poNumber,
//			        p.po_ate AS poDate,
//			        p.org_Name AS organisationName,
//			        p.org_Type AS organisationType,
//			        p.org_Ministry AS organisationMinistry,
//			        p.buyer_Desg AS buyerDesg,
//			        p.rf_pno as rfpNo,
//			        p.rfp_upload_path as rfpFileUploadPath,
//			        p.rfp_date as rfpDate,
//			        p.bid_no as bidNo,
//			        p.bid_upload_path as bidFileUploadPath,
//			        p.bid_date as bidDate,
//			        p.buyer_Contact AS buyerContact,
//			        i.description AS description,
//			        i.unit AS unit,
//			        i.quantity AS quantity,
//			        i.unit_price AS unitPrice,
//			        i.total_price AS totalPrice
//			    FROM po_item i
//			    JOIN purchase_order p ON i.po_number = p.po_number
//			    WHERE 
//			        (:description IS NULL OR LOWER(i.description) LIKE LOWER(CONCAT('%', :description, '%')))
//		        AND (:fromDate IS NULL OR p.po_date >= TO_DATE(:fromDate, 'DD-MM-YYYY'))
//	 		 	AND (:toDate IS NULL OR p.po_date <= TO_DATE(:toDate, 'DD-MM-YYYY'))
//			    """, nativeQuery = true)
//			List<PurchaseOrderViewDto> searchByAllFieldsOrignal(
//			    @Param("model") String description,
//			    @Param("brand") String brand,
//			    @Param("productName") String productName,
//			    @Param("poNumber") String poNumber,
//			    @Param("fromDate") String fromDate,
//			    @Param("toDate") String toDate
//			);
//	 SHUBHAM VIEW PO ORIGNAL ENDS HERE
	 
	 
//	 26-08-2025 commented 12:50PM
	@Query(value = """
		    SELECT  
		        p.po_number AS poNumber,
		        p.po_ate AS poDate,
		        p.org_Name AS organisationName,
		        p.org_Type AS organisationType,
		        p.org_Ministry AS organisationMinistry,
		        p.buyer_Desg AS buyerDesg,
		        p.rf_pno as rfpNo,
		        p.rfp_upload_path as rfpFileUploadPath,
		        p.rfp_date as rfpDate,
		        p.bid_no as bidNo,
		        p.bid_upload_path as bidFileUploadPath,
		        p.bid_date as bidDate,
		        p.buyer_Contact AS buyerContact,
		        i.description AS description,
		        i.unit AS unit,
		        i.quantity AS quantity,
		        i.unit_price AS unitPrice,
		        i.total_price AS totalPrice
	    FROM po_item i
		    JOIN purchase_order p ON i.po_number = p.po_number
		    WHERE 
		        (:description IS NULL OR LOWER(i.description) LIKE LOWER(CONCAT('%', :description, '%')))
	        AND (:fromDate IS NULL OR p.po_date >= TO_DATE(:fromDate, 'DD-MM-YYYY'))
 		 	AND (:toDate IS NULL OR p.po_date <= TO_DATE(:toDate, 'DD-MM-YYYY'))
		    """, nativeQuery = true)
		
			List<PurchaseOrderViewDto> searchByAllFields(
			    @Param("model") String description,
			    @Param("brand") String brand,
			    @Param("productName") String productName,
			    @Param("poNumber") String poNumber,
			    @Param("fromDate") String fromDate,
			    @Param("toDate") String toDate
			);
	 
	 
	 
	 
	 
			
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
//	 above code is orignal working 
	 
	 
//	 shubham new code
//	 26-08-2025 commented 12:50PM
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
			        p.start_date as startDate,
			        p.end_date as endDate,
			        c.customer_name as customerName,
			        c.customer_type as customerType,
			      
			        i.description AS description,
			          i.po_item_id as poItemId,
			        i.unit AS unit,
			        i.quantity AS quantity,
			        i.unit_price AS unitPrice,
			        i.total_price AS totalPrice,
			        i.sno AS sno,
			        i.analyse_item as analyseItem,
			        i.gen_item as genItem,
			        i.analyse_item_check as analyseItemCheck,
			        i.gen_item_check as genItemCheck,
			        p.tax_type as taxType,
			        p.tax_per as taxPer,
			        p.tax_value as taxValue,
			        p.tot_amt_with_tax as totAmtWithTax
			    FROM po_item i
			    JOIN purchase_order p ON i.po_number = p.po_number
			    JOIN customer_master c ON p.customer_id = c.customer_id
			    WHERE 
			        (:poNumber IS NULL OR LOWER(p.po_number) LIKE LOWER(CONCAT('%', :poNumber, '%')))
			   
			    """, nativeQuery = true)
			List<PoAnalysisFetchPoOrderDTO> searchByAllFieldsGemorignal100(
			    @Param("poNumber") String poNumber
			);
	 
	 
	 
	 
	 
	 
	 @Query(value = """
			    SELECT 
			        p.po_number AS poNumber,
			        p.po_date AS poDate,
			        p.rfp_no AS rfpNo,
			        p.rfp_upload_path AS rfpFileUploadPath,
			        p.rfp_date AS rfpDate,
			        p.bid_no AS bidNo,
			        p.bid_upload_path AS bidFileUploadPath,
			        p.bid_date AS bidDate,
			        p.start_date AS startDate,
			        p.end_date AS endDate,
			        c.customer_name AS customerName,
			        c.customer_type AS customerType,
			        i.po_item_id as poItemId,
			          i.description AS description,
			        i.unit AS unit,
			        i.unit_price AS unitPrice,
			        SUM(CAST(i.quantity AS numeric))::text AS quantity,
	 				SUM(CAST(i.total_price AS numeric))::text AS totalPrice,
			        MIN(i.sno) AS sno,                 -- optional: pick any one sno
			        MAX(i.analyse_item) AS analyseItem,
			        MAX(i.gen_item) AS genItem,
			        MAX(i.analyse_item_check) AS analyseItemCheck,
			        MAX(i.gen_item_check) AS genItemCheck,
			        p.tax_type AS taxType,
			        p.tax_per AS taxPer,
			        p.tax_value AS taxValue,
			        p.tot_amt_with_tax AS totAmtWithTax
			    FROM po_item i
			    JOIN purchase_order p ON i.po_number = p.po_number
			    JOIN customer_master c ON p.customer_id = c.customer_id
			    WHERE (:poNumber IS NULL OR LOWER(p.po_number) LIKE LOWER(CONCAT('%', :poNumber, '%')))
			    GROUP BY 
			        p.po_number,
			        p.po_date,
			        p.rfp_no,
			        p.rfp_upload_path,
			        p.rfp_date,
			        p.bid_no,
			        p.bid_upload_path,
			        p.bid_date,
			        p.start_date,
			        p.end_date,
			        c.customer_name,
			        c.customer_type,
			        i.po_item_id,
			        i.description,
			        i.unit,
			        i.unit_price,
			        p.tax_type,
			        p.tax_per,
			        p.tax_value,
			        p.tot_amt_with_tax
			    ORDER BY p.po_number, i.description
			    """, nativeQuery = true)
			List<PoAnalysisFetchPoOrderDTO> searchByAllFieldsGemOldCurrent(
			    @Param("poNumber") String poNumber
			);
	 
	 
	 
	 
	 @Query(value = """
			    SELECT 
			        p.po_number AS poNumber,
			        p.po_date AS poDate,
			        p.rfp_no AS rfpNo,
			        p.rfp_upload_path AS rfpFileUploadPath,
			        p.rfp_date AS rfpDate,
			        p.bid_no AS bidNo,
			        p.bid_upload_path AS bidFileUploadPath,
			        p.bid_date AS bidDate,
			        p.start_date AS startDate,
			        p.end_date AS endDate,
			        c.customer_name AS customerName,
			        c.customer_type AS customerType,
			            i.po_item_id as poItemId,
			      
			        i.description AS description,
			      i.unit AS unit,
			        i.unit_price AS unitPrice,
			        SUM(CAST(i.quantity AS numeric))::text AS quantity,
	 				SUM(CAST(i.total_price AS numeric))::text AS totalPrice,
			        MIN(i.sno) AS sno,                 -- optional: pick any one sno
			        MAX(i.analyse_item) AS analyseItem,
			        MAX(i.gen_item) AS genItem,
			        MAX(i.analyse_item_check) AS analyseItemCheck,
			        MAX(i.gen_item_check) AS genItemCheck,
			        p.tax_type AS taxType,
			        p.tax_per AS taxPer,
			        p.tax_value AS taxValue,
			        p.tot_amt_with_tax AS totAmtWithTax
			    FROM po_item i
			    JOIN purchase_order p ON i.po_number = p.po_number
			    JOIN customer_master c ON p.customer_id = c.customer_id
			    WHERE (:poNumber IS NULL OR LOWER(p.po_number) LIKE LOWER(CONCAT('%', :poNumber, '%')))
			    GROUP BY 
			        p.po_number,
			        p.po_date,
			        p.rfp_no,
			        p.rfp_upload_path,
			        p.rfp_date,
			        p.bid_no,
			        p.bid_upload_path,
			        p.bid_date,
			        p.start_date,
			        p.end_date,
			        c.customer_name,
			        c.customer_type,
			       i.po_item_id,
			       i.description,
			   
			       
			      
			        p.tax_type,
			        p.tax_per,
			        p.tax_value,
			        p.tot_amt_with_tax
			    ORDER BY p.po_number, i.description
			    """, nativeQuery = true)
			List<PoAnalysisFetchPoOrderDTO> searchByAllFieldsGemOldCurrent2(
			    @Param("poNumber") String poNumber
			);
//	 
	 
	 @Query(value = """
			    SELECT DISTINCT ON (LOWER(TRIM(i.description)), i.unit_price)
			        p.po_number AS poNumber,
			        p.po_date AS poDate,
			        p.rfp_no AS rfpNo,
			        p.rfp_upload_path AS rfpFileUploadPath,
			        p.rfp_date AS rfpDate,
			        p.bid_no AS bidNo,
			        p.bid_upload_path AS bidFileUploadPath,
			        p.bid_date AS bidDate,
			        p.start_date AS startDate,
			        p.end_date AS endDate,
			        c.customer_name AS customerName,
			        c.customer_type AS customerType,
			       
			        i.description AS description,
			         i.po_item_id AS poItemId,
			        i.unit AS unit,
			        i.quantity AS quantity,
			        i.unit_price AS unitPrice,
			        i.total_price AS totalPrice,
			        i.sno AS sno,
			        i.analyse_item AS analyseItem,
			        i.gen_item AS genItem,
			        i.analyse_item_check AS analyseItemCheck,
			        i.gen_item_check AS genItemCheck,
			        p.tax_type AS taxType,
			        p.tax_per AS taxPer,
			        p.tax_value AS taxValue,
			        p.tot_amt_with_tax AS totAmtWithTax
			    FROM po_item i
			    JOIN purchase_order p ON i.po_number = p.po_number
			    JOIN customer_master c ON p.customer_id = c.customer_id
			    WHERE 
			        (:poNumber IS NULL OR LOWER(p.po_number) LIKE LOWER(CONCAT('%', :poNumber, '%')))
			    ORDER BY 
			        LOWER(TRIM(i.description)), 
			        i.unit_price, 
			        i.sno
			    """, nativeQuery = true)
			List<PoAnalysisFetchPoOrderDTO> searchByAllFieldsGemOLDCUrrrent3(
			    @Param("poNumber") String poNumber
			);
	 
	 
	 
	 
	 
	 @Query(value = """
			    SELECT DISTINCT ON (LOWER(TRIM(i.description)), i.unit_price)
			        p.po_number AS poNumber,
			        p.po_date AS poDate,
			        p.rfp_no AS rfpNo,
			        p.rfp_upload_path AS rfpFileUploadPath,
			        p.rfp_date AS rfpDate,
			        p.bid_no AS bidNo,
			        p.bid_upload_path AS bidFileUploadPath,
			        p.bid_date AS bidDate,
			        p.start_date AS startDate,
			        p.end_date AS endDate,
			        c.customer_name AS customerName,
			        c.customer_type AS customerType,

			        i.description AS description,
			        i.po_item_id AS poItemId,
			        i.unit AS unit,
			        
			        -- sum of all quantities with same description + unit_price
			        (
			            SELECT SUM(CAST(i2.quantity AS numeric))
			            FROM po_item i2
			            WHERE LOWER(TRIM(i2.description)) = LOWER(TRIM(i.description))
			              AND i2.unit_price = i.unit_price
			               AND i2.po_number = i.po_number
			        )::text AS quantity,

			        i.unit_price AS unitPrice,
			        (
			            SELECT SUM(CAST(i2.total_price AS numeric))
			            FROM po_item i2
			            WHERE LOWER(TRIM(i2.description)) = LOWER(TRIM(i.description))
			              AND i2.unit_price = i.unit_price
			               AND i2.po_number = i.po_number
			        )::text AS totalPrice,

			        i.sno AS sno,
			        i.analyse_item AS analyseItem,
			        i.gen_item AS genItem,
			        i.analyse_item_check AS analyseItemCheck,
			        i.gen_item_check AS genItemCheck,
			        p.tax_type AS taxType,
			        p.tax_per AS taxPer,
			        p.tax_value AS taxValue,
			        p.tot_amt_with_tax AS totAmtWithTax
			    FROM po_item i
			    JOIN purchase_order p ON i.po_number = p.po_number
			    JOIN customer_master c ON p.customer_id = c.customer_id
			    WHERE 
			        (:poNumber IS NULL OR LOWER(p.po_number) LIKE LOWER(CONCAT('%', :poNumber, '%')))
			    ORDER BY 
			        LOWER(TRIM(i.description)), 
			        i.unit_price, 
			        i.sno
			    """, nativeQuery = true)
			List<PoAnalysisFetchPoOrderDTO> searchByAllFieldsGemORIGNALSHubham3NovCommented(
			    @Param("poNumber") String poNumber
			);
	 
	 @Query(value = """
			    SELECT DISTINCT ON (LOWER(TRIM(i.description)), i.unit_price)
			        p.po_number AS poNumber,
			        p.po_date AS poDate,
			        p.rfp_no AS rfpNo,
			        p.rfp_upload_path AS rfpFileUploadPath,
			        p.rfp_date AS rfpDate,
			        p.bid_no AS bidNo,
			        p.bid_upload_path AS bidFileUploadPath,
			        p.bid_date AS bidDate,
			        p.start_date AS startDate,
			        p.end_date AS endDate,
			        c.customer_name AS customerName,
			        c.customer_type AS customerType,

			        i.description AS description,
			        i.po_item_id AS poItemId,
			        i.unit AS unit,
			        
			        -- sum of all quantities with same description + unit_price
			        (
			            SELECT SUM(CAST(i2.quantity AS numeric))
			            FROM po_item i2
			            WHERE LOWER(TRIM(i2.description)) = LOWER(TRIM(i.description))
			              AND i2.unit_price = i.unit_price
			               AND i2.po_number = i.po_number
			        )::text AS quantity,

			        i.unit_price AS unitPrice,
			        (
			            SELECT SUM(CAST(i2.total_price AS numeric))
			            FROM po_item i2
			            WHERE LOWER(TRIM(i2.description)) = LOWER(TRIM(i.description))
			              AND i2.unit_price = i.unit_price
			               AND i2.po_number = i.po_number
			        )::text AS totalPrice,

			        i.sno AS sno,
			        i.analyse_item AS analyseItem,
			        i.gen_item AS genItem,
			        i.analyse_item_check AS analyseItemCheck,
			        i.gen_item_check AS genItemCheck,
			        p.tax_type AS taxType,
			        p.tax_per AS taxPer,
			        p.tax_value AS taxValue,
			        p.tot_amt_with_tax AS totAmtWithTax
			    FROM po_item i
			    JOIN purchase_order p ON i.po_number = p.po_number
			    JOIN customer_master c ON p.customer_id = c.customer_id
			    WHERE 
			        (:poNumber IS NULL OR LOWER(p.po_number) LIKE LOWER(CONCAT('%', :poNumber, '%')))
			    ORDER BY 
			        LOWER(TRIM(i.description)), 
			        i.unit_price, 
			        i.sno
			    """, nativeQuery = true)
			List<PoAnalysisFetchPoOrderDTO> searchByAllFieldsGemMerge(
			    @Param("poNumber") String poNumber
			);
	 
	 
	 
	 @Query(value = """
			    SELECT 
			        p.po_number AS poNumber,
			        p.po_date AS poDate,
			        p.rfp_no AS rfpNo,
			        p.rfp_upload_path AS rfpFileUploadPath,
			        p.rfp_date AS rfpDate,
			        p.bid_no AS bidNo,
			        p.bid_upload_path AS bidFileUploadPath,
			        p.bid_date AS bidDate,
			        p.start_date AS startDate,
			        p.end_date AS endDate,
			        c.customer_name AS customerName,
			        c.customer_type AS customerType,

			        STRING_AGG(DISTINCT TRIM(i.description), ', ') AS description, 
			        i.po_item_id AS poItemId,

			        i.unit_price AS unitPrice,
			        i.sno AS sno,
			        
			        SUM(CAST(i.quantity AS numeric))::text AS quantity,
			        SUM(CAST(i.total_price AS numeric))::text AS totalPrice,

			        p.tax_type AS taxType,
			        p.tax_per AS taxPer,
			        p.tax_value AS taxValue,
			        p.tot_amt_with_tax AS totAmtWithTax

			    FROM po_item i
			    JOIN purchase_order p ON i.po_number = p.po_number
			    JOIN customer_master c ON p.customer_id = c.customer_id

			    WHERE 
			        (:poNumber IS NULL OR LOWER(p.po_number) LIKE LOWER(CONCAT('%', :poNumber, '%')))

			    GROUP BY 
			        p.po_number,
			        p.po_date,
			        p.rfp_no,
			        p.rfp_upload_path,
			        p.rfp_date,
			        p.bid_no,
			        p.bid_upload_path,
			        p.bid_date,
			        p.start_date,
			        p.end_date,
			        c.customer_name,
			        c.customer_type,
			        i.unit_price,
			        i.sno,
			        i.po_item_id,
			        p.tax_type,
			        p.tax_per,
			        p.tax_value,
			        p.tot_amt_with_tax

			    ORDER BY 
			        p.po_number,
			        i.unit_price
			       
			    """, nativeQuery = true)
			List<PoAnalysisFetchPoOrderNewDto> searchByAllFieldsGem(@Param("poNumber") String poNumber);
	 
	 
	 
	 @Query(value = """
			    SELECT 
			        p.po_number AS poNumber,
			        
			        -- Fields from merge_purchase_order
			        po.po_date AS poDate,
			        po.rfp_no AS rfpNo,
			        po.rfp_upload_path AS rfpFileUploadPath,
			        po.rfp_date AS rfpDate,
			        po.bid_no AS bidNo,
			        po.bid_upload_path AS bidFileUploadPath,
			        po.bid_date AS bidDate,
			        po.start_date AS startDate,
			        po.end_date AS endDate,
			        c.customer_name AS customerName,
			        c.customer_type AS customerType,

			        -- Fields replaced from merge_po_item
			        STRING_AGG(DISTINCT TRIM(i.description), ', ') AS description, 
			        i.po_item_id AS poItemId,
			        i.unit_price AS unitPrice,
			        i.sno AS sno,
			        SUM(CAST(i.quantity AS numeric))::text AS quantity,
			        SUM(CAST(i.total_price AS numeric))::text AS totalPrice,

			        -- Tax and total amount from merge_purchase_order
			        po.tax_type AS taxType,
			        po.tax_per AS taxPer,
			        po.tax_value AS taxValue,
			        po.tot_amt_with_tax AS totAmtWithTax

			    FROM merge_po_item i
    JOIN merge_purchase_order p ON i.po_number = p.po_number
    JOIN purchase_order po ON p.po_number = po.po_number
    JOIN customer_master c ON po.customer_id = c.customer_id

			    WHERE 
			        (:poNumber IS NULL OR LOWER(p.po_number) LIKE LOWER(CONCAT('%', :poNumber, '%')))

			    GROUP BY 
			        p.po_number,
			        po.po_date,
			        po.rfp_no,
			        po.rfp_upload_path,
			        po.rfp_date,
			        po.bid_no,
			        po.bid_upload_path,
			        po.bid_date,
			        po.start_date,
			        po.end_date,
			        c.customer_name,
			        c.customer_type,
			        i.unit_price,
			        i.sno,
			        i.po_item_id,
			        po.tax_type,
			        po.tax_per,
			        po.tax_value,
			        po.tot_amt_with_tax

			    ORDER BY 
			        p.po_number,
			        i.unit_price
			    """, nativeQuery = true)
			List<PoAnalysisFetchPoOrderNewDto> searchByAllFieldsGemCombine(@Param("poNumber") String poNumber);
	 
	 @Query(value = """
			    SELECT 
			        p.po_number AS poNumber,
			        p.po_date AS poDate,
			        p.rfp_no AS rfpNo,
			        p.rfp_upload_path AS rfpFileUploadPath,
			        p.rfp_date AS rfpDate,
			        p.bid_no AS bidNo,
			        p.bid_upload_path AS bidFileUploadPath,
			        p.bid_date AS bidDate,
			        p.start_date AS startDate,
			        p.end_date AS endDate,
			        c.customer_name AS customerName,
			        c.customer_type AS customerType,

			        STRING_AGG(DISTINCT TRIM(i.description), ', ') AS description, 
			        i.po_item_id AS poItemId,

			        i.unit_price AS unitPrice,
			        i.sno AS sno,
			        
			        SUM(CAST(i.quantity AS numeric))::text AS quantity,
			        SUM(CAST(i.total_price AS numeric))::text AS totalPrice,

			        p.tax_type AS taxType,
			        p.tax_per AS taxPer,
			        p.tax_value AS taxValue,
			        p.tot_amt_with_tax AS totAmtWithTax

			    FROM po_item i
			    JOIN purchase_order p ON i.po_number = p.po_number
			    JOIN customer_master c ON p.customer_id = c.customer_id

			    WHERE 
			        (:poNumber IS NULL OR LOWER(p.po_number) LIKE LOWER(CONCAT('%', :poNumber, '%')))

			    GROUP BY 
			        p.po_number,
			        p.po_date,
			        p.rfp_no,
			        p.rfp_upload_path,
			        p.rfp_date,
			        p.bid_no,
			        p.bid_upload_path,
			        p.bid_date,
			        p.start_date,
			        p.end_date,
			        c.customer_name,
			        c.customer_type,
			        i.unit_price,
			        i.sno,
			        i.po_item_id,
			        p.tax_type,
			        p.tax_per,
			        p.tax_value,
			        p.tot_amt_with_tax

			    ORDER BY 
			        p.po_number,
			        i.unit_price
			       
			    """, nativeQuery = true)
			List<PoAnalysisUpdateFetchPoOrderNewDto> searchByAllFieldsGemUpdate(@Param("poNumber") String poNumber);
//	 @Query(value = """
//			    SELECT 
//			        p.po_number AS poNumber,
//			        p.po_date AS poDate,
//			        p.rfp_no AS rfpNo,
//			        p.rfp_upload_path AS rfpFileUploadPath,
//			        p.rfp_date AS rfpDate,
//			        p.bid_no AS bidNo,
//			        p.bid_upload_path AS bidFileUploadPath,
//			        p.bid_date AS bidDate,
//			        p.start_date AS startDate,
//			        p.end_date AS endDate,
//			        c.customer_name AS customerName,
//			        c.customer_type AS customerType,
//
//			        STRING_AGG(DISTINCT TRIM(i.description), ', ') AS description,
//			        STRING_AGG(DISTINCT i.sno::text, ', ') AS snoList,
//			        STRING_AGG(DISTINCT i.unit, ', ') AS unit,
//			        i.unit_price AS unitPrice,
//			        SUM(CAST(i.quantity AS numeric))::text AS quantity,
//			        SUM(CAST(i.total_price AS numeric))::text AS totalPrice,
//
//			        p.tax_type AS taxType,
//			        p.tax_per AS taxPer,
//			        p.tax_value AS taxValue,
//			        p.tot_amt_with_tax AS totAmtWithTax
//
//			    FROM po_item i
//			    JOIN purchase_order p ON i.po_number = p.po_number
//			    JOIN customer_master c ON p.customer_id = c.customer_id
//
//			    WHERE 
//			        (:poNumber IS NULL OR LOWER(p.po_number) LIKE LOWER(CONCAT('%', :poNumber, '%')))
//
//			    GROUP BY 
//			        p.po_number,
//			        p.po_date,
//			        p.rfp_no,
//			        p.rfp_upload_path,
//			        p.rfp_date,
//			        p.bid_no,
//			        p.bid_upload_path,
//			        p.bid_date,
//			        p.start_date,
//			        p.end_date,
//			        c.customer_name,
//			        c.customer_type,
//			        i.unit_price,
//			        p.tax_type,
//			        p.tax_per,
//			        p.tax_value,
//			        p.tot_amt_with_tax
//
//			    ORDER BY 
//			        p.po_number,
//			        i.unit_price
//			    """, nativeQuery = true)
//			List<PoAnalysisFetchPoOrderNewDto> searchByAllFieldsGem(@Param("poNumber") String poNumber);


//	 
	 
//	 @Query(value = """
//			    SELECT DISTINCT ON (LOWER(TRIM(i.description)), i.unit_price)
//			        p.po_number AS poNumber,
//			        p.po_date AS poDate,
//			        p.rfp_no AS rfpNo,
//			        p.rfp_upload_path AS rfpFileUploadPath,
//			        p.rfp_date AS rfpDate,
//			        p.bid_no AS bidNo,
//			        p.bid_upload_path AS bidFileUploadPath,
//			        p.bid_date AS bidDate,
//			        p.start_date AS startDate,
//			        p.end_date AS endDate,
//			        c.customer_name AS customerName,
//			        c.customer_type AS customerType,
//			 
//			        i.description AS description,
//			        i.po_item_id AS poItemId,
//			        i.unit AS unit,
//			        -- sum of all quantities with same description + unit_price
//			        (
//			            SELECT SUM(CAST(i2.quantity AS numeric))
//			            FROM po_item i2
//			            WHERE LOWER(TRIM(i2.description)) = LOWER(TRIM(i.description))
//			              AND i2.unit_price = i.unit_price
//			        )::text AS quantity,
//			 
//			        i.unit_price AS unitPrice,
//			        (
//			            SELECT SUM(CAST(i2.total_price AS numeric))
//			            FROM po_item i2
//			            WHERE LOWER(TRIM(i2.description)) = LOWER(TRIM(i.description))
//			              AND i2.unit_price = i.unit_price
//			        )::text AS totalPrice,
//			 
//			        i.sno AS sno,
//			        i.analyse_item AS analyseItem,
//			        i.gen_item AS genItem,
//			        i.analyse_item_check AS analyseItemCheck,
//			        i.gen_item_check AS genItemCheck,
//			        p.tax_type AS taxType,
//			        p.tax_per AS taxPer,
//			        p.tax_value AS taxValue,
//			        p.tot_amt_with_tax AS totAmtWithTax
//			    FROM po_item i
//			    JOIN purchase_order p ON i.po_number = p.po_number
//			    JOIN customer_master c ON p.customer_id = c.customer_id
//			    WHERE 
//			        (:poNumber IS NULL OR LOWER(p.po_number) LIKE LOWER(CONCAT('%', :poNumber, '%')))
//			    ORDER BY 
//			        LOWER(TRIM(i.description)), 
//			        i.unit_price, 
//			        i.sno
//			    """, nativeQuery = true)
//	 List<PoAnalysisFetchPoOrderDTO> searchByAllFieldsGem(
//			 @Param("poNumber") String poNumber
//			 );
//	 
////	 
//	 
	 
	 
	 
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
		
	 
	 
	 List<PoItem> findByPurchaseOrder_PoNumber(String poNumber);
	  List<PoItem> findByPurchaseOrderPoNumber(String poNumber);
	  
	  
//	  @Query(value = "SELECT (max(CAST(SUBSTRING(po_item_id FROM 3) AS INTEGER))+1)::varchar FROM po_item where po_number = :poNumber", nativeQuery = true)
//String findLastPoItemId(@Param("poNumber") String poNumber);
	  
	  @Query("""
			  SELECT MAX(p.poItemId)
			  FROM PoItem p
			  WHERE p.purchaseOrder.poNumber = :poNumber
			  AND p.poItemId LIKE 'PO%'
			  """)
			  String findLastPoItemId(@Param("poNumber") String poNumber);

	  
	//  @Query(value = "SELECT po_item_id FROM po_item ORDER BY CAST(SUBSTRING(po_item_id FROM 3) AS INTEGER) DESC LIMIT 1", nativeQuery = true)
//String findLastPoItemId();
	  
//		@Query(value = "SELECT po_item_id FROM po_item ORDER BY po_item_id DESC LIMIT 1", nativeQuery = true)
//	    String findLastPoItemId();
		
	  
	  @Query(value = """
			    SELECT po_item_id
			    FROM po_item
			    WHERE po_item_id LIKE 'PO%'
			    ORDER BY CAST(SUBSTRING(po_item_id FROM 3) AS INTEGER) DESC
			    LIMIT 1
			""", nativeQuery = true)
			String findLastPoItemIdGlobal();

		
		
}



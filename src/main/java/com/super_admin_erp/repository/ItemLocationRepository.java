//package com.super_admin_erp.repository;
//
//import com.super_admin_erp.model.ItemLocation;
//import com.super_admin_erp.model.ItemLocationId;
//import com.super_admin_erp.dto.AvailableTaskDto;
//import com.super_admin_erp.dto.EngineerTaskDto;
//import com.super_admin_erp.dto.EngineerTaskItemDetailDto;
//
//// ... (omitted imports for brevity) ...
//import org.springframework.data.jpa.repository.JpaRepository;
//import org.springframework.data.jpa.repository.Modifying;
//import org.springframework.data.jpa.repository.Query;
//import org.springframework.data.repository.query.Param;
//import org.springframework.stereotype.Repository;
//import org.springframework.transaction.annotation.Transactional;
//
//import java.time.LocalDate;
//import java.util.List;
//
//@Repository
//public interface ItemLocationRepository extends JpaRepository<ItemLocation, ItemLocationId> {
//
//    // --------------------------------------------------------------------------
//    // 1. ADMIN TASK ALLOCATION QUERIES (Finding Available Tasks)
//    // --------------------------------------------------------------------------
//
//	@Query("SELECT new com.super_admin_erp.dto.AvailableTaskDto(" +
//            "il.id.purchaseOrderId, " +
//            "il.id.stockId, " +
//            "il.itemDescription, " +
//            "il.addressLine1, " +
//            "il.addressLine2, " +
//            "il.district, " +
//            "il.state, " +
//            "il.pinCode, " +            // 🎯 NEW: Select pinCode
//            "COALESCE(cm.customerName, ''), " +
//            "COUNT(il.id.serialNumber), " +
//            "il.id.challanId) " +
//            
//            "FROM ItemLocation il " +
//            "JOIN PurchaseOrder po ON po.poNumber = il.id.purchaseOrderId " +
//            "JOIN po.customer cm " +
//            
//            "WHERE il.isAllocated = FALSE " +
//            
//            "GROUP BY il.id.purchaseOrderId, il.id.stockId, il.itemDescription, il.addressLine1, il.addressLine2, " +
//            "il.district, il.state, il.pinCode, COALESCE(cm.customerName, ''), il.id.challanId") // 🎯 NEW: Group by pinCode
//   List<AvailableTaskDto> findAvailableTasksGroupedByLocation();
//
//
//    /**
//     * Finds unallocated serial numbers for a given task group (PO, StockId, Challan, District, State).
//     * 🎯 FIX: Added District and State to match the full grouping used in API 1.
//     */
//    
//	// File: ItemLocationRepository.java - findUnallocatedSerialsByTaskDetailsMinimal (Final Version)
//
//	// In your ItemLocationRepository.java file
//
//	@Query("SELECT il FROM ItemLocation il " +
//	        // Apply TRIM to all mandatory grouping keys
//	        "WHERE TRIM(il.id.purchaseOrderId) = TRIM(:poNumber) " +
//	        "AND TRIM(il.id.stockId) = TRIM(:itemId) " +
//	        "AND TRIM(il.id.challanId) = TRIM(:challanId) " +
//	        "AND TRIM(il.district) = TRIM(:district) " +
//	        
//	        // --- MODIFIED: Use addressLine1 and addressLine2 instead of pinCode ---
//	        // Use TRIM(COALESCE()) for addressLine1 to handle both nulls and whitespace
//	        "AND TRIM(COALESCE(il.addressLine1, '')) = TRIM(COALESCE(:addressLine1, '')) " +
//	        
//	        // Use TRIM(COALESCE()) for addressLine2 to handle both nulls and whitespace
//	        "AND TRIM(COALESCE(il.addressLine2, '')) = TRIM(COALESCE(:addressLine2, '')) " +
//	        // ----------------------------------------------------------------------
//	        
//	        "AND il.isAllocated = FALSE")
//	List<ItemLocation> findUnallocatedSerialsByTaskDetailsMinimal(
//	        @Param("poNumber") String poNumber,
//	        @Param("itemId") String itemId,
//	        @Param("challanId") String challanId,
//	        @Param("district") String district,
//	        // --- PARAMETER CHANGE ---
//	        @Param("addressLine1") String addressLine1,
//	        @Param("addressLine2") String addressLine2);
//
//
//    // --------------------------------------------------------------------------
//    // 2. ASSIGNMENT UPDATE QUERY (ItemLocation Flag)
//    // --------------------------------------------------------------------------
//
//    @Modifying
//    @Transactional
//    @Query("UPDATE ItemLocation il SET il.isAllocated = TRUE " +
//           "WHERE il.id = :itemId")
//    int updateIsAllocatedFlag(@Param("itemId") ItemLocationId itemId);
//
//
//    // --------------------------------------------------------------------------
//    // 3. ENGINEER TASK QUERIES (Updated to use the ItemEngineerAssignment table)
//    // --------------------------------------------------------------------------
//
//    // ... (rest of the engineer task queries remain unchanged) ...
//    @Query("SELECT iea.itemLocation FROM ItemEngineerAssignment iea " +
//           "WHERE iea.id.engineerId = :engineerId AND " +
//           "iea.isAllocated = TRUE AND " +
//           "iea.itemLocation.id.purchaseOrderId = :poNumber AND " +
//           "TRIM(iea.itemLocation.addressLine1) = :addressLine1 AND " +
//           "UPPER(TRIM(iea.itemLocation.district)) = :district AND " +
//           "TRIM(iea.itemLocation.customerName) = :customerName AND " +
//           "((:newFromDate BETWEEN iea.fromDate AND iea.toDate) OR " +
//           "(:newToDate BETWEEN iea.fromDate AND iea.toDate) OR " +
//           "(iea.fromDate BETWEEN :newFromDate AND :newToDate))")
//    List<ItemLocation> findOverlappingAssignments(
//            @Param("engineerId") String engineerId,
//            @Param("poNumber") String poNumber,
//            @Param("addressLine1") String addressLine1,
//            @Param("district") String district,
//            @Param("customerName") String customerName,
//            @Param("newFromDate") LocalDate newFromDate,
//            @Param("newToDate") LocalDate newToDate
//    );
//
//
//    @Query("SELECT new com.super_admin_erp.dto.EngineerTaskDto(" +
//            "iea.itemLocation.id.purchaseOrderId, " +
//            "iea.itemLocation.customerName, " +
//            "iea.itemLocation.addressLine1, " +
//            "iea.itemLocation.addressLine2, " +
//            "iea.itemLocation.district, " +
//            "iea.itemLocation.state, " +
//            "iea.itemLocation.pinCode, " +
//            "iea.fromDate, " +
//            "COUNT(iea.itemLocation.id.serialNumber)) " +
//            "FROM ItemEngineerAssignment iea " +
//            "WHERE iea.id.engineerId = :engineerId AND iea.isAllocated = TRUE " +
//            "GROUP BY iea.itemLocation.id.purchaseOrderId, iea.itemLocation.customerName, iea.itemLocation.addressLine1, iea.itemLocation.addressLine2, " +
//            "iea.itemLocation.district, iea.itemLocation.state, iea.itemLocation.pinCode, iea.fromDate")
//    List<EngineerTaskDto> findGroupedAssignedTasksByEngineerId(@Param("engineerId") String engineerId);
//
//
//    @Query("SELECT new com.super_admin_erp.dto.EngineerTaskItemDetailDto(" +
//            "iea.itemLocation.id.serialNumber, " +
//            "iea.itemLocation.itemDescription, " +
//            "iea.itemLocation.id.stockId, " +
//            "iea.status, " +
//            "iea.notes) " +
//            "FROM ItemEngineerAssignment iea " +
//            "WHERE iea.id.engineerId = :engineerId " +
//            "AND iea.itemLocation.id.purchaseOrderId = :poNumber " +
//            "AND iea.fromDate = :fromDate")
//    List<EngineerTaskItemDetailDto> findItemDetailsForTask(
//            @Param("engineerId") String engineerId,
//            @Param("poNumber") String poNumber,
//            @Param("fromDate") java.time.LocalDate fromDate);
//}
//[[[[[[[[[[[[[[[[[[[[[[[[[[[[[[[[[[[[[[[[[[[[[[1]]]]]]]]]]]]]]]]]]]]]]]]]]]]]]]]]]]]]]]]]]]]]]

package com.super_admin_erp.repository;
//
//import com.super_admin_erp.model.ItemLocation;
//import com.super_admin_erp.model.ItemLocationId;
//import com.super_admin_erp.dto.AvailableTaskDto;
//import com.super_admin_erp.dto.EngineerTaskDto;
//import com.super_admin_erp.dto.EngineerTaskItemDetailDto;
//
//import org.springframework.data.jpa.repository.JpaRepository;
//import org.springframework.data.jpa.repository.Modifying;
//import org.springframework.data.jpa.repository.Query;
//import org.springframework.data.repository.query.Param;
//import org.springframework.stereotype.Repository;
//import org.springframework.transaction.annotation.Transactional;
//
//import java.time.LocalDate;
//import java.util.List;
//
//@Repository
//public interface ItemLocationRepository extends JpaRepository<ItemLocation, ItemLocationId> {
//
//    // --------------------------------------------------------------------------
//    // 1. ADMIN TASK ALLOCATION QUERIES (Finding Available Tasks)
//    // --------------------------------------------------------------------------
//
//	@Query("SELECT new com.super_admin_erp.dto.AvailableTaskDto(" +
//            "il.id.purchaseOrderId, " +
//            "il.id.stockId, " +
//            "il.itemDescription, " +
//            "il.addressLine1, " +
//            "il.addressLine2, " +
//            "il.district, " +
//            "il.state, " +
//            "il.pinCode, " +
//            "COALESCE(cm.customerName, ''), " +
//            "COUNT(il.id.serialNumber), " +
//            "il.id.challanId) " +
//            
//            "FROM ItemLocation il " +
//            "JOIN PurchaseOrder po ON po.poNumber = il.id.purchaseOrderId " +
//            "JOIN po.customer cm " +
//            
//            "WHERE il.isAllocated = FALSE " +
//            
//            "GROUP BY il.id.purchaseOrderId, il.id.stockId, il.itemDescription, il.addressLine1, il.addressLine2, " +
//            "il.district, il.state, il.pinCode, COALESCE(cm.customerName, ''), il.id.challanId")
//    List<AvailableTaskDto> findAvailableTasksGroupedByLocation();
//
//
//    /**
//     * Finds unallocated serial numbers for a given task group (PO, StockId, Challan, District, Address).
//     */
//	@Query("SELECT il FROM ItemLocation il " +
//	        "WHERE TRIM(il.id.purchaseOrderId) = TRIM(:poNumber) " +
//	        "AND TRIM(il.id.stockId) = TRIM(:itemId) " +
//	        "AND TRIM(il.id.challanId) = TRIM(:challanId) " +
//	        "AND TRIM(il.district) = TRIM(:district) " +
//	        "AND TRIM(COALESCE(il.addressLine1, '')) = TRIM(COALESCE(:addressLine1, '')) " +
//	        "AND TRIM(COALESCE(il.addressLine2, '')) = TRIM(COALESCE(:addressLine2, '')) " +
//	        "AND il.isAllocated = FALSE")
//	List<ItemLocation> findUnallocatedSerialsByTaskDetailsMinimal(
//	        @Param("poNumber") String poNumber,
//	        @Param("itemId") String itemId,
//	        @Param("challanId") String challanId,
//	        @Param("district") String district,
//	        @Param("addressLine1") String addressLine1,
//	        @Param("addressLine2") String addressLine2);
//
//
//    // --------------------------------------------------------------------------
//    // 2. ASSIGNMENT UPDATE QUERY (ItemLocation Flag)
//    // --------------------------------------------------------------------------
//
//    @Modifying
//    @Transactional
//    @Query("UPDATE ItemLocation il SET il.isAllocated = TRUE " +
//           "WHERE il.id = :itemId")
//    int updateIsAllocatedFlag(@Param("itemId") ItemLocationId itemId);
//
//
//    // --------------------------------------------------------------------------
//    // 3. ENGINEER TASK QUERIES (Updated to use the ItemEngineerAssignment table)
//    // --------------------------------------------------------------------------
//
//    @Query("SELECT iea.itemLocation FROM ItemEngineerAssignment iea " +
//           "WHERE iea.id.engineerId = :engineerId AND " +
//           "iea.isAllocated = TRUE AND " +
//           "iea.itemLocation.id.purchaseOrderId = :poNumber AND " +
//           "TRIM(iea.itemLocation.addressLine1) = :addressLine1 AND " +
//           "UPPER(TRIM(iea.itemLocation.district)) = :district AND " +
//           "TRIM(iea.itemLocation.customerName) = :customerName AND " +
//           "((:newFromDate BETWEEN iea.fromDate AND iea.toDate) OR " +
//           "(:newToDate BETWEEN iea.fromDate AND iea.toDate) OR " +
//           "(iea.fromDate BETWEEN :newFromDate AND :newToDate))")
//    List<ItemLocation> findOverlappingAssignments(
//            @Param("engineerId") String engineerId,
//            @Param("poNumber") String poNumber,
//            @Param("addressLine1") String addressLine1,
//            @Param("district") String district,
//            @Param("customerName") String customerName,
//            @Param("newFromDate") LocalDate newFromDate,
//            @Param("newToDate") LocalDate newToDate
//    );
//
//
//    @Query("SELECT new com.super_admin_erp.dto.EngineerTaskDto(" +
//            "iea.itemLocation.id.purchaseOrderId, " +
//            "iea.itemLocation.customerName, " +
//            "iea.itemLocation.addressLine1, " +
//            "iea.itemLocation.addressLine2, " +
//            "iea.itemLocation.district, " +
//            "iea.itemLocation.state, " +
//            "iea.itemLocation.pinCode, " +
//            "iea.fromDate, " +
//            "COUNT(iea.itemLocation.id.serialNumber)) " +
//            "FROM ItemEngineerAssignment iea " +
//            "WHERE iea.id.engineerId = :engineerId AND iea.isAllocated = TRUE " +
//            "GROUP BY iea.itemLocation.id.purchaseOrderId, iea.itemLocation.customerName, iea.itemLocation.addressLine1, iea.itemLocation.addressLine2, " +
//            "iea.itemLocation.district, iea.itemLocation.state, iea.itemLocation.pinCode, iea.fromDate")
//    List<EngineerTaskDto> findGroupedAssignedTasksByEngineerId(@Param("engineerId") String engineerId);
//
//
//    @Query("SELECT new com.super_admin_erp.dto.EngineerTaskItemDetailDto(" +
//            "iea.itemLocation.id.serialNumber, " +
//            "iea.itemLocation.itemDescription, " +
//            "iea.itemLocation.id.stockId, " +
//            "iea.status, " +
//            "iea.notes) " +
//            "FROM ItemEngineerAssignment iea " +
//            "WHERE iea.id.engineerId = :engineerId " +
//            "AND iea.itemLocation.id.purchaseOrderId = :poNumber " +
//            "AND iea.fromDate = :fromDate")
//    List<EngineerTaskItemDetailDto> findItemDetailsForTask(
//            @Param("engineerId") String engineerId,
//            @Param("poNumber") String poNumber,
//            @Param("fromDate") java.time.LocalDate fromDate);
//            
//            
//    // --------------------------------------------------------------------------
//    // 🎯 4. NEW: SMART FETCH QUERY (Retrieve Saved Data)
//    // --------------------------------------------------------------------------
//
//    /**
//     * Fetches all saved ItemLocation records for a specific Purchase Order and Challan.
//     * Used by the service layer to check for previously saved location updates.
//     * * @param purchaseOrderId The ID of the Purchase Order.
//     * @param challanId The ID of the Challan.
//     * @return List of ItemLocation entities that match the PO and Challan.
//     */
//    List<ItemLocation> findByIdPurchaseOrderIdAndIdChallanId(String purchaseOrderId, String challanId);
//}




//package com.super_admin_erp.repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.super_admin_erp.dto.AvailableTaskDto;
import com.super_admin_erp.dto.ItemDetailsDto;
import com.super_admin_erp.dto.ItemStatusSummary;
import com.super_admin_erp.model.CustomerMaster;
import com.super_admin_erp.model.CustomerOfficeMaster;
import com.super_admin_erp.model.ItemLocation;
import com.super_admin_erp.model.ItemLocationId;

import jakarta.transaction.Transactional;

@Repository
public interface ItemLocationRepository extends JpaRepository<ItemLocation, ItemLocationId> {

    // ============================================================
    // 1️⃣ Fetch Available Tasks (Unallocated)
    // ============================================================
//	@Query("""
//		    SELECT new com.super_admin_erp.dto.AvailableTaskDto(
//		        il.id.poNumber,
//		        cm.customerID,
//		        cm.customerName,
//		        co.officeAddress1,
//		        co.officeAddress2,
//		        co.officeDistrict,
//		        co.officeState,
//		        CAST(co.officePincode AS string),
//		        COUNT(il.id.serialNumber),
//		        co.customerOfficeId
//		    )
//		    FROM ItemLocation il
//		    JOIN il.customerMaster cm
//		    LEFT JOIN il.customerOfficeMaster co
//		    WHERE il.status IS NULL
//		       OR il.status = 'DOA'
//		    GROUP BY il.id.poNumber, cm.customerID, cm.customerName,
//		             co.customerOfficeId, co.officeAddress1, co.officeAddress2,
//		             co.officeDistrict, co.officeState, co.officePincode
//		    ORDER BY il.id.poNumber
//		""")
//		List<AvailableTaskDto> findAvailableTasksGroupedByPoAndOffice();
	@Query(value = """
	        SELECT * FROM (

	            /* Branch A: existing logic from item_location (waiting allocation) */
	            SELECT
	                il.po_number                                   AS po_number,
	                cm.customer_id                                 AS customer_id,
	                cm.customer_name                               AS customer_name,
	                co.office_address1                             AS address_line1,
	                co.office_address2                             AS address_line2,
	                co.office_district                             AS district,
	                co.office_state                                AS state,
	                co.office_pincode                              AS pin_code,
	                COUNT(il.serial_number)::bigint                AS quantity,
	                co.customer_office_id                          AS customer_office_id,
	                NULL::text                                     AS engineer_name

	            FROM item_location il

	            JOIN customer_master cm
	                ON il.customer_id = cm.customer_id

	            LEFT JOIN customer_office_master co
	                ON il.customer_office_id = co.customer_office_id

	            WHERE il.status IS NULL
	               OR il.status = 'DOA'

	            GROUP BY
	                il.po_number,
	                cm.customer_id,
	                cm.customer_name,
	                co.customer_office_id,
	                co.office_address1,
	                co.office_address2,
	                co.office_district,
	                co.office_state,
	                co.office_pincode

	            UNION

	            /* Branch B: POs moved to INSTALLATION but not present in item_location */
	            SELECT
	                po.po_number                                   AS po_number,
	                cm.customer_id                                 AS customer_id,
	                cm.customer_name                               AS customer_name,
	                co.office_address1                             AS address_line1,
	                co.office_address2                             AS address_line2,
	                co.office_district                             AS district,
	                co.office_state                                AS state,
	                co.office_pincode                              AS pin_code,
	                0::bigint                                      AS quantity,
	                co.customer_office_id                          AS customer_office_id,
	                COALESCE(STRING_AGG(DISTINCT e.name, ', '), '—') AS engineer_name

	            FROM purchase_order po

	            JOIN customer_master cm
	                ON cm.customer_id = po.customer_id

	            JOIN customer_office_master co
	                ON co.customer_office_id = po.customer_office_id

	            LEFT JOIN engineer_job_work_assignment ejwa
	                ON ejwa.po_number = po.po_number
	                AND ejwa.office_id = po.customer_office_id

	            LEFT JOIN engineer e
	                ON e.engineer_id = ejwa.er_id

	            WHERE po.po_move_to = 'INSTALLATION'
	              AND NOT EXISTS (
	                    SELECT 1
	                    FROM item_location il2
	                    WHERE il2.po_number = po.po_number
	              )

	            GROUP BY
	                po.po_number,
	                cm.customer_id,
	                cm.customer_name,
	                co.customer_office_id,
	                co.office_address1,
	                co.office_address2,
	                co.office_district,
	                co.office_state,
	                co.office_pincode

	        ) x

	        ORDER BY x.po_number
	        """, nativeQuery = true)
	List<Object[]> findAvailableTasksUnionInstallationPos();


    // ============================================================
    // 2️⃣ Fetch Item + OEM + Serial Info (For Breakdown View)
    // ============================================================
    @Query("""
        SELECT new com.super_admin_erp.dto.ItemDetailsDto(
            s.stockId.stockId,
            s.itemDescription,
            COUNT(il.id.serialNumber),
            o.oemId,
            o.name
        )
        FROM ItemLocation il
        JOIN Stock s 
            ON il.id.stockId = s.stockId.stockId 
           AND il.id.poNumber = s.stockId.poNumber
        LEFT JOIN s.oem o
        WHERE il.id.poNumber = :poNumber
          AND il.customerOfficeMaster.customerOfficeId = :customerOfficeId
        GROUP BY s.stockId.stockId, s.itemDescription, o.oemId, o.name
        """)
    List<ItemDetailsDto> findItemsWithOemAndSerials(
            @Param("poNumber") String poNumber,
            @Param("customerOfficeId") String customerOfficeId);

    // ============================================================
    // 3️⃣ Fetch Serial Numbers for Each Item
    // ============================================================
    @Query("""
        SELECT il.id.serialNumber
        FROM ItemLocation il
        WHERE il.id.poNumber = :poNumber
          AND il.id.stockId = :stockId
          AND il.customerOfficeMaster.customerOfficeId = :customerOfficeId
        """)
    List<String> findSerialNumbersByStockAndOffice(
            @Param("poNumber") String poNumber,
            @Param("stockId") String stockId,
            @Param("customerOfficeId") String customerOfficeId);

    // ============================================================
    // 4️⃣ Find All POs Having Incomplete Serial Status (NOT_DONE, DOA, HELP)
    // ============================================================
    @Query("""
        SELECT DISTINCT i.id.poNumber 
        FROM ItemLocation i 
        WHERE i.status IN ('NOT_DONE', 'DOA', 'HELP')
        """)
    List<String> findPoNumbersWithIncompleteStatus();

    // ============================================================
    // 5️⃣ Fetch Installation Not Done Tasks + Engineer Name
    // ============================================================
//    @Query(value = """
//    	    SELECT 
//    	        il.po_number AS poNumber,
//    	        cm.customer_id AS customerId,
//    	        cm.customer_name AS customerName,
//    	        co.office_address1 AS addressLine1,
//    	        co.office_address2 AS addressLine2,
//    	        co.office_district AS district,
//    	        co.office_state AS state,
//    	        CAST(co.office_pincode AS TEXT) AS pinCode,
//    	        COUNT(il.serial_number) AS quantity,
//    	        co.customer_office_id AS customerOfficeId,
//    	        STRING_AGG(DISTINCT e.name, ', ') AS engineerName
//    	    FROM item_location il
//    	    JOIN customer_master cm ON il.customer_id = cm.customer_id
//    	    JOIN customer_office_master co ON il.customer_office_id = co.customer_office_id
//    	    JOIN er_assign a 
//    	         ON il.po_number = a.po_number 
//    	        AND il.customer_office_id = a.office_address_id
//    	        AND il.customer_id = a.customer_id
//    	    JOIN engineer e 
//    	         ON e.engineer_id = a.er_id
//    	    WHERE il.po_number IN (:poNumbers)
//    	    GROUP BY il.po_number, cm.customer_id, cm.customer_name,
//    	             co.customer_office_id, co.office_address1, co.office_address2,
//    	             co.office_district, co.office_state, co.office_pincode
//    	    """, nativeQuery = true)
//    	List<Object[]> findTasksByPoNumbersWithEngineerNative(@Param("poNumbers") List<String> poNumbers);
    @Query(value = """
            SELECT
                t.po_number,
                t.customer_id,
                t.customer_name,
                t.address_line1,
                t.address_line2,
                t.district,
                t.state,
                t.pin_code,
                t.quantity,
                t.customer_office_id,
                t.engineer_name
            FROM (

                /* =======================================================
                   Branch A : POs present in item_location
                   ======================================================= */
                SELECT
                    il.po_number                                   AS po_number,
                    cm.customer_id                                 AS customer_id,
                    cm.customer_name                               AS customer_name,
                    co.office_address1                             AS address_line1,
                    co.office_address2                             AS address_line2,
                    co.office_district                             AS district,
                    co.office_state                                AS state,
                    co.office_pincode                              AS pin_code,
                    COUNT(il.serial_number)::bigint                AS quantity,
                    co.customer_office_id                          AS customer_office_id,

                    COALESCE(
                        NULLIF(STRING_AGG(DISTINCT e.name, ', '), ''),
                        NULLIF(STRING_AGG(DISTINCT e2.name, ', '), ''),
                        '—'
                    ) AS engineer_name

                FROM item_location il

                JOIN customer_master cm
                    ON il.customer_id = cm.customer_id

                JOIN customer_office_master co
                    ON il.customer_office_id = co.customer_office_id

                /* Job Work Assignment */
                LEFT JOIN engineer_job_work_assignment ejwa
                    ON ejwa.po_number = il.po_number
                   AND ejwa.office_id = co.customer_office_id

                LEFT JOIN engineer e
                    ON e.engineer_id = ejwa.er_id

                /* Installation Assignment */
                LEFT JOIN er_assign ea
                    ON ea.po_number = il.po_number
                   AND ea.office_address_id = co.customer_office_id

                LEFT JOIN engineer e2
                    ON e2.engineer_id = ea.er_id

                WHERE il.status IN ('NOT_DONE', 'DOA', 'HELP')

                GROUP BY
                    il.po_number,
                    cm.customer_id,
                    cm.customer_name,
                    co.customer_office_id,
                    co.office_address1,
                    co.office_address2,
                    co.office_district,
                    co.office_state,
                    co.office_pincode

                UNION

                /* =======================================================
                   Branch B : INSTALLATION POs not yet in item_location
                   ======================================================= */
                SELECT
                    po.po_number                                   AS po_number,
                    cm.customer_id                                 AS customer_id,
                    cm.customer_name                               AS customer_name,
                    co.office_address1                             AS address_line1,
                    co.office_address2                             AS address_line2,
                    co.office_district                             AS district,
                    co.office_state                                AS state,
                    co.office_pincode                              AS pin_code,
                    0::bigint                                      AS quantity,
                    co.customer_office_id                          AS customer_office_id,

                    COALESCE(
                        NULLIF(STRING_AGG(DISTINCT e.name, ', '), ''),
                        NULLIF(STRING_AGG(DISTINCT e2.name, ', '), ''),
                        '—'
                    ) AS engineer_name

                FROM purchase_order po

                JOIN customer_master cm
                    ON cm.customer_id = po.customer_id

                JOIN customer_office_master co
                    ON co.customer_office_id = po.customer_office_id

                /* Job Work Assignment */
                LEFT JOIN engineer_job_work_assignment ejwa
                    ON ejwa.po_number = po.po_number
                   AND ejwa.office_id = po.customer_office_id

                LEFT JOIN engineer e
                    ON e.engineer_id = ejwa.er_id

                /* Installation Assignment */
                LEFT JOIN er_assign ea
                    ON ea.po_number = po.po_number
                   AND ea.office_address_id = po.customer_office_id

                LEFT JOIN engineer e2
                    ON e2.engineer_id = ea.er_id

                WHERE po.po_move_to = 'INSTALLATION'
                  AND NOT EXISTS (
                        SELECT 1
                        FROM item_location il2
                        WHERE il2.po_number = po.po_number
                  )

                GROUP BY
                    po.po_number,
                    cm.customer_id,
                    cm.customer_name,
                    co.customer_office_id,
                    co.office_address1,
                    co.office_address2,
                    co.office_district,
                    co.office_state,
                    co.office_pincode

            ) t

            ORDER BY t.po_number
            """, nativeQuery = true)
    List<Object[]> findInstallationNotDoneUnion();



    // ============================================================
    // 6️⃣ Update PO-level Status
    // ============================================================
    @Modifying
    @Query("UPDATE ItemLocation i SET i.status = :status WHERE i.id.poNumber = :poNumber")
    void updatePoStatus(@Param("poNumber") String poNumber, @Param("status") String status);

    // ============================================================
    // 7️⃣ Mark all serials under a PO & location as NOT_DONE
    // ============================================================
    @Modifying
    @Query("""
        UPDATE ItemLocation i
        SET i.status = 'NOT_DONE'
        WHERE i.id.poNumber = :poNumber
          AND i.customerOfficeMaster.customerOfficeId = :customerOfficeId
          AND i.status IS NULL
    """)
    int markNullSerialsAsNotDone(String poNumber, String customerOfficeId);




    // ============================================================
    // 8️⃣ Utility Finders
    // ============================================================
    List<ItemLocation> findByIdPoNumber(String poNumber);

    Optional<ItemLocation> findByIdSerialNumber(String serialNumber);
    
    // ============================================================
    // 🆕 3️⃣.b Fetch Serial Number + Status for Each Item (for Installation Not Done)
    // ============================================================
    @Query("""
        SELECT il.id.serialNumber, il.status
        FROM ItemLocation il
        WHERE il.id.poNumber = :poNumber
          AND il.id.stockId = :stockId
          AND il.customerOfficeMaster.customerOfficeId = :customerOfficeId
    """)
    List<Object[]> findSerialNumbersAndStatusByStockAndOffice(
            @Param("poNumber") String poNumber,
            @Param("stockId") String stockId,
            @Param("customerOfficeId") String customerOfficeId);
    
    
    @Modifying
    @Query("""
        UPDATE ItemLocation i 
        SET i.status = :status 
        WHERE i.id.poNumber = :poNumber 
          AND i.id.stockId = :stockId 
          AND i.id.serialNumber IN :serials
    """)
    void updateStatusForSelectedSerials(@Param("poNumber") String poNumber,
                                        @Param("stockId") String stockId,
                                        @Param("serials") List<String> serials,
                                        @Param("status") String status);


    @Modifying
    @Query("""
        UPDATE ItemLocation i 
        SET i.status = :status 
        WHERE i.id.poNumber = :poNumber 
          AND i.id.stockId = :stockId 
          AND i.id.serialNumber NOT IN :serials
          AND (i.status IS NULL OR i.status NOT IN ('REFERRED_TO_OEM', 'DONE'))
    """)
    void updateStatusForNonSelectedSerials(@Param("poNumber") String poNumber,
                                           @Param("stockId") String stockId,
                                           @Param("serials") List<String> serials,
                                           @Param("status") String status);

 // NEW 1️⃣ Fetch Customer By ID
    @Query("""
        SELECT cm 
        FROM CustomerMaster cm
        WHERE cm.customerID = :customerId
    """)
    Optional<CustomerMaster> findCustomerByCustomerId(@Param("customerId") String customerId);


    // NEW 2️⃣ Fetch Customer Office By ID
    @Query("""
        SELECT co 
        FROM CustomerOfficeMaster co
        WHERE co.customerOfficeId = :officeId
    """)
    Optional<CustomerOfficeMaster> findOfficeByOfficeId(@Param("officeId") String officeId);


    // NEW 3️⃣ Count Valid Serials for TO-DO List
    @Query("""
        SELECT COUNT(il)
        FROM ItemLocation il
        WHERE il.id.poNumber = :poNumber
          AND il.customerOfficeMaster.customerOfficeId = :officeId
          AND (il.status IS NULL OR il.status NOT LIKE 'OEM%')
    """)
    long countSerialsForEngineerTask(
            @Param("poNumber") String poNumber,
            @Param("officeId") String officeId
    );

 // NEW → Fetch list of items (grouped by stock)
    @Query("""
    	    SELECT 
    	        s.stockId.stockId AS stockId,
    	        s.itemDescription AS itemDescription,
    	        COUNT(il.id.serialNumber) AS quantity,
    	        il.itemType AS itemType
    	    FROM ItemLocation il
    	    JOIN Stock s 
    	         ON il.id.stockId = s.stockId.stockId
    	        AND il.id.poNumber = s.stockId.poNumber
    	    WHERE il.id.poNumber = :poNumber
    	      AND il.customerOfficeMaster.customerOfficeId = :officeId
    	    GROUP BY s.stockId.stockId, s.itemDescription, il.itemType
    	    ORDER BY s.itemDescription
    	""")
    	List<Object[]> fetchItemSummary(
    	        @Param("poNumber") String poNumber,
    	        @Param("officeId") String officeId
    	);


 // NEW → Fetch all serials for the selected task
    	@Query("""
    			SELECT 
    			    il.id.stockId,
    			    il.id.serialNumber,
    			    il.status,
    			    il.warrentyDate,
    			    il.itemType
    			FROM ItemLocation il
    			WHERE il.id.poNumber = :poNumber
    			  AND il.customerOfficeMaster.customerOfficeId = :officeId
    			ORDER BY il.id.stockId, il.id.serialNumber
    			""")
    			List<Object[]> fetchSerialDetails(
    			        @Param("poNumber") String poNumber,
    			        @Param("officeId") String officeId
    			);



    @Query("""
    	    SELECT i FROM ItemLocation i
    	    WHERE i.id.poNumber = :po
    	      AND i.id.stockId = :stock
    	      AND i.id.serialNumber = :serial
    	      AND i.customerOfficeMaster.customerOfficeId = :office
    	""")
    	Optional<ItemLocation> findExact(
    	        @Param("po") String po,
    	        @Param("stock") String stock,
    	        @Param("serial") String serial,
    	        @Param("office") String office
    	);

 // precise single-row update for an item_location row
    @Modifying
    @Transactional
    @Query("""
        UPDATE ItemLocation i
        SET i.status = :status
        WHERE i.id.poNumber = :poNumber
          AND i.id.stockId = :stockId
          AND i.id.serialNumber = :serialNumber
          AND i.customerOfficeMaster.customerOfficeId = :officeId
    """)
    int updateStatusForSingleSerial(
            @Param("poNumber") String poNumber,
            @Param("stockId") String stockId,
            @Param("serialNumber") String serialNumber,
            @Param("officeId") String officeId,
            @Param("status") String status
    );
    

    @Modifying
    @Transactional
    @Query("""
        UPDATE ItemLocation i
        SET i.status = :status
        WHERE i.id.poNumber = :poNumber
          AND i.id.serialNumber = :serialNumber
    """)
    int updateStatusForSerial(
            @Param("poNumber") String poNumber,
            @Param("serialNumber") String serialNumber,
            @Param("status") String status
    );

    @Modifying
    @Transactional
    @Query("""
        UPDATE ItemLocation il
        SET il.status = :newStatus
        WHERE EXISTS (
            SELECT 1
            FROM OemWork w
            WHERE w.id.oemRefNumber = :referenceNo
              AND w.id.poNumber = il.id.poNumber
              AND w.id.serialNumber = il.id.serialNumber
              AND w.id.stockId = il.id.stockId
        )
    """)
    int updateStatusForReference(
            @Param("referenceNo") String referenceNo,
            @Param("newStatus") String newStatus
    );


    @Modifying
    @Transactional
    @Query("""
        UPDATE OemWork w
        SET 
            w.status = :newStatus,
            w.oemInstallationDate = :installationDate,
            w.statusChangeDate = :statusDate,
            w.pdfPath = COALESCE(:pdfPath, w.pdfPath)
        WHERE w.id.oemRefNumber = :referenceNo
    """)
    int updateOemWorkAsDone(
            @Param("referenceNo") String referenceNo,
            @Param("newStatus") String newStatus,
            @Param("installationDate") LocalDate installationDate,
            @Param("statusDate") LocalDate statusDate,
            @Param("pdfPath") String pdfPath
    );

    @Query(value = """
            SELECT 
                il.po_number AS poNumber,
                cm.customer_id AS customerId,
                cm.customer_name AS customerName,
                co.office_address1 AS addressLine1,
                co.office_address2 AS addressLine2,
                co.office_district AS district,
                co.office_state AS state,
                co.office_pincode AS pinCode,
                COUNT(il.serial_number)::bigint AS quantity,
                co.customer_office_id AS customerOfficeId,
                COALESCE(STRING_AGG(DISTINCT e.name, ', '), '—') AS engineerName

            FROM item_location il

            JOIN customer_master cm
                ON il.customer_id = cm.customer_id

            JOIN customer_office_master co
                ON il.customer_office_id = co.customer_office_id

            JOIN er_assign a 
                ON il.po_number = a.po_number 
                AND il.customer_office_id = a.office_address_id
                AND il.customer_id = a.customer_id

            JOIN engineer e
                ON e.engineer_id = a.er_id

            WHERE il.status = 'DONE'

            GROUP BY 
                il.po_number,
                cm.customer_id,
                cm.customer_name,
                co.customer_office_id,
                co.office_address1,
                co.office_address2,
                co.office_district,
                co.office_state,
                co.office_pincode

            HAVING COUNT(il.serial_number) =
                   SUM(CASE WHEN il.status = 'DONE' THEN 1 ELSE 0 END)

            ORDER BY il.po_number
            """, nativeQuery = true)
    List<Object[]> findInstallationDoneTasks();
 

    	// ============================================================
    //  NEW → Fetch Installation Completed Tasks
    //  All serials DONE + IR approved
    // ============================================================
    @Query(value = """
            SELECT 
                il.po_number AS poNumber,
                cm.customer_id AS customerId,
                cm.customer_name AS customerName,
                co.office_address1 AS addressLine1,
                co.office_address2 AS addressLine2,
                co.office_district AS district,
                co.office_state AS state,
                co.office_pincode AS pinCode,
                COUNT(il.serial_number)::bigint AS quantity,
                co.customer_office_id AS customerOfficeId,
                COALESCE(STRING_AGG(DISTINCT e.name, ', '), '—') AS engineerName,

                -- IR SIGN DATE
                ir.ir_sign_date AS irSignDate

            FROM item_location il

            JOIN customer_master cm
                ON il.customer_id = cm.customer_id

            JOIN customer_office_master co
                ON il.customer_office_id = co.customer_office_id

            LEFT JOIN er_assign a
                ON il.po_number = a.po_number
                AND il.customer_office_id = a.office_address_id
                AND il.customer_id = a.customer_id

            LEFT JOIN engineer e
                ON e.engineer_id = a.er_id

            LEFT JOIN ir_upload_table ir
                ON ir.po_number = il.po_number
                AND ir.customer_id = il.customer_id
                AND ir.customer_office_id = il.customer_office_id

            WHERE il.status = 'DONE'

            GROUP BY
                il.po_number,
                cm.customer_id,
                cm.customer_name,
                co.customer_office_id,
                co.office_address1,
                co.office_address2,
                co.office_district,
                co.office_state,
                co.office_pincode,
                ir.ir_sign_date

            HAVING COUNT(il.serial_number) =
                   SUM(CASE WHEN il.status = 'DONE' THEN 1 ELSE 0 END)

            ORDER BY il.po_number
            """, nativeQuery = true)
    List<Object[]> findInstallationCompletedTasks();


    		@Query(value = """
    			    SELECT 
    			        il.po_number AS poNumber,
    			        il.customer_id AS customerId,
    			        il.customer_office_id AS officeId,
    			        il.stock_id AS stockId,
    			        il.serial_number AS serialNumber,
    			        il.status AS status,
    			        s.item_desciption AS itemDescription
    			    FROM item_location il
    			    JOIN stock s 
    			        ON s.stock_id = il.stock_id 
    			    WHERE il.po_number = :poNumber
    			    ORDER BY s.item_desciption, il.serial_number
    			""", nativeQuery = true)
    			List<Object[]> findCompletedSerialDetails(@Param("poNumber") String poNumber);
    			
    			@Query("SELECT DISTINCT il.customerOfficeMaster.customerOfficeId " +
    				       "FROM ItemLocation il " +
    				       "WHERE il.id.poNumber = :poNumber " +
    				       "AND il.status IS NULL")
    				List<String> findDistinctOfficeIdsByPo(@Param("poNumber") String poNumber);
    			
    			@Query("SELECT il FROM ItemLocation il " +
    				       "WHERE il.id.poNumber = :poNumber " +
    				       "AND il.customerOfficeMaster.customerOfficeId IN :officeIds " +
    				       "AND il.status IS NULL")
    				List<ItemLocation> findItemsByPoAndOfficeIds(
    				        @Param("poNumber") String poNumber,
    				        @Param("officeIds") List<String> officeIds);

    	
    			@Query(value = """
    				    SELECT 
    				        s.item_desciption AS itemDescription,

    				        SUM(CASE WHEN il.status = 'DONE' THEN 1 ELSE 0 END) AS doneCount,

    				        SUM(
    				            CASE 
    				                WHEN il.status IS NULL 
    				                  OR il.status = '' 
    				                  OR il.status = 'NOT_DONE'
    				                  OR il.status = 'INSTALLATION_NOT_COMPLETE'
    				                  OR il.status = 'PENDING'
    				                  OR il.status = 'ND'
    				                THEN 1 
    				                ELSE 0 
    				            END
    				        ) AS notDoneCount,

    				        SUM(CASE WHEN il.status = 'HELP' THEN 1 ELSE 0 END) AS helpCount,

    				        COUNT(*) AS totalCount

    				    FROM item_location il

    				    JOIN stock s 
    				        ON s.stock_id = il.stock_id
    				       AND s.po_number = il.po_number

    				    WHERE il.po_number = :poNumber
    				      AND il.customer_office_id = :customerOfficeId

    				    GROUP BY s.item_desciption
    				    """,
    				    nativeQuery = true)
    				List<Object[]> getStatusSummary(
    				       @Param("poNumber") String poNumber,
    				       @Param("customerOfficeId") String customerOfficeId);

    				
    				@Query("""
    						SELECT new com.super_admin_erp.dto.AvailableTaskDto(

    						 i.id.poNumber,
    						 c.customerID,
    						 c.customerName,

    						 co.officeAddress1,
    						 co.officeAddress2,
    						 co.officeDistrict,
    						 co.officeState,
    						 co.officePincode,

    						 COUNT(i.id.serialNumber),
    						 co.customerOfficeId

    						)
    						FROM ItemLocation i
    						LEFT JOIN i.customerMaster c
    						LEFT JOIN i.customerOfficeMaster co

    						WHERE i.id.poNumber = :poNumber

    						GROUP BY
    						 i.id.poNumber,
    						 c.customerID,
    						 c.customerName,
    						 co.officeAddress1,
    						 co.officeAddress2,
    						 co.officeDistrict,
    						 co.officeState,
    						 co.officePincode,
    						 co.customerOfficeId
    						""")
    						List<AvailableTaskDto> findInstallationSummary(@Param("poNumber") String poNumber);
    				
    				@Query(value = """
    						SELECT
    						 COUNT(*) FILTER (WHERE TRIM(i.status) = 'DONE') AS done_count,
    						 COUNT(*) FILTER (WHERE TRIM(i.status) = 'NOT_DONE') AS not_done_count,
    						 COUNT(*) FILTER (WHERE TRIM(i.status) = 'HELP') AS help_count,
    						 COUNT(*) FILTER (WHERE TRIM(i.status) = 'REFFERED_TO_OEM') AS referred_count

    						FROM item_location i
    						WHERE i.po_number = :poNumber
    						""", nativeQuery = true)
    						Object[] countInstallationStatus(@Param("poNumber") String poNumber);
    				
//    				[[[[[[[[[[[[[[[[[[[[[[[[[[[new code 22 sept 2026]]]]]]]]]]]]]]]]]]]]]]]]]]]
    				
    				 @Query("""
    					        SELECT i
    					        FROM ItemLocation i
    					        WHERE i.warrentyDate IS NOT NULL
    					          AND i.warrentyDate >= :today
    					          AND i.warrentyDate <= :sixtyDaysLater
    					        ORDER BY i.warrentyDate ASC
    					    """)
    					    List<ItemLocation> findUpcomingWarrantyItems(
    					            @Param("today") LocalDate today,
    					            @Param("sixtyDaysLater") LocalDate sixtyDaysLater
    					    );


    					    // Items whose warranty has expired
    					    @Query("""
    					        SELECT i
    					        FROM ItemLocation i
    					        WHERE i.warrentyDate IS NOT NULL
    					          AND i.warrentyDate < :today
    					        ORDER BY i.warrentyDate DESC
    					    """)
    					    List<ItemLocation> findExpiredWarrantyItems(
    					            @Param("today") LocalDate today
    					    );
    					    
    					    @Query("""
    					    	    SELECT i, s
    					    	    FROM ItemLocation i
    					    	    LEFT JOIN Stock s
    					    	        ON s.stockId.stockId = i.id.stockId
    					    	        AND s.stockId.poNumber = i.id.poNumber
    					    	    WHERE i.warrentyDate IS NOT NULL
    					    	      AND i.warrentyDate >= :today
    					    	      AND i.warrentyDate <= :sixtyDaysLater
    					    	    ORDER BY i.warrentyDate ASC
    					    	""")
    					    	List<Object[]> findUpcomingWarrantyItemsWithStock(
    					    	        @Param("today") LocalDate today,
    					    	        @Param("sixtyDaysLater") LocalDate sixtyDaysLater
    					    	);


    					    	@Query("""
    					    	    SELECT i, s
    					    	    FROM ItemLocation i
    					    	    LEFT JOIN Stock s
    					    	        ON s.stockId.stockId = i.id.stockId
    					    	        AND s.stockId.poNumber = i.id.poNumber
    					    	    WHERE i.warrentyDate IS NOT NULL
    					    	      AND i.warrentyDate < :today
    					    	    ORDER BY i.warrentyDate DESC
    					    	""")
    					    	List<Object[]> findExpiredWarrantyItemsWithStock(
    					    	        @Param("today") LocalDate today
    					    	);
}
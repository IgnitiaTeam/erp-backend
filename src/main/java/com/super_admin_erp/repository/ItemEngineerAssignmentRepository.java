////package com.super_admin_erp.repository;
////
////import com.super_admin_erp.dto.EngineerTaskItemDetailDto;
////import com.super_admin_erp.model.ItemEngineerAssignment;
////import com.super_admin_erp.model.ItemEngineerAssignmentId;
////
////import java.time.LocalDate;
////import java.util.List;
////import java.util.Optional;
////
////import org.springframework.data.jpa.repository.JpaRepository;
////import org.springframework.data.jpa.repository.Modifying;
////import org.springframework.data.jpa.repository.Query;
////import org.springframework.data.repository.query.Param;
////import org.springframework.stereotype.Repository;
////import org.springframework.transaction.annotation.Transactional;
////
////@Repository
////public interface ItemEngineerAssignmentRepository extends JpaRepository<ItemEngineerAssignment, ItemEngineerAssignmentId> {
////    
////    // --------------------------------------------------------------------------
////    // Existing Methods (Allocation/Engineer Update)
////    // --------------------------------------------------------------------------
////    
////	@Modifying
////	@Transactional
////	@Query("UPDATE ItemEngineerAssignment iea SET iea.status = :newStatus, iea.notes = :newNotes " +
////	       "WHERE iea.itemLocation.id.purchaseOrderId = :poNumber " +
////	       "AND iea.itemLocation.id.serialNumber = :serialNumber " + 
////	       "AND iea.isAllocated = TRUE")
////	int updateStatusForAllEngineersBySerialAndPO(
////	        @Param("serialNumber") String serialNumber,
////	        @Param("poNumber") String poNumber,
////	        @Param("newStatus") String newStatus,
////	        @Param("newNotes") String newNotes
////	);
////	
////	@Query("SELECT iea FROM ItemEngineerAssignment iea " +
////	           "WHERE iea.id.engineerId = :engineerId AND " +
////	           "iea.isAllocated = TRUE AND " + 
////	           "iea.fromDate <= :newToDate AND iea.toDate >= :newFromDate")
////	List<ItemEngineerAssignment> findOverlappingAssignmentsForEngineer(
////	            @Param("engineerId") String engineerId,
////	            @Param("newFromDate") LocalDate newFromDate,
////	            @Param("newToDate") LocalDate newToDate
////	);
////	 
////	// NOTE: The `LIMIT 1` syntax used in the original query is MySQL-specific.
////    // In standard JPQL, we rely on the Service layer to use `Optional.ofNullable(repository.findAll(spec).stream().findFirst())`
////    // or use Spring Data's support for Top/First. Here, we'll keep the standard Spring Data approach for simplicity.
////	@Query(value = "SELECT iea FROM ItemEngineerAssignment iea " +
////	            "JOIN iea.itemLocation il " +
////	            "WHERE il.id.purchaseOrderId = :poNumber " +
////	            "AND il.id.challanId = :challanId " +
////	            "AND il.district = :district " +
////	            "AND TRIM(COALESCE(il.addressLine1, '')) = TRIM(COALESCE(:addressLine1, '')) " +
////	            "AND TRIM(COALESCE(il.addressLine2, '')) = TRIM(COALESCE(:addressLine2, '')) " +
////	            "ORDER BY iea.fromDate DESC") // Sort to get the latest
////	List<ItemEngineerAssignment> findAnyAssignmentByLocationKeys( // Change return type to List for safety
////		 @Param("poNumber") String poNumber,
////		 @Param("challanId") String challanId,
////		 @Param("district") String district,
////		 @Param("addressLine1") String addressLine1,
////		 @Param("addressLine2") String addressLine2
////	);
////    // The service must now take List<ItemEngineerAssignment> and use `.stream().findFirst()`
////    
////    // --------------------------------------------------------------------------
////    // NEW METHODS for Status 2 & 3 READ
////    // --------------------------------------------------------------------------
////
////    /**
////     * Finds assignments based on status. Used by Status 2 (Not Complete) and Status 3 (Done by Engineer).
////     * The grouping and DTO mapping logic remains in the Service layer.
////     */
////    List<ItemEngineerAssignment> findByStatus(String status);
////    
////    /**
////     * Finds assignments where the status is NOT the given status.
////     * Used by Status 2 to find ASSIGNED/IN_PROGRESS tasks (i.e., NOT 'INSTALLATION_DONE_ENG').
////     */
////    List<ItemEngineerAssignment> findByStatusNot(String status);
////    
////    // --------------------------------------------------------------------------
////    // NEW METHOD for Status 3 ACTION (Super-Admin Review)
////    // --------------------------------------------------------------------------
////
////    /**
////     * Updates the status and notes for ALL assignments belonging to a specific PO.
////     * This is triggered by the Super-Admin Approve/Reject action.
////     */
////	@Modifying
////	@Transactional
////	@Query("UPDATE ItemEngineerAssignment iea SET iea.status = :newStatus, iea.notes = :newNotes " +
////	       "WHERE iea.itemLocation.id.purchaseOrderId = :poNumber " +
////	       "AND iea.isAllocated = TRUE") // Only update currently active assignments
////	int updateStatusByPO(
////	        @Param("poNumber") String poNumber,
////	        @Param("newStatus") String newStatus,
////	        @Param("newNotes") String newNotes
////	);
////	
////	List<ItemEngineerAssignment> findById_PurchaseOrderIdAndFromDate(String poNumber, LocalDate fromDate);
////
////	
////	// --------------------------------------------------------------------------
////    // 🎯 NEW METHOD: For "Customer Uploads Approval" View
////    // --------------------------------------------------------------------------
////	
////	/**
////     * Retrieves ALL assignments where the status is 'DONE' AND the linked ItemLocation
////     * record has a non-empty installation PDF path.
////     * This is used by the service to find tasks ready for Customer Approval.
////     * * @param requiredStatus The status all serials must match (e.g., 'DONE').
////     * @return List of assignments that meet both criteria.
////     */
////	@Query("SELECT iea FROM ItemEngineerAssignment iea JOIN iea.itemLocation il " +
////	           "WHERE iea.status = :requiredStatus " +
////	           "AND il.installationPdfPath IS NOT NULL AND il.installationPdfPath <> ''")
////	List<ItemEngineerAssignment> findDoneAssignmentsWithPdfPath(@Param("requiredStatus") String requiredStatus);
////}
//
//
//
////[[[[[[[[[[[[[[[[[[[[[[[[[[[[[[[[[[[[[1]]]]]]]]]]]]]]]]]]]]]]]]]]]]]]]]]]]]]
//package com.super_admin_erp.repository;
//
//import com.super_admin_erp.dto.EngineerTaskItemDetailDto;
//import com.super_admin_erp.model.ItemEngineerAssignment;
//import com.super_admin_erp.model.ItemEngineerAssignmentId;
//
//import java.time.LocalDate;
//import java.util.List;
//import java.util.Optional;
//
//import org.springframework.data.jpa.repository.JpaRepository;
//import org.springframework.data.jpa.repository.Modifying;
//import org.springframework.data.jpa.repository.Query;
//import org.springframework.data.repository.query.Param;
//import org.springframework.stereotype.Repository;
//import org.springframework.transaction.annotation.Transactional;
//
//@Repository
//public interface ItemEngineerAssignmentRepository extends JpaRepository<ItemEngineerAssignment, ItemEngineerAssignmentId> {
//    
//    // --------------------------------------------------------------------------
//    // Existing Methods (Allocation/Engineer Update)
//    // --------------------------------------------------------------------------
//    
//	@Modifying
//	@Transactional
//	@Query("UPDATE ItemEngineerAssignment iea SET iea.status = :newStatus, iea.notes = :newNotes " +
//	       "WHERE iea.itemLocation.id.purchaseOrderId = :poNumber " +
//	       "AND iea.itemLocation.id.serialNumber = :serialNumber " + 
//	       "AND iea.isAllocated = TRUE")
//	int updateStatusForAllEngineersBySerialAndPO(
//	        @Param("serialNumber") String serialNumber,
//	        @Param("poNumber") String poNumber,
//	        @Param("newStatus") String newStatus,
//	        @Param("newNotes") String newNotes
//	);
//	
//	@Query("SELECT iea FROM ItemEngineerAssignment iea " +
//	           "WHERE iea.id.engineerId = :engineerId AND " +
//	           "iea.isAllocated = TRUE AND " + 
//	           "iea.fromDate <= :newToDate AND iea.toDate >= :newFromDate")
//	List<ItemEngineerAssignment> findOverlappingAssignmentsForEngineer(
//	            @Param("engineerId") String engineerId,
//	            @Param("newFromDate") LocalDate newFromDate,
//	            @Param("newToDate") LocalDate newToDate
//	);
//	 
//	// NOTE: The `LIMIT 1` syntax used in the original query is MySQL-specific.
//    // In standard JPQL, we rely on the Service layer to use `Optional.ofNullable(repository.findAll(spec).stream().findFirst())`
//    // or use Spring Data's support for Top/First. Here, we'll keep the standard Spring Data approach for simplicity.
//	@Query(value = "SELECT iea FROM ItemEngineerAssignment iea " +
//	            "JOIN iea.itemLocation il " +
//	            "WHERE il.id.purchaseOrderId = :poNumber " +
//	            "AND il.id.challanId = :challanId " +
//	            "AND il.district = :district " +
//	            "AND TRIM(COALESCE(il.addressLine1, '')) = TRIM(COALESCE(:addressLine1, '')) " +
//	            "AND TRIM(COALESCE(il.addressLine2, '')) = TRIM(COALESCE(:addressLine2, '')) " +
//	            "ORDER BY iea.fromDate DESC") // Sort to get the latest
//	List<ItemEngineerAssignment> findAnyAssignmentByLocationKeys( // Change return type to List for safety
//		 @Param("poNumber") String poNumber,
//		 @Param("challanId") String challanId,
//		 @Param("district") String district,
//		 @Param("addressLine1") String addressLine1,
//		 @Param("addressLine2") String addressLine2
//	);
//    // The service must now take List<ItemEngineerAssignment> and use `.stream().findFirst()`
//    
//    // --------------------------------------------------------------------------
//    // NEW METHODS for Status 2 & 3 READ
//    // --------------------------------------------------------------------------
//
//    /**
//     * Finds assignments based on status. Used by Status 2 (Not Complete) and Status 3 (Done by Engineer).
//     * The grouping and DTO mapping logic remains in the Service layer.
//     */
//    List<ItemEngineerAssignment> findByStatus(String status);
//    
//    /**
//     * Finds assignments where the status is NOT the given status.
//     * Used by Status 2 to find ASSIGNED/IN_PROGRESS tasks (i.e., NOT 'INSTALLATION_DONE_ENG').
//     */
//    List<ItemEngineerAssignment> findByStatusNot(String status);
//    
//    // --------------------------------------------------------------------------
//    // NEW METHOD for Status 3 ACTION (Super-Admin Review)
//    // --------------------------------------------------------------------------
//
//    /**
//     * Updates the status and notes for ALL assignments belonging to a specific PO.
//     * This is triggered by the Super-Admin Approve/Reject action.
//     */
//	@Modifying
//	@Transactional
//	@Query("UPDATE ItemEngineerAssignment iea SET iea.status = :newStatus, iea.notes = :newNotes " +
//	       "WHERE iea.itemLocation.id.purchaseOrderId = :poNumber " +
//	       "AND iea.isAllocated = TRUE") // Only update currently active assignments
//	int updateStatusByPO(
//	        @Param("poNumber") String poNumber,
//	        @Param("newStatus") String newStatus,
//	        @Param("newNotes") String newNotes
//	);
//	
//	List<ItemEngineerAssignment> findById_PurchaseOrderIdAndFromDate(String poNumber, LocalDate fromDate);
//
//	
//	// --------------------------------------------------------------------------
//    // 🎯 NEW METHOD: For "Customer Uploads Approval" View
//    // --------------------------------------------------------------------------
//	
//	/**
//     * Retrieves ALL assignments where the status is 'DONE' AND the linked ItemLocation
//     * record has a non-empty installation PDF path.
//     * This is used by the service to find tasks ready for Customer Approval.
//     * * @param requiredStatus The status all serials must match (e.g., 'DONE').
//     * @return List of assignments that meet both criteria.
//     */
//	@Query("SELECT iea FROM ItemEngineerAssignment iea JOIN iea.itemLocation il " +
//	           "WHERE iea.status = :requiredStatus " +
//	           "AND il.installationPdfPath IS NOT NULL AND il.installationPdfPath <> ''")
//	List<ItemEngineerAssignment> findDoneAssignmentsWithPdfPath(@Param("requiredStatus") String requiredStatus);
//}

//commented on 6/11/25 becaause of model change

package com.super_admin_erp.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.super_admin_erp.dto.EngineerTaskSummary;
import com.super_admin_erp.model.ItemEngineerAssignment;
import com.super_admin_erp.model.ItemEngineerAssignmentId;

public interface ItemEngineerAssignmentRepository extends JpaRepository<ItemEngineerAssignment, ItemEngineerAssignmentId> {

    /**
     * 🔹 Checks if an engineer is already assigned on ANY date
     * within the given range (inclusive).
     */
    @Query("""
        SELECT a FROM ItemEngineerAssignment a
        WHERE a.id.engineerId = :engineerId
          AND a.id.assignDate BETWEEN :fromDate AND :toDate
    """)
    List<ItemEngineerAssignment> findAssignmentsByEngineerBetweenDates(
            @Param("engineerId") String engineerId,
            @Param("fromDate") LocalDate fromDate,
            @Param("toDate") LocalDate toDate
    );

    /**
     * 🔹 Checks if a *specific engineer* is already assigned
     * to the same PO + office (for any date).
     */
    boolean existsByIdPoNumberAndIdOfficeAddressIdAndIdEngineerId(
            String poNumber,
            String officeAddressId,
            String engineerId
    );

    /**
     * 🔹 Checks if *any engineer* is already assigned
     * to the same PO + office.
     */
    boolean existsByIdPoNumberAndIdOfficeAddressId(
            String poNumber,
            String officeAddressId
    );
    
    @Query("""
    	    SELECT new com.super_admin_erp.dto.EngineerTaskSummary(
    	        a.id.poNumber,
    	        a.id.officeAddressId,
    	        a.id.customerid,
    	        MAX(a.id.assignDate),
    	        a.isAllocated
    	    )
    	    FROM ItemEngineerAssignment a
    	    WHERE a.id.engineerId = :engineerId
    	    GROUP BY 
    	        a.id.poNumber,
    	        a.id.officeAddressId,
    	        a.id.customerid,
    	        a.isAllocated
    	""")
    	List<EngineerTaskSummary> findTaskSummaryByEngineer(
    	        @Param("engineerId") String engineerId
    	);


}
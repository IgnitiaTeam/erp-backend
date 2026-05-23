package com.super_admin_erp.repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.super_admin_erp.model.IrUpload;
import com.super_admin_erp.model.IrUploadId;

import jakarta.transaction.Transactional;

@Repository
public interface IrUploadRepository extends JpaRepository<IrUpload, IrUploadId> {
	
	@Query("""
	        SELECT u.id.poNumber, u.id.customerId, u.id.customerOfficeId, 
	               u.installationPdfPath, u.id.irSignDate
	        FROM IrUpload u
	        WHERE u.irApprovalDate IS NULL
	          AND u.irRejectionDate IS NULL
	    """)
	    List<Object[]> findPendingIrUploads();


	    // 2️⃣ Approve IR
	    @Modifying
	    @Transactional
	    @Query("""
	        UPDATE IrUpload u
	        SET u.irApprovalDate = :today,
	            u.irRejectionDate = NULL
	        WHERE u.id.poNumber = :poNumber
	          AND u.id.customerId = :customerId
	          AND u.id.customerOfficeId = :officeId
	          AND u.id.irSignDate = :signDate
	    """)
	    int approveIr(
	            @Param("poNumber") String poNumber,
	            @Param("customerId") String customerId,
	            @Param("officeId") String officeId,
	            @Param("signDate") LocalDate signDate,
	            @Param("today") LocalDate today
	    );


	    // 3️⃣ Reject IR
	    @Modifying
	    @Transactional
	    @Query("""
	        UPDATE IrUpload u
	        SET u.irRejectionDate = :today,
	            u.irApprovalDate = NULL
	        WHERE u.id.poNumber = :poNumber
	          AND u.id.customerId = :customerId
	          AND u.id.customerOfficeId = :officeId
	          AND u.id.irSignDate = :signDate
	    """)
	    int rejectIr(
	            @Param("poNumber") String poNumber,
	            @Param("customerId") String customerId,
	            @Param("officeId") String officeId,
	            @Param("signDate") LocalDate signDate,
	            @Param("today") LocalDate today
	    );


	    // 4️⃣ Fetch PDF path for download
	    @Query("""
	        SELECT u.installationPdfPath
	        FROM IrUpload u
	        WHERE u.id.poNumber = :poNumber
	          AND u.id.customerId = :customerId
	          AND u.id.customerOfficeId = :officeId
	          AND u.id.irSignDate = :signDate
	    """)
	    Optional<String> getPdfPath(
	            @Param("poNumber") String poNumber,
	            @Param("customerId") String customerId,
	            @Param("officeId") String officeId,
	            @Param("signDate") LocalDate signDate
	    );
	    

	//  Find all APPROVED IR PDFs for a PO + Office and return latest
	    @Query(value = """
	    	    SELECT 
	    	        installation_pdf_path
	    	    FROM ir_upload_table
	    	    WHERE po_number = :poNumber
	    	      AND customer_office_id = :officeId
	    	      AND ir_approval_date IS NOT NULL
	    	    ORDER BY ir_approval_date DESC
	    	""", nativeQuery = true)
	    	List<String> findApprovedPdfPathsForPoOffice(
	    	    @Param("poNumber") String poNumber,
	    	    @Param("officeId") String officeId
	    	);

	    boolean existsByIdPoNumberAndIdCustomerIdAndIdCustomerOfficeIdAndIrApprovalDateIsNotNull(
	            String poNumber,
	            String customerId,
	            String customerOfficeId
	    );
	    
	    @Query("""
	    	    SELECT u
	    	    FROM IrUpload u
	    	    WHERE u.id.poNumber = :poNumber
	    	      AND u.id.customerId = :customerId
	    	      AND u.id.customerOfficeId = :officeId
	    	      AND u.irApprovalDate IS NOT NULL
	    	    ORDER BY u.irApprovalDate DESC
	    	""")
	    	List<IrUpload> findAllApprovedIrForTask(
	    	        @Param("poNumber") String poNumber,
	    	        @Param("customerId") String customerId,
	    	        @Param("officeId") String officeId
	    	);

	    
	    @Query("""
	    	    SELECT COUNT(r) > 0
	    	    FROM IrUpload r
	    	    WHERE r.id.poNumber = :poNumber
	    	      AND r.id.customerId = :customerId
	    	      AND r.id.customerOfficeId = :officeId
	    	      AND r.irApprovalDate IS NOT NULL
	    	""")
	    	boolean isIrApproved(
	    	        @Param("poNumber") String poNumber,
	    	        @Param("customerId") String customerId,
	    	        @Param("officeId") String officeId
	    	);


}

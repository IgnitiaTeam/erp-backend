package com.super_admin_erp.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.super_admin_erp.dto.OemWorkResponseDto;
import com.super_admin_erp.model.OemWork;
import com.super_admin_erp.model.OemWorkId;

@Repository
public interface OemWorkRepository extends JpaRepository<OemWork, OemWorkId> {

    // 🔍 Fetch all OEM work records for a specific PO Number
    @Query("""
        SELECT w FROM OemWork w
        WHERE w.id.poNumber = :poNumber
        ORDER BY w.oemReferenceDate DESC
    """)
    List<OemWork> findByPoNumber(@Param("poNumber") String poNumber);

    // 🔍 Fetch all OEM work entries for a given OEM reference number
    @Query("""
        SELECT w FROM OemWork w
        WHERE w.id.oemRefNumber = :oemRefNumber
        ORDER BY w.statusChangeDate DESC
    """)
    List<OemWork> findByOemRefNumber(@Param("oemRefNumber") String oemRefNumber);

    // ⚙️ Update dummy → real OEM reference number (future use)
    @Modifying
    @Transactional
    @Query("""
        UPDATE OemWork w
        SET w.id.oemRefNumber = :newRefNumber
        WHERE w.id.oemRefNumber = :oldRefNumber
    """)
    int updateOemReferenceNumber(@Param("oldRefNumber") String oldRefNumber,
                                 @Param("newRefNumber") String newRefNumber);

    // ==========================================================
    // 🆕 ADDITION: Get Vendor PO Number using Stock ID
    // ==========================================================
    /**
     * Fetches vendor_po_number from Stock table based on stockId.
     * This will help automatically populate vendorPoNumber in OEM Work.
     */
    @Query("""
        SELECT s.vendorPoNumber.vendorPoNumber
        FROM Stock s
        WHERE s.stockId.stockId = :stockId
    """)
    String findVendorPoNumberByStockId(@Param("stockId") String stockId);
    
    
    @Query(value = """
    	    SELECT 
    	        w.oem_ref_number AS referenceNo,
    	        w.po_number AS poNumber,
    	        STRING_AGG(w.serial_number, ',') AS serialNumber,
    	        w.oem_id AS oemId,
    	        o.name AS oemName,
    	        w.status AS status,
    	        CAST(w.oem_reference_date AS TEXT) AS referenceDate,
    	        CAST(w.status_change_date AS TEXT) AS statusDate,
    	        CAST(w.oem_installation_date AS TEXT) AS installationDate,
    	        w.oem_pdf_path AS pdfPath
    	    FROM oem_work w
    	    LEFT JOIN oem o ON o.oem_id = w.oem_id
    	    WHERE w.status = :status
    	    GROUP BY 
    	        w.oem_ref_number,
    	        w.po_number,
    	        w.oem_id,
    	        o.name,
    	        w.status,
    	        w.oem_reference_date,
    	        w.status_change_date,
    	        w.oem_installation_date,
    	        w.oem_pdf_path
    	    """,
    	    nativeQuery = true)
    	List<OemWorkResponseDto> findByStatus(@Param("status") String status);


    @Modifying
    @Transactional
    @Query("""
        UPDATE OemWork w
        SET 
            w.status = :newStatus,
            w.oemInstallationDate = :installationDate,
            w.statusChangeDate = CURRENT_DATE,
            w.pdfPath = :pdfPath
        WHERE w.id.oemRefNumber = :referenceNo
    """)
    int updateOemWorkAsDone(
            @Param("referenceNo") String referenceNo,
            @Param("newStatus") String newStatus,
            @Param("installationDate") LocalDate installationDate,
            @Param("pdfPath") String pdfPath
    );

//    @Modifying
//    @Transactional
//    @Query("""
//        UPDATE ItemLocation il 
//        SET il.status = :newStatus
//        WHERE il.serialNumber IN (
//            SELECT w.id.serialNumber 
//            FROM OemWork w 
//            WHERE w.id.oemRefNumber = :referenceNo
//        )
//    """)
//    int updateItemLocationStatusByReference(
//            @Param("referenceNo") String referenceNo,
//            @Param("newStatus") String newStatus
//    );

    
}

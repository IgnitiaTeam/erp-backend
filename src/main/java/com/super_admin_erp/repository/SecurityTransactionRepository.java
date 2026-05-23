// File: com.super_admin_erp.repository.SecurityTransactionRepository

package com.super_admin_erp.repository;

import com.super_admin_erp.model.SecurityTransaction;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface SecurityTransactionRepository extends JpaRepository<SecurityTransaction, String> {

    /**
     * MODIFIED: Fetches a list of full SecurityTransaction records that are currently 'Active'
     * and belong to the specified deposit category (0 for EMD, 1 for Security).
     * The transactionType = 1 explicitly confirms it is a DEPOSIT record.
     *
     * @param category 0 for EMD, 1 for Security.
     * @return List of SecurityTransaction entities (all columns).
     */
    @Query("SELECT st FROM SecurityTransaction st " +
           "WHERE st.depositCategory = :category AND st.status = 'Active' AND st.transactionType = 1")
    List<SecurityTransaction> findActiveDepositsByCategory(@Param("category") Integer category);

    // ----------------------------------------------------------------------
    // --- NEW METHODS FOR RETURN/CANCELLATION LOGIC ---
    // ----------------------------------------------------------------------

    /**
     * NEW: Finds an existing transaction by its transaction ID.
     * This is useful for fetching the original record before updating its status.
     *
     * @param transactionId The primary key of the transaction.
     * @return An Optional containing the SecurityTransaction.
     */
    Optional<SecurityTransaction> findByTransactionId(String transactionId);

    /**
     * NEW: Custom update query to mark the ORIGINAL deposit record as 'Returned'.
     * This is used for both Instrument (BG/FDR) returns and the status update
     * component of an RTGS/NEFT return.
     *
     * @param transactionId The ID of the original deposit record to update.
     * @param newStatus The status to set (e.g., 'Returned - Instrument', 'Returned - Source Updated').
     * @param cancellationDate The date the return was initiated.
     * @return The number of records updated (should be 1).
     */
    @Modifying
    @Query("UPDATE SecurityTransaction st SET st.status = :newStatus, st.cancellationDate = :cancellationDate " +
           "WHERE st.transactionId = :transactionId AND st.transactionType = 1") // Ensure only a DEPOSIT record is updated
    int updateOriginalDepositStatus(
        @Param("transactionId") String transactionId,
        @Param("newStatus") String newStatus,
        @Param("cancellationDate") LocalDate cancellationDate
    );
}
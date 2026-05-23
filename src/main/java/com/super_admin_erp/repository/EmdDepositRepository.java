package com.super_admin_erp.repository;

import java.time.LocalDate;
import java.util.Collection;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.super_admin_erp.model.EmdDeposit;

@Repository
public interface EmdDepositRepository extends JpaRepository<EmdDeposit, String> {

    // Method used by getActiveDepositsForReturn in the service (case-insensitive find)
	List<EmdDeposit> findByStatusInIgnoreCase(Collection<String> statuses);

    /**
     * Finds a single EmdDeposit record using the unique transaction ID
     * provided during the original deposit (instrumentId / online reference).
     */
    Optional<EmdDeposit> findByOriginalTransactionId(String originalTransactionId);

    /**
     * Finds an EmdDeposit record by its original transaction ID and status, 
     * used specifically for the EMD Conversion flow. (NEW/REQUIRED for Service)
     */
    Optional<EmdDeposit> findByOriginalTransactionIdAndStatusIgnoreCase(String originalTransactionId, String status);

    /**
     * Checks if a Return Reference Number is already recorded in any transaction,
     * useful for preventing duplicate return payments.
     */
    boolean existsByReturnReferenceNo(String returnReferenceNo);
    
    /**
     * Checks for duplicate transactions based on the unique transaction ID (NEW/REQUIRED for Service)
     */
    boolean existsByOriginalTransactionId(String originalTransactionId);
    
    
    @Query(value = """
            SELECT 
                COUNT(*) AS total_count,
                COALESCE(SUM(deposit_amount), 0) AS total_value
            FROM emd_transactions
            WHERE issued_date BETWEEN :startDate AND :endDate AND status = 'Active'
            """,
            nativeQuery = true)
    List<Object[]> getEmdSummaryByDate(@Param("startDate") LocalDate startDate,
                                       @Param("endDate") LocalDate endDate);


    @Query(value = """
    	    SELECT 
    	        e.bid_no,
    	        e.bid_date,
    	        e.issued_date,
    	        e.customer_id,
    	        c.customer_name,
    	        e.deposit_amount,
    	        e.deposit_mode,
    	        e.instrument_id
    	    FROM emd_transactions e
    	    LEFT JOIN customer_master c
    	        ON e.customer_id = c.customer_id
    	    WHERE e.status='Active'
    	    and e.issued_date BETWEEN :startDate AND :endDate
    	    ORDER BY e.issued_date DESC
    	    """, nativeQuery = true)
    	List<Object[]> getEmdDetailsByDate(
    	        @Param("startDate") LocalDate startDate,
    	        @Param("endDate") LocalDate endDate
    	);
    	
    	List<EmdDeposit> findByStatusInAndIssuedDateBetween(
    	        Collection<String> statuses,
    	        LocalDate startDate,
    	        LocalDate endDate);


}
package com.super_admin_erp.repository;

import com.super_admin_erp.model.ChallanReceivingDetails;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ChallanReceivingDetailsRepository extends JpaRepository<ChallanReceivingDetails, Long> {
    
    // Find by customer ID
    List<ChallanReceivingDetails> findByCustomerId(String customerId);
    
    // Find by challan number
    ChallanReceivingDetails findByChallanNo(String challanNo);
    
    // Find by customer ID and challan number
    ChallanReceivingDetails findByCustomerIdAndChallanNo(String customerId, String challanNo);
    
    // Check if receiving details exist for a challan
    boolean existsByChallanNo(String challanNo);
    
    // Custom query to get receiving details ordered by creation date
    @Query("SELECT crd FROM ChallanReceivingDetails crd WHERE crd.customerId = :customerId ORDER BY crd.createdAt DESC")
    List<ChallanReceivingDetails> findReceivingDetailsByCustomerIdOrderByDate(@Param("customerId") String customerId);
    
    // Find all receiving details ordered by creation date
    @Query("SELECT crd FROM ChallanReceivingDetails crd ORDER BY crd.createdAt DESC")
    List<ChallanReceivingDetails> findAllOrderByCreatedAtDesc();
    
    // Count receiving details by customer
    @Query("SELECT COUNT(crd) FROM ChallanReceivingDetails crd WHERE crd.customerId = :customerId")
    long countByCustomerId(@Param("customerId") String customerId);
    
    // Find receiving details by date range
    @Query("SELECT crd FROM ChallanReceivingDetails crd WHERE crd.receivingDate BETWEEN :startDate AND :endDate ORDER BY crd.receivingDate DESC")
    List<ChallanReceivingDetails> findByReceivingDateBetween(@Param("startDate") java.time.LocalDate startDate, 
                                                           @Param("endDate") java.time.LocalDate endDate);
}
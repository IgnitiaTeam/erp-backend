package com.super_admin_erp.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.super_admin_erp.dto.CustomerDropdownDto;
import com.super_admin_erp.model.DeliveryChallan;

public interface DeliveryChallanConfirmationRepository extends JpaRepository<DeliveryChallan, String> {

    // ✅ Fetch distinct customers who have challans
//    @Query("SELECT DISTINCT cm.customerID, cm.customerName " +
//           "FROM DeliveryChallan dc " +
//           "JOIN dc.poNumber po " +
//           "JOIN po.customer cm")
//    List<Object[]> findDistinctCustomersFromChallan();
	@Query("""
		       SELECT DISTINCT new com.super_admin_erp.dto.CustomerDropdownDto(
		           c.customerID,
		           c.customerName
		       )
		       FROM DeliveryChallan dc
		       JOIN dc.poNumber po
		       JOIN po.customer c
		       WHERE NOT EXISTS (
		           SELECT 1
		           FROM ChallanReceivingDetails crd
		           WHERE crd.challanNo = dc.challanNo
		       )
		       """)
		List<CustomerDropdownDto> findCustomersWithPendingChallanReceiving();
		
		
    @Query("SELECT dc FROM DeliveryChallan dc " +
           "JOIN dc.poNumber po " +
           "JOIN po.customer cm " +
           "WHERE cm.customerID = :customerId")
    List<DeliveryChallan> findChallansByCustomer(@Param("customerId") String customerId);
}

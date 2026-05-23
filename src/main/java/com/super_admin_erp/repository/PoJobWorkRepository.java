package com.super_admin_erp.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.super_admin_erp.dto.PoJobWorkDto;
import com.super_admin_erp.model.PoJobWork;

@Repository
public interface PoJobWorkRepository extends JpaRepository<PoJobWork, String> {

	 @Query(value = "SELECT po_job_work_id FROM po_job_work ORDER BY po_job_work_id DESC LIMIT 1", nativeQuery = true)
	 String findLastPoJobWorkId();
	 
	 @Query("""
			    SELECT new com.super_admin_erp.dto.PoJobWorkDto(
			        j.poJobWorkId,
			        j.sno,
			        j.description,
			        j.tentativeDate,
			        j.unitPrice
			    )
			    FROM PoJobWork j
			    WHERE j.purchaseOrder.poNumber = :poNumber
			    ORDER BY j.sno ASC
			""")
			List<PoJobWorkDto> searchJobWork(@Param("poNumber") String poNumber);
	 
	 List<PoJobWork> findByPurchaseOrder_PoNumber(String poNumber);

}

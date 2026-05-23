package com.super_admin_erp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.super_admin_erp.model.JobWorkExpenditure;

@Repository
public interface JobWorkExpenditureRepository
        extends JpaRepository<JobWorkExpenditure, String> {

    // 🔹 Optional (for future use)
    // List<JobWorkExpenditure> findByPoNumber(String poNumber);

    // 🔹 Optional (for future use)
    // List<JobWorkExpenditure> findByJobWorkId(String jobWorkId);
	
	@Query(
		    value = "SELECT expenditure_id FROM job_work_expenditure ORDER BY expenditure_id DESC LIMIT 1",
		    nativeQuery = true
		)
		String findLastExpenditureId();

}

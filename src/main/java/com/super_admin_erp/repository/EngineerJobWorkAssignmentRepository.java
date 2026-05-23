package com.super_admin_erp.repository;

import com.super_admin_erp.model.EngineerJobWorkAssignment;
import com.super_admin_erp.model.EngineerJobWorkId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EngineerJobWorkAssignmentRepository
        extends JpaRepository<EngineerJobWorkAssignment, EngineerJobWorkId> {

	List<EngineerJobWorkAssignment> findByIdPoNumberAndIdOfficeIdAndIdEngineerId(
            String poNumber,
            String officeId,
            String engineerId
    );
	
	List<EngineerJobWorkAssignment>
    findByIdPoNumberAndIdOfficeIdAndIdEngineerIdAndIdJobWorkId(
            String poNumber,
            String officeId,
            String engineerId,
            String jobWorkId
    );
}

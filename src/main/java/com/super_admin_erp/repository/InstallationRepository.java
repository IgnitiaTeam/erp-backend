package com.super_admin_erp.repository;

import com.super_admin_erp.model.Installation;
import com.super_admin_erp.model.InstallationId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface InstallationRepository extends JpaRepository<Installation, InstallationId> {
	
}

package com.super_admin_erp.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.super_admin_erp.model.UserCompany;
import java.util.List;


@Repository
public interface UserCompanyRepository extends JpaRepository<UserCompany, Long>{

	UserCompany findFirstByOrderByIdAsc();
	
//	Optional<UserCompany> findById(Long id);
	
	Optional<UserCompany> findById(Long id);
	
}

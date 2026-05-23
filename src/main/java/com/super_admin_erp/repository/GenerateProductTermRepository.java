package com.super_admin_erp.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.super_admin_erp.model.GeneratePoProduct;
import com.super_admin_erp.model.GenerateProductTerms;
import com.super_admin_erp.model.GeneratePo;

public interface GenerateProductTermRepository extends JpaRepository<GenerateProductTerms, Long>{
	
	List<GenerateProductTerms> findByGenerateProductTerms(GeneratePo poProduct);

}

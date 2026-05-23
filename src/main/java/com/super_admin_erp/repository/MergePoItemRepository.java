package com.super_admin_erp.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.super_admin_erp.model.MergePoItem;

public interface MergePoItemRepository extends JpaRepository<MergePoItem, Long> {

	Optional<MergePoItem> findByPoItemId(String poItemId);
	
}

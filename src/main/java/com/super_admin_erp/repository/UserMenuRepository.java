package com.super_admin_erp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.super_admin_erp.model.UserMenu;

@Repository
public interface UserMenuRepository extends JpaRepository<UserMenu, Long>{
	 boolean existsByMenuName(String menuName);
	 
	 void deleteById(Long menuId);
}

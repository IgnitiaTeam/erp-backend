package com.super_admin_erp.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.super_admin_erp.model.User;
import java.util.List;



@Repository
public interface UserRepository extends JpaRepository<User, Long>{
	Optional<User> findByUserNameAndPassword(String username, String password);
	
	List<User> findByEmail(String email);
	

}

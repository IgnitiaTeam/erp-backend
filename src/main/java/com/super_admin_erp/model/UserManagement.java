package com.super_admin_erp.model;

import org.apache.fontbox.afm.Ligature;

import jakarta.annotation.Generated;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "user_management")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserManagement {

	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Column(name="user_name",length = 100)
	private String userName;
	
	@Column(name="user_email",length = 60)
	private String userEmail;
	
	@Column(name="user_type",length = 15)
	private String userType;
	
	@Column(name="password",columnDefinition = "text")
	private String password;
	
	@Column(name="company_name",length = 100)
	private String companyName;
	
	@Column(name="company_id",length = 10)
	private String companyId;
	
	@Column(name="db_name",length = 10)
	private String dbName;
	
	@Column(name = "is_active")
	private boolean isActive;
	
	@Column(name="phone_number",length = 10)
	private String phoneNumber;
	
	@Column(name="designation",length = 100)
	private String designation;
	
	@Column(name = "first_login")
    private boolean firstLogin = true; // default value true when new user created
	
}

package com.super_admin_erp.model;

import java.util.HashSet;
import java.util.Set;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "users")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class User {

 @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;
	 @Column(name = "user_name",columnDefinition = "text")
	    private String userName;
	 @Column(name = "designation",length = 100)
	    private String designation;
	 @Column(name = "phone_code",length = 5)
	    private String phoneCode;
	 @Column(name = "email",length = 60)
	    private String email;
	 @Column(name = "phone_number",length = 10)
	    private String phoneNumber;
	 @Column(name = "password",columnDefinition = "text")
	    private String password;
	 
	 @Column(name = "user_type",length = 15)
	    private String userType;
	 
	
	
}

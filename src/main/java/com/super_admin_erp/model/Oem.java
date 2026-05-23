package com.super_admin_erp.model;

import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "oem")
public class Oem {

	@Id
	 @Column(name = "oem_id",nullable = false, unique = true, length = 4)
	String oemId;
    @Column(name = "name", nullable = false, length = 100)
    private String name;
    @Column(name = "address1", columnDefinition = "TEXT")
    private String address1;
    @Column(name = "address2", columnDefinition = "TEXT")
    private String address2;
    @Column(name = "phone", length = 10)
    private String phone;
    
    @Column(name="state", nullable = false,  length = 50)
    private String state;
    
    @Column(name="district", nullable = false,  length = 50)
    private String district;
    
    @Column(name = "pincode",  precision = 6, scale = 0)
    private String pincode;
    
    @Column(name="email",   length = 50)
    private String email;
    
    @Column(name="pan",   length = 10)
    private String pan;
    
    @Column(name="gstin",   length = 16)
    private String gstin;
	    
	    
	    @OneToMany(mappedBy = "oem", cascade = CascadeType.ALL, orphanRemoval = true)
	    @JsonManagedReference
//	    private List<OemContacts> contacts; 
	    private List<OemContacts> contacts= new ArrayList<>(); 
	
	
	
	
}

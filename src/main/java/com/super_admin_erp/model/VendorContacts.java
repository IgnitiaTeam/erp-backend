package com.super_admin_erp.model;

import com.fasterxml.jackson.annotation.JsonBackReference;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "vendor_contacts")
public class VendorContacts {
	
		//	After againAfter discussion with ashok sir ,26-08-2025 ,maximum columns removed
    @Id
	 @Column(name = "vendor_person_id",nullable = false, unique = true, length = 10)
	private String vendorPersonId; 
    @Column(name = "name", nullable = false, length = 60)
    private String name;
    @Column(name = "designation",  length = 100)
    private String designation;
    @Column(name="email", nullable = false,  length = 50)
    private String email;
    @Column(name = "number",nullable = false, length = 10)
    private String number;


    @ManyToOne
    @JoinColumn(name = "vendor_id")
    @JsonBackReference
    private Vendor vendor;
    
    
}

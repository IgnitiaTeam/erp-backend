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
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "oem_contacts")
public class OemContacts {
//	//	After againAfter discussion with ashok sir ,26-08-2025 ,maximum columns removed
	
	@Id
	 @Column(name = "oem_person_id",nullable = false, unique = true, length = 10)
	private String oemPersonId; 
	
	 @Column(name = "name", nullable = false, length = 100)
	    private String name;
	 
	    @Column(name = "designation",  length = 25)
	    private String designation;
	    
	    @Column(name="email",  length = 50)
	    private String email;
	    @Column(name = "number", length = 10)
	    private String number;
    

    @ManyToOne
    @JoinColumn(name = "oem_id")
    @JsonBackReference
    private Oem oem;
}

package com.super_admin_erp.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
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
@Table(name = "tax_master")
public class TaxMaster {

	@Id
    @Column(name = "tax_id",length = 3)
    private String taxId; 

	@Column(name = "tax_value")
	    private Double taxValue;
	
	 @Column(name = "active")
	    private Boolean active;
	 

}

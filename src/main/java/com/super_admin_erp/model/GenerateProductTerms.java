package com.super_admin_erp.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;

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
@Table(name = "generate_product_terms")
public class GenerateProductTerms {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Column(name = "term_name", length = 50)
	private String termName;
	
	@Column(name = "term_value", columnDefinition = "text")
	private String termValue;
	
	@ManyToOne
	@JoinColumn(name = "vendor_po_number", referencedColumnName = "vendor_po_number")
	@JsonBackReference
	private GeneratePo generateProductTerms;

}


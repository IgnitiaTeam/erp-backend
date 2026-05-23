package com.super_admin_erp.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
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
@Table(name="network_under_service")
public class NetworkUnderService {

	@Id
    @Column(name = "network_service_id", nullable = false, length = 50)
    private String networkId; 
	
	@Column(name="description", columnDefinition = "text")
	private String description;
	
	@ManyToOne
	@JoinColumn(name="office_id", referencedColumnName = "customer_office_id")
	private CustomerOfficeMaster customerOfficeMaster;
}

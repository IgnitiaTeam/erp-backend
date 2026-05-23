package com.super_admin_erp.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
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
@Table(name = "nodal_agency")
public class NodalAgency {

	@Id
    @Column(name="nodal_id", nullable = false, unique = true, length = 10)
    private String nodalId;
    @Column(name="nodal_name",  unique = true, length = 100)
    private String nodalName;
    @Column(name="nodal_address1",  columnDefinition = "text")
    private String nodalAddress1;
    @Column(name="nodal_address2",  columnDefinition = "text")
    private String nodalAddress2;
    @Column(name="nodal_state",   length = 60)
    private String nodalState;
    @Column(name="nodal_district",   length = 70)
    private String nodalDistrict;
    @Column(name = "nodal_pincode",  precision = 6, scale = 0)
    private Integer nodalPincode;
    @Column(name="nodal_email",   length = 60)
    private String nodalEmail;
    @Column(name = "nodal_contact",  precision = 10, scale = 0)
    private Long nodalContact;
    @Column(name="nodal_type", length = 70)
    private String nodalType;
    @Column(name="nodal_gstin",  length = 16)
    private String nodalGstin;
    @Column(name="nodal_department",  length = 100)
    private String nodalrDepartment;
    @Column(name="nodal_ministry",  length = 100)
    private String nodalMinistry;
	
}

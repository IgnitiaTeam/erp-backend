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
@Table(name="customer_office_master")
public class CustomerOfficeMaster {

	@Id
	@Column(name = "customer_office_id",length = 10)
	private String customerOfficeId;
//	Primary key CO1,CO2,CO3...
	
	@ManyToOne
	@JoinColumn(name = "customer_id",referencedColumnName = "customer_id")
	private CustomerMaster customerId;
//	foreignID
	
	
	
	 @Column(name="office_name", nullable = false, columnDefinition = "text")
	    private String officeName;
	 
	    @Column(name="office_address1", nullable = false, columnDefinition = "text")
	    private String officeAddress1;
	    @Column(name="office_address2",  columnDefinition = "text")
	    private String officeAddress2;
	    @Column(name="office_state",   length = 70)
	    private String officeState;
	    @Column(name="office_district",   length = 80)
	    private String officeDistrict;
	    @Column(name = "office_pincode",  precision = 6, scale = 0)
	    private Integer officePincode;
	    @Column(name="office_email",   length = 60)
	    private String officeEmail;
	    @Column(name = "office_contact",  precision = 10, scale = 0)
	    private Long officerContact;
	    @Column(name="office_type",  length = 100)
	    private String officeType;
	    @Column(name="office_gstin",  length = 16)
	    private String officeGstin;
		public String getCustomerLocation() {
			// TODO Auto-generated method stub
			return null;
		}
	    
	
}

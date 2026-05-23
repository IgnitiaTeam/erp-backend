package com.super_admin_erp.model;

import org.springframework.stereotype.Service;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.IdClass;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import jakarta.persistence.TableGenerator;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "customer_master")
public class CustomerMaster {
	// Primary Key C1,C2,C3,,,,
    @Id
    @Column(name="customer_id", nullable = false, unique = true, length = 10)
    private String customerID;
    @Column(name="customer_name",  columnDefinition = "text")
    private String customerName;
    @Column(name="customer_address1", nullable = false, columnDefinition = "text")
    private String customerAddress1;
    @Column(name="customer_address2",  length = 50,columnDefinition = "text")
    private String customerAddress2;
    @Column(name="customer_state", nullable = false,  length = 50)
    private String customerState;
    @Column(name="customer_district", nullable = false,  length = 50)
    private String customerDistrict;
    @Column(name = "customer_pincode",  precision = 6, scale = 0)
    private Integer customerPincode;
    @Column(name="customer_email",   length = 60)
    private String customerEmail;
    @Column(name = "customer_contact",  precision = 10, scale = 0)
    private Long customerContact;
    @Column(name="customer_type", nullable = false, length = 100)
    private String customerType;
    @Column(name="customer_gstin",  length = 16)
    private String customerGstin;
    @Column(name="customer_department",  columnDefinition = "text")
    private String customerDepartment;
    @Column(name="customer_ministry",  columnDefinition = "text")
    private String customerMinistry;
}


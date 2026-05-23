package com.super_admin_erp.model;

import java.time.LocalDate;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "po_Job_Work")
public class PoJobWork {

	@Id
    @Column(name = "po_job_work_id", nullable = false, unique = true, length = 10)
    private String poJobWorkId;
	// id= PJ1,PJ2.....
	 @Column(name = "sno", nullable = false)
	 private int sno;
	 
	 @Column(name = "description", nullable = false,columnDefinition = "TEXT" )
	 private String description;
	 
	 @Column(name="tentative_date")
	 private LocalDate tentativeDate;
	 
	 @ManyToOne
	 @JoinColumn(name = "po_number")
	 @JsonIgnore
	 private PurchaseOrder purchaseOrder;
	 
//	 new column
	 @Column(name="unit_price")
	 private Double unitPrice;
}

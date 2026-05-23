package com.super_admin_erp.model;

import java.time.LocalDate;

import javax.print.event.PrintJobAttributeEvent;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "analysis_job_work")
public class AnalysisJobWork {

	@Id
    @Column(name = "job_work_id", nullable = false, unique = true, length = 10)
    private String jobWorkId;
	// id= AJ1,AJ2.....
	 @Column(name = "sno", nullable = false)
	 private int Sno;
	 
	 @Column(name = "description", nullable = false,columnDefinition = "TEXT" )
	 private String description;
	 
	 @Column(name="tentative_start_date")
	 private LocalDate tentativeStartDate;
	 
	 @Column(name="tentative_date")
	 private LocalDate tentativeDate;
	 
	 @Column(name="estimated_price", length = 20)
	 private double estimatedPrice;
	 
	 @ManyToOne
	 @JoinColumn(name="po_job_work_id", referencedColumnName = "po_job_work_id")
	 private PoJobWork poJobWork;
	 
	 @ManyToOne
	    @JoinColumn(name = "analysis_id")
	    private AnalysisPo analysisPO;
}

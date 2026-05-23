package com.super_admin_erp.model;

import java.io.Serializable;
import java.time.LocalDate;

import com.fasterxml.jackson.annotation.JsonFormat;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Embeddable
public class EngineerJobWorkId implements Serializable {

    @Column(name = "office_id", length = 10)
    private String officeId;

    @Column(name = "er_id", length = 10)
    private String engineerId;

    @Column(name = "po_number", length = 20)
    private String poNumber;

    @Column(name = "job_work_id", length = 10)
    private String jobWorkId;
    
    @Column(name = "assign_date")
    @JsonFormat(pattern="yyyy-MM-dd")
    private LocalDate assignDates; 
}

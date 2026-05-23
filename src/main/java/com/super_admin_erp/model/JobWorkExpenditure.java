package com.super_admin_erp.model;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "job_work_expenditure")
public class JobWorkExpenditure {

    // 🔑 Primary Key (custom string ID like JWE001)
    @Id
    @Column(name = "expenditure_id", length = 20, nullable = false)
    private String expenditureId;

    // 🔗 Reference fields
    @Column(name = "job_work_id", length = 10, nullable = false)
    private String jobWorkId;

    @Column(name = "po_number", length = 30, nullable = false)
    private String poNumber;

    // 🧾 Bill details
    @Column(name = "agency_bill_no", length = 50, nullable = false)
    private String agencyBillNo;

    @Column(name = "bill_date", nullable = false)
    private LocalDate billDate;

    @Column(name = "amount", nullable = false)
    private Double amount;

    // 📄 Uploaded bill file path
    @Column(name = "bill_file_path", columnDefinition = "TEXT")
    private String billFilePath;
}

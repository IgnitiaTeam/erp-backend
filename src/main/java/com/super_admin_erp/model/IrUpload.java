package com.super_admin_erp.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.time.LocalDate;
import java.util.Date;

@Entity
@Getter
@Setter
@NoArgsConstructor 
@AllArgsConstructor
@Table(name = "ir_upload_table")
public class IrUpload {

    @EmbeddedId
    private IrUploadId id;

    @Column(name = "installation_pdf_path", columnDefinition = "text")
    private String installationPdfPath;

    @Column(name = "ir_signed_by", length = 100)
    private String irSignedBy; 

    @Column(name = "designation", length = 50)
    private String designation;

//    @Column(name = "approval_status", length = 20)
//    private String approvalStatus; // PENDING, APPROVED, REJECTED

    @Column(name = "ir_approval_date")
    private LocalDate irApprovalDate;  // when approved

    @Column(name = "ir_rejection_date")
    private LocalDate irRejectionDate; // when rejected
}

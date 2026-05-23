package com.super_admin_erp.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;

@Entity
@Table(name = "soft_under_service")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class SoftUnderService {

    @Id
    @Column(name = "software_id", nullable = false, length = 50)
    private String softwareId;   // Primary Key (varchar)

    @Column(name = "service_entry_dt")
    private LocalDate serviceEntryDt;

    @Column(name = "licence_number", length = 100)
    private String licenceNumber;

    @Column(name = "software_name", length = 150)
    private String softwareName;

    @Column(name = "service_start_dt")
    private LocalDate serviceStartDt;

    @Column(name = "service_end_dt")
    private LocalDate serviceEndDt;

    // ⭐ FOREIGN KEY → oem.oem_id
    @ManyToOne
    @JoinColumn(name = "oem_id", referencedColumnName = "oem_id")
    private Oem oem;

    @Column(name = "is_b2b")
    private Boolean isB2b;

    @Column(name = "software_discription", columnDefinition = "text")
    private String softwareDescription;
}

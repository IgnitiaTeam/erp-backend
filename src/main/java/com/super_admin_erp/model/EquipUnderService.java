package com.super_admin_erp.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "equip_under_service")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class EquipUnderService {

    @Id
    @Column(name = "equip_id", nullable = false, length = 50)
    private String equipId;   // Primary Key (varchar)

    @Column(name = "service_entry_dt")
    private LocalDate serviceEntryDt;

    @Column(name = "serial_number", length = 100)
    private String serialNumber;

    @Column(name = "equip_name", length = 150)
    private String equipName;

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
}

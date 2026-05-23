package com.super_admin_erp.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.time.LocalDate;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "installation")
public class Installation {

    // --- Composite Key ---
    @EmbeddedId
    private InstallationId id;

    // --- Data Fields from Schema Image ---
    
    @Column(name = "remarks", columnDefinition = "text")
    private String remarks;

    // The second 'date' field in the schema (Could be record creation date/status date)
//    @Column(name = "date")
//    private LocalDate recordDate;
    
    // 2. Relationship to Engineer (linked by er_id)
    @ManyToOne
    @JoinColumn(name = "er_id", referencedColumnName = "engineer_id", updatable = false)
    private Engineer engineer; 
}
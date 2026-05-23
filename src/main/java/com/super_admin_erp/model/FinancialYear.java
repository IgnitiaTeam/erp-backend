package com.super_admin_erp.model;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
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
@Table(name = "financial_year")
public class FinancialYear {
   
	@Id
	@Column(name = "fy_id",length = 4)
	private String fyId;

    @Column(name = "display_name",length = 8)
    private String displayName; // e.g., 2024-25
    
    @Column(name = "start_date")
    private LocalDate startDate;   // store as String(DD-MM-YYYY) or LocalDate
    @Column(name = "end_date")
    private LocalDate endDate;

    
}
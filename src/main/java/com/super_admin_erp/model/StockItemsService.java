package com.super_admin_erp.model;

import com.fasterxml.jackson.annotation.JsonBackReference;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinColumns;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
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
@Table(name = "stock_items_service")
public class StockItemsService {

    @Id
    @Column(name = "service_stock_item_id",length = 10)
    private String serviceStockItemId;
    
    @Column(name = "license_no",columnDefinition = "text")  
    private String licenseNo;

    @Column(name = "part_no",columnDefinition = "text")
    private String partNo;
    
    @Column(name = "start_date")
  private LocalDate startDate;
	@Column(name = "end_date")
  private LocalDate endDate;
    @ManyToOne
    @JoinColumns({
        @JoinColumn(name = "stock_id", referencedColumnName = "stock_id"),
        @JoinColumn(name = "po_number", referencedColumnName = "po_number")
    })
    @JsonBackReference
    private Stock stock;
}
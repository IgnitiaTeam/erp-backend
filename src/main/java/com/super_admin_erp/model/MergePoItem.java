package com.super_admin_erp.model;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "merge_po_item")
public class MergePoItem {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	@Column(name = "po_item_id",  length = 20)
    private String poItemId;
    @Column(name = "combined_po_item_id",  columnDefinition = "text")
    private String combinedPoItemId;
    @Column(name = "sno")
    private int Sno;
    @Column(name = "combined_sno", columnDefinition = "text")
    private String combinedSno;
    @Column(name = "unit_price",   length = 8)
    private String unitPrice;
    @Column(name = "quantity",   length = 4)
    private String quantity;
    @Column(name = "total_price", length = 9)
    private String totalPrice;
    @Column(name = "description", columnDefinition = "TEXT" )
    private String description;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "po_number")
    @JsonIgnore
    private MergePurchaseOrder mergePurchaseOrder;
}

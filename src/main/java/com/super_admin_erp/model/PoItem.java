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
@Table(name = "po_item")
public class PoItem {
	@Id
    @Column(name = "po_item_id", nullable = false, unique = true, length = 10)
    private String poItemId;
//  Primary key like ,PI1 ,PI2,PI3......
    @Column(name = "sno", nullable = false)
    private int Sno;
    @Column(name = "unit", nullable = false,  length = 10)
    private String unit;
    @Column(name = "unit_price", nullable = false,  length = 8)
    private String unitPrice;
    @Column(name = "quantity", nullable = false,  length = 4)
    private String quantity;
    @Column(name = "total_price", nullable = false,  length = 9)
    private String totalPrice;
    @Column(name = "analyse_item",  length = 4)
    private Integer analyseItem;
    @Column(name = "gen_item",  length = 4)
    private Integer genItem;
    @Column(name = "analyse_item_check",   length = 7)
    private String analyseItemCheck;
    @Column(name = "gen_item_check",   length = 7)
    private String genItemCheck;
    @Column(name = "description", nullable = false,columnDefinition = "TEXT" )
    private String description;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "po_number")
    @JsonIgnore
    private PurchaseOrder purchaseOrder;
}

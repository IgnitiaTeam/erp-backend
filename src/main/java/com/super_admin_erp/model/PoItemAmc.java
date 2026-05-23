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
@Table(name = "po_item_amc")
public class PoItemAmc {
	 @Id
	    @Column(name = "po_item_id", nullable = false, unique = true, length = 10)
	    private String poItemId;
//	    primary key like in series SR1 ,SR2,SR3....
	  @Column(name = "sno", nullable = false)
    private int sno;
	@Column(name = "description" ,columnDefinition = "TEXT")
    private String description;
    @Column(name = "quantity", nullable = false,  length = 4)
    private String quantity;
    @Column(name = "unit_price", nullable = false,  length = 8)
    private String unitPrice;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "po_number")
    @JsonIgnore
    private PurchaseOrder purchaseOrder;
}

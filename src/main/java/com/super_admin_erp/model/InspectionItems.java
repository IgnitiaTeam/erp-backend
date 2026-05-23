package com.super_admin_erp.model;

import java.sql.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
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
@Table(name = "inspection_item")
public class InspectionItems {

	@Id
	@Column(name = "inspection_item_id",length = 10)
	private String inspectionItemId;

	@Column(name = "description", columnDefinition = "TEXT")
	private String description;

	@Column(name = "qty")
	private Integer qty;
	@Column(name = "accepted_qty")
	private Integer acceptedQty;
	@Column(name = "rejected_qty")
	private Integer rejectedQty;
	@Column(name = "invoice_qty")
	private Integer invoiceQty;

	@Column(name = "accepted_serials", columnDefinition = "TEXT")
	private String acceptedSerials;
	@Column(name = "rejected_serials", columnDefinition = "TEXT")
	private String rejectedSerials;
	@Column(name = "verified")
	private boolean verified;
	@Column(name = "remarks", length = 60)
	private String remarks;
	
	@Column(name = "item_type",length = 10)
	private String itemType;
	
	
	@ManyToOne
	@JoinColumn(name = "item_id_vpo", referencedColumnName = "item_id")
	private GeneratePoProduct itemIdGpo;

	@ManyToOne
	@JoinColumn(name = "inspection_id") // fix: refer to inspection.id, not gemPo
	private Inspection inspectionItems;

}

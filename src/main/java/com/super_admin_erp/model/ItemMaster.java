package com.super_admin_erp.model;

import jakarta.persistence.Column;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Table(name = "item_master")
public class ItemMaster {

	@Id
	@Column(name="item_id")
	private String itemId;
	@Column(name = "item_name")
	private String itemName;
	@Column(name = "item_type",length = 10)
	private String itemType;
	
	@Column(name = "unit")
	private String unit;
	@Column(name = "hsn",length = 8)
	private String hsn;
	@Column(name = "model_no",columnDefinition = "text")
	private String modelNo;
	
	
}

package com.super_admin_erp.model;

import jakarta.persistence.Column;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Table(name = "item_serial_master")
public class ItemSerialMaster {

	@Id
	@Column(name = "serial_id")
	private String serialId;
//	genreate IS1,IS2,,,,
	
	@ManyToOne
	@Column(name = "item_id",length = 3)
	private String itemId;
//	foreign key
	
	@ManyToOne
	@Column(name="po_number",length = 50)
	private String poNumber;
//	foreing key
	@Column(name = "serial_no",columnDefinition = "text")
	private String serailNo;
	
//	implement this on delivery page, make description editable
	
	
}

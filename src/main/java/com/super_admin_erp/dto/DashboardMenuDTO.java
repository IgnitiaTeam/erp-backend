package com.super_admin_erp.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class DashboardMenuDTO {

	 private Long id;
	    private String menu_item_name;
	    private String path;
	    private String priority;
	    private String parent_id;
}

package com.super_admin_erp.model;

import groovyjarjarpicocli.CommandLine.Help.Ansi.Text;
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
@Table(name="dashboard_menu")
public class DashboardMenu {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	Long id;
	
	@Column(name="menu_item_name",columnDefinition = "text")
	private String menu_item_name;
	@Column(name="path",columnDefinition = "text")
	private String path;
	@Column(name="priority",length = 3)
	private String priority;
	@Column(name="parent_id",columnDefinition = "text")
	private String parent_id;
	
}

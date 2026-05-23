package com.super_admin_erp.dto;

import java.util.regex.Matcher;

import com.fasterxml.jackson.annotation.ObjectIdGenerators.StringIdGenerator;

import jakarta.persistence.Column;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ItemDetailAmcDto {

	private String poItemId;
	private int sno;
  	private String serialNo;
	private String descriptionBlock;
	private  String quantity;
	private String costPerEquipment;

}

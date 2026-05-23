package com.super_admin_erp.controller;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ApiResponseAssignment<T> {
	 private boolean success;
	    private String message;
	    private T data;
}

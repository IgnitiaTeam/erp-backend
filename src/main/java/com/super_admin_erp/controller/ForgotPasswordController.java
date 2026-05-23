package com.super_admin_erp.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.super_admin_erp.model.ForgotPasswordRequest;
import com.super_admin_erp.service.ForgotPasswordService;

@RestController
@RequestMapping("/api/forget-password")
public class ForgotPasswordController {
	
	 @Autowired
	    private ForgotPasswordService forgotPasswordService;

//	    @PostMapping("/send-password")
//	    public String sendPassword(@RequestBody ForgotPasswordRequest request) {
//	        forgotPasswordService.sendPassword(request.getUserEmail());
//	        return "Password sent successfully!";
//	    }

}

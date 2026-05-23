package com.super_admin_erp.service;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import com.super_admin_erp.model.UserManagement;
import com.super_admin_erp.repository.UserManagementRepository;


@Service
public class ForgotPasswordService {
	  @Autowired
	    private UserManagementRepository userManagementRepository;

//	    @Autowired
//	    private JavaMailSender mailSender;
//
//	    public void sendPassword(String userEmail) {
//	        UserManagement user = userManagementRepository.findByUserEmail(userEmail)
//	                .orElseThrow(() -> new RuntimeException("Email not found!"));
//
//	        SimpleMailMessage msg = new SimpleMailMessage();
//	        msg.setTo(userEmail);
//	        msg.setSubject("Your Ignitia ERP Password");
//	        msg.setText("Your password is: " + user.getPassword() + "\n\nPlease change it after logging in.");
//
//	        mailSender.send(msg);
//	    }
}

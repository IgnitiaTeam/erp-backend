package com.super_admin_erp.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.super_admin_erp.model.ChangePasswordRequest;
import com.super_admin_erp.model.UserManagement;
import com.super_admin_erp.repository.UserManagementRepository;

@Service
public class FirstLoginService {

	@Autowired
    private UserManagementRepository userManagementRepository;

    @Autowired
    private PasswordEncoder passwordEncoder; // or encode manually if not using Spring Security

    public void changePassword(ChangePasswordRequest request) {
        UserManagement user = userManagementRepository.findByUserEmail(request.getUserEmail())
                .orElseThrow(() -> new RuntimeException("User not found!"));

        if (!passwordEncoder.matches(request.getCurrentPassword(), user.getPassword())) {
            throw new RuntimeException("Current password is incorrect!");
        }

        user.setPassword(passwordEncoder.encode(request.getNewPassword()));
        user.setFirstLogin(false);
        userManagementRepository.save(user);
    }
}

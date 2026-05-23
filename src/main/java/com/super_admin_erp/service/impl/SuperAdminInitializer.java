package com.super_admin_erp.service.impl;

import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Component;

import com.super_admin_erp.model.SuperAdmin;
import com.super_admin_erp.repository.SuperAdminRepository;


@Component
public class SuperAdminInitializer implements CommandLineRunner {

    private final SuperAdminRepository repo;
    private final BCryptPasswordEncoder passwordEncoder;

    public SuperAdminInitializer(SuperAdminRepository repo) {
        this.repo = repo;
        this.passwordEncoder = new BCryptPasswordEncoder();
    }

    @Override
    public void run(String... args) throws Exception {
        String defaultUsername = "Ignitia";
        String defaultPassword = "123"; // plain password

        repo.findBySuperAdminUsername(defaultUsername).ifPresentOrElse(
            admin -> {
                System.out.println("✅ SuperAdmin already exists: " + admin.getSuperAdminUsername());
            },
            () -> {
                SuperAdmin newAdmin = new SuperAdmin();
                newAdmin.setSuperAdminUsername(defaultUsername);
                newAdmin.setPassword(passwordEncoder.encode(defaultPassword));
                repo.save(newAdmin);
                System.out.println("🆕 Default SuperAdmin inserted: " + defaultUsername);
            }
        );
    }
}
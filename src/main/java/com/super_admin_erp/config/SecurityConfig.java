package com.super_admin_erp.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {
    
	
	  @Bean
	    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
	        http
	            .authorizeHttpRequests(auth -> auth
	                .requestMatchers("/admin/superadmin/login").permitAll()
	                .requestMatchers("/api/user-management/login").permitAll()
	                .requestMatchers("/api/purchase-order/download-file").permitAll()
	                .requestMatchers("*").permitAll()
	                .requestMatchers("/admin/**","/api/**", "/auth/**", "/public/**").permitAll()
	                .anyRequest().authenticated()
	            )
	            .csrf(csrf -> csrf.disable());

	        return http.build();
	    }
	  
	
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}
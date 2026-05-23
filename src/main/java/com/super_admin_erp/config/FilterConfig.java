package com.super_admin_erp.config;
import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class FilterConfig {

    @Bean
    public FilterRegistrationBean<DatabaseContextFilter> databaseContextFilter() {
        FilterRegistrationBean<DatabaseContextFilter> registrationBean = new FilterRegistrationBean<>();
        registrationBean.setFilter(new DatabaseContextFilter());
//        registrationBean.addUrlPatterns("/api/*"); // Apply to API routes
        registrationBean.addUrlPatterns("/*"); // Apply to API routes
        return registrationBean;
    }
}
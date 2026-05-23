package com.super_admin_erp.controller;

import com.super_admin_erp.config.DatabaseContextHolder;
import com.super_admin_erp.config.DataSourceConfig;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;

public abstract class BaseController {

    @Autowired
    private DataSourceConfig dataSourceConfig;

    protected void setDatabaseContextFromHeader(HttpServletRequest request) {
        String dbName = request.getHeader("X-DB-Name");
        if (dbName == null || dbName.isEmpty()) {
            throw new RuntimeException("Missing X-DB-Name header");
        }

        // Register the DB if not already
        dataSourceConfig.registerNewDataSource(dbName);

        // Set DB context
        DatabaseContextHolder.setCurrentDb(dbName);
    }

    protected void clearDatabaseContext() {
        DatabaseContextHolder.clear();
    }
}

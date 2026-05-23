package com.super_admin_erp.config;
import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.stereotype.Component;

import java.io.IOException;
//@Component
public class DatabaseContextFilter implements Filter {
	 @Override
	    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
	            throws IOException, ServletException {
	        
	        HttpServletRequest httpRequest = (HttpServletRequest) request;
	        String dbName = httpRequest.getHeader("X-DB-Name");
	        System.out.println("X-DB-Name "+dbName);
	        if (dbName != null && !dbName.isEmpty()) {
	            DatabaseContextHolder.setCurrentDb(dbName);
	        }

	        try {
	            chain.doFilter(request, response);
	        } finally {
	            DatabaseContextHolder.clear();
	        }
	    }
}

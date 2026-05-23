package com.super_admin_erp.config;

import org.springframework.jdbc.datasource.lookup.AbstractRoutingDataSource;
public class RoutingDataSource  extends AbstractRoutingDataSource{

	
	 @Override
	    protected Object determineCurrentLookupKey() {
		 System.out.println("Currrent Database name: "+DatabaseContextHolder.getCurrentDb());
	        return DatabaseContextHolder.getCurrentDb();
	    }
}

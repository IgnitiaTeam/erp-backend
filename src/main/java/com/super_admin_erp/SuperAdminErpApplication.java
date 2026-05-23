package com.super_admin_erp;

import org.modelmapper.ModelMapper;
import org.springframework.boot.SpringApplication;import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.context.annotation.Bean;
//import org.springframework.boot.builder.SpringApplicationBuilder;
//import org.springframework.boot.web.servlet.support.SpringBootServletInitializer;
import org.springframework.web.servlet.config.annotation.ViewControllerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import org.springframework.boot.web.servlet.support.SpringBootServletInitializer;




//public class SuperAdminErpApplication extends SpringBootServletInitializer{ modified for war
//public class SuperAdminErpApplication extends SpringBootServletInitializer{ modified for 
//	public class SuperAdminErpApplication { orignal




//	public class SuperAdminErpApplication implements WebMvcConfigurer {
//
//	public static void main(String[] args) {
//		SpringApplication.run(SuperAdminErpApplication.class, args);
//	}
//
////	@Override
////    protected SpringApplicationBuilder configure(SpringApplicationBuilder builder) {
////        return builder.sources(SuperAdminErpApplication.class);
////    }
//	
//	@Override
//    public void addViewControllers(ViewControllerRegistry registry) {
//        registry.addViewController("/").setViewName("forward:/index.html");
//    }
//	@Bean
//	public ModelMapper modelMapper() {
//	    return new ModelMapper();
//	}
//	
@SpringBootApplication
public class SuperAdminErpApplication extends SpringBootServletInitializer{ 
	
	 @Override
	    protected SpringApplicationBuilder configure(SpringApplicationBuilder application) {
	        return application.sources(SuperAdminErpApplication.class);
	    }

	    public static void main(String[] args) {
	    	
	    	 System.setProperty("net.sf.jasperreports.awt.ignore.missing.font", "true");
	        SpringApplication.run(SuperAdminErpApplication.class, args);
	    }
	    
	    @Bean
	    public ModelMapper modelMapper() {
	        return new ModelMapper();
	    }
	
	
}//closing of class

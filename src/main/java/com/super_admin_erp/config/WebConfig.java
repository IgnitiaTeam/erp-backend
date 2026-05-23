package com.super_admin_erp.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;



import org.springframework.context.annotation.Bean;
import org.springframework.core.Ordered;

import java.util.Arrays;

import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
import org.springframework.web.filter.CorsFilter;


@Configuration
public class WebConfig implements WebMvcConfigurer {

    private static final String LOCALHOST = "http://localhost:";
    private static final String[] ALLOWED_ORIGINS1 = {
        LOCALHOST + "8080/superadmin-portal",
        LOCALHOST + "4200",
        LOCALHOST + "4200/",
        LOCALHOST + "8080/",
        LOCALHOST + "8080",
        LOCALHOST + "8080/api",
        LOCALHOST + "8080/api/",
        LOCALHOST + "8081/superadmin-portal",
        LOCALHOST + "8081/",
        LOCALHOST + "8081",
        LOCALHOST + "8081/api",
        LOCALHOST + "8081/api/",
        "http://172.16.1.151:8080/superadmin-portal",
        "http://172.16.1.151:8080/api",
        "http://172.16.1.151:8080/",
        "http://172.16.1.151:8080",
        "http://172.16.1.31:8081",
        "http://172.16.1.31:8081/superadmin-portal",
        "http://172.16.1.31:8081/api",
        "http://172.16.1.31:8081/",
        "http://172.16.1.48:8081",
        "http://172.16.1.48:8081/superadmin-portal",
        "http://172.16.1.48:8081/api",
        "http://172.16.1.48:8081/",
        "http://122.184.83.139:80/superadmin-portal",
        "http://122.184.83.139:80/api",
        "http://122.184.83.139:80",
        "http://122.184.83.139:80/",
        "http://122.184.83.139:80/api/",
        "http://122.184.83.139:80/api/api",
        "http://ignitiaerpsuite.com/api",
        "http://ignitiaerpsuite.com",
        "http://122.184.83.139:8080/superadmin-portal",
        "122.184.83.139:80/superadmin-portal",
        "122.184.83.139:8080/superadmin-portal"
    };
    
    private static final String[] ALLOWED_ORIGINS = {
    	    "http://localhost:4200",
    	    "http://172.16.1.151:8080",
    	    "http://172.16.1.31:8081",
    	    "http://172.16.1.48:8081",
    	    "http://122.184.83.139",
    	    "http://122.184.83.139:80",
    	    "http://122.184.83.139:80/api",
    	    "http://122.184.83.139:80/api/api",
    	    "http://122.184.83.139:80/superadmin-portal",
    	    "http://ignitiaerpsuite.com",
    	    "http://ignitiaerpsuite.com/superadmin-portal"
    	};

//    @Override
//    public void addCorsMappings(CorsRegistry registry) {
//        registry.addMapping("/**")
////                .allowedOriginPatterns(ALLOWED_ORIGINS)
//                .allowedOriginPatterns("*")
//                .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS")
//                .allowedHeaders("*")
//                .allowCredentials(true);
//    }
    
    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/**")
//                .allowedOriginPatterns(ALLOWED_ORIGINS)
                .allowedOriginPatterns("*")
//        .allowedOriginPatterns(
//                "http://localhost:*",
//                "http://172.16.1.151:*",
//                "http://172.16.1.151:8080",
//                "http://172.16.1.151:8080/api",
//                "http://122.184.83.139:80",
//                "http://122.184.83.139:80/api",
//                "http://122.184.83.139:80/api/api",
//                "http://ignitiaerpsuite.com/api",
//                "http://ignitiaerpsuite.com/api/api",
//                "http://ignitiaerpsuite.com",
//                "http://ignitiaerpsuite.com/"
//            )
                .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS")
                .allowedHeaders("*")
                .allowCredentials(true);
    }


    
    
    
//    @Bean
//    public FilterRegistrationBean<CorsFilter> corsFilter() {
//        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
//        CorsConfiguration config = new CorsConfiguration();
//        config.setAllowCredentials(true);
//        config.setAllowedOrigins(Arrays.asList(
//            "http://localhost",
//            "http://172.16.1.151",
//            "http://122.184.83.139",
//            "http://igniteaersuite.com"
//        ));
//        config.setAllowedMethods(Arrays.asList("GET", "POST", "PUT", "DELETE", "OPTIONS"));
//        config.setAllowedHeaders(Arrays.asList("*"));
//        source.registerCorsConfiguration("/**", config);
//        FilterRegistrationBean<CorsFilter> bean = new FilterRegistrationBean<>(new CorsFilter(source));
//        bean.setOrder(Ordered.HIGHEST_PRECEDENCE);
//        return bean;
//    }
//
    
    @Controller
    public static class ClientForwardController {
        @RequestMapping(value = {"/{path:^(?!api|static|resources|webjars|swagger-ui).*}/**"})
        public String forward() {
            return "forward:/index.html";
        }
    }
}
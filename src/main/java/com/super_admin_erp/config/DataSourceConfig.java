package com.super_admin_erp.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.jdbc.DataSourceBuilder;
import org.springframework.context.annotation.*;
import org.springframework.orm.jpa.*;
import org.springframework.orm.jpa.vendor.HibernateJpaVendorAdapter;
import org.springframework.transaction.PlatformTransactionManager;

import jakarta.persistence.EntityManagerFactory;

import javax.sql.DataSource;
import java.util.*;

@Configuration
public class DataSourceConfig {

    @Value("${spring.datasource.username}")
    private String dbUsername;

    @Value("${spring.datasource.password}")
    private String dbPassword;

    // We will store all dynamically added datasources here
    private final Map<Object, Object> allDataSources = new HashMap<>();

    private RoutingDataSource routingDataSource;

    @Bean
    public DataSource routingDataSource() {
        // Default main DB
        DataSource mainDataSource = createSingleDataSource("ignitia_db");

        allDataSources.put("ignitia_db", mainDataSource);

        routingDataSource = new RoutingDataSource();
        routingDataSource.setDefaultTargetDataSource(mainDataSource);
        routingDataSource.setTargetDataSources(allDataSources);
        routingDataSource.afterPropertiesSet();

        return routingDataSource;
    }

    public DataSource createSingleDataSource(String dbName) {
        return DataSourceBuilder.create()
                .url("jdbc:postgresql://localhost:5432/" + dbName)
//                .url("jdbc:postgresql://122.184.83.139:5432/" + dbName)
                .username(dbUsername)
                .password(dbPassword)
                .driverClassName("org.postgresql.Driver")
                .build();
    }

    // This method is to be used from controllers/services to register a DB at runtime
    public void registerNewDataSource(String dbName) {
        if (!allDataSources.containsKey(dbName)) {
            DataSource newDataSource = createSingleDataSource(dbName);
            allDataSources.put(dbName, newDataSource);

            routingDataSource.setTargetDataSources(new HashMap<>(allDataSources));
            routingDataSource.afterPropertiesSet();
            System.out.println("✅ Registered DB: " + dbName);
        }
    }

    @Primary
    @Bean
    public DataSource dataSource() {
        return routingDataSource();
    }

    @Primary
    @Bean
    public LocalContainerEntityManagerFactoryBean entityManagerFactory() {
        LocalContainerEntityManagerFactoryBean em = new LocalContainerEntityManagerFactoryBean();
        em.setDataSource(dataSource());
        em.setPackagesToScan("com.super_admin_erp.model");
        em.setJpaVendorAdapter(new HibernateJpaVendorAdapter());

        Properties jpaProps = new Properties();
        jpaProps.put("hibernate.hbm2ddl.auto", "update");
        jpaProps.put("hibernate.dialect", "org.hibernate.dialect.PostgreSQLDialect");
        em.setJpaProperties(jpaProps);

        return em;
    }

    @Primary
    @Bean
    public PlatformTransactionManager transactionManager(EntityManagerFactory emf) {
        return new JpaTransactionManager(emf);
    }
}

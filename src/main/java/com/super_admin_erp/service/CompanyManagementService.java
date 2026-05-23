package com.super_admin_erp.service;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.Statement;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import jakarta.transaction.Transactional;

@Service
public class CompanyManagementService {




	@Autowired
  private JdbcTemplate jdbcTemplate;
	
	// Method to create a new database for the company
//    @Transactional
    public void createCompanyDatabase(Long companyId, String companyName,byte[] logo,
    		String registeredOfficeAdd1,
    		String registeredOfficeAdd2,
    		String registeredOfficeCountryCode,
    		String registeredOfficeCountryName,
    		String  registeredOfficeState,
    		String  registeredOfficeDistrict,
    		String registeredOfficePincode,
    		String  registeredOfficePhone,
  	        
  	        
    		String  corporateOfficeAdd1,
    		String  corporateOfficeAdd2,
    		String corporateOfficeCountryCode,
    		String   corporateOfficeCountryName,
    		String  corporateOfficeState,
    		String corporateOfficeDistrict,
    		String  corporateOfficePincode,
    		String  corporateOfficePhone,
  	      
  	      
    		String gstin,
    		String  email,
    		String  panNumber,
    		String  gemId,
    		String  etenderId
    		
    		) {
      
    	
    	String dbName = "comp" + companyId; // Database name: comp1, comp2, etc.

        // SQL to create a new database
        String createDbQuery = "CREATE DATABASE " + dbName;
        
        // Execute the SQL query to create the database
        System.out.println("coming here ");
        System.out.println("JdbcTemplate: " + jdbcTemplate);
        
        try {
            System.out.println("Executing query to create database: " + createDbQuery);
            jdbcTemplate.execute(createDbQuery);
            System.out.println("Database " + dbName + " created successfully.");
        } catch (Exception e) {
            System.out.println("Error during database creation: " + e.getMessage());
            e.printStackTrace(); // Print the full stack trace for more details
        }
        
//        jdbcTemplate.execute(createDbQuery);
        
        System.out.println("Database " + dbName + " created successfully.");

        // After creating the database, connect to it and create tables
        createTablesInDatabase(dbName);
        insertDatainTablesDatabase(dbName);
        
        
        
        
//        public void saveCompanyBasicInfoToNewDatabase(Long companyId, String companyName, byte[] logo, String dbName) {
            String url = "jdbc:postgresql://localhost:5432/" + dbName;
            String user = "postgres";
            String password = "S0ft@321";

//            String insertQuery = "INSERT INTO user_company (id, company_name,corporateofficeadd1,corporateofficeadd2,corporateofficecountrycode,corporateofficecountryname,corporateofficedistrict,corporateofficephone,corporateofficepincode,corporateofficestate,etenderid,email,gemid,gstin, logo,pannumber,registeredofficeadd1,registeredofficeadd2,registeredofficecountrycode,registeredofficecountryname,registeredofficedistrict,registeredofficephone,registeredofficepincode,registeredofficestate,isActive) VALUES (?, ?, ?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
            
            
//            String insertquery = "INSERT INTO user_company (id, company_name, corporate_office_add1,corporate_office_add2,corporate_office_country_code,corporate_office_country_name,corporate_office_district,corporate_office_phone,corporate_office_pincode,corporate_office_state,db_name,etenderid,email,gemid,gstin,isactive,logo,pan_number,registered_office_add1,registered_office_add2,registered_office_country_code,registered_office_country_name,registered_office_district,registered_office_phone,registered_office_pincode,registered_office_state) VALUES (?, ?, ?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
            String insertQuery = "INSERT INTO user_company (id, company_name, corporate_office_add1,corporate_office_add2,corporate_office_country_code,corporate_office_country_name,corporate_office_district,corporate_office_phone,corporate_office_pincode,corporate_office_state, etenderid,email,gemid,gstin,logo,pan_number,registered_office_add1,registered_office_add2,registered_office_country_code,registered_office_country_name,registered_office_district,registered_office_phone,registered_office_pincode,registered_office_state,isactive) VALUES (?, ?, ?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
//            String insertQuery = "INSERT INTO user_company (id, company_name, corporateofficeadd1,  corporateofficeadd2,  corporateofficecountrycode,   corporateofficecountryname,   corporateofficedistrict,  corporateofficephone,  corporateofficepincode,  corporateofficestate,   etenderid,email,gemid,gstin,logo,pannumber,registeredofficeadd1,registeredofficeadd2,     registeredofficecountrycode,  registeredofficecountryname,     registeredofficedistrict, registeredofficephone,  registeredofficepincode,  registeredofficestate,isActive) VALUES (?, ?, ?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";

            try (Connection connection = DriverManager.getConnection(url, user, password);
                 PreparedStatement preparedStatement = connection.prepareStatement(insertQuery) ){

                preparedStatement.setLong(1, companyId);
                preparedStatement.setString(2, companyName);
                
                preparedStatement.setString(3, corporateOfficeAdd1);
                preparedStatement.setString(4,corporateOfficeAdd2 );
                preparedStatement.setString(5, corporateOfficeCountryCode);
                preparedStatement.setString(6, corporateOfficeCountryName);
                preparedStatement.setString(7, corporateOfficeDistrict);
                preparedStatement.setString(8, corporateOfficePhone);
                preparedStatement.setString(9, corporateOfficePincode);
                preparedStatement.setString(10, corporateOfficeState);
                preparedStatement.setString(11, etenderId);
                
                preparedStatement.setString(12,email );
                
                preparedStatement.setString(13, gemId);
                
                preparedStatement.setString(14, gstin);
                
                preparedStatement.setBytes(15, logo);
                
                preparedStatement.setString(16, panNumber);
                
                preparedStatement.setString(17,registeredOfficeAdd1 );
                
                preparedStatement.setString(18, registeredOfficeAdd2);
                
                preparedStatement.setString(19, registeredOfficeCountryCode);
                
                
                preparedStatement.setString(20, registeredOfficeCountryName);
                
                preparedStatement.setString(21, registeredOfficeDistrict);
                
                preparedStatement.setString(22, registeredOfficePhone);
                
                preparedStatement.setString(23, registeredOfficePincode);
                
                preparedStatement.setString(24, registeredOfficeState);
                preparedStatement.setBoolean(25, false);
                

               
                preparedStatement.executeUpdate();

                System.out.println("Company basic info inserted into new database: " + dbName);
                preparedStatement.close();
                connection.close();
            } catch (Exception e) {
            	
                e.printStackTrace();
                System.out.println("Error inserting basic company info into new database: " + e.getMessage());
            }
            
            
   
        
    }

    // Method to create new database and then tables inside the new database
    private void createTablesInDatabase(String dbName) {
        // Define JDBC connection string to connect to the new database
        String url = "jdbc:postgresql://localhost:5432/" + dbName;
        String user = "postgres";  // Replace with your database username
        String password = "S0ft@321";  // Replace with your database password

        // Create a new connection to the new database
        try (Connection connection = DriverManager.getConnection(url, user, password);
             Statement statement = connection.createStatement()) {

        	String createTableQuery =
"""
        			

CREATE TABLE IF NOT EXISTS public.unit_master
(
    unit_id character varying(4) COLLATE pg_catalog."default" NOT NULL,
    unit_description character varying(20) COLLATE pg_catalog."default",
    CONSTRAINT unit_master_pkey PRIMARY KEY (unit_id)
);

CREATE TABLE IF NOT EXISTS public.printing_pic
(
    id bigint NOT NULL GENERATED BY DEFAULT AS IDENTITY ( INCREMENT 1 START 1 MINVALUE 1 MAXVALUE 9223372036854775807 CACHE 1 ),
    pic bytea,
    CONSTRAINT printing_pic_pkey PRIMARY KEY (id)
);

CREATE TABLE IF NOT EXISTS public.customer_master
(
    customer_id character varying(10) COLLATE pg_catalog."default" NOT NULL,
    customer_address1 text COLLATE pg_catalog."default" NOT NULL,
    customer_address2 text COLLATE pg_catalog."default",
    customer_contact bigint,
    customer_department text COLLATE pg_catalog."default",
    customer_district character varying(50) COLLATE pg_catalog."default" NOT NULL,
    customer_email character varying(60) COLLATE pg_catalog."default",
    customer_gstin character varying(16) COLLATE pg_catalog."default",
    customer_ministry text COLLATE pg_catalog."default",
    customer_name text COLLATE pg_catalog."default",
    customer_pincode integer,
    customer_state character varying(50) COLLATE pg_catalog."default" NOT NULL,
    customer_type character varying(100) COLLATE pg_catalog."default" NOT NULL,
    CONSTRAINT customer_master_pkey PRIMARY KEY (customer_id)
);

CREATE TABLE IF NOT EXISTS public.customer_office_master
(
    customer_office_id character varying(10) COLLATE pg_catalog."default" NOT NULL,
    office_address1 text COLLATE pg_catalog."default" NOT NULL,
    office_address2 text COLLATE pg_catalog."default",
    office_district character varying(80) COLLATE pg_catalog."default",
    office_email character varying(60) COLLATE pg_catalog."default",
    office_gstin character varying(16) COLLATE pg_catalog."default",
    office_name text COLLATE pg_catalog."default" NOT NULL,
    office_pincode integer,
    office_state character varying(70) COLLATE pg_catalog."default",
    office_type character varying(100) COLLATE pg_catalog."default",
    office_contact bigint,
    customer_id character varying(10) COLLATE pg_catalog."default",
    CONSTRAINT customer_office_master_pkey PRIMARY KEY (customer_office_id),
    CONSTRAINT uk7onqp1puip0vy7lpglbabjjl2 UNIQUE (office_name),
    CONSTRAINT fkg608hs4lv5nijjrlatrekc4i9 FOREIGN KEY (customer_id)
        REFERENCES public.customer_master (customer_id) MATCH SIMPLE
        ON UPDATE NO ACTION
        ON DELETE NO ACTION
);

CREATE TABLE IF NOT EXISTS public.nodal_agency
(
    nodal_id character varying(10) COLLATE pg_catalog."default" NOT NULL,
    nodal_address1 text COLLATE pg_catalog."default",
    nodal_address2 text COLLATE pg_catalog."default",
    nodal_contact bigint,
    nodal_district character varying(70) COLLATE pg_catalog."default",
    nodal_email character varying(60) COLLATE pg_catalog."default",
    nodal_gstin character varying(16) COLLATE pg_catalog."default",
    nodal_ministry character varying(100) COLLATE pg_catalog."default",
    nodal_name character varying(100) COLLATE pg_catalog."default",
    nodal_pincode integer,
    nodal_state character varying(60) COLLATE pg_catalog."default",
    nodal_type character varying(70) COLLATE pg_catalog."default",
    nodal_department character varying(100) COLLATE pg_catalog."default",
    CONSTRAINT nodal_agency_pkey PRIMARY KEY (nodal_id),
    CONSTRAINT uk8xyyuv8h7rbsrix21f6cgdv5j UNIQUE (nodal_name)
);

CREATE TABLE IF NOT EXISTS public.financial_year
(
    fy_id character varying(4) COLLATE pg_catalog."default" NOT NULL,
    display_name character varying(8) COLLATE pg_catalog."default",
    end_date date,
    start_date date,
    CONSTRAINT financial_year_pkey PRIMARY KEY (fy_id)
);

CREATE TABLE IF NOT EXISTS public.tax_master
(
    tax_id character varying(3) COLLATE pg_catalog."default" NOT NULL,
    active boolean,
    tax_value double precision,
    CONSTRAINT tax_master_pkey PRIMARY KEY (tax_id)
);

CREATE TABLE IF NOT EXISTS public.vendor
(
    vendor_id character varying(5) COLLATE pg_catalog."default" NOT NULL,
    address1 text COLLATE pg_catalog."default",
    address2 text COLLATE pg_catalog."default",
    district character varying(50) COLLATE pg_catalog."default" NOT NULL,
    email character varying(50) COLLATE pg_catalog."default" NOT NULL,
    gstin character varying(16) COLLATE pg_catalog."default" NOT NULL,
    name character varying(60) COLLATE pg_catalog."default" NOT NULL,
    nick_name character varying(15) COLLATE pg_catalog."default",
    pan character varying(10) COLLATE pg_catalog."default" NOT NULL,
    phone character varying(10) COLLATE pg_catalog."default" NOT NULL,
    pincode character varying(255) COLLATE pg_catalog."default" NOT NULL,
    state character varying(50) COLLATE pg_catalog."default" NOT NULL,
    CONSTRAINT vendor_pkey PRIMARY KEY (vendor_id)
);

CREATE TABLE IF NOT EXISTS public.vendor_contacts
(
    vendor_person_id character varying(10) COLLATE pg_catalog."default" NOT NULL,
    designation character varying(100) COLLATE pg_catalog."default",
    email character varying(50) COLLATE pg_catalog."default" NOT NULL,
    name character varying(60) COLLATE pg_catalog."default" NOT NULL,
    "number" character varying(10) COLLATE pg_catalog."default" NOT NULL,
    vendor_id character varying(5) COLLATE pg_catalog."default",
    CONSTRAINT vendor_contacts_pkey PRIMARY KEY (vendor_person_id),
    CONSTRAINT fk8gahxqgl3ovi45t41rnuyk6s8 FOREIGN KEY (vendor_id)
        REFERENCES public.vendor (vendor_id) MATCH SIMPLE
        ON UPDATE NO ACTION
        ON DELETE NO ACTION
);

CREATE TABLE IF NOT EXISTS public.oem
(
    oem_id character varying(4) COLLATE pg_catalog."default" NOT NULL,
    address1 text COLLATE pg_catalog."default",
    address2 text COLLATE pg_catalog."default",
    district character varying(50) COLLATE pg_catalog."default" NOT NULL,
    email character varying(50) COLLATE pg_catalog."default",
    gstin character varying(16) COLLATE pg_catalog."default",
    name character varying(100) COLLATE pg_catalog."default" NOT NULL,
    pan character varying(10) COLLATE pg_catalog."default",
    phone character varying(10) COLLATE pg_catalog."default",
    pincode character varying(255) COLLATE pg_catalog."default",
    state character varying(50) COLLATE pg_catalog."default" NOT NULL,
    CONSTRAINT oem_pkey PRIMARY KEY (oem_id)
);

CREATE TABLE IF NOT EXISTS public.oem_contacts
(
    oem_person_id character varying(10) COLLATE pg_catalog."default" NOT NULL,
    designation character varying(25) COLLATE pg_catalog."default",
    email character varying(50) COLLATE pg_catalog."default",
    name character varying(100) COLLATE pg_catalog."default" NOT NULL,
    "number" character varying(10) COLLATE pg_catalog."default",
    oem_id character varying(4) COLLATE pg_catalog."default",
    CONSTRAINT oem_contacts_pkey PRIMARY KEY (oem_person_id),
    CONSTRAINT fkscdy59ym1hrfq8qheym8ynd08 FOREIGN KEY (oem_id)
        REFERENCES public.oem (oem_id) MATCH SIMPLE
        ON UPDATE NO ACTION
        ON DELETE NO ACTION
);

CREATE TABLE IF NOT EXISTS public.purchase_order
(
    po_number text COLLATE pg_catalog."default" NOT NULL,
    bid_date date,
    bid_no text COLLATE pg_catalog."default",
    bid_upload_path text COLLATE pg_catalog."default",
    consignee_pdf_path text COLLATE pg_catalog."default",
    end_date date,
    gen_status character varying(2) COLLATE pg_catalog."default",
    po_date date NOT NULL,
    po_type character varying(10) COLLATE pg_catalog."default" NOT NULL,
    po_upload_path text COLLATE pg_catalog."default",
    rfp_date date,
    rfp_no text COLLATE pg_catalog."default",
    rfp_upload_path text COLLATE pg_catalog."default",
    service_end_date date,
    service_start_date date,
    single_multiple character varying(10) COLLATE pg_catalog."default",
    start_date date,
    status character varying(10) COLLATE pg_catalog."default",
    tax_type character varying(15) COLLATE pg_catalog."default",
    total text COLLATE pg_catalog."default",
    customer_id character varying(10) COLLATE pg_catalog."default",
    customer_office_id character varying(10) COLLATE pg_catalog."default",
    nodal_id character varying(10) COLLATE pg_catalog."default",
    tax_per integer,
    tax_value double precision,
    tot_amt_with_tax double precision,
    allow_changes character varying(3) COLLATE pg_catalog."default",
    CONSTRAINT purchase_order_pkey PRIMARY KEY (po_number),
    CONSTRAINT fk5eknrc8iemxnhh99vqb44411l FOREIGN KEY (customer_id)
        REFERENCES public.customer_master (customer_id) MATCH SIMPLE
        ON UPDATE NO ACTION
        ON DELETE NO ACTION,
    CONSTRAINT fke51rw773g691lrjrylpfk8ngs FOREIGN KEY (nodal_id)
        REFERENCES public.nodal_agency (nodal_id) MATCH SIMPLE
        ON UPDATE NO ACTION
        ON DELETE NO ACTION,
    CONSTRAINT fkgeury3ro8wsq9vpki1ex85mx8 FOREIGN KEY (customer_office_id)
        REFERENCES public.customer_office_master (customer_office_id) MATCH SIMPLE
        ON UPDATE NO ACTION
        ON DELETE NO ACTION
);

CREATE TABLE IF NOT EXISTS public.po_item
(
    po_item_id character varying(10) COLLATE pg_catalog."default" NOT NULL,
    sno integer NOT NULL,
    analyse_item integer,
    analyse_item_check character varying(7) COLLATE pg_catalog."default",
    description text COLLATE pg_catalog."default" NOT NULL,
    gen_item integer,
    gen_item_check character varying(7) COLLATE pg_catalog."default",
    quantity character varying(4) COLLATE pg_catalog."default" NOT NULL,
    total_price text COLLATE pg_catalog."default" NOT NULL,
    unit character varying(10) COLLATE pg_catalog."default" NOT NULL,
    unit_price text COLLATE pg_catalog."default" NOT NULL,
    po_number text COLLATE pg_catalog."default",
    CONSTRAINT po_item_pkey PRIMARY KEY (po_item_id),
    CONSTRAINT fkl685k3sbfy6e0m29i589w87iu FOREIGN KEY (po_number)
        REFERENCES public.purchase_order (po_number) MATCH SIMPLE
        ON UPDATE NO ACTION
        ON DELETE NO ACTION
);

CREATE TABLE IF NOT EXISTS public.po_item_amc
(
    po_item_id character varying(10) COLLATE pg_catalog."default" NOT NULL,
    description text COLLATE pg_catalog."default",
    quantity character varying(4) COLLATE pg_catalog."default" NOT NULL,
    sno integer NOT NULL,
    unit_price character varying(8) COLLATE pg_catalog."default" NOT NULL,
    po_number text COLLATE pg_catalog."default",
    CONSTRAINT po_item_amc_pkey PRIMARY KEY (po_item_id),
    CONSTRAINT fkqhft4so1rodfojvyscu91c13b FOREIGN KEY (po_number)
        REFERENCES public.purchase_order (po_number) MATCH SIMPLE
        ON UPDATE NO ACTION
        ON DELETE NO ACTION
);


CREATE TABLE IF NOT EXISTS public.analysis_po
(
    analysis_id character varying(6) COLLATE pg_catalog."default" NOT NULL,
    analysis_status character varying(10) COLLATE pg_catalog."default",
    gen_status character varying(10) COLLATE pg_catalog."default",
    po_number text COLLATE pg_catalog."default",
    allow_changes character varying(3) COLLATE pg_catalog."default",
    CONSTRAINT analysis_po_pkey PRIMARY KEY (analysis_id),
    CONSTRAINT fkn8ew3hm6u4d1y2xkn3u2te0cl FOREIGN KEY (po_number)
        REFERENCES public.purchase_order (po_number) MATCH SIMPLE
        ON UPDATE NO ACTION
        ON DELETE NO ACTION
);

CREATE TABLE IF NOT EXISTS public.analysis_po_amc
(
    item_id character varying(10) COLLATE pg_catalog."default" NOT NULL,
    analysis_status character varying(10) COLLATE pg_catalog."default",
    description text COLLATE pg_catalog."default",
    end_date date,
    gen_status character varying(10) COLLATE pg_catalog."default",
    is_own boolean,
    item_type character varying(15) COLLATE pg_catalog."default",
    qty integer,
    sno integer NOT NULL,
    start_date date,
    total_price double precision,
    unit_price double precision NOT NULL,
    analysis_id character varying(6) COLLATE pg_catalog."default",
    vendor_id character varying(5) COLLATE pg_catalog."default",
    oem_id character varying(4) COLLATE pg_catalog."default",
    po_item_id character varying(10) COLLATE pg_catalog."default",
    tax_per integer,
    tax_value double precision,
    grand_total double precision,
    CONSTRAINT analysis_po_amc_pkey PRIMARY KEY (item_id),
    CONSTRAINT fk6ks2x6mw10x9ruucu7bcydhdq FOREIGN KEY (oem_id)
        REFERENCES public.oem (oem_id) MATCH SIMPLE
        ON UPDATE NO ACTION
        ON DELETE NO ACTION,
    CONSTRAINT fkpgej1mr03gqojacu0kjcu3gv3 FOREIGN KEY (po_item_id)
        REFERENCES public.po_item_amc (po_item_id) MATCH SIMPLE
        ON UPDATE NO ACTION
        ON DELETE NO ACTION,
    CONSTRAINT fkrodosutyrci817rfho41yj1e5 FOREIGN KEY (analysis_id)
        REFERENCES public.analysis_po (analysis_id) MATCH SIMPLE
        ON UPDATE NO ACTION
        ON DELETE NO ACTION,
    CONSTRAINT fkt3obwkqsv8t4c8d2xoy4xm6ra FOREIGN KEY (vendor_id)
        REFERENCES public.vendor (vendor_id) MATCH SIMPLE
        ON UPDATE NO ACTION
        ON DELETE NO ACTION
);


CREATE TABLE IF NOT EXISTS public.analysis_po_product
(
    item_id character varying(10) COLLATE pg_catalog."default" NOT NULL,
    analysis_status character varying(10) COLLATE pg_catalog."default",
    description text COLLATE pg_catalog."default",
    gen_status character varying(10) COLLATE pg_catalog."default",
    item_type character varying(20) COLLATE pg_catalog."default",
    model_no text COLLATE pg_catalog."default",
    part_no text COLLATE pg_catalog."default",
    qty integer,
    sno integer NOT NULL,
    total_price double precision,
    unit_price double precision,
    analysis_id character varying(6) COLLATE pg_catalog."default",
    oem_id character varying(4) COLLATE pg_catalog."default",
    po_item_id character varying(10) COLLATE pg_catalog."default",
    vendor_id character varying(5) COLLATE pg_catalog."default",
    tax_per integer,
    tax_value double precision,
    grand_total double precision,
    CONSTRAINT analysis_po_product_pkey PRIMARY KEY (item_id),
    CONSTRAINT fkdvdpto9juas873e6mvd53kejd FOREIGN KEY (analysis_id)
        REFERENCES public.analysis_po (analysis_id) MATCH SIMPLE
        ON UPDATE NO ACTION
        ON DELETE NO ACTION,
    CONSTRAINT fkrv8e3shreeqrpv0ih3etvs7c2 FOREIGN KEY (vendor_id)
        REFERENCES public.vendor (vendor_id) MATCH SIMPLE
        ON UPDATE NO ACTION
        ON DELETE NO ACTION,
    CONSTRAINT fks59akyfa13f5b2ierwx0piqu FOREIGN KEY (oem_id)
        REFERENCES public.oem (oem_id) MATCH SIMPLE
        ON UPDATE NO ACTION
        ON DELETE NO ACTION,
    CONSTRAINT fktj88q28qdfqqc5odpfo1gimc6 FOREIGN KEY (po_item_id)
        REFERENCES public.po_item (po_item_id) MATCH SIMPLE
        ON UPDATE NO ACTION
        ON DELETE NO ACTION
);



CREATE TABLE IF NOT EXISTS public.generate_po
(
    vendor_po_number character varying(35) COLLATE pg_catalog."default" NOT NULL,
    bill_path text COLLATE pg_catalog."default",
    cover_letter_path text COLLATE pg_catalog."default",
    grand_total double precision,
    gst double precision,
    gst_amount double precision,
    invoice_path text COLLATE pg_catalog."default",
    multi_location_delivery_path text COLLATE pg_catalog."default",
    note text COLLATE pg_catalog."default",
    po_type character varying(10) COLLATE pg_catalog."default",
    special_terms_path text COLLATE pg_catalog."default",
    status character varying(10) COLLATE pg_catalog."default",
    total double precision,
    vendor_po_date date,
    fy_id character varying(4) COLLATE pg_catalog."default",
    po_number text COLLATE pg_catalog."default",
    vendor_id character varying(5) COLLATE pg_catalog."default",
    CONSTRAINT generate_po_pkey PRIMARY KEY (vendor_po_number),
    CONSTRAINT fk53kbnhoxw2bkc63b8tw0mvs1n FOREIGN KEY (po_number)
        REFERENCES public.purchase_order (po_number) MATCH SIMPLE
        ON UPDATE NO ACTION
        ON DELETE NO ACTION,
    CONSTRAINT fk9wa9u9567l6su29pa10ctl569 FOREIGN KEY (vendor_id)
        REFERENCES public.vendor (vendor_id) MATCH SIMPLE
        ON UPDATE NO ACTION
        ON DELETE NO ACTION,
    CONSTRAINT fkl3ipfy0wibtr4kc2s03o2vdws FOREIGN KEY (fy_id)
        REFERENCES public.financial_year (fy_id) MATCH SIMPLE
        ON UPDATE NO ACTION
        ON DELETE NO ACTION
);

CREATE TABLE IF NOT EXISTS public.generate_po_product
(
    item_id character varying(5) COLLATE pg_catalog."default" NOT NULL,
    add_date date,
    add_qty integer,
    add_qty_accepted integer,
    add_qty_rejected integer,
    description text COLLATE pg_catalog."default",
    edd_date date,
    edd_qty integer,
    item_type character varying(25) COLLATE pg_catalog."default",
    model_no text COLLATE pg_catalog."default",
    part_no text COLLATE pg_catalog."default",
    qty integer,
    total_price double precision,
    unit_price double precision,
    analysis_product_item_id character varying(10) COLLATE pg_catalog."default",
    vendor_po_number character varying(35) COLLATE pg_catalog."default",
    oem_id character varying(4) COLLATE pg_catalog."default",
    grand_total double precision,
    tax_per integer,
    tax_value double precision,
    CONSTRAINT generate_po_product_pkey PRIMARY KEY (item_id),
    CONSTRAINT fk37kf6x7cpp6uaa81xxl4mnq9n FOREIGN KEY (oem_id)
        REFERENCES public.oem (oem_id) MATCH SIMPLE
        ON UPDATE NO ACTION
        ON DELETE NO ACTION,
    CONSTRAINT fk83lp7m7stm7cp1kkujiwkeemg FOREIGN KEY (vendor_po_number)
        REFERENCES public.generate_po (vendor_po_number) MATCH SIMPLE
        ON UPDATE NO ACTION
        ON DELETE NO ACTION,
    CONSTRAINT fkgj9t6s8x18wwk78l49nfouaeu FOREIGN KEY (analysis_product_item_id)
        REFERENCES public.analysis_po_product (item_id) MATCH SIMPLE
        ON UPDATE NO ACTION
        ON DELETE NO ACTION
);

CREATE TABLE IF NOT EXISTS public.generate_po_amc
(
    item_id character varying(5) COLLATE pg_catalog."default" NOT NULL,
    description text COLLATE pg_catalog."default",
    end_date date,
    item_type character varying(25) COLLATE pg_catalog."default",
    qty integer,
    start_date date,
    total_price double precision,
    unit_price double precision,
    analysis_amc_item_id character varying(10) COLLATE pg_catalog."default",
    vendor_po_number character varying(35) COLLATE pg_catalog."default",
    oem_id character varying(4) COLLATE pg_catalog."default",
    grand_total double precision,
    tax_per integer,
    tax_value double precision,
    CONSTRAINT generate_po_amc_pkey PRIMARY KEY (item_id),
    CONSTRAINT fk7b31rv8bo3qnc9o7ox9xnsnhi FOREIGN KEY (vendor_po_number)
        REFERENCES public.generate_po (vendor_po_number) MATCH SIMPLE
        ON UPDATE NO ACTION
        ON DELETE NO ACTION,
    CONSTRAINT fko6einpfid2qro50hnaies3ea8 FOREIGN KEY (oem_id)
        REFERENCES public.oem (oem_id) MATCH SIMPLE
        ON UPDATE NO ACTION
        ON DELETE NO ACTION,
    CONSTRAINT fksjy4jlcng88x8r7qtl1mnl4is FOREIGN KEY (analysis_amc_item_id)
        REFERENCES public.analysis_po_amc (item_id) MATCH SIMPLE
        ON UPDATE NO ACTION
        ON DELETE NO ACTION
);

CREATE TABLE IF NOT EXISTS public.generate_product_terms
(
    id bigint NOT NULL GENERATED BY DEFAULT AS IDENTITY ( INCREMENT 1 START 1 MINVALUE 1 MAXVALUE 9223372036854775807 CACHE 1 ),
    term_name character varying(50) COLLATE pg_catalog."default",
    term_value text COLLATE pg_catalog."default",
    vendor_po_number character varying(35) COLLATE pg_catalog."default",
    CONSTRAINT generate_product_terms_pkey PRIMARY KEY (id),
    CONSTRAINT fk42b8wx1y74uoxeybis28nvjgt FOREIGN KEY (vendor_po_number)
        REFERENCES public.generate_po (vendor_po_number) MATCH SIMPLE
        ON UPDATE NO ACTION
        ON DELETE NO ACTION
);

CREATE TABLE IF NOT EXISTS public.generate_amc_terms
(
    id bigint NOT NULL GENERATED BY DEFAULT AS IDENTITY ( INCREMENT 1 START 1 MINVALUE 1 MAXVALUE 9223372036854775807 CACHE 1 ),
    term_name character varying(50) COLLATE pg_catalog."default",
    term_value text COLLATE pg_catalog."default",
    vendor_po_number character varying(35) COLLATE pg_catalog."default",
    CONSTRAINT generate_amc_terms_pkey PRIMARY KEY (id),
    CONSTRAINT fk6qfsllsmpqaq0mplktrg3eo0w FOREIGN KEY (vendor_po_number)
        REFERENCES public.generate_po (vendor_po_number) MATCH SIMPLE
        ON UPDATE NO ACTION
        ON DELETE NO ACTION
);


CREATE TABLE IF NOT EXISTS public.vendor_po_invoice
(
    invoice_id character varying(10) COLLATE pg_catalog."default" NOT NULL,
    invoice_path text COLLATE pg_catalog."default",
    bill_path text COLLATE pg_catalog."default",
    eway_bill_challan_date date,
    eway_bill_challan_no character varying(50) COLLATE pg_catalog."default",
    fault_status text COLLATE pg_catalog."default",
    invoice_date date,
    invoice_no character varying(60) COLLATE pg_catalog."default",
    invoice_received_date date,
    status character varying(10) COLLATE pg_catalog."default",
    transporter character varying(60) COLLATE pg_catalog."default",
    vehicle_no character varying(11) COLLATE pg_catalog."default",
    po_number text COLLATE pg_catalog."default",
    vendor_id character varying(5) COLLATE pg_catalog."default",
    vendor_po_number character varying(35) COLLATE pg_catalog."default",
    CONSTRAINT vendor_po_invoice_pkey PRIMARY KEY (invoice_id),
    CONSTRAINT fk5use6e5ukym5rsa5b86fsovw FOREIGN KEY (vendor_po_number)
        REFERENCES public.generate_po (vendor_po_number) MATCH SIMPLE
        ON UPDATE NO ACTION
        ON DELETE NO ACTION,
    CONSTRAINT fkansc2fymv84vwydlxx7h53r6j FOREIGN KEY (po_number)
        REFERENCES public.purchase_order (po_number) MATCH SIMPLE
        ON UPDATE NO ACTION
        ON DELETE NO ACTION,
    CONSTRAINT fkn29whr0hijkjj8xp37yi5yy9h FOREIGN KEY (vendor_id)
        REFERENCES public.vendor (vendor_id) MATCH SIMPLE
        ON UPDATE NO ACTION
        ON DELETE NO ACTION
);

CREATE TABLE IF NOT EXISTS public.vendor_po_invoice_item
(
    invoice_item_id character varying(10) COLLATE pg_catalog."default" NOT NULL,
    add_date date,
    current_qty integer,
    description text COLLATE pg_catalog."default",
    edd_date date,
    prev_qty integer,
    qty_ordered integer,
    item_id_vpo character varying(5) COLLATE pg_catalog."default",
    vendor_po_invoice character varying(10) COLLATE pg_catalog."default",
    CONSTRAINT vendor_po_invoice_item_pkey PRIMARY KEY (invoice_item_id),
    CONSTRAINT fk8ehxl09f6x2660y79fgcsany0 FOREIGN KEY (item_id_vpo)
        REFERENCES public.generate_po_product (item_id) MATCH SIMPLE
        ON UPDATE NO ACTION
        ON DELETE NO ACTION,
    CONSTRAINT fka12fw2hnlol32lwfd9qqsib7d FOREIGN KEY (vendor_po_invoice)
        REFERENCES public.vendor_po_invoice (invoice_id) MATCH SIMPLE
        ON UPDATE NO ACTION
        ON DELETE NO ACTION
);

CREATE TABLE IF NOT EXISTS public.inspection
(
    inspection_id character varying(10) COLLATE pg_catalog."default" NOT NULL,
    general_remark text COLLATE pg_catalog."default",
    inspection_date date,
    inspection_pname character varying(60) COLLATE pg_catalog."default",
    inspection_type character varying(10) COLLATE pg_catalog."default",
    invoice_no character varying(60) COLLATE pg_catalog."default",
    new_inspection_agency character varying(70) COLLATE pg_catalog."default",
    new_inspection_designation character varying(70) COLLATE pg_catalog."default",
    new_inspection_pname character varying(60) COLLATE pg_catalog."default",
    status character varying(10) COLLATE pg_catalog."default",
    po_number text COLLATE pg_catalog."default",
    vendor_id character varying(5) COLLATE pg_catalog."default",
    vendor_invoice_id character varying(10) COLLATE pg_catalog."default",
    vendor_po_number character varying(35) COLLATE pg_catalog."default",
    CONSTRAINT inspection_pkey PRIMARY KEY (inspection_id),
    CONSTRAINT fk9w6wplgrr2ldlrn7kh86sifp6 FOREIGN KEY (vendor_id)
        REFERENCES public.vendor (vendor_id) MATCH SIMPLE
        ON UPDATE NO ACTION
        ON DELETE NO ACTION,
    CONSTRAINT fka0ufw8iru36up2jmletfvxjtj FOREIGN KEY (po_number)
        REFERENCES public.purchase_order (po_number) MATCH SIMPLE
        ON UPDATE NO ACTION
        ON DELETE NO ACTION,
    CONSTRAINT fkg625cgo1gj47hf8wbwmow3hq0 FOREIGN KEY (vendor_invoice_id)
        REFERENCES public.vendor_po_invoice (invoice_id) MATCH SIMPLE
        ON UPDATE NO ACTION
        ON DELETE NO ACTION,
    CONSTRAINT fkrobxp6jx6m5n1pb58a4sgqnun FOREIGN KEY (vendor_po_number)
        REFERENCES public.generate_po (vendor_po_number) MATCH SIMPLE
        ON UPDATE NO ACTION
        ON DELETE NO ACTION
);

CREATE TABLE IF NOT EXISTS public.inspection_item
(
    inspection_item_id character varying(10) COLLATE pg_catalog."default" NOT NULL,
    accepted_qty integer,
    accepted_serials text COLLATE pg_catalog."default",
    description text COLLATE pg_catalog."default",
    invoice_qty integer,
    qty integer,
    rejected_qty integer,
    rejected_serials text COLLATE pg_catalog."default",
    remarks character varying(60) COLLATE pg_catalog."default",
    verified boolean,
    inspection_id character varying(10) COLLATE pg_catalog."default",
    item_id_vpo character varying(5) COLLATE pg_catalog."default",
    CONSTRAINT inspection_item_pkey PRIMARY KEY (inspection_item_id),
    CONSTRAINT fkhgla6gy5xnb27nyun7ybmclv FOREIGN KEY (inspection_id)
        REFERENCES public.inspection (inspection_id) MATCH SIMPLE
        ON UPDATE NO ACTION
        ON DELETE NO ACTION,
    CONSTRAINT fkqf0tpqjsqno341y2vug2qw6j3 FOREIGN KEY (item_id_vpo)
        REFERENCES public.generate_po_product (item_id) MATCH SIMPLE
        ON UPDATE NO ACTION
        ON DELETE NO ACTION
);

CREATE TABLE IF NOT EXISTS public.stock
(
    stock_id character varying(6) COLLATE pg_catalog."default" NOT NULL,
    item_desciption text COLLATE pg_catalog."default",
    part_no text COLLATE pg_catalog."default",
    qty_delivered integer,
    qty_ordered integer,
    qty_received integer,
    item_id_vpo character varying(5) COLLATE pg_catalog."default",
    oem_id character varying(4) COLLATE pg_catalog."default",
    po_number text COLLATE pg_catalog."default",
    vendor_id character varying(5) COLLATE pg_catalog."default",
    vendor_po_number character varying(35) COLLATE pg_catalog."default",
    CONSTRAINT stock_pkey PRIMARY KEY (stock_id),
    CONSTRAINT fk9g0ckx5elbtxp9il9r7j4t2ia FOREIGN KEY (oem_id)
        REFERENCES public.oem (oem_id) MATCH SIMPLE
        ON UPDATE NO ACTION
        ON DELETE NO ACTION,
    CONSTRAINT fkm559819806719ql601vc6fvda FOREIGN KEY (vendor_po_number)
        REFERENCES public.generate_po (vendor_po_number) MATCH SIMPLE
        ON UPDATE NO ACTION
        ON DELETE NO ACTION,
    CONSTRAINT fkmoawpdtu5a2udbh038gsil29 FOREIGN KEY (item_id_vpo)
        REFERENCES public.generate_po_product (item_id) MATCH SIMPLE
        ON UPDATE NO ACTION
        ON DELETE NO ACTION,
    CONSTRAINT fko51yo55h3na3rxjgawsgpablq FOREIGN KEY (po_number)
        REFERENCES public.purchase_order (po_number) MATCH SIMPLE
        ON UPDATE NO ACTION
        ON DELETE NO ACTION,
    CONSTRAINT fkrc4a438kwoastdibbclglk2ut FOREIGN KEY (vendor_id)
        REFERENCES public.vendor (vendor_id) MATCH SIMPLE
        ON UPDATE NO ACTION
        ON DELETE NO ACTION
);

CREATE TABLE IF NOT EXISTS public.stock_items
(
    stock_item_id character varying(10) COLLATE pg_catalog."default" NOT NULL,
    part_no text COLLATE pg_catalog."default",
    serial_no text COLLATE pg_catalog."default",
    stock_id character varying(6) COLLATE pg_catalog."default",
    CONSTRAINT stock_items_pkey PRIMARY KEY (stock_item_id),
    CONSTRAINT fkhmxegnfg76wnss49cli4apss FOREIGN KEY (stock_id)
        REFERENCES public.stock (stock_id) MATCH SIMPLE
        ON UPDATE NO ACTION
        ON DELETE NO ACTION
);



CREATE TABLE IF NOT EXISTS public.delivery_challan
(
    challan_no character varying(20) COLLATE pg_catalog."default" NOT NULL,
    address1 text COLLATE pg_catalog."default",
    address2 text COLLATE pg_catalog."default",
    challan_date date,
    courier_name character varying(50) COLLATE pg_catalog."default",
    courier_pod_no character varying(15) COLLATE pg_catalog."default",
    courier_pod_pdf text COLLATE pg_catalog."default",
    delivery_type character varying(15) COLLATE pg_catalog."default",
    district character varying(50) COLLATE pg_catalog."default",
    entered_amount double precision,
    e_way_bill_pdf text COLLATE pg_catalog."default",
    pincode character varying(6) COLLATE pg_catalog."default",
    rec_date date,
    rec_designation character varying(40) COLLATE pg_catalog."default",
    rec_name character varying(70) COLLATE pg_catalog."default",
    rec_pdf text COLLATE pg_catalog."default",
    rec_status character varying(10) COLLATE pg_catalog."default",
    ship_to character varying(25) COLLATE pg_catalog."default",
    state character varying(50) COLLATE pg_catalog."default",
    status character varying(10) COLLATE pg_catalog."default",
    total_amount double precision,
    total_box integer,
    total_meter double precision,
    total_qty integer,
    vehicle_no character varying(12) COLLATE pg_catalog."default",
    vehicle_type character varying(12) COLLATE pg_catalog."default",
    fy_id character varying(4) COLLATE pg_catalog."default",
    po_number text COLLATE pg_catalog."default",
    vendor_id character varying(5) COLLATE pg_catalog."default",
    notes text COLLATE pg_catalog."default",
    print_box character varying(3) COLLATE pg_catalog."default",
    CONSTRAINT delivery_challan_pkey PRIMARY KEY (challan_no),
    CONSTRAINT fk1bft8j1m5fms2exq9r11eh9ch FOREIGN KEY (po_number)
        REFERENCES public.purchase_order (po_number) MATCH SIMPLE
        ON UPDATE NO ACTION
        ON DELETE NO ACTION,
    CONSTRAINT fklaihy2jb182v2sh60968wv3no FOREIGN KEY (vendor_id)
        REFERENCES public.vendor (vendor_id) MATCH SIMPLE
        ON UPDATE NO ACTION
        ON DELETE NO ACTION,
    CONSTRAINT fkmoxqev62478jcqmlxpr8oxyla FOREIGN KEY (fy_id)
        REFERENCES public.financial_year (fy_id) MATCH SIMPLE
        ON UPDATE NO ACTION
        ON DELETE NO ACTION
);

CREATE TABLE IF NOT EXISTS public.delivery_challan_item
(
    item_id character varying(10) COLLATE pg_catalog."default" NOT NULL,
    box integer,
    description text COLLATE pg_catalog."default",
    hsn character varying(8) COLLATE pg_catalog."default",
    part_no text COLLATE pg_catalog."default",
    qty_ordered integer,
    qty_supplied integer,
    qty_to_be_supplied integer,
    serial_no text COLLATE pg_catalog."default",
    type character varying(10) COLLATE pg_catalog."default",
    challan_challan_no character varying(20) COLLATE pg_catalog."default",
    item_id_vpo character varying(5) COLLATE pg_catalog."default",
    CONSTRAINT delivery_challan_item_pkey PRIMARY KEY (item_id),
    CONSTRAINT fkd6o2moxghib3vo74idl8lssr7 FOREIGN KEY (item_id_vpo)
        REFERENCES public.generate_po_product (item_id) MATCH SIMPLE
        ON UPDATE NO ACTION
        ON DELETE NO ACTION,
    CONSTRAINT fkg1kklfmuykj067jkraw5rwj3l FOREIGN KEY (challan_challan_no)
        REFERENCES public.delivery_challan (challan_no) MATCH SIMPLE
        ON UPDATE NO ACTION
        ON DELETE NO ACTION
);

CREATE TABLE IF NOT EXISTS public.challan_receiving_details
(
    id bigint NOT NULL GENERATED BY DEFAULT AS IDENTITY ( INCREMENT 1 START 1 MINVALUE 1 MAXVALUE 9223372036854775807 CACHE 1 ),
    challan_no character varying(255) COLLATE pg_catalog."default" NOT NULL,
    created_at timestamp(6) without time zone,
    customer_id character varying(255) COLLATE pg_catalog."default" NOT NULL,
    customer_name character varying(255) COLLATE pg_catalog."default" NOT NULL,
    designation character varying(255) COLLATE pg_catalog."default" NOT NULL,
    document_file_name character varying(255) COLLATE pg_catalog."default",
    receiving_date date NOT NULL,
    receiving_name character varying(255) COLLATE pg_catalog."default" NOT NULL,
    updated_at timestamp(6) without time zone,
    CONSTRAINT challan_receiving_details_pkey PRIMARY KEY (id)
);


CREATE TABLE IF NOT EXISTS public.item_location
(
    challan_id character varying(50) COLLATE pg_catalog."default" NOT NULL,
    purchase_order_id character varying(30) COLLATE pg_catalog."default" NOT NULL,
    serial_no text COLLATE pg_catalog."default" NOT NULL,
    stock_id character varying(10) COLLATE pg_catalog."default" NOT NULL,
    address_line1 text COLLATE pg_catalog."default",
    address_line2 text COLLATE pg_catalog."default",
    contact bigint,
    district character varying(60) COLLATE pg_catalog."default",
    item_description text COLLATE pg_catalog."default",
    pincode character varying(8) COLLATE pg_catalog."default",
    saved boolean NOT NULL,
    serial_number text COLLATE pg_catalog."default",
    state character varying(60) COLLATE pg_catalog."default",
    customer_office_id character varying(10) COLLATE pg_catalog."default",
    customer_name text COLLATE pg_catalog."default",
    engineer_id character varying(30) COLLATE pg_catalog."default",
    from_date date,
    is_allocated boolean NOT NULL,
    notes text COLLATE pg_catalog."default",
    status character varying(15) COLLATE pg_catalog."default",
    to_date date,
    CONSTRAINT item_location_pkey PRIMARY KEY (challan_id, purchase_order_id, serial_no, stock_id),
    CONSTRAINT fkj92479n2dxk5burcafeboby85 FOREIGN KEY (customer_office_id)
        REFERENCES public.customer_office_master (customer_office_id) MATCH SIMPLE
        ON UPDATE NO ACTION
        ON DELETE NO ACTION
);

CREATE TABLE IF NOT EXISTS public.billing_po
(
    voucher_no character varying(100) COLLATE pg_catalog."default" NOT NULL,
    bill_path text COLLATE pg_catalog."default",
    invoice_date date,
    particulars character varying(100) COLLATE pg_catalog."default",
    payment_date date,
    total_amt_with_tax double precision,
    total_balance_val double precision,
    total_cgst double precision,
    total_igst double precision,
    total_ordered_val double precision,
    total_sgst double precision,
    total_tax double precision,
    total_taxable_amt double precision,
    customer_id character varying(10) COLLATE pg_catalog."default",
    po_number text COLLATE pg_catalog."default",
    CONSTRAINT billing_po_pkey PRIMARY KEY (voucher_no),
    CONSTRAINT fkf2d97o072njf8ivehi4gydytq FOREIGN KEY (customer_id)
        REFERENCES public.customer_master (customer_id) MATCH SIMPLE
        ON UPDATE NO ACTION
        ON DELETE NO ACTION,
    CONSTRAINT fkhj0bleqatoqusaeihjfco4rjh FOREIGN KEY (po_number)
        REFERENCES public.purchase_order (po_number) MATCH SIMPLE
        ON UPDATE NO ACTION
        ON DELETE NO ACTION
);



CREATE TABLE IF NOT EXISTS public.billing_po_item
(
    item_id character varying(10) COLLATE pg_catalog."default" NOT NULL,
    cgst double precision,
    igst double precision,
    sgst double precision,
    tax_mode character varying(15) COLLATE pg_catalog."default",
    tax_per double precision,
    tax_type character varying(10) COLLATE pg_catalog."default",
    taxable_value double precision,
    total_amt_with_tax double precision,
    total_tax double precision,
    voucher_no character varying(100) COLLATE pg_catalog."default",
    CONSTRAINT billing_po_item_pkey PRIMARY KEY (item_id),
    CONSTRAINT fkheydqrp6j2gkwn1t0l430xot9 FOREIGN KEY (voucher_no)
        REFERENCES public.billing_po (voucher_no) MATCH SIMPLE
        ON UPDATE NO ACTION
        ON DELETE NO ACTION
);

CREATE TABLE IF NOT EXISTS public.accounts
(
    account_id character varying(10) COLLATE pg_catalog."default" NOT NULL,
    account_number bigint,
    amount double precision,
    amount_received double precision,
    balance_amount double precision,
    cheque_date date,
    cheque_no character varying(20) COLLATE pg_catalog."default",
    clearance_date date,
    depositor_bank_name text COLLATE pg_catalog."default",
    gst_tds double precision,
    issuing_bank_name text COLLATE pg_catalog."default",
    it_tds double precision,
    late_delivery_charges double precision,
    mode_of_payment character varying(20) COLLATE pg_catalog."default",
    other_deduction double precision,
    payment_type character varying(30) COLLATE pg_catalog."default",
    receiver_bank_name text COLLATE pg_catalog."default",
    receiving_date date,
    safety_deduction double precision,
    security_deduction double precision,
    total_deducted_amt double precision,
    total_effective_payment double precision,
    transaction_date date,
    transaction_number text COLLATE pg_catalog."default",
    customer_id character varying(10) COLLATE pg_catalog."default",
    po_number text COLLATE pg_catalog."default",
    CONSTRAINT accounts_pkey PRIMARY KEY (account_id),
    CONSTRAINT fk404l3degryxv2c6mm5qend7lc FOREIGN KEY (po_number)
        REFERENCES public.purchase_order (po_number) MATCH SIMPLE
        ON UPDATE NO ACTION
        ON DELETE NO ACTION,
    CONSTRAINT fk5oxwn4keppue7y9h599whkf8o FOREIGN KEY (customer_id)
        REFERENCES public.customer_master (customer_id) MATCH SIMPLE
        ON UPDATE NO ACTION
        ON DELETE NO ACTION
);


CREATE TABLE IF NOT EXISTS public.security
(
    transaction_id character varying(20) COLLATE pg_catalog."default" NOT NULL,
    account_no character varying(50) COLLATE pg_catalog."default",
    bank_name character varying(100) COLLATE pg_catalog."default",
    bid_date date,
    bid_no character varying(255) COLLATE pg_catalog."default",
    cancellation_date date,
    customer_id character varying(10) COLLATE pg_catalog."default" NOT NULL,
    deposit_amount double precision NOT NULL,
    deposit_category integer NOT NULL,
    deposit_mode character varying(15) COLLATE pg_catalog."default" NOT NULL,
    ifsc_code character varying(20) COLLATE pg_catalog."default",
    instrument_no character varying(50) COLLATE pg_catalog."default",
    issued_date date NOT NULL,
    issuing_branch text COLLATE pg_catalog."default",
    original_tx_id character varying(20) COLLATE pg_catalog."default",
    po_date date,
    po_number character varying(255) COLLATE pg_catalog."default",
    status character varying(30) COLLATE pg_catalog."default",
    tenure character varying(20) COLLATE pg_catalog."default",
    transaction_type integer NOT NULL,
    CONSTRAINT security_pkey PRIMARY KEY (transaction_id)
);
		
CREATE TABLE IF NOT EXISTS public.users
(
    id bigint NOT NULL GENERATED BY DEFAULT AS IDENTITY ( INCREMENT 1 START 1 MINVALUE 1 MAXVALUE 9223372036854775807 CACHE 1 ),
    designation character varying(100) COLLATE pg_catalog."default",
    email character varying(60) COLLATE pg_catalog."default",
    password text COLLATE pg_catalog."default",
    phone_code character varying(5) COLLATE pg_catalog."default",
    phone_number character varying(10) COLLATE pg_catalog."default",
    user_name text COLLATE pg_catalog."default",
    user_type character varying(15) COLLATE pg_catalog."default",
    CONSTRAINT users_pkey PRIMARY KEY (id)
);

CREATE TABLE IF NOT EXISTS public.user_menu
(
    id bigint NOT NULL GENERATED BY DEFAULT AS IDENTITY ( INCREMENT 1 START 1 MINVALUE 1 MAXVALUE 9223372036854775807 CACHE 1 ),
    menu_name character varying(25) COLLATE pg_catalog."default",
    CONSTRAINT user_menu_pkey PRIMARY KEY (id)
);

CREATE TABLE IF NOT EXISTS public.user_menu_assignment
(
    id bigint NOT NULL GENERATED BY DEFAULT AS IDENTITY ( INCREMENT 1 START 1 MINVALUE 1 MAXVALUE 9223372036854775807 CACHE 1 ),
    menu_id bigint,
    user_id bigint,
    CONSTRAINT user_menu_assignment_pkey PRIMARY KEY (id)
);




CREATE TABLE IF NOT EXISTS public.user_company
(
    id bigint NOT NULL GENERATED BY DEFAULT AS IDENTITY ( INCREMENT 1 START 1 MINVALUE 1 MAXVALUE 9223372036854775807 CACHE 1 ),
    company_name text COLLATE pg_catalog."default",
    corporate_office_add1 text COLLATE pg_catalog."default",
    corporate_office_add2 text COLLATE pg_catalog."default",
    corporate_office_country_code character varying(3) COLLATE pg_catalog."default",
    corporate_office_country_name character varying(10) COLLATE pg_catalog."default",
    corporate_office_district character varying(60) COLLATE pg_catalog."default",
    corporate_office_phone character varying(10) COLLATE pg_catalog."default",
    corporate_office_pincode character varying(8) COLLATE pg_catalog."default",
    corporate_office_state character varying(60) COLLATE pg_catalog."default",
    db_name character varying(10) COLLATE pg_catalog."default",
    e_tender_id text COLLATE pg_catalog."default",
    email character varying(60) COLLATE pg_catalog."default",
    gem_id text COLLATE pg_catalog."default",
    gstin character varying(16) COLLATE pg_catalog."default",
    isactive boolean,
    logo bytea,
    pan_number character varying(10) COLLATE pg_catalog."default",
    registered_office_add1 text COLLATE pg_catalog."default",
    registered_office_add2 text COLLATE pg_catalog."default",
    registered_office_country_code character varying(3) COLLATE pg_catalog."default",
    registered_office_country_name character varying(10) COLLATE pg_catalog."default",
    registered_office_district character varying(60) COLLATE pg_catalog."default",
    registered_office_phone character varying(10) COLLATE pg_catalog."default",
    registered_office_pincode character varying(8) COLLATE pg_catalog."default",
    registered_office_state character varying(60) COLLATE pg_catalog."default",
    CONSTRAINT user_company_pkey PRIMARY KEY (id)
);



CREATE TABLE IF NOT EXISTS public.dashboard_menu
(
    id bigint NOT NULL GENERATED BY DEFAULT AS IDENTITY ( INCREMENT 1 START 1 MINVALUE 1 MAXVALUE 9223372036854775807 CACHE 1 ),
    menu_item_name text COLLATE pg_catalog."default",
    parent_id text COLLATE pg_catalog."default",
    path text COLLATE pg_catalog."default",
    priority character varying(3) COLLATE pg_catalog."default",
    CONSTRAINT dashboard_menu_pkey PRIMARY KEY (id)
);

CREATE TABLE IF NOT EXISTS public.user_menu_dashboard_assignment
(
    id bigint NOT NULL GENERATED BY DEFAULT AS IDENTITY ( INCREMENT 1 START 1 MINVALUE 1 MAXVALUE 9223372036854775807 CACHE 1 ),
    dashboard_menu_id bigint,
    menu_id bigint,
    CONSTRAINT user_menu_dashboard_assignment_pkey PRIMARY KEY (id),
    CONSTRAINT fkgsootneqjefj1u2ufgw52fbxd FOREIGN KEY (dashboard_menu_id)
        REFERENCES public.dashboard_menu (id) MATCH SIMPLE
        ON UPDATE NO ACTION
        ON DELETE NO ACTION
);

""";
     // Execute the SQL query to create the table
            statement.executeUpdate(createTableQuery);   
//            connection.commit();
            System.out.println("Table 'users' created in database " + dbName);
            connection.close();
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("Error while creating tables in the database: " + dbName, e);
        }
        
        
    }
    
    private void insertDatainTablesDatabase(String dbName) {
    	System.out.println("dbname in insertDetailTables Databse"+dbName);
        // Define JDBC connection string to connect to the new database
        String url = "jdbc:postgresql://localhost:5432/" + dbName;
        String user = "postgres";  // Replace with your database username
        String password = "S0ft@321";  // Replace with your database password

        // Create a new connection to the new database
        try (Connection connection1 = DriverManager.getConnection(url, user, password);
             Statement statement = connection1.createStatement()) {

            
            
         // Insert initial data into dashboardmenu
            String insertDashboardMenuQuery =
            		
            		"INSERT INTO dashboard_menu (id, menu_item_name, parent_id, path, priority) VALUES " +
            		"(1, 'Home', 'Home', '/dashboard-user/user-dashboard-home', '1')," +
            		"(2, 'Enter New PO', 'Customer PO', '/dashboard-user/purchase-order', '2')," +
            		"(3, 'Modify PO', 'Customer PO', '/dashboard-user/report-purchase-order', '3')," +
					"(4, 'Analysis PO', 'Customer PO', '/dashboard-user/po-analysis', '4')," +
					"(5, 'List Analysis PO', 'Customer PO', '/dashboard-user/po-analysis-list', '5')," +
            		"(6, 'Generate PO', 'Vendor PO', '/dashboard-user/generate-order-supply', '6')," +
            		"(7, 'List of POs', 'Vendor PO', '/dashboard-user/view-generate-order', '7')," +
            		"(8, 'Update EDD', 'Material Receipt & Dispatch', '/dashboard-user/distributor-expected-delivery', '8')," +
            		
            		"(9, 'Receipt of Material', 'Material Receipt & Dispatch', '/dashboard-user/issued-po-chalan', '9')," +
            		
            		"(10, 'PDI', 'Material Receipt & Dispatch', '/dashboard-user/pre-dispatch-inspection', '10')," +
            		
            		"(11, 'Chalan Creation', 'Material Receipt & Dispatch', '/dashboard-user/chalan-creation', '11')," +
            		"(12, 'Update DC Type', 'Material Receipt & Dispatch', '/dashboard-user/chalan-delivery-type', '12')," +
            		"(13, 'Delivery Challan Receipt', 'Material Receipt & Dispatch', '/dashboard-user/delivery-challan-receipt', '13')," +
            		
            		"(14, 'Installation', 'Installation & Support', NULL, '14')," +
            		"(15, 'Bill Detail', 'Billing & Payments', '/dashboard-user/billing-po', '15')," +
            		"(16, 'Payment Detail', 'Billing & Payments', '/dashboard-user/billing-payment', '16')," +
            		"(17, 'Tax Master', 'Master Data', '/dashboard-user/tax-master', '17'),"+
            		"(18, 'Customer Master', 'Master Data', '/dashboard-user/customer-master', '18'),"+
            		"(19, 'Financial Year', 'Master Data', '/dashboard-user/financial-year', '19'),"+
            		"(20, 'Register Vendor', 'Master Data', '/dashboard-user/distributor-create', '20')," +
            		"(21, 'Register Oem', 'Master Data', '/dashboard-user/oem-create', '21');" ;
            		
 
            statement.executeUpdate(insertDashboardMenuQuery);
            System.out.println("Inserted default menu items into dashboardmenu in database: " + dbName);

        } 
        catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("Error while creating tables in the database: " + dbName, e);
        	}
    }
    

}

package com.super_admin_erp.config;

import java.nio.file.Path;
import java.nio.file.Paths;

public class FilePathConstants {

//	public static final String LOCAL_UPLOAD_DIR = "C:/tempUploads/";
	
////////	//	LOCAL
	
//////	
//	public static final String UPLOAD_DIR = "C:/tempUploads/";
//	public static final String RFP_DIR = "C:/tempUploads/";
//	public static final String BID_DIR = "C:/tempUploads/";
//	public static final String PO_DIR = "C:/tempUploads/";
//	public static final Path ALLOWED_ROOT = Paths.get("C:/tempUploads").toAbsolutePath().normalize();
//	public static final Path rootFilesUpload = Paths.get("C:/tempuploads");
//	public static final String BILLING_DIR = "/home/agray/Desktop/tempUploads/Billing/";

	
	
	
//    SERVER
	public static final String UPLOAD_DIR = "/home/agray/Desktop/tempUploads/";
	public static final String RFP_DIR =    "/home/agray/Desktop/tempUploads/RFP/" ;
	public static final String PO_DIR = "/home/agray/Desktop/tempUploads/PO/" ;
	public static final String BID_DIR = "/home/agray/Desktop/tempUploads/BID/" ;
	public static final String BILLING_DIR = "/home/agray/Desktop/tempUploads/Billing/" ;

	public static final Path ALLOWED_ROOT = Paths.get("/home/agray/Desktop/tempUploads/").toAbsolutePath().normalize();
	public static Path rootFilesUpload = Paths.get("/home/agray/Desktop/tempUploads/");
 	
//	
	
}
package com.super_admin_erp.service;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;

import org.apache.tika.Tika;
import org.apache.tika.exception.TikaException;


public class Pdf_Data_Extractor_Raw {

	
	public  static String extractTextFromPdf(String filePath) throws IOException, TikaException {

        Tika tika = new Tika();
        
        // Method 1: Using File
        // return tika.parseToString(new File(filePath));
        
        
        // Method 2: Better - Using InputStream (auto-closes resources)
        try (InputStream stream = Files.newInputStream(Path.of(filePath))) {
            return tika.parseToString(stream);
        }
    }
	
	
	
}

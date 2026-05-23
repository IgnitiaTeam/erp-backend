package com.super_admin_erp.service;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;
import org.springframework.stereotype.Service;

import com.super_admin_erp.dto.ItemDetailDto;
import com.super_admin_erp.dto.PurchaseOrderDto;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.regex.*;

@Service
public class PdfExtractionService {
	public PurchaseOrderDto extractDataFromPdf(String pdfPath) throws IOException {
        
	    try {
	        String extractedText = extractTextFromPdf(pdfPath);
	        return parseTextToPurchaseOrder(extractedText);
	    } catch (Exception e) {
	        throw new IOException("Failed to parse PDF: " + e.getMessage());
	    }

		
//		String extractedText = extractTextFromPdf(pdfPath);
//        return parseTextToPurchaseOrder(extractedText);
    }

    private String extractTextFromPdf(String pdfPath) throws IOException {
        try (PDDocument document = PDDocument.load(new File(pdfPath))) {
            return new PDFTextStripper().getText(document);
        }
    }

    private PurchaseOrderDto parseTextToPurchaseOrder(String text) {
        PurchaseOrderDto dto = new PurchaseOrderDto();

        // Extract PO Number & check if GEM
        dto.setPoNumber(extractByRegex(text, "PO Number:(.*?)\\n"));
        boolean isGem = dto.getPoNumber() != null && dto.getPoNumber().contains("Gem");

        // Extract other fields (simplified regex examples)
//        shubham 13-08-2025
//        dto.setPoDate(text);
        dto.setBidNumber(extractByRegex(text, "Bid Number:(.*?)\\n"));
        dto.setOrganisationType(extractByRegex(text, "Organisation Type:(.*?)\\n"));
        // ... (add all other fields similarly)

        return dto;
    }

    private String extractByRegex(String text, String regex) {
        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(text);
        return matcher.find() ? matcher.group(1).trim() : null;
    }
    
    
    
//    private List<ItemDetailDto> extractItemTable(String rawText) {
//        List<ItemDetailDto> items = new ArrayList<>();
//        Pattern pattern = Pattern.compile(
//            "(\\d+)\\s+" +                                             // Serial No.
//            "Product Name\\s*:\\s*(.*?)\\s+" +                         // Product Name
//            "Brand\\s*:\\s*(.*?)\\s+" +                                // Brand
//            ".*?Model:\\s*(.*?)\\s+" +                                 // Model
//            "HSN Code:\\s*(\\d+)\\s+" +                                // HSN Code
//            "(\\d+\\s+\\w+)\\s+" +                                     // Quantity (e.g., 2 pieces)
//            "([\\d,]+)\\s+" +                                          // Unit Price
//            "(NA|[\\d,]+)\\s+" +                                       // Tax (NA or number)
//            "([\\d,]+)"                                                // Total Price
//        );
//
//        Matcher matcher = pattern.matcher(rawText);
//
//        while (matcher.find()) {
//            ItemDetailDto item = new ItemDetailDto();
//            item.setSerialNo(Integer.parseInt(matcher.group(1)));
//            item.setProductName(matcher.group(2).trim());
//            item.setBrand(matcher.group(3).trim());
//            item.setModel(matcher.group(4).trim());
//            item.setHsnCode(matcher.group(5).trim());
//            item.setQuantity(matcher.group(6).trim());
//            item.setUnitPrice(matcher.group(7).trim());
//            item.setTax(matcher.group(8).trim());
//            item.setTotalPrice(matcher.group(9).trim());
//
//            items.add(item);
//        }
//
//        return items;
//    }
    
}

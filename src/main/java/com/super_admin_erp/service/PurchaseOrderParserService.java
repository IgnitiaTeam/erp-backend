package com.super_admin_erp.service;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.springframework.stereotype.Service;

import com.super_admin_erp.dto.PurchaseOrderItemDto;

@Service
public class PurchaseOrderParserService {
    
    public List<PurchaseOrderItemDto> parseItemsFromText(String text) {
        List<PurchaseOrderItemDto> items = new ArrayList<>();
        
        // Pattern to match each item block
        Pattern itemPattern = Pattern.compile(
            "(\\d+)\\s+" + // Serial number
            "उपाद.*?\\|Product Name : \\|Product Name : (.*?)\\s+" + // Product name
            "ांड.*?\\|Brand : \\|Brand : (.*?)\\s+" + // Brand
            "ांड.*?\\|Brand Type : \\|Brand Type : (.*?)\\s+" + // Brand type
            "कैटलॉग.*?\\|Catalogue Status: \\|Catalogue Status: (.*?)\\s+" + // Catalogue status
            "कैसे.*?\\|Selling As : \\|Selling As : (.*?)\\s+" + // Selling as
            "(?:ेणी.*?\\|Category Name & Quadrant : \\|Category Name & Quadrant : (.*?)\\s+)?" + // Category (optional)
            "(?:मॉडल.*?\\|Model: \\|Model: (.*?)\\s+)?" + // Model (optional)
            "एचएसएन.*?\\|HSN Code: \\|HSN Code: (.*?)\\s+" + // HSN code
            "(\\d+)\\s+" + // Quantity
            "(pieces|meter|pieces|pieces|pieces|pieces|pieces)\\s+" + // Unit of measurement
            "([\\d,]+)\\s+" + // Rate
            "(NA|\\w+)\\s+" + // Tax bifurcation (NA or other)
            "([\\d,]+)" // Total amount
        );
        
        Matcher matcher = itemPattern.matcher(text);
        
        while (matcher.find()) {
            int sno = Integer.parseInt(matcher.group(1));
            String productName = matcher.group(2).trim();
            String brand = matcher.group(3).trim();
            String brandType = matcher.group(4).trim();
            String catalogueStatus = matcher.group(5).trim();
            String sellingAs = matcher.group(6).trim();
            String category = matcher.group(7) != null ? matcher.group(7).trim() : "";
            String model = matcher.group(8) != null ? matcher.group(8).trim() : "";
            String hsnCode = matcher.group(9).trim();
            String quantity = matcher.group(10).trim();
            String uom = matcher.group(11).trim();
            String rateStr = matcher.group(12).replace(",", "");
            String taxBifurcation = matcher.group(13).trim();
            String totalStr = matcher.group(14).replace(",", "");
            
            double rate = Double.parseDouble(rateStr);
            double total = Double.parseDouble(totalStr);
            
            // Build description
            StringBuilder description = new StringBuilder();
            description.append("Product: ").append(productName)
                      .append(", Brand: ").append(brand)
                      .append(", Brand Type: ").append(brandType)
                      .append(", Catalogue Status: ").append(catalogueStatus)
                      .append(", Selling As: ").append(sellingAs);
            
            if (!category.isEmpty()) {
                description.append(", Category: ").append(category);
            }
            if (!model.isEmpty()) {
                description.append(", Model: ").append(model);
            }
//            
            
            System.out.println("SNO"+sno);
            System.out.println("description"+description.toString());
            System.out.println("hsnCode"+hsnCode);
            System.out.println("quantity"+quantity);
            System.out.println("uom"+uom);
            System.out.println("rate"+rate);
            System.out.println("total"+total);
            System.out.println("taxBifurcation"+taxBifurcation);
            
//            PurchaseOrderItemDto item = new PurchaseOrderItemDto(
//                sno, description.toString(), hsnCode, quantity, uom, rate, total, taxBifurcation
//            );
            
//            items.add(item);
        }
        
        return items;
    }
    
    // Alternative approach for more robust parsing
//    public List<PurchaseOrderItemDto> parseItemsAlternative(String text) {
//        List<PurchaseOrderItemDto> items = new ArrayList<>();
//        
//        // Split by item numbers
//        String[] itemParts = text.split("(?=\\d+\\s+उपाद)");
//        
//        for (String itemText : itemParts) {
//            if (itemText.trim().isEmpty()) continue;
//            
//            try {
//                PurchaseOrderItemDto item = parseSingleItem(itemText);
//                if (item != null) {
//                    items.add(item);
//                }
//            } catch (Exception e) {
//                // Log error and continue with next item
//                System.err.println("Error parsing item: " + e.getMessage());
//            }
//        }
//        
//        return items;
//    }
    
//    private PurchaseOrderItemDto parseSingleItem(String itemText) {
//    	private  void parseSingleItem(String itemText) {
//        // Extract serial number
//        Pattern snoPattern = Pattern.compile("^(\\d+)");
//        Matcher snoMatcher = snoPattern.matcher(itemText);
//        if (!snoMatcher.find()) return null;
//        
//        int sno = Integer.parseInt(snoMatcher.group(1));
//        
//        // Extract product name
//        Pattern productPattern = Pattern.compile("\\|Product Name : \\|Product Name : (.*?)\\s");
//        Matcher productMatcher = productPattern.matcher(itemText);
//        String productName = productMatcher.find() ? productMatcher.group(1).trim() : "";
//        
//        // Extract brand
//        Pattern brandPattern = Pattern.compile("\\|Brand : \\|Brand : (.*?)\\s");
//        Matcher brandMatcher = brandPattern.matcher(itemText);
//        String brand = brandMatcher.find() ? brandMatcher.group(1).trim() : "";
//        
//        // Extract HSN code
//        Pattern hsnPattern = Pattern.compile("\\|HSN Code: \\|HSN Code: (.*?)\\s");
//        Matcher hsnMatcher = hsnPattern.matcher(itemText);
//        String hsnCode = hsnMatcher.find() ? hsnMatcher.group(1).trim() : "";
//        
//        // Extract quantity, uom, rate, and total
//        Pattern dataPattern = Pattern.compile("(\\d+)\\s+(pieces|meter)\\s+([\\d,]+)\\s+(NA|\\w+)\\s+([\\d,]+)");
//        Matcher dataMatcher = dataPattern.matcher(itemText);
//        
//        if (!dataMatcher.find()) return null;
//        
//        String quantity = dataMatcher.group(1);
//        String uom = dataMatcher.group(2);
//        String rateStr = dataMatcher.group(3).replace(",", "");
//        String taxBifurcation = dataMatcher.group(4);
//        String totalStr = dataMatcher.group(5).replace(",", "");
//        
//        double rate = Double.parseDouble(rateStr);
//        double total = Double.parseDouble(totalStr);
//        
//        // Build description
//        String description = String.format("Product: %s, Brand: %s, HSN: %s", 
//                                         productName, brand, hsnCode);
//        
//        System.out.println("SNO"+sno);
//        System.out.println("description"+description.toString());
//        System.out.println("hsnCode"+hsnCode);
//        System.out.println("quantity"+quantity);
//        System.out.println("uom"+uom);
//        System.out.println("rate"+rate);
//        System.out.println("total"+total);
//        System.out.println("taxBifurcation"+taxBifurcation);
//        
////        return new PurchaseOrderItemDto(sno, description, hsnCode, quantity, uom, rate, total, taxBifurcation);
//    }
}
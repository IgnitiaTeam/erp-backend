package com.super_admin_erp.service;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;
import org.apache.poi.hssf.record.EndSubRecord;
import org.apache.tika.exception.TikaException;
import org.hibernate.service.spi.Startable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.fasterxml.jackson.annotation.ObjectIdGenerators.StringIdGenerator;
import com.healthmarketscience.jackcess.expr.ParseException;
import com.super_admin_erp.dto.ItemDetailAmcDto;

import com.super_admin_erp.dto.ItemDetailDto;
import com.super_admin_erp.dto.PurchaseOrderDto;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

import javax.swing.text.AbstractDocument.BranchElement;

import com.super_admin_erp.service.Pdf_Data_Extractor_Raw;

import jakarta.persistence.Table;

import com.super_admin_erp.service.Data_matching_functions;



@Service
public class PdfTikaExtractService {

	@Autowired
	private PurchaseOrderParserService poParserService;
	
	public PurchaseOrderDto extractDataFromPdf(String pdfPath,String poType) throws IOException {

		try {
			String extractedText = extractTextFromPdf(pdfPath,poType);
			return parseTextToPurchaseOrder(extractedText,poType);
		} catch (Exception e) {
			throw new IOException("Failed to parse PDF: " + e.getMessage());
		}
	}
	
	private String extractTextFromPdf(String pdfPath,String poType) throws IOException {
		Pdf_Data_Extractor_Raw per=new Pdf_Data_Extractor_Raw();
			String raw_data="";
		try {
			raw_data=per.extractTextFromPdf(pdfPath);
			
		} catch (IOException | TikaException e)
		{
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return raw_data;
    }
	
		private PurchaseOrderDto parseTextToPurchaseOrder(String raw_data,String poType) throws java.text.ParseException {
        PurchaseOrderDto dto = new PurchaseOrderDto();

        Data_matching_functions dmf=new Data_matching_functions();
        // Extract PO Number & check if GEM
        
//        String cleaned = originalText.replaceAll("(\\|)?Type\\s*:\\s*", "");
        
        
        dto.setPoNumber(Data_matching_functions.extractValue(raw_data, "GEMC-\\d+"));
        boolean isGem = dto.getPoNumber() != null && dto.getPoNumber().contains("Gem");

        // Extract other fields (simplified regex examples)

       
        
//        dto.setPoDate(dmf.extractValue(raw_data, "\\s\\d+-\\w+-\\d+"));
        
        String dateStr = dmf.extractValue(raw_data, "\\s\\d+-\\w+-\\d+"); // e.g. "19-Apr-2025"
        if (dateStr != null && !dateStr.isEmpty()) {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MMM-yyyy", Locale.ENGLISH);
            try {
                LocalDate parsedDate = LocalDate.parse(dateStr.trim(), formatter); // String → LocalDate
                System.out.println("Without parse in util po date: " + dateStr);
                System.out.println("Parsed LocalDate from po: " + parsedDate);
                dto.setPoDate(parsedDate);  // ✅ directly set LocalDate
            } catch (DateTimeParseException e) {
                e.printStackTrace(); // log invalid date if needed
            }
        }
        
        
        
        
        
        
        dto.setBidNumber(dmf.extractValue(raw_data, "GEM/\\d+/\\w/\\d+"));
//        dto.setOrganisationType(extractByRegex(text, "Organisation Type:(.*?)\\n"));
        // ... (add all other fields similarly)

        
     // GEM DETAILS
//        dto.setOrganisationType(dmf.extractValue(raw_data,"Type\\s*:\\s*(.*)" ));
        String org_type=dmf.extractValue(raw_data,"Type\\s*:\\s*(.*)" );
        org_type=org_type.replace("Type : ", "");
        org_type=org_type.replace("Type: ", "");
        dto.setOrganisationType(org_type);
        
        
        
        
        String org_ministry=(dmf.extractValueMultipleLine(raw_data,  "Ministry\\s*:\\s*(.*?)(?=\\n\\s*)") );
        org_ministry= org_ministry.replace("Ministry :", "");
        org_ministry= org_ministry.replace("Ministry:", "");
        dto.setOrganisationMinistry(org_ministry);
        
        
        
        
        String org_department= (dmf.extractValue(raw_data, "Department\\s*:\\s*.*"));
        org_department=org_department.replace("Department :", "");
        org_department=org_department.replace("Department:", "");
        dto.setOrganisationDepartment(org_department);
        
        
        
        String org_name= (dmf.extractValue(raw_data, "Organisation Name\\s*:\\s*.*"));
        org_name=org_name.replace("Organisation Name :","");
        org_name=org_name.replace("Organisation Name:","");
        dto.setOrganisationName(org_name);
        
        
        
        // BUYER DETAILS
         String buyer_desg=(dmf.extractValue(raw_data, "Designation\\s*:\\s*.*"));
         buyer_desg=buyer_desg.replace("Designation :", "");
         buyer_desg=buyer_desg.replace("Designation:", "");
   
        
        
        
        String buyer_contact= (dmf.extractValue(raw_data, "Contact No.\\s*:\\s*.*"));
        buyer_contact=buyer_contact.replace("Contact No. :", "");
        buyer_contact=buyer_contact.replace("Contact No.:", "");
        dto.setBuyerContact(buyer_contact);
        
        String buyer_email=  (dmf.extractValue(raw_data, "Email ID\\s*:\\s*.*"));
        buyer_email=buyer_email.replace("Email ID :", "");
        buyer_email=buyer_email.replace("Email ID:", "");
        dto.setBuyerEmail(buyer_email);
        
        
        String buyer_gstin= (dmf.extractValueMultipleLine(raw_data, "GSTIN\\s*:\\s*(.*?)(?=\\n\\s*)"));
        buyer_gstin=buyer_gstin.replace("GSTIN : -", "");
        buyer_gstin=buyer_gstin.replace("GSTIN:-", "");
        buyer_gstin=buyer_gstin.replace("GSTIN: -", "");
        buyer_gstin=buyer_gstin.replace("GSTIN:", "");
        buyer_gstin=buyer_gstin.replace("GSTIN :", "");
        dto.setBuyerGstin(buyer_gstin);
        
        
        String buyer_address= (dmf.extractValue(raw_data, "Address\\s*:\\s*.*"));
        buyer_address=buyer_address.replace("Address :", "");
        buyer_address=buyer_address.replace("Address:", "");
        dto.setBuyerAddress(buyer_address);
        
        raw_data = raw_data.replaceAll("(?m)^https://bidplus\\.gem\\.gov\\.in/.*$", "");
        raw_data = raw_data.replaceAll("(?m)^https.*$", "");
        raw_data = raw_data.replaceAll("(?m)^http.*$", "");
        raw_data = raw_data.replaceAll("(?m)^htt.*$", "");
        
        System.out.println("raw Data"+raw_data);
        List<ItemDetailDto> itemTable = extractItemTable(raw_data);

//        extractItemDescriptions(raw_data);
//        poParserService.parseItemsFromText(raw_data);
        dto.setProductDetails(itemTable);
        
        return dto;
    }
		
		
//		trying new function for new pattern new gem
//		public List<ItemDetailDto> extractItemTable(String rawData) {
//		    List<ItemDetailDto> items = new ArrayList<>();
//
//		    if (rawData == null || rawData.isEmpty()) {
//		        return items;
//		    }
//
//		    // 1. Pre-cleanup (remove Hindi/garbage text + normalize spaces)
//		    rawData = rawData.replaceAll("[\\p{IsDevanagari}]+", ""); // remove Hindi OCR chars
//		    rawData = rawData.replaceAll("\\s{2,}", " ");             // multiple spaces → single
//		    rawData = rawData.replaceAll("\\|", " ");                 // remove extra '|'
//
//		    // 2. Regex for complete block
//		    Pattern itemBlockPattern = Pattern.compile(
//		        "Product Name\\s*:\\s*(.*?)\\s*"
//		      + "Brand Type\\s*:\\s*(.*?)\\s*"
//		      + "Catalogue Status\\s*:\\s*(.*?)\\s*"
//		      + "Selling As\\s*:\\s*(.*?)\\s*"
//		      + "Category Name & Quadrant\\s*:\\s*(.*?)\\s*"
//		      + "Model\\s*:\\s*(.*?)\\s*"
//		      + "HSN Code\\s*:\\s*(.*?)\\s*"
//		      + "(\\d+)\\s+(pieces|piece|meter|meters|mtrs)\\s+([\\d,.]+)\\s+(NA|[\\d,.]+)\\s+([\\d,.]+)",
//		        Pattern.CASE_INSENSITIVE | Pattern.DOTALL
//		    );
//
//		    // 3. Match & build DTOs
//		    Matcher matcher = itemBlockPattern.matcher(rawData);
//		    while (matcher.find()) {
//		        ItemDetailDto dto = new ItemDetailDto();
//
//		        String s1=(matcher.group(1).trim());
//		        String s2=(matcher.group(2).trim());
//		        String s3=(matcher.group(3).trim());
//		        
//		       String s4= (matcher.group(4).trim());
//		        String s5=(matcher.group(5).trim());
//		        String s6=(matcher.group(6).trim());
//		        String s7=(matcher.group(7).trim());
//		        String s8=
////		        dto.setQuantity(Integer.parseInt(matcher.group(8).trim()));
//		        dto.setQuantity((matcher.group(8).trim()));
//		        dto.setUnit(matcher.group(9).trim());
//		        dto.setUnitPrice(matcher.group(10).trim());
//		        dto.setDiscount(matcher.group(11).trim());
//		        dto.setTotal(matcher.group(12).trim());
//		        
//		        
//		        dto.setSerialNo(String.valueOf(serialNo++));
//		        dto.setQuantity(itemLineMatcher.group(1));
////	            item.setUnit("pieces"); // update with matcher if needed
//		        dto.setUnit(itemLineMatcher.group(2)); // update with matcher if needed
////	            item.setUnitPrice(itemLineMatcher.group(3));
//	            String description="";
//	            
//	            String unitPrice1=itemLineMatcher.group(3);
//	            unitPrice1=unitPrice1.replace(",","");
//	            
//	            System.out.println("UNIT PRICE1 "+unitPrice1);
//	            dto.setUnitPrice(unitPrice1);
////	            item.setTotalPrice(itemLineMatcher.group(5));
//	            String totalPrice1=itemLineMatcher.group(5);
//	            totalPrice1= totalPrice1.replace(",", "");
//	            System.out.println("TOTAL PRICE 1"+totalPrice1);
//	            dto.setTotalPrice(totalPrice1);
//		       
//		        
//	            items.add(item);
//		        
//
//		        items.add(dto);
//		    }
//
//		    return items;
//		}
	
		private List<ItemDetailDto> extractItemTable(String rawData) {
	        List<ItemDetailDto> items = new ArrayList<>();

	     // Pattern to match each item row (e.g., "2 pieces 5,900 NA 11,800")
//	        Pattern itemLinePattern = Pattern.compile("(\\d+)\\s+pieces\\s+([\\d,]+)\\s+(NA|[\\d,]+)\\s+([\\d,]+)");
//	        Pattern itemLinePattern = Pattern.compile("(\\d+)\\s+(pieces)\\s+([\\d,]+)\\s+(NA|[\\d,]+)\\s+([\\d,]+)");
//	        Pattern itemLinePattern = Pattern.compile("(\\d+)\\s+(pieces|meters|mtr)\\s+([\\d,]+)\\s+(NA|[\\d,]+)\\s+([\\d,]+)");
	        
	        
//	        Pattern itemLinePattern = Pattern.compile("(\\d+)\\s+(meter|meters|mtr|pieces)\\s+([\\d,.]+)\\s+(NA|[\\d,]+)\\s+([\\d,]+)");
//	        Pattern itemLinePattern = Pattern.compile("(\\d+)\\s+(meter|meters|mtr|pieces|set)\\s+([\\d,.]+)\\s+(NA|[\\d,]+)\\s+([\\d,]+)");
	        
//	        Pattern itemLinePattern = Pattern.compile("(\\d+)\\s+(meter|meters|mtr|pieces|set)\\s+([\\d,.]+)\\s+(NA|[\\d,]+)\\s+([\\d,.]+)");
	        
	        Pattern itemLinePattern = Pattern.compile("([\\d,]+(?:\\.\\d+)?)\\s+(meter|meters|mtr|pieces|set)\\s+([\\d,.]+)\\s+(NA|[\\d,]+)\\s+([\\d,.]+)");

//	        Pattern itemLinePattern = Pattern.compile(
//	        	    "([\\d,]+(?:\\.\\d+)?)\\s+(pieces?|meters?|mtr|set)\\s+([\\d,]+(?:\\.\\d+)?)\\s+(NA|[\\d,]+(?:\\.\\d+)?)\\s+([\\d,]+(?:\\.\\d+)?)");
	        
	        //	        Pattern itemLinePattern = Pattern.compile(
//	        	    "(\\d+)\\s+(meter|meters|mtr|pieces|set)\\s+([\\d,.]+)(?:\\s+\\S+)?(?:\\s+([\\d,.]+))?"
//	        	);
	        
	        Matcher itemLineMatcher = itemLinePattern.matcher(rawData);

	        
	        
	        Pattern itemConsigneeLinePattern = Pattern.compile("([A-Za-z0-9]+)\\s*-\\s*(\\d+)\\s+(\\d{2}-[A-Za-z]{3}-\\d{4})\\s+(\\d{2}-[A-Za-z]{3}-\\d{4})");
	        Matcher itemConsigneeLineMatcher = itemConsigneeLinePattern.matcher(rawData);
	        
	        
	        
//	        **********new code
	        Pattern productNamePattern = Pattern.compile("Product Name\\s*:\\s*(.*?)\\n", Pattern.CASE_INSENSITIVE);
	        Pattern brandPattern = Pattern.compile("Brand\\s*:\\s*(.*?)\\n", Pattern.CASE_INSENSITIVE);
	        Pattern brandTypePattern = Pattern.compile("Brand Type\\s*:\\s*(.*?)\\n", Pattern.CASE_INSENSITIVE);
	        Pattern catalogueStatusPattern = Pattern.compile("Catalogue Status\\s*:\\s*(.*?)\\n", Pattern.CASE_INSENSITIVE);
	        Pattern sellingAsPattern = Pattern.compile("Selling As\\s*:\\s*(.*?)\\n", Pattern.CASE_INSENSITIVE);
	        Pattern cateogoryNameQuadrant = Pattern.compile("Category Name & Quadrant\\s*:\\s*(.*?)\\n", Pattern.CASE_INSENSITIVE);
//	        Pattern modelPattern = Pattern.compile("Model\\s*:\\s*(.*?)\\s+HSN Code", Pattern.CASE_INSENSITIVE);
	        Pattern modelPattern = Pattern.compile("Model\\s*:\\s*(.*?)\\n", Pattern.CASE_INSENSITIVE);
	        Pattern hsnPattern = Pattern.compile("HSN Code\\s*:\\s*(.*?)\\n", Pattern.CASE_INSENSITIVE);

	        
	        Pattern designationPattern = Pattern.compile("Designation\\s*:\\s*(.*?)\\n", Pattern.CASE_INSENSITIVE);
	        Pattern emailIdPattern = Pattern.compile("Email ID\\s*:\\s*(.*?)\\n", Pattern.CASE_INSENSITIVE);
	        Pattern contactPattern = Pattern.compile("Contact\\s*:\\s*(.*?)\\n", Pattern.CASE_INSENSITIVE);
	        Pattern gstinPattern = Pattern.compile("GSTIN\\s*:\\s*(.*?)\\n", Pattern.CASE_INSENSITIVE);
	        Pattern addressPattern = Pattern.compile("Address\\s*:\\s*(.*?)\\n", Pattern.CASE_INSENSITIVE);
	
	        
	        Matcher productMatcher = productNamePattern.matcher(rawData);
	        Matcher brandMatcher = brandPattern.matcher(rawData);
	        Matcher brandTypeMatcher = brandTypePattern.matcher(rawData);
	         Matcher catalogueStatusMatcher = catalogueStatusPattern.matcher(rawData);
	        Matcher sellingAsMatcher = sellingAsPattern.matcher(rawData);
	        Matcher categoryNameQuadrantMatcher = cateogoryNameQuadrant.matcher(rawData);
	        Matcher modelMatcher = modelPattern.matcher(rawData);
	        Matcher hsnMatcher = hsnPattern.matcher(rawData);
	        
	       
	        int serialNo = 1;
//	        item line wise patters while loop 18-09-2025 commented
	        while (itemLineMatcher.find() ) {   
	        	
	            ItemDetailDto item = new ItemDetailDto();
	            item.setSerialNo(String.valueOf(serialNo++));
//	            item.setQuantity(itemLineMatcher.group(1));
	            
	            String qty=itemLineMatcher.group(1);
	            qty=qty.replace(",", "");
	            item.setQuantity(qty);
	            
//	            item.setUnit("pieces"); // update with matcher if needed
	            item.setUnit(itemLineMatcher.group(2)); // update with matcher if needed
//	            item.setUnitPrice(itemLineMatcher.group(3));
	            String description="";
	            
	            String unitPrice1=itemLineMatcher.group(3);
	            unitPrice1=unitPrice1.replace(",","");
	            
//	            System.out.println("UNIT PRICE1 "+unitPrice1);
	            item.setUnitPrice(unitPrice1);
//	            item.setTotalPrice(itemLineMatcher.group(5));
	            String totalPrice1=itemLineMatcher.group(5);
	            totalPrice1= totalPrice1.replace(",", "");
//	            System.out.println("TOTAL PRICE 1"+totalPrice1);
	            item.setTotalPrice(totalPrice1);
//	            System.out.println("TOTAL PRICE "+itemLineMatcher.group(5));

	            System.out.println("serial"+serialNo);
	            System.out.println("item Unit Price"+unitPrice1);
	            System.out.println("item qty"+itemLineMatcher.group(1));
	            System.out.println("item Unit"+itemLineMatcher.group(2));
	            
	           
	            if (productMatcher.find()) {
	            	 String productName=productMatcher.group(1).trim();
	            	 
	            	 productName= productName.replace("|", "");
	            	 productName= productName.replace(":", "");
	            	 productName=productName.replace("Product Name", "");
//	 	            System.out.println("product name"+productName);
//	            	item.setProductName(productName);
	            	description=description+"Product Name: "+productName;
	            }
	            
	            if (brandMatcher.find()) {
	            	 String brandName=brandMatcher.group(1).trim();
	            	 brandName= brandName.replace("|", "");
	            	 brandName= brandName.replace(":", "");
	            	 brandName=brandName.replace("Brand ", "");
//	 	            System.out.println("brand name"+brandName);
//	            	item.setBrand(brandName);
	            	description=description+"Brand Name: "+brandName;
	            }
	            
//	            
	            if (brandTypeMatcher.find()) {
	            	String brandTypeName=brandTypeMatcher.group(1).trim();
	            	brandTypeName= brandTypeName.replace("|", "");
	            	brandTypeName= brandTypeName.replace(":", "");
	            	brandTypeName=brandTypeName.replace("Brand Type ", "");
//		            System.out.println("brand Type name"+brandTypeName);	
	            	
//	            	item.setBrandType(brandTypeName);
	            	description=description+"Brand Type Name: "+brandTypeName;
	            }
	            
//	            
	            if (catalogueStatusMatcher.find()) {
	            	String catalogueStatusName=catalogueStatusMatcher.group(1).trim();
	            	catalogueStatusName= catalogueStatusName.replace("|", "");
	            	catalogueStatusName= catalogueStatusName.replace(":", "");
	            	catalogueStatusName=catalogueStatusName.replace("Catalogue Status","");
//		            System.out.println("catalogue status"+catalogueStatusName);
//	            	item.setCatalogueStatus(catalogueStatusName);
	            	description=description+"Catalogue Status: "+catalogueStatusName;
	            }
	            
//	            
	            if (sellingAsMatcher.find()) {
	            	String sellingAsName=sellingAsMatcher.group(1).trim();
	            	sellingAsName= sellingAsName.replace("|", "");
	            	sellingAsName= sellingAsName.replace(":", "");
	            	sellingAsName=sellingAsName.replace("Selling As ", "");
//		            System.out.println("selling As name"+sellingAsName);
//	            	item.setSellingAs(sellingAsName);
	            	description=description+"Selling As: "+sellingAsName;
	            }
	            if (categoryNameQuadrantMatcher.find()) {
	            	String  categoryNameQuadreantName=categoryNameQuadrantMatcher.group(1).trim();
	            	categoryNameQuadreantName= categoryNameQuadreantName.replace("|", "");
	            	categoryNameQuadreantName= categoryNameQuadreantName.replace(":", "");
	            	categoryNameQuadreantName=categoryNameQuadreantName.replace("Category Name & Quadrant ", "");
		            System.out.println("selling As name"+categoryNameQuadreantName);
//	            	item.setCategoryNameQaudrant(categoryNameQuadreantName);
	            	description=description+"Category Name & Quadrant: "+categoryNameQuadreantName;
	            	
	            }
//	            
	            if (modelMatcher.find()) {
	            	String modelName=modelMatcher.group(1).trim();
	            	modelName= modelName.replace("|", "");
	            	modelName= modelName.replace(":", "");
	            	modelName=modelName.replace("Model","");
	            	
//		            System.out.println("model name"+modelName);
//	            	item.setModel(modelName);
	            	description=description+"Model: "+modelName;
	            }
	            
//	            
	            if (hsnMatcher.find()) {
	            	String hsnName=hsnMatcher.group(1).trim();
	            	hsnName= hsnName.replace("|", "");
	            	hsnName= hsnName.replace(":", "");
	            	hsnName=hsnName.replace("HSN Code", "");
//		            System.out.println("hsn name"+hsnName);
//	            	item.setHsnCode(hsnName);
	            	
	            	description=description+"HSN Code: "+hsnName;
	            }
	            item.setDescription(description);
  System.out.println("DESCRIPTION ==>"+description);
	            items.add(item);
	        } // closing of item line wise patters while loop 18-09-2025 commented
	        
	        
	        Pattern itemBlockPattern = Pattern.compile(
	        	    "Product Name\\s*:.*?HSN Code\\s*:\\s*.*?(\\d+\\s+(?:pieces|piece|meter|meters|mtrs)\\s+[\\d,]+\\s+(?:NA|[\\d,]+)\\s+[\\d,]+)",
	        	    Pattern.CASE_INSENSITIVE | Pattern.DOTALL
	        	);
	        
	          
	        return items;
	    }
		
		
		private List<String> extractItemDescriptions(String rawData) {
		    List<String> descriptions = new ArrayList<>();

		    Pattern itemBlockPattern = Pattern.compile(
		        "Product Name\\s*:.*?HSN Code\\s*:\\s*.*?(\\d+\\s+(?:pieces|piece|meter|meters|mtrs)\\s+[\\d,]+\\s+(?:NA|[\\d,]+)\\s+[\\d,]+)",
		        Pattern.CASE_INSENSITIVE | Pattern.DOTALL
		    );

		    Matcher matcher = itemBlockPattern.matcher(rawData);

		    while (matcher.find()) {
		        String fullBlock = matcher.group(0);  // पूरा description + qty line
		        descriptions.add(fullBlock.trim());
		    }

		    System.out.println("decsriptions "+descriptions);
		    descriptions.forEach(x->{System.out.println("X values "+x);});
		    return descriptions;
		}
		
	
		private List<ItemDetailAmcDto> extractItemTableAMC(String rawData) {
	        List<ItemDetailAmcDto> items = new ArrayList<>();

	        
	        
	        System.out.println("entering inside the amc table before extraction");
	        Pattern itemLinePattern = Pattern.compile("(\\d+)\\s+(\\d{6,})");
	        Matcher itemLineMatcher = itemLinePattern.matcher(rawData);
	        
	        Pattern startDatePattern = Pattern.compile("Service Start Date.*?:\\s*(\\d{2}-[A-Za-z]{3}-\\d{4})", Pattern.CASE_INSENSITIVE);
	        
	        Pattern endDatePattern = Pattern.compile("Service End Date\\s*:\\s*(\\d{2}-[A-Za-z]{3}-\\d{4})", Pattern.CASE_INSENSITIVE);

	        Matcher startDateMatcher = startDatePattern.matcher(rawData);
	        Matcher endDateMatcher = endDatePattern.matcher(rawData);
	        
	        

//	        Pattern majorCategoryPattern = Pattern.compile("Major category of Assets\\s*Major category of Assets\\s*(.*)", Pattern.CASE_INSENSITIVE);
//	        Pattern typeOfAssetPattern = Pattern.compile("Type Of Asset\\s*Type Of Asset\\s*(.*)", Pattern.CASE_INSENSITIVE);
//	        Pattern statusOfAnnualPattern = Pattern.compile("Status of Annual Maintenance Service Provider\\s*Status of Annual Maintenance Service Provider\\s*(.*)", Pattern.CASE_INSENSITIVE);
//	        Pattern makeBrandPattern = Pattern.compile("Make/Brand Of Assets\\s*Make/Brand Of Assets\\s*(.*)", Pattern.CASE_INSENSITIVE);
//	        Pattern onSiteServicePattern = Pattern.compile("Onsite Service Engineers Requirement\\s*Onsite Service Engineers Requirement\\s*(.*)", Pattern.CASE_INSENSITIVE);
//	        Pattern basicMaintenancePattern = Pattern.compile("Basic Maintenance of OS, Office Suite, Drivers Update and Patch update on client.*?machines machines\\s*(.*)", Pattern.CASE_INSENSITIVE);
//	        Pattern periodicityPattern = Pattern.compile("Periodicity of Preventive Maintenance Services\\s*Periodicity of Preventive Maintenance Services\\s*(.*)", Pattern.CASE_INSENSITIVE);
//	        Pattern districtPattern = Pattern.compile("District\\s*District\\s*(.*)", Pattern.CASE_INSENSITIVE);
//	        Pattern zipcodePattern = Pattern.compile("Zipcode\\s*Zipcode\\s*(.*)", Pattern.CASE_INSENSITIVE);

	        Pattern totValWithoutAddOnPattern = Pattern.compile("|Total Value without Addons(INR)\\s*(.*)", Pattern.CASE_INSENSITIVE);
	        Pattern totValAddOnPattern = Pattern.compile("Total Addon Value(INR)\\s*(.*)", Pattern.CASE_INSENSITIVE);
	        Pattern totValWithAddOnPattern = Pattern.compile("|Total Value Including Addons(INR)\\s*(.*)", Pattern.CASE_INSENSITIVE);
	        Pattern advisoryBankPattern = Pattern.compile("Advisory Bank :\\s*(.*)", Pattern.CASE_INSENSITIVE);
	        Pattern epbgPattern = Pattern.compile(" ePBG Percentage(%):\\s*(.*)", Pattern.CASE_INSENSITIVE);
	        
    
	       
	        int serialNo = 1;
	       
	        while (itemLineMatcher.find() ) {
	            ItemDetailAmcDto item = new ItemDetailAmcDto();
	            item.setSerialNo(String.valueOf(serialNo++));
	            item.setQuantity(itemLineMatcher.group(1));
//      
	            if (startDateMatcher.find()) {
	                System.out.println("Start Date: " + startDateMatcher.group(1));
	            }
	            if (endDateMatcher.find()) {
	                System.out.println("End Date: " + endDateMatcher.group(1));
	            }
	           
	            
	            
	            items.add(item);
	        }
	          
	        return items;
	    }
		
		
	
		
	
	
}

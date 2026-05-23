package com.super_admin_erp.service;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Base64;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;

import com.super_admin_erp.helperUtil.NumberToWordsConverter;
import com.super_admin_erp.model.DeliveryChallan;
import com.super_admin_erp.model.DeliveryChallanItem;
import com.super_admin_erp.model.GeneratePoProduct;
import com.super_admin_erp.model.PrintingPic;
import com.super_admin_erp.model.UserCompany;
import com.super_admin_erp.report.DcItemReportRow;
import com.super_admin_erp.repository.DeliveryChallanRepository;
import com.super_admin_erp.repository.PrintingPicRepository;
import com.super_admin_erp.repository.UserCompanyRepository;

import net.sf.jasperreports.engine.JREmptyDataSource;
import net.sf.jasperreports.engine.JasperCompileManager;
import net.sf.jasperreports.engine.JasperExportManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;
import net.sf.jasperreports.engine.util.JRLoader;


@Service
public class DeliveryChallanReportService {

    @Autowired
    private DeliveryChallanRepository challanRepo;
    @Autowired
    private UserCompanyRepository userCompanyRepository;
    
    
    
	 @Autowired
	 private PrintingPicRepository printingPicRepository;
    
    /** Convert entity list → DTO list Jasper expects. */
//    private static List<PoItemReportRow> toReportRows(List<DeliveryChallanItem> items) {
    	private static List<DcItemReportRow> toReportRows(List<DeliveryChallanItem> items) {

        AtomicInteger sn = new AtomicInteger(1);

        return items.stream().map(item -> {
            DcItemReportRow row = new DcItemReportRow();
            row.setField1(String.valueOf(sn.getAndIncrement()));     // serial
            row.setField2(item.getDescription());
            System.out.println(".......Serial Nos......"+item.getDescription());
            row.setField3(item.getPartNo());
            row.setField4(item.getSerialNo());
            System.out.println(".......Serial Nos......"+item.getSerialNo());
            row.setField5(item.getHsn());
            row.setField6(item.getType());
            row.setField7(""+item.getQtyToBeSupplied());
            row.setField8(""+item.getBox());
            
            // field10-15 left blank
            return row;
        }).collect(Collectors.toList());
    }
    
    public byte[] generateChallanReport(String challanId) throws Exception {

        // ✅ 1. Fetch delivery challan from DB
//    	commented on 2-9-2025
        DeliveryChallan challan = challanRepo.findById(challanId)
                .orElseThrow(() -> new RuntimeException("Challan not found"));
// this is not new it is above line need to find with repository
//        DeliveryChallan challan = new DeliveryChallan();
        

        // ✅ 2. Load JRXML from classpath (resources/reports/DeliveryChallan.jrxml)
//        InputStream templateStream = Thread.currentThread()
//                .getContextClassLoader()
//                .getResourceAsStream("reports/DeliveryChallan.jrxml");
//
//        if (templateStream == null) {
//            throw new RuntimeException("❌ JRXML template not found in classpath: reports/DeliveryChallan.jrxml");
//        }
        
        
        InputStream reportStream = getClass().getResourceAsStream("/reports/DeliveryChallan.jasper");
        if (reportStream == null) {
            throw new RuntimeException("Could not load /reports/DeliveryChallan.jasper");
        }

        // ✅ 3. Compile JRXML
//        JasperReport jasperReport = JasperCompileManager.compileReport(reportStream);

        JasperReport jasperReport = (JasperReport) JRLoader.loadObject(reportStream);
        
        // ✅ 4. Prepare parameters (header fields)
        Map<String, Object> params = new HashMap<>();
        params.put("parameter4", "Delivery Challan");
        
        params.put("parameter10", "Challan No: "+challan.getChallanNo());
//        params.put("parameter10", challan.getChallanDate().toString());
        
        DateTimeFormatter inputFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        DateTimeFormatter outputFormatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
        
        String formattedChallanDate = "";
        if (challan.getChallanDate() != null) {
            formattedChallanDate = challan.getChallanDate().format(outputFormatter);
        }
        params.put("parameter11", "Date: "+formattedChallanDate);
        String vehicleNo="";
        vehicleNo=challan.getVehicleNo();
        if(vehicleNo.equals(null)||vehicleNo=="")
        {
            params.put("parameter12", vehicleNo);        	
        }
        else {
            params.put("parameter12", "Vehicle No: "+challan.getVehicleNo());
		}

        params.put("parameter13", "P.O No:"+challan.getPoNumber().getPoNumber());
        
        
        String formattedPoDate = "";
        if (challan.getChallanDate() != null) {
            formattedPoDate = challan.getChallanDate().format(outputFormatter);
        }
       
//        params.put("parameter14", "Date: "+challan.getPoNumber().getPoDate());
        params.put("parameter14", "Date: "+formattedPoDate);
        
        params.put("parameter5", challan.getPoNumber().getCustomer().getCustomerName());
        params.put("parameter6", challan.getPoNumber().getCustomer().getCustomerAddress1());
        params.put("parameter7", challan.getPoNumber().getCustomer().getCustomerAddress2());
        params.put("parameter8", (challan.getPoNumber().getCustomer().getCustomerDistrict()+", "+ challan.getPoNumber().getCustomer().getCustomerState()+","+challan.getPoNumber().getCustomer().getCustomerPincode()));
        params.put("parameter9", challan.getPoNumber().getCustomer().getCustomerGstin());
        
        if(challan.getShipTo().equalsIgnoreCase("Same as Consignee Address"))
        {
        	
        	if(challan.getPoNumber().getCustomerOfficeId()==null)
        	{
        		
        		params.put("parameter15", challan.getPoNumber().getCustomer().getCustomerName());
              	 params.put("parameter16", (challan.getPoNumber().getCustomer().getCustomerAddress1()+", "+challan.getPoNumber().getCustomer().getCustomerAddress2()));
              	 params.put("parameter17", (challan.getPoNumber().getCustomer().getCustomerDistrict()+", "+challan.getPoNumber().getCustomer().getCustomerState()+","+challan.getPoNumber().getCustomer().getCustomerPincode()));
        	}
        	else {
        		params.put("parameter15", challan.getPoNumber().getCustomerOfficeId().getOfficeName());
           	 params.put("parameter16", (challan.getPoNumber().getCustomerOfficeId().getOfficeAddress1()+", "+challan.getPoNumber().getCustomerOfficeId().getOfficeAddress2()));
           	 params.put("parameter17", (challan.getPoNumber().getCustomerOfficeId().getOfficeDistrict()+", "+challan.getPoNumber().getCustomerOfficeId().getOfficeState()+","+challan.getPoNumber().getCustomerOfficeId().getOfficePincode()));	
			}
        	 
        	 
        }
//        else
//        {
//        	 params.put("parameter15", challan.getAddress1()+", "+challan.getAddress2());
//        	 params.put("parameter16", challan.getDistrict());
//        	 params.put("parameter17", challan.getState()+", "+challan.getPincode());
//        }
        
        params.put("parameter18", challan.getTotalQty());
        params.put("parameter19", challan.getTotalBox());
        
        String grandTotalInWords = NumberToWordsConverter.convertAmount(challan.getEnteredAmount());
        params.put("parameter20", grandTotalInWords);
        
        
        
        
        
//        
//        params.put("parameter13", challan.getCourierName());
////        params.put("parameter14", challan.getReceivedPo());
////        params.put("parameter7", challan.getIssuedPo());
//        params.put("parameter36", challan.getTotalQty());
//        params.put("parameter37", challan.getTotalBox());
//        params.put("parameter10", challan.getTotalMeter());
//        
//        
//        params.put("parameter7", "DELIVERY CHALLAN");

        
        Long picId = 1L;
        PrintingPic pic1 = printingPicRepository.findById(picId).orElse(null);

        if (pic1 != null && pic1.getPic() != null && pic1.getPic().length > 0) {
            byte[] logoBytes = pic1.getPic();
            System.out.println("Logo length: " + logoBytes.length); // sanity check

            // Pass as InputStream to Jasper
            params.put("logo", new ByteArrayInputStream(logoBytes));
        } else {
            System.out.println("⚠️ No logo found for picId=" + picId);
        }
        List<UserCompany> companies = userCompanyRepository.findAll();

	    for (UserCompany company : companies) {
	        String companyIdAsString = String.valueOf(company.getId());

	      
//	        String logoBase64 = null;
//	        if (company.getLogo() != null) {
//	            logoBase64 = Base64.getEncoder().encodeToString(company.getLogo());
//	        }
	    
//	  
        
        
        System.out.println(company.getCompanyName());
        System.out.println(company.getCorporateOfficeAdd1());
        System.out.println(company.getCorporateOfficeAdd2());
        
//        params.put("parameter1", company.getCompanyName());
        params.put("parameter21", company.getCompanyName());
        String gstIn="";
        String panNo="";
        String registeredOffice="";
        gstIn=company.getGstin();
        panNo=company.getPanNumber();
        
        System.out.println("PAN NOXXXXXXXXXXXXXXXXXXX"+panNo);
        registeredOffice=company.getRegisteredOfficeAdd1()+","+
        				 company.getRegisteredOfficeAdd2()+","+
        				 company.getRegisteredOfficeDistrict()+","+
        				 company.getRegisteredOfficeState()+","+
        				 company.getRegisteredOfficePincode();
        
        params.put("parameter38","GSTIN: "+gstIn);
        params.put("parameter39","PAN: "+panNo+"  ");
        params.put("parameter60","Registered Office: "+registeredOffice);
        
        
        
       
        
//        params.put("parameter57", "For "+company.getCompanyName());
//        params.put("parameter2", company.getCorporateOfficeAdd1());
//        params.put("parameter3", company.getCorporateOfficeAdd2());
//        params.put("parameter4", company.getCorporateOfficeDistrict()+"-"+company.getCorporateOfficePincode());
//        params.put("parameter5", company.getEmail());
//        params.put("parameter13", company.getGstin());
//        byte[] logoBytes = company.getLogo();           // BYTEA -> byte[]
//        if (logoBytes != null && logoBytes.length > 0) {
//        	params.put("logo", new ByteArrayInputStream(logoBytes));
//        }
	    }
	    
	    // ── 3. TABLE LINES (bean collection datasource) ─────────────────────
        List<DcItemReportRow> rows = toReportRows(challan.getItems());
        JRBeanCollectionDataSource dataSource = new JRBeanCollectionDataSource(rows);
        
        JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, params, dataSource);
        return JasperExportManager.exportReportToPdf(jasperPrint);
        
        // ✅ 5. JRBeanCollectionDataSource using actual field names from DeliveryChallanItem
//        JRBeanCollectionDataSource itemDataSource = new JRBeanCollectionDataSource(challan.getItems());

        // ✅ 6. Fill the report
//        JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, params, itemDataSource);

        // ✅ 7. (Optional) Debug print path
//        String debugPath = System.getProperty("java.io.tmpdir") + "/DeliveryChallan_RealFields_Debug.pdf";
//        JasperExportManager.exportReportToPdfFile(jasperPrint, debugPath);
//        System.out.println("✅ Debug PDF saved at: " + debugPath);

        // ✅ 8. Return the byte[]
//        return JasperExportManager.exportReportToPdf(jasperPrint);
    }
}

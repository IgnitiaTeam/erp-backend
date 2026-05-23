package com.super_admin_erp.controller;

import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.super_admin_erp.config.DataSourceConfig;
import com.super_admin_erp.config.DatabaseContextHolder;
import com.super_admin_erp.config.FilePathConstants;
import com.super_admin_erp.model.DeliveryChallan;
import com.super_admin_erp.service.DeliveryChallanReceiptService;

import jakarta.servlet.http.HttpServletRequest;


@RestController
@RequestMapping("/api/delivery-challan-receipt")
public class DelieryChallanReceiptController extends BaseController{

	 @Autowired
	    private DataSourceConfig dataSourceConfig;
	 
// @Autowired private DeliveryChallanService deliveryChallanService;
	 
	 
	 @Autowired
	 private DeliveryChallanReceiptService deliveryChallanReceiptService;

	 
	 @GetMapping("/get-all-delivery-challan-pos")
	    public List<String> getAllDeliveryChallanPos( HttpServletRequest request) {
	        setDatabaseContextFromHeader(request);
	        List<String> deliveryChallanPos=deliveryChallanReceiptService.getAllPosNos();
	        
	        return deliveryChallanPos;
	    }
	 @GetMapping("/get-all-delivery-challan-pos-notConfirmed")
	    public List<String> getAllDeliveryChallanPosNotConfirmed( HttpServletRequest request) {
	        setDatabaseContextFromHeader(request);
	        List<String> deliveryChallanPos=deliveryChallanReceiptService.getAllPosNosNotConfirmed();
	        
	        return deliveryChallanPos;
	    }
	 
	 @GetMapping("/get-all-delivery-challan-nos/{po}")
	    public List<String> getAllDeliveryChallanNos( @PathVariable String po, HttpServletRequest request) {
	        setDatabaseContextFromHeader(request);
	        dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
	        DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));
//        
	        List<String> deliveryChallanNos=deliveryChallanReceiptService.getDeliveryChallanNosByPo(po);
	        
	        return deliveryChallanNos;
	    }
	 
	 @GetMapping("/get-all-delivery-challan-details/{dcNo}")
	    public ResponseEntity<DeliveryChallan> getDeliveryChallanDetails( @PathVariable String dcNo, HttpServletRequest request) {
	        setDatabaseContextFromHeader(request);
	        dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
	        DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));
//     
	        Optional<DeliveryChallan> dc=deliveryChallanReceiptService.getDeliveryChallanDetails(dcNo);
	        
	        return dc.map(ResponseEntity::ok)
	                .orElseGet(() -> ResponseEntity.notFound().build());
	        
//	        return dc;
	    }
	 
	 @PutMapping("/update-delivery-type")
	 public ResponseEntity<String> updateDeliveryChallanDetails(
	         @RequestBody Map<String, Object> payload,
	         HttpServletRequest request
	 ) {
	     setDatabaseContextFromHeader(request);
	     dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
	     DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));

	     try {
	         deliveryChallanReceiptService.updateDeliveryTypeDetails(payload);
	         return ResponseEntity.ok("Delivery Challan updated successfully");
	     } catch (Exception e) {
	         e.printStackTrace();
	         return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error updating Delivery Challan");
	     }
	 }
	 
	 @PutMapping("/update-receiver-details")
	 public ResponseEntity<String> updateDeliveryChallanReceiversDetails(
	         @RequestBody Map<String, Object> payload,
	         HttpServletRequest request
	 ) {
	     setDatabaseContextFromHeader(request);
	     dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
	     DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));

	     try {
	         deliveryChallanReceiptService.updateDeliveryReceviersDetails(payload);
	         return ResponseEntity.ok("Delivery Challan Receiver's Details successfully");
	     } catch (Exception e) {
	         e.printStackTrace();
	         return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error updating Delivery Challan");
	     }
	 }
	 
	 @PostMapping("/upload/pod-file")
	    public ResponseEntity<String> uploadPoConsignee(@RequestParam("file") MultipartFile file,HttpServletRequest request) {
	    	setDatabaseContextFromHeader(request);
	    	dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
	        DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));
	        System.out.println("Current DB set to: " + request.getHeader("X-DB-Name"));
	    	System.out.println("coming in bid");
	    
	    	return saveFile(file, FilePathConstants.BID_DIR);
	    }
	 
	 private ResponseEntity<String> saveFile(MultipartFile file, String folderPath) {
	        try {
//	            String uploadDir = System.getProperty("user.dir") + File.separator + folderPath;
	            String uploadDir = folderPath;
	            File dir = new File(uploadDir);
	            if (!dir.exists()) dir.mkdirs();

	            String filePath = uploadDir + File.separator + file.getOriginalFilename();
	            file.transferTo(new File(filePath));

	            // Return relative path (to be stored in DB)
	            String relativePath = folderPath + file.getOriginalFilename();
	            return ResponseEntity.ok(relativePath);

	        } catch (IOException e) {
	            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Upload failed");
	        }
	    }

	 
//	 @GetMapping("/fetch-receivers-details-for-delivery-challan/{po}")
//	    public List<Map<String, Object>> getReceiversDetailsForDeliveryChallan(@PathVariable String po ,HttpServletRequest request) {
//	        setDatabaseContextFromHeader(request);
//	        dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
//	        DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));
//	        System.out.println("Current DB set to: " + request.getHeader("X-DB-Name"));
//
//	        return deliveryChallanReceiptService.getAllReceiversDetailsDeliveryChallan();
//	    }
	 
	 @GetMapping("/fetch-receivers-details-for-delivery-challan/{po}")
	 public List<Map<String, Object>> getReceiversDetailsForDeliveryChallan(
	         @PathVariable String po,
	         HttpServletRequest request
	 ) {
	     setDatabaseContextFromHeader(request);
	     dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
	     DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));
	     
	     return deliveryChallanReceiptService.getChallanNosAndDatesByPoNumber(po);
	 }
	 
	 @GetMapping("/fetch-receivers-details-for-delivery-challan-not-confirmed/{po}")
	 public List<Map<String, Object>> getReceiversDetailsForDeliveryChallanNotConfirmed(
	         @PathVariable String po,
	         HttpServletRequest request
	 ) {
	     setDatabaseContextFromHeader(request);
	     dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
	     DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));
	     
	     return deliveryChallanReceiptService.getChallanNosAndDatesByPoNumberNotConfirmed(po);
	 }
}

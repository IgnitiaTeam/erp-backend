//package com.super_admin_erp.controller;
//
//import com.super_admin_erp.config.DataSourceConfig;
//import com.super_admin_erp.config.DatabaseContextHolder;
//import com.super_admin_erp.dto.ItemLocationRequestDto;
//import com.super_admin_erp.dto.UpdateLocationDTO;
//import com.super_admin_erp.model.ItemLocation;
//import com.super_admin_erp.service.ItemLocationService;
//
//import jakarta.servlet.http.HttpServletRequest;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.List;
//
//@RestController
//@RequestMapping("/api/update-location")
//public class ItemLocationController extends BaseController{
//
//    @Autowired
//    private DataSourceConfig dataSourceConfig;
//
//    @Autowired
//    private ItemLocationService updateLocationService;
//
//    /**
//     * POST: Save delivery location updates
//     */
//    @PostMapping("/save")
//    public ResponseEntity<String> saveUpdatedLocation(@RequestBody ItemLocationRequestDto request,
//                                                      HttpServletRequest httpRequest) {
//        try {
////            setTenantDb(httpRequest);
//            setDatabaseContextFromHeader(httpRequest);
//            updateLocationService.saveUpdatedLocation(request);
//            return ResponseEntity.ok("Location update saved successfully.");
//        } catch (Exception e) {
//            e.printStackTrace();
//            return ResponseEntity.status(500).body("Error saving location: " + e.getMessage());
//        }
//    }
//    
//    
////    @PostMapping("/save")
////    public ResponseEntity<String> saveUpdatedLocation(@RequestBody UpdateLocationDTO request,
////                                                      HttpServletRequest httpRequest) {
////        try {
//////            setTenantDb(httpRequest);
////            setDatabaseContextFromHeader(httpRequest);
////            updateLocationService.saveUpdatedLocation(request);
////            return ResponseEntity.ok("Location update saved successfully.");
////        } catch (Exception e) {
////            e.printStackTrace();
////            return ResponseEntity.status(500).body("Error saving location: " + e.getMessage());
////        }
////    }
////
////    /**
////     * GET: Fetch previously saved items for given PO + Challan
////     */
////    @GetMapping("/saved-items")
////    public ResponseEntity<List<ItemLocation>> getSavedItems(@RequestParam("po") String po,
////                                                              @RequestParam("challan") String challan,
////                                                              HttpServletRequest request) {
////        try {
////            setTenantDb(request);
////            List<ItemLocation> savedItems = updateLocationService.getSavedItems(po, challan);
////            return ResponseEntity.ok(savedItems);
////        } catch (Exception e) {
////            e.printStackTrace();
////            return ResponseEntity.status(500).build();
////        }
////    }
////
////    /**
////     * NEW: Get distinct PO numbers
////     */
////    @GetMapping("/po-list")
////    public ResponseEntity<List<String>> getAllPoNumbers(HttpServletRequest request) {
////        try {
////            setTenantDb(request);
////            return ResponseEntity.ok(updateLocationService.getAllPoNumbers());
////        } catch (Exception e) {
////            return ResponseEntity.status(500).build();
////        }
////    }
////
////    /**
////     * NEW: Get distinct Challan numbers for a given PO
////     */
////    @GetMapping("/{poNumber}/challans")
////    public ResponseEntity<List<String>> getChallansForPo(@PathVariable String poNumber,
////                                                         HttpServletRequest request) {
////        try {
////            setTenantDb(request);
////            return ResponseEntity.ok(updateLocationService.getChallanNumbersForPo(poNumber));
////        } catch (Exception e) {
////            return ResponseEntity.status(500).build();
////        }
////    }
////
////    /**
////     * NEW: Get districts for given PO and Challan
////     */
////    @GetMapping("/{poNumber}/{challanNumber}/districts")
////    public ResponseEntity<List<String>> getDistricts(@PathVariable String poNumber,
////                                                     @PathVariable String challanNumber,
////                                                     HttpServletRequest request) {
////        try {
////            setTenantDb(request);
////            return ResponseEntity.ok(updateLocationService.getDistrictsForPoAndChallan(poNumber, challanNumber));
////        } catch (Exception e) {
////            return ResponseEntity.status(500).build();
////        }
////    }
////    
////    @GetMapping("/{poNumber}/{challanNumber}/{district}/items")
////    public ResponseEntity<List<ItemLocation>> getItemsForDistrict(
////            @PathVariable String poNumber,
////            @PathVariable String challanNumber,
////            @PathVariable String district,
////            HttpServletRequest request) {
////        try {
////            setTenantDb(request);
////            List<ItemLocation> items = updateLocationService.getItemsByPoChallanAndDistrict(poNumber, challanNumber, district);
////            return ResponseEntity.ok(items);
////        } catch (Exception e) {
////            e.printStackTrace();
////            return ResponseEntity.status(500).build();
////        }
////    }	
////
////    /**
////     * Helper method: Set the tenant DB based on header
////     */
////    private void setTenantDb(HttpServletRequest request) {
////        String dbName = request.getHeader("X-DB-Name");
////        if (dbName != null && !dbName.trim().isEmpty()) {
////            dataSourceConfig.registerNewDataSource(dbName);
////            DatabaseContextHolder.setCurrentDb(dbName);
////        } else {
////            throw new RuntimeException("Missing required header: X-DB-Name");
////        }
////    }
////    
//
//}




//============NIKHIL NEW CODE
package com.super_admin_erp.controller;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.super_admin_erp.dto.AvailableTaskDto;
import com.super_admin_erp.dto.EngineerTaskResponse;
import com.super_admin_erp.dto.ItemDetailsDto;
import com.super_admin_erp.dto.ItemLocationRequestDto;
import com.super_admin_erp.dto.ItemLocationResponseDto;
import com.super_admin_erp.dto.JobWorkCompletionDto;
import com.super_admin_erp.dto.OemWorkResponseDto;
import com.super_admin_erp.dto.OemWorkUpdateDto;
import com.super_admin_erp.dto.SerialStatusUpdate;
import com.super_admin_erp.model.IrUpload;
import com.super_admin_erp.model.IrUploadId;
import com.super_admin_erp.repository.IrUploadRepository;
import com.super_admin_erp.repository.OemWorkRepository;
import com.super_admin_erp.service.ItemLocationService;

import jakarta.servlet.http.HttpServletRequest;

@RestController
@RequestMapping("/api/update-location")
public class ItemLocationController extends BaseController {

    @Autowired
    private ItemLocationService itemLocationService;

    // ============================================================
    // 1️⃣ Fetch Available Tasks (Waiting for Allocation)
    // ============================================================
    @GetMapping("/tasks/available")
    public ResponseEntity<?> getAvailableTasks(HttpServletRequest httpRequest) {
        try {
            setDatabaseContextFromHeader(httpRequest);
            List<AvailableTaskDto> tasks = itemLocationService.getAvailableTasks(null);
            return ResponseEntity.ok(tasks);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body("❌ Input Error: " + e.getMessage());
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.internalServerError().body("❌ Error fetching available tasks: " + e.getMessage());
        } finally {
            clearDatabaseContext();
        }
    }

    // ============================================================
    // 2️⃣ Fetch Item Details by PO + Office
    // ============================================================
//    @PostMapping("/items")
//    public ResponseEntity<?> getItemsByPoAndOffice(
//            @RequestBody Map<String, String> requestBody,
//            HttpServletRequest httpRequest) {
//
//        try {
//            setDatabaseContextFromHeader(httpRequest);
//
//            String poNumber = requestBody.get("poNumber");
//            String customerOfficeId = requestBody.get("customerOfficeId");
//
//            if (poNumber == null || customerOfficeId == null) {
//                return ResponseEntity.badRequest()
//                        .body("❌ poNumber and customerOfficeId are required.");
//            }
//
//            List<ItemDetailsDto> items =
//                    itemLocationService.getItemsByPoAndOffice(poNumber, customerOfficeId);
//
//            if (items.isEmpty()) {
//                return ResponseEntity.status(404)
//                        .body("⚠️ No items found for the given PO and Customer Office.");
//            }
//
//            return ResponseEntity.ok(items);
//
//        } catch (Exception e) {
//            e.printStackTrace();
//            return ResponseEntity.internalServerError()
//                    .body("❌ Error fetching item details: " + e.getMessage());
//        } finally {
//            clearDatabaseContext();
//        }
//    }
//[[[[[[[[[[[[[commented on dec 31 for new job work code]]]]]]]]]]]]]
    
//    @PostMapping("/items")
//    public ResponseEntity<?> getItemsByPoAndOffice(
//            @RequestBody Map<String, String> requestBody,
//            HttpServletRequest httpRequest) {
//
//        try {
//            setDatabaseContextFromHeader(httpRequest);
//
//            String poNumber = requestBody.get("poNumber");
//            String customerOfficeId = requestBody.get("customerOfficeId");
//
//            if (poNumber == null || customerOfficeId == null) {
//                return ResponseEntity.badRequest()
//                        .body(Map.of(
//                                "status", "error",
//                                "message", "poNumber and customerOfficeId are required"
//                        ));
//            }
//
//            // 1️⃣ Load item details
//            List<ItemDetailsDto> items =
//                    itemLocationService.getItemsByPoAndOffice(poNumber, customerOfficeId);
//
//            if (items.isEmpty()) {
//                return ResponseEntity.status(404)
//                        .body(Map.of(
//                                "status", "warning",
//                                "message", "No items found for this PO & Office"
//                        ));
//            }
//
//            // 2️⃣ ALSO load job-work using same PO
//            Map<String, Object> summaryWithJobWork =
//                    itemLocationService.getStatusSummaryWithJobWork(poNumber, customerOfficeId);
//
//            List<?> jobWorkList = (List<?>) summaryWithJobWork.get("jobWork");
//
//            // 3️⃣ Return combined response
//            return ResponseEntity.ok(
//                    Map.of(
//                            "status", "success",
//                            "items", items,
//                            "jobWork", jobWorkList
//                    )
//            );
//
//        } catch (Exception e) {
//            e.printStackTrace();
//            return ResponseEntity.internalServerError()
//                    .body(Map.of(
//                            "status", "error",
//                            "message", "Error fetching item details: " + e.getMessage()
//                    ));
//
//        } finally {
//            clearDatabaseContext();
//        }
//    }
    
    @PostMapping("/items")
    public ResponseEntity<?> getItemsByPoAndOffice(
            @RequestBody Map<String, String> requestBody,
            HttpServletRequest httpRequest) {

        try {
            setDatabaseContextFromHeader(httpRequest);

            String poNumber = requestBody.get("poNumber");
            String customerOfficeId = requestBody.get("customerOfficeId");

            if (poNumber == null || customerOfficeId == null) {
                return ResponseEntity.badRequest().body(Map.of(
                        "status", "error",
                        "message", "poNumber and customerOfficeId are required"
                ));
            }

            // 1) Load items (may be empty if PO not in item_location)
            List<ItemDetailsDto> items =
                    itemLocationService.getItemsByPoAndOffice(poNumber, customerOfficeId);

            // 2) Always load job-work regardless of item_location presence
            Map<String, Object> summaryWithJobWork =
                    itemLocationService.getStatusSummaryWithJobWork(poNumber, customerOfficeId);

            List<?> jobWorkList = (List<?>) summaryWithJobWork.getOrDefault("jobWork", List.of());

            // 3) Return combined response ALWAYS (items can be empty)
            return ResponseEntity.ok(Map.of(
                    "status", "success",
                    "items", items,          // empty list allowed
                    "jobWork", jobWorkList   // always returned
            ));

        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.internalServerError().body(Map.of(
                    "status", "error",
                    "message", "Error fetching item details: " + e.getMessage()
            ));
        } finally {
            clearDatabaseContext();
        }
    }

    // ============================================================
    // 3️⃣ Assign Engineer to PO
    // ============================================================
   @PostMapping("/assign-engineer")
public ResponseEntity<?> assignEngineer(
        @RequestBody Map<String, Object> request,
        HttpServletRequest httpRequest) {

    try {
        // -------------------------------
        // Set DB context (multi-tenancy)
        // -------------------------------
        setDatabaseContextFromHeader(httpRequest);

        // -------------------------------
        // Required fields
        // -------------------------------
        String poNumber = (String) request.get("poNumber");
        String customerId = (String) request.get("customerId");
        String customerOfficeId = (String) request.get("customerOfficeId");
        String fromDateStr = (String) request.get("fromDate");
        String toDateStr = (String) request.get("toDate");
        boolean forceAssign = Boolean.parseBoolean(
                String.valueOf(request.getOrDefault("forceAssign", "false"))
        );

        // -------------------------------
        // Engineers (single / multiple)
        // -------------------------------
        List<String> engineerIds = new ArrayList<>();
        Object engineersObj = request.get("engineerIds");

        if (engineersObj instanceof List<?>) {
            for (Object obj : (List<?>) engineersObj) {
                engineerIds.add(String.valueOf(obj));
            }
        } else if (request.get("engineerId") != null) {
            engineerIds.add(String.valueOf(request.get("engineerId")));
        }

        // -------------------------------
        // Job work IDs (OPTIONAL)
        // -------------------------------
        List<String> jobWorkIds = new ArrayList<>();
        Object jobWorksObj = request.get("jobWorkIds");

        if (jobWorksObj instanceof List<?>) {
            for (Object obj : (List<?>) jobWorksObj) {
                jobWorkIds.add(String.valueOf(obj));
            }
        }
        // ✔️ If not present → empty list (allowed)

        // -------------------------------
        // Validation (NO jobWorkIds check)
        // -------------------------------
        if (poNumber == null || customerOfficeId == null
                || fromDateStr == null || toDateStr == null
                || engineerIds.isEmpty()) {

            return ResponseEntity.badRequest().body(Map.of(
                    "status", "error",
                    "message", "Missing required fields: poNumber, customerOfficeId, fromDate, toDate, engineerIds"
            ));
        }

        LocalDate fromDate = LocalDate.parse(fromDateStr);
        LocalDate toDate = LocalDate.parse(toDateStr);

        // -------------------------------
        // Service call
        // -------------------------------
        Map<String, Object> result =
                itemLocationService.saveEngineerAssignment(
                        poNumber,
                        customerId,
                        customerOfficeId,
                        engineerIds,
                        fromDate,
                        toDate,
                        forceAssign,
                        jobWorkIds   // 🔹 OPTIONAL
                );

        return ResponseEntity.ok(result);

    } catch (IllegalArgumentException e) {
        return ResponseEntity.badRequest().body(Map.of(
                "status", "error",
                "message", "Input Error: " + e.getMessage()
        ));

    } catch (Exception e) {
        e.printStackTrace();
        return ResponseEntity.internalServerError().body(Map.of(
                "status", "error",
                "message", "Error assigning engineer: " + e.getMessage()
        ));

    } finally {
        clearDatabaseContext();
    }
}




    // ============================================================
    // 4️⃣ Refer to OEM
    // ============================================================
    @PostMapping("/refer-oem")
    public ResponseEntity<?> saveOemWork(@RequestBody Map<String, Object> request,
                                         HttpServletRequest httpRequest) {
        try {
            setDatabaseContextFromHeader(httpRequest);

            String poNumber = (String) request.get("poNumber");
            String oemRefNumber = (String) request.get("referenceNo");
            String stockId = (String) request.get("stockId");
            String oemId = (String) request.get("oemId");
            LocalDate oemReferenceDate = LocalDate.parse((String) request.get("referenceDate"));
            LocalDate statusChangeDate = LocalDate.parse((String) request.get("statusDate"));

            @SuppressWarnings("unchecked")
            List<String> serialNumbers = (List<String>) request.get("serialNumbers");

            if (poNumber == null || oemRefNumber == null || serialNumbers == null || serialNumbers.isEmpty()) {
                return ResponseEntity.badRequest().body(Map.of(
                    "status", "error",
                    "message", "Missing required fields or serial numbers."
                ));
            }

            String result = itemLocationService.saveOemWork(
                    poNumber, oemRefNumber, oemReferenceDate, statusChangeDate, serialNumbers, stockId, oemId
            );

            return ResponseEntity.ok(Map.of(
                "status", "success",
                "message", result
            ));

        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(Map.of(
                "status", "error",
                "message", "Input Error: " + e.getMessage()
            ));
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.internalServerError().body(Map.of(
                "status", "error",
                "message", "Error saving OEM work: " + e.getMessage()
            ));
        } finally {
            clearDatabaseContext();
        }
    }

    // ============================================================
    // 5️⃣ Fetch Installation Not Done Tasks
    // ============================================================
    @GetMapping("/tasks/installation-not-done")
    public ResponseEntity<?> getInstallationNotDoneTasks(HttpServletRequest httpRequest) {
        try {
            setDatabaseContextFromHeader(httpRequest);
            List<AvailableTaskDto> tasks = itemLocationService.getInstallationNotCompleteTasks();
            return ResponseEntity.ok(tasks);
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.internalServerError().body(Map.of(
                "status", "error",
                "message", "Error fetching installation not done tasks: " + e.getMessage()
            ));
        } finally {
            clearDatabaseContext();
        }
    }

// ============================================================
// 🆕 Fixed — Installation Not Done Status Summary
// (No conflict with full item details API)
// ============================================================
//    @PostMapping("/items/summary")
//    public ResponseEntity<?> getInstallationNotDoneSummary(
//            @RequestBody Map<String, String> request,
//            HttpServletRequest httpRequest) {
//
//        try {
//            // Switch tenant DB
//            setDatabaseContextFromHeader(httpRequest);
//
//            String poNumber = request.get("poNumber");
//            String officeId = request.get("officeId");
//
//            if (poNumber == null || officeId == null) {
//                return ResponseEntity.badRequest().body(
//                    Map.of("status", "error", "message", "poNumber and officeId are required")
//                );
//            }
//
//            // Fetch summary
//            List<ItemStatusSummary> summaryList =
//                    itemLocationService.getStatusSummary(poNumber, officeId);
//
//            return ResponseEntity.ok(summaryList);
//
//        } catch (Exception e) {
//            e.printStackTrace();
//            return ResponseEntity.internalServerError().body(
//                    Map.of(
//                            "status", "error",
//                            "message", "Error fetching installation item summary: " + e.getMessage()
//                    )
//            );
//        } finally {
//            clearDatabaseContext();
//        }
//    }
//[[[[[[[[[[[[[[[[commented on dec31 for new job work code]]]]]]]]]]]]]]]]

    @PostMapping("/items/summary")
    public ResponseEntity<?> getInstallationNotDoneSummary(
            @RequestBody Map<String, String> request,
            HttpServletRequest httpRequest) {

        try {
            // Switch tenant DB
            setDatabaseContextFromHeader(httpRequest);

            String poNumber = request.get("poNumber");
            String officeId = request.get("officeId");

            if (poNumber == null || officeId == null) {
                return ResponseEntity.badRequest().body(
                    Map.of("status", "error", "message", "poNumber and officeId are required")
                );
            }

            // ⬅️ Correct service call (match signature)
            Map<String, Object> response =
                    itemLocationService.getStatusSummaryWithJobWork(poNumber, officeId);

            return ResponseEntity.ok(response);

        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.internalServerError().body(
                    Map.of("status", "error",
                            "message", "Error fetching installation summary / job work: " + e.getMessage())
            );
        } finally {
            clearDatabaseContext();
        }
    }

   
    // ============================================================
    // 6️⃣ Update Serial Status (DOA, HELP, DONE, etc.)
    // ============================================================
    @PostMapping("/update-serial-status")
    public ResponseEntity<?> updateSerialStatus(
            @RequestBody Map<String, Object> payload,
            HttpServletRequest httpRequest) {

        try {
            setDatabaseContextFromHeader(httpRequest);

            String poNumber = (String) payload.get("poNumber");
            List<SerialStatusUpdate> serialUpdates =
                    (List<SerialStatusUpdate>) payload.get("serialUpdates");

            if (poNumber == null || serialUpdates == null) {
                return ResponseEntity.badRequest().body(Map.of(
                        "status", "error",
                        "message", "Missing poNumber or serialUpdates."
                ));
            }

            itemLocationService.updateSerialStatuses(poNumber, serialUpdates);

            return ResponseEntity.ok(Map.of(
                    "status", "success",
                    "message", "Serial statuses updated successfully."
            ));

        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.internalServerError().body(Map.of(
                    "status", "error",
                    "message", "Error updating serial statuses: " + e.getMessage()
            ));
        } finally {
            clearDatabaseContext();
        }
    }

    
    
 // ============================================================
 // 🆕 7️⃣ Fetch TO-DO Tasks for Engineer Dashboard
 // ============================================================
 @GetMapping("/tasks/engineer/{engineerId}")
 public ResponseEntity<?> getEngineerTasks(@PathVariable String engineerId,
                                           HttpServletRequest httpRequest) {
     try {
         setDatabaseContextFromHeader(httpRequest);

         // 1️⃣ Fetch grouped tasks from assignment table
         var taskSummaryList = itemLocationService.getEngineerTaskSummary(engineerId);

         // 2️⃣ Convert to final response DTO
         List<EngineerTaskResponse> response = taskSummaryList.stream().map(summary -> {
             var dto = new EngineerTaskResponse();
             dto.setPoNumber(summary.getPoNumber());
             dto.setCustomerId(summary.getCustomerId());
             dto.setCustomerOfficeId(summary.getOfficeAddressId());
             dto.setAssignDate(summary.getAssignDate().toString());

             // Customer details
             var customer = itemLocationService.getCustomerById(summary.getCustomerId());
             dto.setCustomerName(customer.getCustomerName());

             // Office details
             var office = itemLocationService.getCustomerOfficeById(summary.getOfficeAddressId());
             dto.setAddressLine1(office.getOfficeAddress1());
             dto.setAddressLine2(office.getOfficeAddress2());
             dto.setDistrict(office.getOfficeDistrict());
             dto.setState(office.getOfficeState());
             dto.setPinCode(String.valueOf(office.getOfficePincode()));

             // Count valid serials (NOT OEM)
             long qty = itemLocationService.countValidSerials(
                     summary.getPoNumber(),
                     summary.getOfficeAddressId()
             );
             dto.setTotalItems(qty);

             return dto;
         }).toList();

         return ResponseEntity.ok(response);

     } catch (IllegalArgumentException e) {
         return ResponseEntity.badRequest().body(Map.of(
                 "status", "error",
                 "message", "Input Error: " + e.getMessage()
         ));
     } catch (Exception e) {
         e.printStackTrace();
         return ResponseEntity.internalServerError().body(Map.of(
                 "status", "error",
                 "message", "Error fetching engineer tasks: " + e.getMessage()
         ));
     } finally {
         clearDatabaseContext();
     }
 }
 
//============================================================
//🔥 NEW: Fetch ALL Task Details (Items + Serials)
//============================================================
 @PostMapping("/task/details")
 public ResponseEntity<?> getTaskDetails(
         @RequestBody Map<String, String> payload,
         HttpServletRequest httpRequest) {

     try {
         setDatabaseContextFromHeader(httpRequest);

         String poNumber = payload.get("poNumber");
         String officeId = payload.get("officeId");
         String engineerId = payload.get("engineerId");

         if (poNumber == null || poNumber.isBlank()
                 || officeId == null || officeId.isBlank()
                 || engineerId == null || engineerId.isBlank()) {

             return ResponseEntity.badRequest().body(Map.of(
                     "status", "error",
                     "message", "poNumber, officeId and engineerId are required"
             ));
         }

         // ✅ SINGLE service call (products + serials + job works)
         Map<String, Object> response =
                 itemLocationService.getTaskItemAndSerialData(
                         poNumber,
                         officeId,
                         engineerId
                 );

         return ResponseEntity.ok(response);

     } catch (IllegalArgumentException e) {
         return ResponseEntity.badRequest().body(Map.of(
                 "status", "error",
                 "message", e.getMessage()
         ));
     } catch (Exception e) {
         e.printStackTrace();
         return ResponseEntity.internalServerError().body(Map.of(
                 "status", "error",
                 "message", "Error fetching task details: " + e.getMessage()
         ));
     } finally {
         clearDatabaseContext();
     }
 }


//============================================================
//🆕 Save Installation Status + Installation Log Creation
//============================================================
@PostMapping("/installation/save-status/{engineerId}")
public ResponseEntity<?> saveInstallationStatus(
        @PathVariable String engineerId,
        @RequestBody List<SerialStatusUpdate> updates,
        HttpServletRequest httpRequest) {

    try {
        setDatabaseContextFromHeader(httpRequest);

        itemLocationService.updateInstallationStatus(engineerId, updates);

        return ResponseEntity.ok(Map.of(
                "status", "success",
                "message", "Installation status updated successfully."
        ));

    } catch (IllegalArgumentException e) {
        return ResponseEntity.badRequest().body(Map.of(
                "status", "error",
                "message", e.getMessage()
        ));
    } catch (Exception e) {
        e.printStackTrace();
        return ResponseEntity.internalServerError().body(Map.of(
                "status", "error",
                "message", "Error updating installation status: " + e.getMessage()
        ));
    } finally {
        clearDatabaseContext();
    }
}

@Autowired
private OemWorkRepository oemWorkRepository;

@GetMapping("/oem/referred")
public List<OemWorkResponseDto> getReferredOemWorks(HttpServletRequest request) {
    setDatabaseContextFromHeader(request);
    return itemLocationService.getGroupedOemWorksByStatus("REFERRED_TO_OEM");
}

@GetMapping("/oem/done")
public List<OemWorkResponseDto> getDoneOemWorks(HttpServletRequest request) {
    setDatabaseContextFromHeader(request);
    return itemLocationService.getGroupedOemWorksByStatus("DONE");
}

@PutMapping(
        value = "/oem",
        consumes = { MediaType.MULTIPART_FORM_DATA_VALUE }
)
public ResponseEntity<?> updateOemWork(
        @RequestPart("data") String dataJson,     // Receive JSON string
        @RequestPart(value = "pdf", required = false) MultipartFile pdf,
        HttpServletRequest request
) {
    try {
        setDatabaseContextFromHeader(request);

        // Convert JSON string → DTO
        ObjectMapper mapper = new ObjectMapper();
        mapper.findAndRegisterModules(); // Ensures LocalDate parsing works

        OemWorkUpdateDto dto = mapper.readValue(dataJson, OemWorkUpdateDto.class);

        Map<String, Object> response = itemLocationService.updateOemWork(dto, pdf);
        return ResponseEntity.ok(response);

    } catch (Exception e) {
        e.printStackTrace();
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(Map.of("status", "error", "message", "Failed to process OEM work: " + e.getMessage()));
    } finally {
        clearDatabaseContext();
    }
}


//🆕 Fetch Installation DONE Tasks
	@GetMapping("/tasks/installation-done-er")
	public ResponseEntity<?> getInstallationDoneTasks(HttpServletRequest request) {
	try {
	    setDatabaseContextFromHeader(request);
	    return ResponseEntity.ok(itemLocationService.getInstallationCompleteTasks());
	
	} catch (Exception e) {
	    e.printStackTrace();
	    return ResponseEntity.internalServerError().body(Map.of(
	            "status", "error",
	            "message", "Error fetching completed installation tasks: " + e.getMessage()
	    ));
	} finally {
	    clearDatabaseContext();
	}
 }

	
	@Autowired
	private IrUploadRepository irUploadRepository;
	
	@PostMapping("/ir-upload")
	public ResponseEntity<?> uploadIrReport(
	        HttpServletRequest request,
	        @RequestParam("irPdf") MultipartFile irPdf) {
	    try {
	        setDatabaseContextFromHeader(request);

	        String poNumber = request.getParameter("poNumber");
	        String customerId = request.getParameter("customerId");
	        String officeId = request.getParameter("customerOfficeId");
	        String signBy = request.getParameter("signedBy");
	        String designation = request.getParameter("designation");
	        LocalDate signDate = LocalDate.parse(request.getParameter("signDate"));

	        // Build PK
	        IrUploadId id = new IrUploadId(poNumber, customerId, officeId, signDate);

	        // Directory for saving PDFs
	        String basePath = "/home/agray/Desktop/tempUploads/ir/";
	        File folder = new File(basePath);
	        if (!folder.exists()) folder.mkdirs();

	        // ⭐ KEEP ORIGINAL FILE NAME, SAFELY
	        String originalName = Paths
	                .get(irPdf.getOriginalFilename())
	                .getFileName()
	                .toString(); // prevents path traversal

	        // ⭐ PREPARE FULL PATH
	        Path fullPath = Paths.get(basePath, originalName);

	        // Save the file
	        Files.copy(irPdf.getInputStream(), fullPath, StandardCopyOption.REPLACE_EXISTING);

	        // ⭐ Escape backslashes for DB
	        String safePath = fullPath.toString().replace("\\", "\\\\");

	        // Save DB record
	        IrUpload entity = new IrUpload();
	        entity.setId(id);
	        entity.setIrSignedBy(signBy);
	        entity.setDesignation(designation);
	        entity.setInstallationPdfPath(safePath);

	        irUploadRepository.save(entity);

	        return ResponseEntity.ok(Map.of(
	                "status", "success",
	                "message", "IR uploaded successfully"
	        ));

	    } catch (Exception e) {
	        e.printStackTrace();
	        return ResponseEntity.internalServerError().body(Map.of(
	                "status", "error",
	                "message", "Upload failed: " + e.getMessage()
	        ));
	    } finally {
	        clearDatabaseContext();
	    }
	}



	@GetMapping("/ir/pending")
	public ResponseEntity<?> getPendingIr(HttpServletRequest request) {
	    try {
	        setDatabaseContextFromHeader(request);
	        return ResponseEntity.ok(itemLocationService.getPendingCustomerApprovals());
	    } finally {
	        clearDatabaseContext();
	    }
	}

	@PutMapping("/ir/approve")
	public ResponseEntity<?> approveIr(
	        HttpServletRequest request,
	        @RequestParam String poNumber,
	        @RequestParam String customerId,
	        @RequestParam String officeId,
	        @RequestParam String signDate
	) {
	    try {
	        setDatabaseContextFromHeader(request);
	        itemLocationService.approveIr(poNumber, customerId, officeId, LocalDate.parse(signDate));
	        return ResponseEntity.ok(Map.of("status", "success", "message", "IR Approved"));
	    } finally {
	        clearDatabaseContext();
	    }
	}

	@PutMapping("/ir/reject")
	public ResponseEntity<?> rejectIr(
	        HttpServletRequest request,
	        @RequestParam String poNumber,
	        @RequestParam String customerId,
	        @RequestParam String officeId,
	        @RequestParam String signDate
	) {
	    try {
	        setDatabaseContextFromHeader(request);
	        itemLocationService.rejectIr(poNumber, customerId, officeId, LocalDate.parse(signDate));
	        return ResponseEntity.ok(Map.of("status", "success", "message", "IR Rejected"));
	    } finally {
	        clearDatabaseContext();
	    }
	}

	@GetMapping("/ir/pdf")
	public ResponseEntity<?> downloadPdf(
	        @RequestParam String poNumber,
	        @RequestParam String customerId,
	        @RequestParam String officeId,
	        @RequestParam String signDate
	) {
	    try {
	        // ❌ REMOVE setDatabaseContextFromHeader(request);
	        // Directly proceed

	        File file = itemLocationService.getIrPdf(poNumber, customerId, officeId, LocalDate.parse(signDate));

	        return ResponseEntity.ok()
	                .header("Content-Disposition", "attachment; filename=" + file.getName())
	                .contentType(MediaType.APPLICATION_PDF)
	                .body(Files.readAllBytes(file.toPath()));

	    } catch (Exception e) {
	        return ResponseEntity.internalServerError().body(Map.of("error", e.getMessage()));
	    }
	}

	// ============================================================
	// 🆕 1️⃣ Fetch Installation COMPLETED Tasks
	// ============================================================
	@GetMapping("/tasks/installation-completed")
	public ResponseEntity<?> getInstallationCompletedTasks(HttpServletRequest request) {
	    try {
	        setDatabaseContextFromHeader(request);
	        return ResponseEntity.ok(itemLocationService.getInstallationCompletedTasks());
	    } catch (Exception e) {
	        e.printStackTrace();
	        return ResponseEntity.internalServerError().body(Map.of(
	                "status", "error",
	                "message", "Error fetching installation completed tasks: " + e.getMessage()
	        ));
	    } finally {
	        clearDatabaseContext();
	    }
	}

	// ============================================================
	// 🆕 2️⃣ Fetch Serial Breakdown for Installation COMPLETED
	// ============================================================
	@GetMapping("/installation-completed/details")
	public ResponseEntity<?> getInstallationCompletedDetails(
	        @RequestParam String poNumber,
	        @RequestParam String customerId,
	        @RequestParam String officeId,
	        @RequestParam(required = false) String acceptedDate,   // ← make optional
	        HttpServletRequest request
	) {
	    try {
	        setDatabaseContextFromHeader(request);

	        LocalDate date = null;
	        if (acceptedDate != null && !acceptedDate.isBlank()) {
	            date = LocalDate.parse(acceptedDate);
	        }

	        List<Map<String, Object>> response =
	                itemLocationService.getCompletedSerialDetails(
	                        poNumber,
	                        officeId,
	                        customerId,
	                        date                  // <- pass null safely
	                );

	        return ResponseEntity.ok(response);

	    } catch (Exception e) {
	        e.printStackTrace();
	        return ResponseEntity.internalServerError().body(Map.of(
	                "status", "error",
	                "message", "Error fetching completed task details: " + e.getMessage()
	        ));
	    } finally {
	        clearDatabaseContext();
	    }
	}


	// ============================================================
	// 🆕 3️⃣ Download OEM PDF for Completed Serial
	// ============================================================
	@GetMapping("/oem/pdf")
	public ResponseEntity<?> downloadOemPdf(
	        @RequestParam String poNumber,
	        @RequestParam String serialNumber,
	        HttpServletRequest request
	) {
	    try {
	        setDatabaseContextFromHeader(request);

	        String pdfPath = itemLocationService.getOemPdfForSerial(poNumber, serialNumber);

	        if (pdfPath == null) {
	            return ResponseEntity.status(HttpStatus.NOT_FOUND)
	                    .body(Map.of("error", "OEM PDF not found for this serial"));
	        }

	        File file = new File(pdfPath);
	        if (!file.exists()) {
	            return ResponseEntity.status(HttpStatus.NOT_FOUND)
	                    .body(Map.of("error", "File missing on server"));
	        }

	        return ResponseEntity.ok()
	                .header("Content-Disposition", "attachment; filename=" + file.getName())
	                .contentType(MediaType.APPLICATION_PDF)
	                .body(Files.readAllBytes(file.toPath()));

	    } catch (Exception e) {
	        e.printStackTrace();
	        return ResponseEntity.internalServerError().body(Map.of(
	                "status", "error",
	                "message", "Error fetching OEM PDF: " + e.getMessage()
	        ));
	    } finally {
	        clearDatabaseContext();
	    }
	}

	@GetMapping("/file")
	public ResponseEntity<?> downloadFile(@RequestParam String path) {
	    try {
	        File file = new File(path);
	        if (!file.exists()) {
	            return ResponseEntity.status(HttpStatus.NOT_FOUND)
	                    .body(Map.of("error", "File not found"));
	        }

	        return ResponseEntity.ok()
	                .header("Content-Disposition", "attachment; filename=" + file.getName())
	                .contentType(MediaType.APPLICATION_PDF)
	                .body(Files.readAllBytes(file.toPath()));

	    } catch (Exception e) {
	        return ResponseEntity.internalServerError()
	                .body(Map.of("error", "Error reading file: " + e.getMessage()));
	    }
	}

//	 @Autowired
//    private ItemLocationRepository itemLocationRepository;

	 @GetMapping("/districts")
	    public ResponseEntity<?> getDistrictsForPo(
	            @RequestParam("poNumber") String poNumber,
	            HttpServletRequest request) {

	        try {
	            setDatabaseContextFromHeader(request);

	            List<String> districts = itemLocationService.getDistrictsByPo(poNumber);

	            return ResponseEntity.ok(districts);

	        } catch (Exception e) {
	            e.printStackTrace();
	            return ResponseEntity.internalServerError()
	                    .body("❌ Error fetching districts: " + e.getMessage());
	        } finally {
	            clearDatabaseContext();
	        }
	   }

	 @GetMapping("/items")
	    public ResponseEntity<?> getItemsByPoAndDistrict(
	            @RequestParam("poNumber") String poNumber,
	            @RequestParam("district") String district,
	            HttpServletRequest request) {

	        try {
	            // Multitenant DB switch
	            setDatabaseContextFromHeader(request);

	            // Service call to build DTO list
	            List<ItemLocationResponseDto> items =
	                    itemLocationService.getItemsByPoAndDistrict(poNumber, district);

	            return ResponseEntity.ok(items);

	        } catch (Exception e) {
	            e.printStackTrace();
	            return ResponseEntity.internalServerError()
	                    .body("❌ Error fetching items: " + e.getMessage());
	        } finally {
	            clearDatabaseContext();
	        }
	    }
	 
	 @PostMapping("/save")
	 public ResponseEntity<?> saveUpdatedLocations(
	         @RequestBody ItemLocationRequestDto request,
	         HttpServletRequest httpRequest) {
	     try {
	         // Set DB based on X-DB-Name header
	         setDatabaseContextFromHeader(httpRequest);

	         itemLocationService.updateItemLocations(request);

	         return ResponseEntity.ok("Item locations updated successfully.");

	     } catch (Exception e) {
	         e.printStackTrace();
	         return ResponseEntity.status(500)
	                 .body("Error updating item location: " + e.getMessage());
	     } finally {
	         clearDatabaseContext();
	     }
	 }
	 
	 @PostMapping("/job-work/completion")
	 public ResponseEntity<?> saveJobWorkCompletion(
	         @RequestBody List<JobWorkCompletionDto> payload,
	         HttpServletRequest httpRequest) {

	     try {
	         setDatabaseContextFromHeader(httpRequest);

	         if (payload == null || payload.isEmpty()) {
	             return ResponseEntity.badRequest().body(Map.of(
	                     "status", "error",
	                     "message", "Payload cannot be empty"
	             ));
	         }

	         // 🔹 Delegate to existing ItemLocationService
	         itemLocationService.saveJobWorkCompletionDates(payload);

	         return ResponseEntity.ok(Map.of(
	                 "status", "success",
	                 "message", "Job work completion dates saved successfully"
	         ));

	     } catch (IllegalArgumentException e) {
	         return ResponseEntity.badRequest().body(Map.of(
	                 "status", "error",
	                 "message", e.getMessage()
	         ));
	     } catch (Exception e) {
	         e.printStackTrace();
	         return ResponseEntity.internalServerError().body(Map.of(
	                 "status", "error",
	                 "message", "Failed to save job work completion dates"
	         ));
	     } finally {
	         clearDatabaseContext();
	     }
	 }

	 @PostMapping("/job-work/expenditure")
	 public ResponseEntity<?> saveJobWorkExpenditure(
	         @RequestParam("jobWorkId") String jobWorkId,
	         @RequestParam("poNumber") String poNumber,
	         @RequestParam("agencyBillNo") String agencyBillNo,
	         @RequestParam("billDate") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate billDate,
	         @RequestParam("amount") Double amount,
	         @RequestParam(value = "billFile", required = false) MultipartFile billFile,
	         HttpServletRequest request
	 ) {
	     try {
	         // 🔹 Set DB context (multi-tenant)
	         setDatabaseContextFromHeader(request);

	         // -----------------------------
	         // 1️⃣ Handle file upload (if present)
	         // -----------------------------
	         String billFilePath = null;

	         if (billFile != null && !billFile.isEmpty()) {
	             String fileName = System.currentTimeMillis() + "_" + billFile.getOriginalFilename();

	             // ⚠ Adjust base path as per your project standard
	             Path uploadDir = Paths.get("uploads/job-work-expenditure");
	             Files.createDirectories(uploadDir);

	             Path filePath = uploadDir.resolve(fileName);
	             Files.copy(billFile.getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING);

	             billFilePath = filePath.toString();
	         }

	         // -----------------------------
	         // 2️⃣ Call service
	         // -----------------------------
	         itemLocationService.saveJobWorkExpenditure(
	                 jobWorkId,
	                 poNumber,
	                 agencyBillNo,
	                 billDate,
	                 amount,
	                 billFilePath
	         );

	         // -----------------------------
	         // 3️⃣ Success response
	         // -----------------------------
	         return ResponseEntity.ok(Map.of(
	                 "status", "success",
	                 "message", "Job work expenditure saved successfully"
	         ));

	     } catch (IllegalArgumentException e) {
	         return ResponseEntity.badRequest().body(Map.of(
	                 "status", "error",
	                 "message", e.getMessage()
	         ));
	     } catch (Exception e) {
	         e.printStackTrace();
	         return ResponseEntity.internalServerError().body(Map.of(
	                 "status", "error",
	                 "message", "Failed to save job work expenditure"
	         ));
	     } finally {
	         clearDatabaseContext();
	     }
	 }


}
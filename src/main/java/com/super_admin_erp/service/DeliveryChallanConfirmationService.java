package com.super_admin_erp.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.super_admin_erp.dto.CustomerDropdownDto;
import com.super_admin_erp.dto.DeliveryChallanDTO;
import com.super_admin_erp.model.DeliveryChallan;
import com.super_admin_erp.repository.DeliveryChallanConfirmationRepository;

@Service
public class DeliveryChallanConfirmationService {

    private final DeliveryChallanConfirmationRepository repository;

    public DeliveryChallanConfirmationService(DeliveryChallanConfirmationRepository repository) {
        this.repository = repository;
    }

    // ✅ Fetch distinct customers who have challans
    public List<CustomerDropdownDto> getDistinctCustomers() {

        List<CustomerDropdownDto> customers =
                repository.findCustomersWithPendingChallanReceiving();

        System.out.println("Fetched distinct customers: " + customers.size());

        return customers;
    }

    // ✅ Fetch challans by customerId
//    public List<DeliveryChallan> getChallansByCustomer(String customerId) {
//        if (customerId == null || customerId.isEmpty()) {
//            System.out.println("Customer ID is null or empty!");
//            return List.of();
//        }
//
//        List<DeliveryChallan> challans = repository.findChallansByCustomer(customerId);
//        System.out.println("Fetched " + challans.size() + " challans for customerId: " + customerId);
//        challans.forEach(dc -> System.out.println("ChallanNo: " + dc.getChallanNo()));
//        return challans;
//    }
    
//    public List<DeliveryChallanDTO> getChallansByCustomer(String customerId) {
//        if (customerId == null || customerId.isEmpty()) {
//            System.out.println("Customer ID is null or empty!");
//            return List.of();
//        }
//
//        // Fetch entities
//        List<DeliveryChallan> challans = repository.findChallansByCustomer(customerId);
//        System.out.println("Fetched " + challans.size() + " challans for customerId: " + customerId);
//
//        // Convert to DTOs
//        List<DeliveryChallanDTO> challanDTOs = challans.stream().map(challan -> {
//            DeliveryChallanDTO dto = new DeliveryChallanDTO();
//            dto.setChallanNo(challan.getChallanNo());
//            dto.setChallanDate(challan.getChallanDate());
//            dto.setDeliveryType(challan.getDeliveryType());
//            dto.setShipTo(challan.getShipTo());
//            dto.setCourierName(challan.getCourierName());
//            dto.setCourierPodNo(challan.getCourierPodNo());
//            dto.setVehicleNo(challan.getVehicleNo());
////            dto.setAddress1(challan.getAddress1());
////            dto.setAddress2(challan.getAddress2());
////            dto.setState(challan.getState());
////            dto.setDistrict(challan.getDistrict());
////            dto.setPincode(challan.getPincode());
//            dto.setPrintBox(challan.getPrintBox());
//            dto.setTotalQty(challan.getTotalQty());
//            dto.setTotalAmount(challan.getTotalAmount());
//            dto.setTotalMeter(challan.getTotalMeter());
//            dto.setTotalBox(challan.getTotalBox());
//            dto.setEnteredAmount(challan.getEnteredAmount());
//            dto.setFinancialYear(challan.getFyId());
//            dto.setSelectedYearId(challan.getFyId() != null ? challan.getFyId().getFyId() : null);
//            dto.setVendorId(challan.getVendor() != null ? challan.getVendor().getVendorId() : null);
//            dto.setPoNumber(challan.getPoNumber() != null ? challan.getPoNumber().getPoNumber() : null);
//            dto.setCustomerName(challan.getPoNumber() != null && challan.getPoNumber().getCustomer() != null
//                    ? challan.getPoNumber().getCustomer().getCustomerName()
//                    : null);
//
//            // Map items
//            if (challan.getItems() != null && !challan.getItems().isEmpty()) {
//                List<DeliveryChallanItemDTO> itemDTOs = challan.getItems().stream().map(item -> {
//                    DeliveryChallanItemDTO itemDTO = new DeliveryChallanItemDTO();
//                    itemDTO.setBox(item.getBox());
//                    itemDTO.setDescription(item.getDescription());
//                    itemDTO.setHsn(item.getHsn());
//                    itemDTO.setPartNo(item.getPartNo());
//                    itemDTO.setQtyOrdered(item.getQtyOrdered());
//                    itemDTO.setQtySupplied(item.getQtySupplied());
//                    itemDTO.setQtyToBeSupplied(item.getQtyToBeSupplied());
//                    itemDTO.setType(item.getType());
//                    itemDTO.setSerialNo(item.getSerialNo());
//                    itemDTO.setItemIdGpo(item.getItemIdGpo() != null ? item.getItemIdGpo().getItemId() : null);
//                    return itemDTO;
//                }).toList();
//                dto.setItems(itemDTOs);
//            }
//
//            return dto;
//        }).toList();
//
//        return challanDTOs;
//    }
    
    
    public List<DeliveryChallanDTO> getChallansByCustomer(String customerId) {

        if (customerId == null || customerId.isEmpty()) {
            System.out.println("Customer ID is null or empty!");
            return List.of();
        }

        List<DeliveryChallan> challans = repository.findChallansByCustomer(customerId);
        System.out.println("Fetched " + challans.size() + " challans for customerId: " + customerId);

        return challans.stream().map(challan -> {

            DeliveryChallanDTO dto = new DeliveryChallanDTO();

            // -----------------------------
            // BASIC FIELDS
            // -----------------------------
            dto.setChallanNo(challan.getChallanNo());
            dto.setChallanDate(challan.getChallanDate());
            dto.setDeliveryType(challan.getDeliveryType());
            dto.setShipTo(challan.getShipTo());
            dto.setCourierName(challan.getCourierName());
            dto.setCourierPodNo(challan.getCourierPodNo());
            dto.setVehicleNo(challan.getVehicleNo());

//            dto.setAddress1(challan.getAddress1());
//            dto.setAddress2(challan.getAddress2());
//            dto.setState(challan.getState());
//            dto.setDistrict(challan.getDistrict());
//            dto.setPincode(challan.getPincode());
            dto.setPrintBox(challan.getPrintBox());

            dto.setTotalQty(challan.getTotalQty());
            dto.setTotalAmount(challan.getTotalAmount());
            dto.setTotalMeter(challan.getTotalMeter());
            dto.setTotalBox(challan.getTotalBox());
            dto.setEnteredAmount(challan.getEnteredAmount());

            // FY
            dto.setFinancialYear(challan.getFyId());
            dto.setSelectedYearId(challan.getFyId() != null ? challan.getFyId().getFyId() : null);

            // Vendor
            dto.setVendorId(
                    challan.getVendor() != null ? challan.getVendor().getVendorId() : null
            );

            // PO
            dto.setPoNumber(
                    challan.getPoNumber() != null ? challan.getPoNumber().getPoNumber() : null
            );
            dto.setCustomerName(
                    challan.getPoNumber() != null && challan.getPoNumber().getCustomer() != null
                            ? challan.getPoNumber().getCustomer().getCustomerName()
                            : null
            );

            // ⭐ NEW — CUSTOMER OFFICE
            dto.setCustomerOfficeId(
                    challan.getCustomerOffice() != null ? challan.getCustomerOffice().getCustomerOfficeId() : null
            );

            // -----------------------------
            // ITEMS
            // -----------------------------
            if (challan.getItems() != null && !challan.getItems().isEmpty()) {

                List<DeliveryChallanDTO.ItemDTO> itemDTOs =
                        challan.getItems().stream().map(item -> {

                            DeliveryChallanDTO.ItemDTO i = new DeliveryChallanDTO.ItemDTO();

                            i.setItemId(item.getItemId());
                            i.setDescription(item.getDescription());
                            i.setHsn(item.getHsn());

                            i.setQtyOrdered(item.getQtyOrdered());
                            i.setQtySupplied(item.getQtySupplied());
                            i.setQtyToBeSupplied(item.getQtyToBeSupplied());
                            i.setType(item.getType());

                            i.setBox(item.getBox());
                            i.setPartNo(item.getPartNo());
                            i.setSerialNo(item.getSerialNo());

                            // GPO
                            if (item.getItemIdGpo() != null) {
                                i.setItemIdGpo(item.getItemIdGpo().getItemId());
                            }

                            // ⭐ STOCK → map composite key
                            if (item.getStock() != null && item.getStock().getStockId() != null) {
                                i.setStockId(item.getStock().getStockId().getStockId());
                                i.setStockPoNumber(item.getStock().getStockId().getPoNumber());
                            }

                            return i;
                        }).toList();

                dto.setItems(itemDTOs);
            }

            return dto;

        }).toList();
    }
    
    public DeliveryChallan saveChallan(DeliveryChallan challan) {
        return repository.save(challan);
    }


    // DTO for customer dropdown
    public static class CustomerDTO {
        private String id;
        private String name;

        public CustomerDTO(String id, String name) {
            this.id = id;
            this.name = name;
        }

        public String getId() { return id; }
        public void setId(String id) { this.id = id; }

        public String getName() { return name; }
        public void setName(String name) { this.name = name; }

        @Override
        public String toString() {
            return "CustomerDTO{id='" + id + "', name='" + name + "'}";
        }
    }
}




package com.super_admin_erp.dto;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.List;

@Data
public class UpdateLocationDTO {

    @NotEmpty(message = "Received PO is required")
    private String receivedPo;

    @NotEmpty(message = "Challan number is required")
    private String challanNo;

    @NotEmpty(message = "At least one selected item must be provided")
    private List<SelectedItem> selectedItems;

    @NotNull(message = "Delivery address is required")
    private AddressDTO deliveryAddress;

    @NotNull(message = "Installation address is required")
    private AddressDTO installationAddress;

    @Data
    public static class SelectedItem {

        @NotEmpty(message = "Serial number is required")
        private String serialno;

        @NotEmpty(message = "Description is required")
        private String description;
    }

    @Data
    public static class AddressDTO {

        @NotEmpty(message = "Line 1 is required")
        private String line1;

        private String line2;
        private String line3;
        private String line4;

        @NotEmpty(message = "State is required")
        private String state;

        @NotEmpty(message = "District is required")
        private String district;

        @NotEmpty(message = "PIN is required")
        private String pin;
    }
    
}

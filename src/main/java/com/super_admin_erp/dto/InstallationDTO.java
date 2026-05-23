package com.super_admin_erp.dto;

import lombok.Data;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

@Data
public class InstallationDTO {
    private String po;
    private String challan;
    private String district;
    private String dispatchText;
    private InstallationAddressDTO installationAddress;
    private List<ItemDTO> items;

    @Data
    public static class InstallationAddressDTO {
        private String line1;
        private String line2;
        private String line3;
        private String line4;
        private String state;
        private String district;
        private String pin;
    }

    @Data
    public static class ItemDTO {
        private String description;
        private String serialNumber;
        private String partNumber;
        private String status;
        
        @JsonProperty("isLocked") // ✅ this forces exact name in JSON
        private boolean isLocked; // ✅ Used to disable edits on done items
    }
}


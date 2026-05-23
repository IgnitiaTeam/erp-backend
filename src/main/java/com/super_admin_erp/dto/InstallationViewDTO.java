package com.super_admin_erp.dto;

import lombok.Data;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

@Data
public class InstallationViewDTO {

    private String eta;
    private InstallationAddress installationAddress;
    private List<ItemRow> items;

    @Data
    public static class InstallationAddress {
        private String line1;
        private String line2;
        private String line3;
        private String state;
        private String district;
        private String pin;
        // ✅ Removed line4 since it's not used or stored
    }

    @Data
    public static class ItemRow {
        private String description;
        private String serialNumber;
        private String partNumber;    // ✅ Add part number
        private String status;        // ✅ Add status
        
        @JsonProperty("isLocked") // ✅ Required when sending back to frontend
        private Boolean isLocked;     // ✅ Lock field for UI (readonly if done)
    }
}

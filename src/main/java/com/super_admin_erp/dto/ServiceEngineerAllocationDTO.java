package com.super_admin_erp.dto;

import lombok.Data;
import java.util.List;

@Data
public class ServiceEngineerAllocationDTO {

    private String dispatchText;
    private String po;
    private String challan;
    private String district;

    private EngineerDetails engineer;

    private List<ItemData> items;

    private InstallationAddress installationAddress;

    @Data
    public static class EngineerDetails {
        private String name;
//        private String mobile;
        private String eta;
    }

    @Data
    public static class ItemData {
        private String description;
        private String serialNumber;
//        private String partNumber;  // ✅ This field is required!
    }

    @Data
    public static class InstallationAddress {
        private String line1;
        private String line2;
        private String line3;
        private String line4;
        private String state;
        private String district;
        private String pin;
    }
}

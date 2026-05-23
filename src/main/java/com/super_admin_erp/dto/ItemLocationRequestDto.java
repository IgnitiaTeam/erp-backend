package com.super_admin_erp.dto;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ItemLocationRequestDto {

    private String purchaseOrderId; // PK part 1

    private List<ItemLocationItemsDto> items;

    @Data
    public static class ItemLocationItemsDto {

        private String stockId;        // PK part 2
        private String serialNo;       // PK part 3 (after swap)

        private String customerOfficeId;  // ALWAYS present, updated by UI

        // Only display fields - frontend only
        private String description;
    }
}

package com.super_admin_erp.dto;

import java.util.List;

import com.super_admin_erp.dto.InspectionRequestDto.InspectionItemDTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UpdatedGeneratedPoItemDto {
	private String partNo;
    private String description;
    private int qty;
    private double unitPrice;
    private double totalPrice;
//    private String verified;
//    private String remarks;
    private List<UpdatedItem> items;
    
    @Data
    public static class UpdatedItem {

        private String description;
        private Integer qty;
        private boolean verified;
        private String remarks;
    }
    
}

package com.super_admin_erp.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ItemStatusSummary {

    private String itemDescription;
    private Integer doneCount;
    private Integer notDoneCount;
    private Integer helpCount;
    private Integer totalCount;
}

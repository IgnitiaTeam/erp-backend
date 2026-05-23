package com.super_admin_erp.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor

public class UserDashboardMenuResponseDTO {
    private Long id;
    private String menuItemName;
    private String path;
    private String parentId;
    private String priority;
    
    public UserDashboardMenuResponseDTO(Long id, String menuItemName, String path, String parentId, String priority) {
        this.id = id;
        this.menuItemName = menuItemName;
        this.path = path;
        this.parentId = parentId;
        this.priority = priority;
    }
}
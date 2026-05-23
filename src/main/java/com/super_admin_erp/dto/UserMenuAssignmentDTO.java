package com.super_admin_erp.dto;

import java.util.List;

public class UserMenuAssignmentDTO {

	private String userName;
    private List<String> menuNames;

    public String getUserName() { return userName; }
    public void setUserName(String userName) { this.userName = userName; }

    public List<String> getMenuNames() { return menuNames; }
    public void setMenuNames(List<String> menuNames) { this.menuNames = menuNames; }
}

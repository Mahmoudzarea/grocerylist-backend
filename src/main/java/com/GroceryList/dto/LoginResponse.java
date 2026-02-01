package com.GroceryList.dto;

import java.util.List;

public class LoginResponse {
    private String username;
    private List<String> roles;

    public LoginResponse(String username, List<String> roles) {
        this.username = username;
        this.roles = roles;
    }

    public String getUsername() { return username; }
    public List<String> getRoles() { return roles; }
}

package com.vasundhara.finance.finance_tracker.dto;


public class LoginRequest {
    private String username;
    private String password;

    // Getters and Setters
    public void setUsername(String username){
        this.username=username;
    }
    public void setPassword(String password){
        this.password=password;
    }
    public String getUsername(){
        return this.username;
    }
    public String getPassword(){
        return this.password;
    }
}

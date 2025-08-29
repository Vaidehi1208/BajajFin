package com.bajajfin.webhook.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * DTO for webhook registration request.
 */
public class WebhookRegistrationRequest {
    
    @JsonProperty("name")
    private String name = "John Doe";
    
    @JsonProperty("regNo")
    private String regNo = "REG12347";
    
    @JsonProperty("email")
    private String email = "john@example.com";
    
    public WebhookRegistrationRequest() {}
    
    public WebhookRegistrationRequest(String name, String regNo, String email) {
        this.name = name;
        this.regNo = regNo;
        this.email = email;
    }
    
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public String getRegNo() {
        return regNo;
    }
    
    public void setRegNo(String regNo) {
        this.regNo = regNo;
    }
    
    public String getEmail() {
        return email;
    }
    
    public void setEmail(String email) {
        this.email = email;
    }
    
    @Override
    public String toString() {
        return "WebhookRegistrationRequest{" +
                "name='" + name + '\'' +
                ", regNo='" + regNo + '\'' +
                ", email='" + email + '\'' +
                '}';
    }
} 
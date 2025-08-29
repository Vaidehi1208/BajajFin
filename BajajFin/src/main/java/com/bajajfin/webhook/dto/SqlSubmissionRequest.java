package com.bajajfin.webhook.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * DTO for SQL submission request.
 */
public class SqlSubmissionRequest {
    
    @JsonProperty("finalQuery")
    private String finalQuery;
    
    public SqlSubmissionRequest() {}
    
    public SqlSubmissionRequest(String finalQuery) {
        this.finalQuery = finalQuery;
    }
    
    public String getFinalQuery() {
        return finalQuery;
    }
    
    public void setFinalQuery(String finalQuery) {
        this.finalQuery = finalQuery;
    }
    
    @Override
    public String toString() {
        return "SqlSubmissionRequest{" +
                "finalQuery='" + finalQuery + '\'' +
                '}';
    }
} 
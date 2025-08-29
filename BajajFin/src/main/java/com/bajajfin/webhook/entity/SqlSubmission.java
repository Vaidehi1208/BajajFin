package com.bajajfin.webhook.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

/**
 * Entity class for storing SQL submission information.
 */
@Entity
@Table(name = "sql_submissions")
public class SqlSubmission {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "registration_number", nullable = false)
    private String registrationNumber;
    
    @Column(name = "sql_query", nullable = false, columnDefinition = "TEXT")
    private String sqlQuery;
    
    @Column(name = "question_description", columnDefinition = "TEXT")
    private String questionDescription;
    
    @Column(name = "solution_explanation", columnDefinition = "TEXT")
    private String solutionExplanation;
    
    @Column(name = "status")
    private String status;
    
    @Column(name = "submitted_at")
    private LocalDateTime submittedAt;
    
    @Column(name = "created_at")
    private LocalDateTime createdAt;
    
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
    
    public SqlSubmission() {}
    
    public SqlSubmission(String registrationNumber, String sqlQuery, 
                        String questionDescription, String solutionExplanation, String status) {
        this.registrationNumber = registrationNumber;
        this.sqlQuery = sqlQuery;
        this.questionDescription = questionDescription;
        this.solutionExplanation = solutionExplanation;
        this.status = status;
        this.submittedAt = LocalDateTime.now();
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }
    
    @PreUpdate
    public void preUpdate() {
        this.updatedAt = LocalDateTime.now();
    }
    
    // Getters and Setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public String getRegistrationNumber() {
        return registrationNumber;
    }
    
    public void setRegistrationNumber(String registrationNumber) {
        this.registrationNumber = registrationNumber;
    }
    
    public String getSqlQuery() {
        return sqlQuery;
    }
    
    public void setSqlQuery(String sqlQuery) {
        this.sqlQuery = sqlQuery;
    }
    
    public String getQuestionDescription() {
        return questionDescription;
    }
    
    public void setQuestionDescription(String questionDescription) {
        this.questionDescription = questionDescription;
    }
    
    public String getSolutionExplanation() {
        return solutionExplanation;
    }
    
    public void setSolutionExplanation(String solutionExplanation) {
        this.solutionExplanation = solutionExplanation;
    }
    
    public String getStatus() {
        return status;
    }
    
    public void setStatus(String status) {
        this.status = status;
    }
    
    public LocalDateTime getSubmittedAt() {
        return submittedAt;
    }
    
    public void setSubmittedAt(LocalDateTime submittedAt) {
        this.submittedAt = submittedAt;
    }
    
    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
    
    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
    
    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }
    
    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }
    
    @Override
    public String toString() {
        return "SqlSubmission{" +
                "id=" + id +
                ", registrationNumber='" + registrationNumber + '\'' +
                ", sqlQuery='" + sqlQuery + '\'' +
                ", questionDescription='" + questionDescription + '\'' +
                ", solutionExplanation='" + solutionExplanation + '\'' +
                ", status='" + status + '\'' +
                ", submittedAt=" + submittedAt +
                ", createdAt=" + createdAt +
                ", updatedAt=" + updatedAt +
                '}';
    }
} 
package com.bajajfin.webhook.service;

import com.bajajfin.webhook.dto.WebhookRegistrationRequest;
import com.bajajfin.webhook.dto.WebhookRegistrationResponse;
import com.bajajfin.webhook.dto.SqlSubmissionRequest;
import com.bajajfin.webhook.entity.WebhookRegistration;
import com.bajajfin.webhook.entity.SqlSubmission;
import com.bajajfin.webhook.repository.WebhookRegistrationRepository;
import com.bajajfin.webhook.repository.SqlSubmissionRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.client.RestClientException;

import java.util.UUID;

/**
 * Service class for handling webhook operations.
 */
@Service
public class WebhookService {
    
    private static final Logger logger = LoggerFactory.getLogger(WebhookService.class);
    
    private final RestTemplate restTemplate;
    private final WebhookRegistrationRepository webhookRegistrationRepository;
    private final SqlSubmissionRepository sqlSubmissionRepository;
    private final SqlQuestionService sqlQuestionService;
    
    // Updated API endpoints for the webhook challenge
    private static final String REGISTER_URL = "https://bfhldevapigw.healthrx.co.in/hiring/generateWebhook/JAVA";
    private static final String SUBMIT_URL = "https://bfhldevapigw.healthrx.co.in/hiring/testWebhook/JAVA";
    
    public WebhookService(RestTemplate restTemplate,
                         WebhookRegistrationRepository webhookRegistrationRepository,
                         SqlSubmissionRepository sqlSubmissionRepository,
                         SqlQuestionService sqlQuestionService) {
        this.restTemplate = restTemplate;
        this.webhookRegistrationRepository = webhookRegistrationRepository;
        this.sqlSubmissionRepository = sqlSubmissionRepository;
        this.sqlQuestionService = sqlQuestionService;
    }
    
    /**
     * Register webhook and get credentials.
     */
    public WebhookRegistrationResponse registerWebhook() {
        try {
            logger.info("Registering webhook with BFHL API...");
            
            // Create registration request with default values
            WebhookRegistrationRequest request = new WebhookRegistrationRequest();
            
            // Send POST request to registration endpoint
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            
            HttpEntity<WebhookRegistrationRequest> entity = new HttpEntity<>(request, headers);
            
            ResponseEntity<WebhookRegistrationResponse> response = restTemplate.exchange(
                REGISTER_URL,
                HttpMethod.POST,
                entity,
                WebhookRegistrationResponse.class
            );
            
            if (response.getStatusCode() == HttpStatus.OK && response.getBody() != null) {
                WebhookRegistrationResponse registrationResponse = response.getBody();
                
                // Save webhook registration to database
                WebhookRegistration webhookRegistration = new WebhookRegistration(
                    "REG12347", // Use the registration number from the request
                    registrationResponse.getWebhook(),
                    registrationResponse.getAccessToken(),
                    "REGISTERED"
                );
                
                webhookRegistrationRepository.save(webhookRegistration);
                
                logger.info("Webhook registered successfully: {}", registrationResponse);
                return registrationResponse;
            } else {
                logger.error("Failed to register webhook. Status: {}", response.getStatusCode());
                throw new RuntimeException("Failed to register webhook");
            }
            
        } catch (RestClientException e) {
            logger.error("Error during webhook registration", e);
            throw new RuntimeException("Error during webhook registration", e);
        }
    }
    
    /**
     * Submit SQL solution to webhook.
     */
    public boolean submitSqlSolution(String webhookUrl, String accessToken) {
        try {
            logger.info("Submitting SQL solution to webhook...");
            
            // Get the SQL solution for Question 2
            String sqlQuery = sqlQuestionService.getSQLSolution();
            
            // Prepare submission request
            SqlSubmissionRequest submissionRequest = new SqlSubmissionRequest(sqlQuery);
            
            // Send submission to webhook
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            
            // Try different authorization header formats
            if (accessToken != null && !accessToken.trim().isEmpty()) {
                // Remove any "Bearer " prefix if it exists
                String cleanToken = accessToken.startsWith("Bearer ") ? accessToken.substring(7) : accessToken;
                
                // Try multiple authorization header formats
                // Format 1: Standard Bearer token
                headers.setBearerAuth(cleanToken);
                logger.info("Set Authorization header with Bearer token");
                
                // Format 2: Manual Authorization header
                headers.set("Authorization", "Bearer " + cleanToken);
                logger.info("Also set Authorization header manually: Bearer {}", cleanToken.substring(0, Math.min(20, cleanToken.length())) + "...");
                
                // Format 3: Try without Bearer prefix (some APIs expect just the token)
                headers.set("Authorization", cleanToken);
                logger.info("Also set Authorization header without Bearer: {}", cleanToken.substring(0, Math.min(20, cleanToken.length())) + "...");
                
                // Format 4: Try with different header name (some APIs use X-Auth-Token)
                headers.set("X-Auth-Token", cleanToken);
                logger.info("Also set X-Auth-Token header: {}", cleanToken.substring(0, Math.min(20, cleanToken.length())) + "...");
                
            } else {
                logger.error("Access token is null or empty!");
                return false;
            }
            
            HttpEntity<SqlSubmissionRequest> entity = new HttpEntity<>(submissionRequest, headers);
            
            ResponseEntity<String> response = restTemplate.exchange(
                SUBMIT_URL,
                HttpMethod.POST,
                entity,
                String.class
            );
            
            if (response.getStatusCode() == HttpStatus.OK) {
                // Save SQL submission to database
                SqlSubmission sqlSubmission = new SqlSubmission(
                    "REG12347",
                    sqlQuery,
                    sqlQuestionService.getQuestionDescription(),
                    sqlQuestionService.getSolutionExplanation(),
                    "SUBMITTED"
                );
                sqlSubmissionRepository.save(sqlSubmission);
                
                logger.info("SQL solution submitted successfully!");
                return true;
            } else {
                logger.error("Failed to submit SQL solution. Status: {}", response.getStatusCode());
                return false;
            }
            
        } catch (Exception e) {
            logger.error("Error during SQL solution submission", e);
            return false;
        }
    }
    
    /**
     * Submit solution using webhook URL and access token from registration response.
     */
    public boolean submitSolution(String webhookUrl, String accessToken, String sqlQuery) {
        try {
            logger.info("Submitting SQL solution to webhook URL: {}", webhookUrl);
            
            // Prepare submission request
            SqlSubmissionRequest submissionRequest = new SqlSubmissionRequest(sqlQuery);
            
            // Send submission to webhook
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            headers.setBearerAuth(accessToken);
            
            HttpEntity<SqlSubmissionRequest> entity = new HttpEntity<>(submissionRequest, headers);
            
            ResponseEntity<String> response = restTemplate.exchange(
                SUBMIT_URL,
                HttpMethod.POST,
                entity,
                String.class
            );
            
            if (response.getStatusCode() == HttpStatus.OK) {
                // Save SQL submission to database
                SqlSubmission sqlSubmission = new SqlSubmission(
                    "REG12347",
                    sqlQuery,
                    sqlQuestionService.getQuestionDescription(),
                    sqlQuestionService.getSolutionExplanation(),
                    "SUBMITTED"
                );
                sqlSubmissionRepository.save(sqlSubmission);
                
                logger.info("SQL solution submitted successfully!");
                return true;
            } else {
                logger.error("Failed to submit SQL solution. Status: {}", response.getStatusCode());
                return false;
            }
            
        } catch (Exception e) {
            logger.error("Error during SQL solution submission", e);
            return false;
        }
    }
} 
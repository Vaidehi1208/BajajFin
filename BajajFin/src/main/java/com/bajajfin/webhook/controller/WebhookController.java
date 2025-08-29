package com.bajajfin.webhook.controller;

import com.bajajfin.webhook.dto.WebhookRegistrationResponse;
import com.bajajfin.webhook.entity.WebhookRegistration;
import com.bajajfin.webhook.entity.SqlSubmission;
import com.bajajfin.webhook.service.WebhookService;
import com.bajajfin.webhook.service.SqlQuestionService;
import com.bajajfin.webhook.repository.WebhookRegistrationRepository;
import com.bajajfin.webhook.repository.SqlSubmissionRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

/**
 * REST controller for webhook operations.
 */
@RestController
@RequestMapping("/webhook")
public class WebhookController {
    
    private final WebhookService webhookService;
    private final SqlQuestionService sqlQuestionService;
    private final WebhookRegistrationRepository webhookRegistrationRepository;
    private final SqlSubmissionRepository sqlSubmissionRepository;
    
    public WebhookController(WebhookService webhookService,
                           SqlQuestionService sqlQuestionService,
                           WebhookRegistrationRepository webhookRegistrationRepository,
                           SqlSubmissionRepository sqlSubmissionRepository) {
        this.webhookService = webhookService;
        this.sqlQuestionService = sqlQuestionService;
        this.webhookRegistrationRepository = webhookRegistrationRepository;
        this.sqlSubmissionRepository = sqlSubmissionRepository;
    }
    
    /**
     * Manually trigger webhook registration.
     */
    @PostMapping("/register")
    public ResponseEntity<WebhookRegistrationResponse> registerWebhook() {
        try {
            WebhookRegistrationResponse response = webhookService.registerWebhook();
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.internalServerError().build();
        }
    }
    
    /**
     * Manually submit SQL solution.
     */
    @PostMapping("/submit")
    public ResponseEntity<String> submitSqlSolution() {
        try {
            String sqlQuery = sqlQuestionService.getSQLSolution();
            // For manual submission, we'll use a dummy webhook URL and token
            // In practice, you'd need to have a valid registration first
            boolean success = webhookService.submitSolution(
                "https://example.com/webhook", 
                "dummy-token", 
                sqlQuery
            );
            if (success) {
                return ResponseEntity.ok("SQL solution submitted successfully");
            } else {
                return ResponseEntity.badRequest().body("Failed to submit SQL solution");
            }
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body("Error: " + e.getMessage());
        }
    }
    
    /**
     * Get all webhook registrations.
     */
    @GetMapping("/registrations")
    public ResponseEntity<List<WebhookRegistration>> getAllRegistrations() {
        List<WebhookRegistration> registrations = webhookRegistrationRepository.findAll();
        return ResponseEntity.ok(registrations);
    }
    
    /**
     * Get webhook registration by registration number.
     */
    @GetMapping("/registrations/{registrationNumber}")
    public ResponseEntity<WebhookRegistration> getRegistration(@PathVariable String registrationNumber) {
        Optional<WebhookRegistration> registration = webhookRegistrationRepository
            .findByRegistrationNumber(registrationNumber);
        
        return registration.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
    
    /**
     * Get all SQL submissions.
     */
    @GetMapping("/submissions")
    public ResponseEntity<List<SqlSubmission>> getAllSubmissions() {
        List<SqlSubmission> submissions = sqlSubmissionRepository.findAll();
        return ResponseEntity.ok(submissions);
    }
    
    /**
     * Get SQL submission by registration number.
     */
    @GetMapping("/submissions/{registrationNumber}")
    public ResponseEntity<SqlSubmission> getSubmission(@PathVariable String registrationNumber) {
        Optional<SqlSubmission> submission = sqlSubmissionRepository
            .findByRegistrationNumber(registrationNumber);
        
        return submission.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
    
    /**
     * Get the SQL solution for Question 2.
     */
    @GetMapping("/solution")
    public ResponseEntity<String> getSqlSolution() {
        String sqlQuery = sqlQuestionService.getSQLSolution();
        return ResponseEntity.ok(sqlQuery);
    }
    
    /**
     * Get question description.
     */
    @GetMapping("/question")
    public ResponseEntity<String> getQuestionDescription() {
        String description = sqlQuestionService.getQuestionDescription();
        return ResponseEntity.ok(description);
    }
    
    /**
     * Health check endpoint.
     */
    @GetMapping("/health")
    public ResponseEntity<String> health() {
        return ResponseEntity.ok("Webhook SQL System is running!");
    }
} 
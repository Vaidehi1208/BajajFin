package com.bajajfin.webhook.runner;

import com.bajajfin.webhook.dto.WebhookRegistrationResponse;
import com.bajajfin.webhook.service.WebhookService;
import com.bajajfin.webhook.service.SqlQuestionService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

/**
 * CommandLineRunner that executes webhook registration and SQL submission on startup.
 */
@Component
public class WebhookStartupRunner implements CommandLineRunner {
    
    private static final Logger logger = LoggerFactory.getLogger(WebhookStartupRunner.class);
    
    private final WebhookService webhookService;
    private final SqlQuestionService sqlQuestionService;
    
    public WebhookStartupRunner(WebhookService webhookService, SqlQuestionService sqlQuestionService) {
        this.webhookService = webhookService;
        this.sqlQuestionService = sqlQuestionService;
    }
    
    @Override
    public void run(String... args) throws Exception {
        logger.info("Starting webhook challenge execution...");
        
        try {
            // Step 1: Register webhook and get credentials
            logger.info("Step 1: Registering webhook with BFHL API...");
            WebhookRegistrationResponse registrationResponse = webhookService.registerWebhook();
            
            if (registrationResponse != null && registrationResponse.getWebhook() != null) {
                logger.info("Webhook registration successful!");
                logger.info("Webhook URL: {}", registrationResponse.getWebhook());
                logger.info("Access Token: {}", registrationResponse.getAccessToken() != null ? "***" : "null");
                
                // Step 2: Submit SQL solution directly
                logger.info("Step 2: Submitting SQL solution for Question 2...");
                String sqlQuery = sqlQuestionService.getSQLSolution();
                
                boolean submissionSuccess = webhookService.submitSolution(
                    registrationResponse.getWebhook(), 
                    registrationResponse.getAccessToken(), 
                    sqlQuery
                );
                
                if (submissionSuccess) {
                    logger.info("SQL solution submitted successfully!");
                    logger.info("Question 2 solution submitted: {}", sqlQuery);
                    logger.info("Process completed successfully!");
                } else {
                    logger.error("Failed to submit SQL solution!");
                }
            } else {
                logger.error("Webhook registration failed! Response is null or missing webhook URL.");
            }
            
        } catch (Exception e) {
            logger.error("Error during startup process", e);
            // Don't throw exception to prevent application from failing to start
        }
        
        logger.info("Startup process completed.");
    }
} 
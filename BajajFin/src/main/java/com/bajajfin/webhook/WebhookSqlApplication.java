package com.bajajfin.webhook;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Main Spring Boot application class for the Webhook SQL System.
 * This application handles webhook registration and SQL query submission.
 */
@SpringBootApplication
public class WebhookSqlApplication {

    public static void main(String[] args) {
        SpringApplication.run(WebhookSqlApplication.class, args);
    }
} 
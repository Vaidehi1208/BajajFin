package com.bajajfin.webhook.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.client.SimpleClientHttpRequestFactory;
import org.springframework.web.client.RestTemplate;

import java.time.Duration;

/**
 * Configuration class for RestTemplate.
 */
@Configuration
public class RestTemplateConfig {
    
    @Value("${webhook.registration.timeout:30000}")
    private int registrationTimeout;
    
    @Value("${webhook.submission.timeout:30000}")
    private int submissionTimeout;
    
    @Bean
    public RestTemplate restTemplate() {
        SimpleClientHttpRequestFactory factory = new SimpleClientHttpRequestFactory();
        factory.setConnectTimeout(registrationTimeout);
        factory.setReadTimeout(submissionTimeout);
        
        return new RestTemplate(factory);
    }
} 
package com.resume;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Main Spring Boot Application
 * This starts the embedded Tomcat server and exposes REST APIs
 */
@SpringBootApplication
public class ResumeApplication {
    
    public static void main(String[] args) {
        SpringApplication.run(ResumeApplication.class, args);
        System.out.println("\n" + "=".repeat(60));
        System.out.println("🚀 Resume Shortlisting API is running!");
        System.out.println("📍 API Base URL: http://localhost:8080/api");
        System.out.println("📄 Test endpoint: http://localhost:8080/api/health");
        System.out.println("=".repeat(60) + "\n");
    }
}

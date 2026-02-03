package com.resume.controller;

import com.resume.dto.ResumeRequest;
import com.resume.dto.ScoreResponse;
import com.resume.service.ScoringService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

/**
 * REST Controller for Resume Shortlisting API
 * Exposes endpoints for frontend to interact with
 */
@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "http://localhost:5173")
public class ResumeController {
    
    @Autowired
    private ScoringService scoringService;
    
    /**
     * Health check endpoint
     */
    @GetMapping("/health")
    public ResponseEntity<Map<String, String>> health() {
        Map<String, String> response = new HashMap<>();
        response.put("status", "UP");
        response.put("service", "Resume Shortlisting API");
        response.put("version", "1.0.0");
        return ResponseEntity.ok(response);
    }
    
    /**
     * Evaluate resume endpoint
     * POST /api/resume/evaluate
     */
    @PostMapping("/resume/evaluate")
    public ResponseEntity<?> evaluateResume(@RequestBody ResumeRequest request) {
        try {
            // Validate request
            if (request.getResumeText() == null || request.getResumeText().trim().isEmpty()) {
                return ResponseEntity.badRequest()
                    .body(createErrorResponse("Resume text is required"));
            }
            
            // Evaluate resume
            ScoreResponse response = scoringService.evaluateResume(request.getResumeText());
            
            return ResponseEntity.ok(response);
            
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(createErrorResponse("Error evaluating resume: " + e.getMessage()));
        }
    }
    
    /**
     * Create error response
     */
    private Map<String, String> createErrorResponse(String message) {
        Map<String, String> error = new HashMap<>();
        error.put("error", message);
        return error;
    }
}

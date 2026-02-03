package com.resume.service;

import com.resume.dto.ScoreResponse;
import engine.ScoringEngine;
import model.Candidate;
import model.ScoreReport;
import parser.ResumeParser;
import rules.*;

import org.springframework.stereotype.Service;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Service layer for resume scoring
 * Wraps the existing scoring engine and provides business logic
 */
@Service
public class ScoringService {
    
    private final ScoringEngine engine;
    
    public ScoringService() {
        this.engine = configureScoringEngine();
    }
    
    /**
     * Evaluate resume text and return score response
     */
    public ScoreResponse evaluateResume(String resumeText) throws IOException {
        // Save resume text to temporary file
        String tempFilePath = saveTempResumeFile(resumeText);
        
        // Parse the resume
        Candidate candidate = ResumeParser.parseResumeFile(tempFilePath);
        
        // Evaluate the candidate
        ScoreReport report = engine.evaluateCandidate(candidate);
        
        // Convert to DTO
        return convertToScoreResponse(report);
    }
    
    /**
     * Save resume text to temporary file for parsing
     */
    private String saveTempResumeFile(String resumeText) throws IOException {
        String tempFilePath = "temp_resume_" + System.currentTimeMillis() + ".txt";
        
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(tempFilePath))) {
            writer.write(resumeText);
        }
        
        return tempFilePath;
    }
    
    /**
     * Convert ScoreReport to ScoreResponse DTO
     */
    private ScoreResponse convertToScoreResponse(ScoreReport report) {
        ScoreResponse response = new ScoreResponse();
        
        // Set candidate info
        Candidate candidate = report.getCandidate();
        ScoreResponse.CandidateInfo candidateInfo = new ScoreResponse.CandidateInfo(
            candidate.getName(),
            candidate.getEmail(),
            candidate.getYearsOfExperience(),
            candidate.getEducation()
        );
        response.setCandidate(candidateInfo);
        
        // Set scores
        Map<String, ScoreResponse.ScoreDetail> scores = new HashMap<>();
        scores.put("skill", new ScoreResponse.ScoreDetail(
            report.getSkillScore(), report.getMaxSkillScore()
        ));
        scores.put("experience", new ScoreResponse.ScoreDetail(
            report.getExperienceScore(), report.getMaxExperienceScore()
        ));
        scores.put("education", new ScoreResponse.ScoreDetail(
            report.getEducationScore(), report.getMaxEducationScore()
        ));
        scores.put("certification", new ScoreResponse.ScoreDetail(
            report.getCertificationScore(), report.getMaxCertificationScore()
        ));
        response.setScores(scores);
        
        // Set totals
        response.setTotalScore(report.getTotalScore());
        response.setMaxTotalScore(report.getMaxTotalScore());
        response.setPercentage(report.getPercentage());
        
        // Set explanations
        response.setExplanations(report.getExplanations());
        
        return response;
    }
    
    /**
     * Configure the scoring engine with default rules
     */
    private ScoringEngine configureScoringEngine() {
        ScoringEngine engine = new ScoringEngine();
        
        // Define required skills
        List<String> requiredSkills = Arrays.asList(
            "Java", "Spring Boot", "Microservices", "REST API", "SQL"
        );
        
        // Define valued certifications
        List<String> valuedCertifications = Arrays.asList(
            "AWS", "Azure", "Oracle", "Spring", "Java"
        );
        
        // Add rules
        engine.addRule(new SkillRule(requiredSkills, 50, 1.0));
        engine.addRule(new ExperienceRule(2, 5, 30, 1.0));
        engine.addRule(new EducationRule(10, 1.0));
        engine.addRule(new CertificationRule(valuedCertifications, 5, 10, 0.8));
        
        return engine;
    }
}

package com.resume.dto;

import java.util.List;
import java.util.Map;

/**
 * Response DTO for resume evaluation
 * Contains all scoring information and explanations
 */
public class ScoreResponse {
    private CandidateInfo candidate;
    private Map<String, ScoreDetail> scores;
    private int totalScore;
    private int maxTotalScore;
    private double percentage;
    private List<String> explanations;
    
    // Nested class for candidate info
    public static class CandidateInfo {
        private String name;
        private String email;
        private int yearsOfExperience;
        private String education;
        
        public CandidateInfo() {}
        
        public CandidateInfo(String name, String email, int yearsOfExperience, String education) {
            this.name = name;
            this.email = email;
            this.yearsOfExperience = yearsOfExperience;
            this.education = education;
        }
        
        // Getters and setters
        public String getName() { return name; }
        public void setName(String name) { this.name = name; }
        
        public String getEmail() { return email; }
        public void setEmail(String email) { this.email = email; }
        
        public int getYearsOfExperience() { return yearsOfExperience; }
        public void setYearsOfExperience(int yearsOfExperience) { this.yearsOfExperience = yearsOfExperience; }
        
        public String getEducation() { return education; }
        public void setEducation(String education) { this.education = education; }
    }
    
    // Nested class for score details
    public static class ScoreDetail {
        private int score;
        private int maxScore;
        
        public ScoreDetail() {}
        
        public ScoreDetail(int score, int maxScore) {
            this.score = score;
            this.maxScore = maxScore;
        }
        
        public int getScore() { return score; }
        public void setScore(int score) { this.score = score; }
        
        public int getMaxScore() { return maxScore; }
        public void setMaxScore(int maxScore) { this.maxScore = maxScore; }
    }
    
    // Main class getters and setters
    public CandidateInfo getCandidate() { return candidate; }
    public void setCandidate(CandidateInfo candidate) { this.candidate = candidate; }
    
    public Map<String, ScoreDetail> getScores() { return scores; }
    public void setScores(Map<String, ScoreDetail> scores) { this.scores = scores; }
    
    public int getTotalScore() { return totalScore; }
    public void setTotalScore(int totalScore) { this.totalScore = totalScore; }
    
    public int getMaxTotalScore() { return maxTotalScore; }
    public void setMaxTotalScore(int maxTotalScore) { this.maxTotalScore = maxTotalScore; }
    
    public double getPercentage() { return percentage; }
    public void setPercentage(double percentage) { this.percentage = percentage; }
    
    public List<String> getExplanations() { return explanations; }
    public void setExplanations(List<String> explanations) { this.explanations = explanations; }
}

package model;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents the scoring report for a candidate.
 * This is the "Explainable" part - shows WHY a score was given.
 * 
 * JAVA vs JS: This class holds structured data with type safety.
 * In JS, you might use a plain object with optional properties.
 */
public class ScoreReport {
    private Candidate candidate;
    private int skillScore;
    private int maxSkillScore;
    private int experienceScore;
    private int maxExperienceScore;
    private int educationScore;
    private int maxEducationScore;
    private int certificationScore;
    private int maxCertificationScore;
    private List<String> explanations; // Detailed reasons for the score
    
    /**
     * Constructor
     */
    public ScoreReport(Candidate candidate) {
        this.candidate = candidate;
        this.explanations = new ArrayList<>();
    }
    
    // Getters
    public Candidate getCandidate() {
        return candidate;
    }
    
    public int getSkillScore() {
        return skillScore;
    }
    
    public int getMaxSkillScore() {
        return maxSkillScore;
    }
    
    public int getExperienceScore() {
        return experienceScore;
    }
    
    public int getMaxExperienceScore() {
        return maxExperienceScore;
    }
    
    public int getEducationScore() {
        return educationScore;
    }
    
    public int getMaxEducationScore() {
        return maxEducationScore;
    }
    
    public int getCertificationScore() {
        return certificationScore;
    }
    
    public int getMaxCertificationScore() {
        return maxCertificationScore;
    }
    
    public List<String> getExplanations() {
        return explanations;
    }
    
    // Setters
    public void setSkillScore(int skillScore, int maxSkillScore) {
        this.skillScore = skillScore;
        this.maxSkillScore = maxSkillScore;
    }
    
    public void setExperienceScore(int experienceScore, int maxExperienceScore) {
        this.experienceScore = experienceScore;
        this.maxExperienceScore = maxExperienceScore;
    }
    
    public void setEducationScore(int educationScore, int maxEducationScore) {
        this.educationScore = educationScore;
        this.maxEducationScore = maxEducationScore;
    }
    
    public void setCertificationScore(int certificationScore, int maxCertificationScore) {
        this.certificationScore = certificationScore;
        this.maxCertificationScore = maxCertificationScore;
    }
    
    /**
     * Add an explanation for the score
     */
    public void addExplanation(String explanation) {
        this.explanations.add(explanation);
    }
    
    /**
     * Calculate total score
     * JAVA vs JS: Method that computes and returns a value
     */
    public int getTotalScore() {
        return skillScore + experienceScore + educationScore + certificationScore;
    }
    
    /**
     * Calculate maximum possible score
     */
    public int getMaxTotalScore() {
        return maxSkillScore + maxExperienceScore + maxEducationScore + maxCertificationScore;
    }
    
    /**
     * Calculate percentage score
     * JAVA vs JS: Must cast to double for decimal division
     * In JS, division always returns a float
     */
    public double getPercentage() {
        int maxTotal = getMaxTotalScore();
        if (maxTotal == 0) return 0.0;
        return (double) getTotalScore() / maxTotal * 100;
    }
    
    /**
     * Generate a formatted report
     * JAVA vs JS: Uses StringBuilder for efficient string concatenation
     * In JS, you might use template literals
     */
    public String generateReport() {
        StringBuilder report = new StringBuilder();
        report.append("=".repeat(60)).append("\n");
        report.append("CANDIDATE EVALUATION REPORT\n");
        report.append("=".repeat(60)).append("\n\n");
        
        report.append("Name: ").append(candidate.getName()).append("\n");
        report.append("Email: ").append(candidate.getEmail()).append("\n\n");
        
        report.append("SCORE BREAKDOWN:\n");
        report.append("-".repeat(60)).append("\n");
        report.append(String.format("Skills:         %2d / %2d\n", skillScore, maxSkillScore));
        report.append(String.format("Experience:     %2d / %2d\n", experienceScore, maxExperienceScore));
        report.append(String.format("Education:      %2d / %2d\n", educationScore, maxEducationScore));
        report.append(String.format("Certifications: %2d / %2d\n", certificationScore, maxCertificationScore));
        report.append("-".repeat(60)).append("\n");
        report.append(String.format("TOTAL SCORE:    %2d / %2d (%.1f%%)\n\n", 
                                   getTotalScore(), getMaxTotalScore(), getPercentage()));
        
        report.append("EXPLANATION:\n");
        report.append("-".repeat(60)).append("\n");
        for (int i = 0; i < explanations.size(); i++) {
            report.append(String.format("%d. %s\n", i + 1, explanations.get(i)));
        }
        
        report.append("=".repeat(60)).append("\n");
        
        return report.toString();
    }
    
    @Override
    public String toString() {
        return String.format("%s - Total: %d/%d (%.1f%%)", 
                           candidate.getName(), getTotalScore(), getMaxTotalScore(), getPercentage());
    }
}

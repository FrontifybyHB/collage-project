import model.Candidate;
import model.ScoreReport;
import parser.ResumeParser;
import engine.ScoringEngine;
import rules.*;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Main entry point for the Resume Shortlisting Engine.
 * Demonstrates the complete workflow from parsing to scoring to ranking.
 * 
 * JAVA vs JS: Main method is the entry point (like index.js in Node)
 * Must be: public static void main(String[] args)
 */
public class Main {
    
    public static void main(String[] args) {
        System.out.println("╔════════════════════════════════════════════════════════════╗");
        System.out.println("║   EXPLAINABLE RESUME SHORTLISTING ENGINE                  ║");
        System.out.println("║   Transparent, Rule-Based Candidate Evaluation            ║");
        System.out.println("╚════════════════════════════════════════════════════════════╝\n");
        
        try {
            // Step 1: Configure the scoring engine
            ScoringEngine engine = configureScoringEngine();
            
            // Step 2: Load candidates from resume files
            List<Candidate> candidates = loadCandidates();
            
            // Step 3: Evaluate and rank candidates
            System.out.println("📊 Evaluating " + candidates.size() + " candidates...\n");
            List<ScoreReport> rankedReports = engine.evaluateAndRank(candidates);
            
            // Step 4: Display results
            displayResults(rankedReports);
            
            // Step 5: Show top 3 candidates
            System.out.println("\n🏆 TOP 3 CANDIDATES FOR INTERVIEW:\n");
            List<ScoreReport> topCandidates = engine.getTopCandidates(candidates, 3);
            
            for (int i = 0; i < topCandidates.size(); i++) {
                ScoreReport report = topCandidates.get(i);
                System.out.printf("Rank %d: %s (%.1f%%)\n", 
                    i + 1, report.getCandidate().getName(), report.getPercentage());
            }
            
            // Step 6: Generate detailed report for top candidate
            if (!topCandidates.isEmpty()) {
                System.out.println("\n" + "=".repeat(60));
                System.out.println("DETAILED REPORT FOR TOP CANDIDATE:");
                System.out.println("=".repeat(60));
                System.out.println(topCandidates.get(0).generateReport());
            }
            
        } catch (IOException e) {
            System.err.println("❌ Error reading resume files: " + e.getMessage());
            e.printStackTrace();
        } catch (Exception e) {
            System.err.println("❌ Unexpected error: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    /**
     * Configure the scoring engine with rules
     * This is where HR can customize the evaluation criteria
     */
    private static ScoringEngine configureScoringEngine() {
        System.out.println("⚙️  Configuring Scoring Engine...\n");
        
        ScoringEngine engine = new ScoringEngine();
        
        // Define required skills for the job
        List<String> requiredSkills = Arrays.asList(
            "Java", "Spring Boot", "Microservices", "REST API", "SQL"
        );
        
        // Define valued certifications
        List<String> valuedCertifications = Arrays.asList(
            "AWS", "Azure", "Oracle", "Spring", "Java"
        );
        
        // Add rules with weights
        // Skill Rule: 50 points max, weight 1.0 (most important)
        engine.addRule(new SkillRule(requiredSkills, 50, 1.0));
        
        // Experience Rule: 30 points max, weight 1.0
        // Minimum 2 years, ideal 5 years
        engine.addRule(new ExperienceRule(2, 5, 30, 1.0));
        
        // Education Rule: 10 points max, weight 1.0
        engine.addRule(new EducationRule(10, 1.0));
        
        // Certification Rule: 10 points max, weight 0.8 (slightly less important)
        // 5 points per relevant certification
        engine.addRule(new CertificationRule(valuedCertifications, 5, 10, 0.8));
        
        // Print rules summary
        engine.printRulesSummary();
        
        return engine;
    }
    
    /**
     * Load candidates from resume files
     * In production, this would read from a database or file upload
     */
    private static List<Candidate> loadCandidates() throws IOException {
        List<Candidate> candidates = new ArrayList<>();
        
        // Check if data/resumes directory exists
        File resumeDir = new File("data/resumes");
        
        if (resumeDir.exists() && resumeDir.isDirectory()) {
            // Parse all .txt files in the directory
            File[] files = resumeDir.listFiles((dir, name) -> name.endsWith(".txt"));
            
            if (files != null && files.length > 0) {
                System.out.println("📁 Loading resumes from data/resumes/\n");
                
                for (File file : files) {
                    try {
                        Candidate candidate = ResumeParser.parseResumeFile(file.getPath());
                        candidates.add(candidate);
                        System.out.println("✓ Loaded: " + candidate.getName());
                    } catch (IOException e) {
                        System.err.println("✗ Failed to parse: " + file.getName());
                    }
                }
            } else {
                System.out.println("⚠️  No resume files found. Using sample data.\n");
                candidates = createSampleCandidates();
            }
        } else {
            System.out.println("⚠️  Resume directory not found. Using sample data.\n");
            candidates = createSampleCandidates();
        }
        
        return candidates;
    }
    
    /**
     * Create sample candidates for demonstration
     * This shows how to create candidates programmatically
     */
    private static List<Candidate> createSampleCandidates() {
        List<Candidate> candidates = new ArrayList<>();
        
        // Candidate 1: Strong match
        Candidate c1 = new Candidate("Rahul Sharma", "rahul@example.com");
        c1.setYearsOfExperience(5);
        c1.setEducation("B.Tech");
        c1.addSkill(new Skill("Java", "Expert"));
        c1.addSkill(new Skill("Spring Boot", "Expert"));
        c1.addSkill(new Skill("Microservices", "Intermediate"));
        c1.addSkill(new Skill("REST API", "Expert"));
        c1.addSkill(new Skill("SQL", "Intermediate"));
        c1.addCertification("AWS Certified Developer");
        c1.addCertification("Oracle Java Certification");
        candidates.add(c1);
        
        // Candidate 2: Good match but less experience
        Candidate c2 = new Candidate("Priya Patel", "priya@example.com");
        c2.setYearsOfExperience(3);
        c2.setEducation("M.Tech");
        c2.addSkill(new Skill("Java", "Intermediate"));
        c2.addSkill(new Skill("Spring Boot", "Intermediate"));
        c2.addSkill(new Skill("REST API", "Intermediate"));
        c2.addSkill(new Skill("Python", "Expert"));
        c2.addCertification("Azure Fundamentals");
        candidates.add(c2);
        
        // Candidate 3: Experienced but skill mismatch
        Candidate c3 = new Candidate("Amit Kumar", "amit@example.com");
        c3.setYearsOfExperience(8);
        c3.setEducation("B.E");
        c3.addSkill(new Skill("JavaScript", "Expert"));
        c3.addSkill(new Skill("React", "Expert"));
        c3.addSkill(new Skill("Node.js", "Intermediate"));
        c3.addSkill(new Skill("SQL", "Intermediate"));
        candidates.add(c3);
        
        // Candidate 4: Fresh graduate with good education
        Candidate c4 = new Candidate("Sneha Reddy", "sneha@example.com");
        c4.setYearsOfExperience(1);
        c4.setEducation("M.Tech");
        c4.addSkill(new Skill("Java", "Intermediate"));
        c4.addSkill(new Skill("Spring Boot", "Beginner"));
        c4.addSkill(new Skill("SQL", "Intermediate"));
        c4.addCertification("Java Certification");
        candidates.add(c4);
        
        // Candidate 5: Perfect match
        Candidate c5 = new Candidate("Vikram Singh", "vikram@example.com");
        c5.setYearsOfExperience(6);
        c5.setEducation("B.Tech");
        c5.addSkill(new Skill("Java", "Expert"));
        c5.addSkill(new Skill("Spring Boot", "Expert"));
        c5.addSkill(new Skill("Microservices", "Expert"));
        c5.addSkill(new Skill("REST API", "Expert"));
        c5.addSkill(new Skill("SQL", "Expert"));
        c5.addCertification("AWS Certified Solutions Architect");
        c5.addCertification("Spring Professional Certification");
        candidates.add(c5);
        
        return candidates;
    }
    
    /**
     * Display results in a formatted table
     */
    private static void displayResults(List<ScoreReport> reports) {
        System.out.println("\n" + "=".repeat(80));
        System.out.println("SHORTLISTING RESULTS (Ranked by Total Score)");
        System.out.println("=".repeat(80));
        System.out.printf("%-4s %-20s %-8s %-8s %-8s %-8s %-10s %-10s\n",
            "Rank", "Name", "Skills", "Exp", "Edu", "Certs", "Total", "Percentage");
        System.out.println("-".repeat(80));
        
        for (int i = 0; i < reports.size(); i++) {
            ScoreReport report = reports.get(i);
            System.out.printf("%-4d %-20s %2d/%-5d %2d/%-5d %2d/%-5d %2d/%-5d %3d/%-6d %.1f%%\n",
                i + 1,
                report.getCandidate().getName(),
                report.getSkillScore(), report.getMaxSkillScore(),
                report.getExperienceScore(), report.getMaxExperienceScore(),
                report.getEducationScore(), report.getMaxEducationScore(),
                report.getCertificationScore(), report.getMaxCertificationScore(),
                report.getTotalScore(), report.getMaxTotalScore(),
                report.getPercentage());
        }
        
        System.out.println("=".repeat(80));
    }
}

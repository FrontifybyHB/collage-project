package parser;

import model.Candidate;
import model.Skill;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Parses resume text files and extracts candidate information.
 * This is a simplified parser - in production, you'd use PDF libraries.
 * 
 * JAVA vs JS: File I/O in Java requires exception handling
 * Uses try-catch blocks (similar to JS, but checked exceptions are enforced)
 */
public class ResumeParser {
    
    /**
     * Parse a resume file and create a Candidate object
     * 
     * JAVA vs JS: 'throws IOException' declares that this method might throw an exception
     * Caller must handle it (checked exception - unique to Java)
     * 
     * @param filePath Path to the resume text file
     * @return Candidate object with parsed information
     */
    public static Candidate parseResumeFile(String filePath) throws IOException {
        // Read entire file content
        String content = readFile(filePath);
        
        // Extract information using regex patterns
        String name = extractName(content);
        String email = extractEmail(content);
        int experience = extractExperience(content);
        String education = extractEducation(content);
        List<Skill> skills = extractSkills(content);
        List<String> certifications = extractCertifications(content);
        
        // Create and return candidate
        return new Candidate(name, email, experience, education, skills, certifications);
    }
    
    /**
     * Read entire file content
     * JAVA vs JS: BufferedReader is for efficient file reading
     * try-with-resources automatically closes the file
     */
    private static String readFile(String filePath) throws IOException {
        StringBuilder content = new StringBuilder();
        
        // try-with-resources: automatically closes BufferedReader
        // JAVA vs JS: This is like 'using' in C#, no direct equivalent in JS
        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                content.append(line).append("\n");
            }
        }
        
        return content.toString();
    }
    
    /**
     * Extract name from resume
     * Assumes name is on a line starting with "Name:"
     */
    private static String extractName(String content) {
        Pattern pattern = Pattern.compile("Name:\\s*(.+)", Pattern.CASE_INSENSITIVE);
        Matcher matcher = pattern.matcher(content);
        
        if (matcher.find()) {
            return matcher.group(1).trim();
        }
        
        return "Unknown";
    }
    
    /**
     * Extract email using regex
     * JAVA vs JS: Pattern and Matcher are Java's regex classes
     * Similar to RegExp in JS, but more verbose
     */
    private static String extractEmail(String content) {
        Pattern pattern = Pattern.compile("[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}");
        Matcher matcher = pattern.matcher(content);
        
        if (matcher.find()) {
            return matcher.group();
        }
        
        return "no-email@example.com";
    }
    
    /**
     * Extract years of experience
     * Looks for patterns like "5 years" or "Experience: 3"
     */
    private static int extractExperience(String content) {
        // Try pattern: "X years"
        Pattern pattern1 = Pattern.compile("(\\d+)\\s*years?", Pattern.CASE_INSENSITIVE);
        Matcher matcher1 = pattern1.matcher(content);
        
        if (matcher1.find()) {
            return Integer.parseInt(matcher1.group(1));
        }
        
        // Try pattern: "Experience: X"
        Pattern pattern2 = Pattern.compile("Experience:\\s*(\\d+)", Pattern.CASE_INSENSITIVE);
        Matcher matcher2 = pattern2.matcher(content);
        
        if (matcher2.find()) {
            return Integer.parseInt(matcher2.group(1));
        }
        
        return 0;
    }
    
    /**
     * Extract education
     * Looks for common degree names
     */
    private static String extractEducation(String content) {
        String[] degrees = {"PhD", "M.Tech", "MBA", "M.Sc", "B.Tech", "B.E", "B.Sc", "Diploma"};
        
        for (String degree : degrees) {
            if (content.toLowerCase().contains(degree.toLowerCase())) {
                return degree;
            }
        }
        
        return "Not Specified";
    }
    
    /**
     * Extract skills
     * Looks for a "Skills:" section and parses comma-separated skills
     */
    private static List<Skill> extractSkills(String content) {
        List<Skill> skills = new ArrayList<>();
        
        // Find Skills section
        Pattern pattern = Pattern.compile("Skills:\\s*([^\n]+)", Pattern.CASE_INSENSITIVE);
        Matcher matcher = pattern.matcher(content);
        
        if (matcher.find()) {
            String skillsLine = matcher.group(1);
            String[] skillParts = skillsLine.split(",");
            
            for (String skillPart : skillParts) {
                skillPart = skillPart.trim();
                
                // Check if skill has proficiency level in parentheses
                Pattern skillPattern = Pattern.compile("(.+?)\\s*\\((.+?)\\)");
                Matcher skillMatcher = skillPattern.matcher(skillPart);
                
                if (skillMatcher.find()) {
                    String skillName = skillMatcher.group(1).trim();
                    String level = skillMatcher.group(2).trim();
                    skills.add(new Skill(skillName, level));
                } else {
                    // No proficiency specified, default to Intermediate
                    skills.add(new Skill(skillPart, "Intermediate"));
                }
            }
        }
        
        return skills;
    }
    
    /**
     * Extract certifications
     * Looks for a "Certifications:" section
     */
    private static List<String> extractCertifications(String content) {
        List<String> certifications = new ArrayList<>();
        
        Pattern pattern = Pattern.compile("Certifications:\\s*([^\n]+)", Pattern.CASE_INSENSITIVE);
        Matcher matcher = pattern.matcher(content);
        
        if (matcher.find()) {
            String certsLine = matcher.group(1);
            String[] certParts = certsLine.split(",");
            
            for (String cert : certParts) {
                certifications.add(cert.trim());
            }
        }
        
        return certifications;
    }
}

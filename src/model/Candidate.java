package model;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents a job candidate with their resume information.
 * 
 * JAVA vs JS: This is like a class in JS, but with strict typing.
 * Every field has a specific type that cannot change.
 */
public class Candidate {
    private String name;
    private String email;
    private int yearsOfExperience;
    private String education; // e.g., "B.Tech", "M.Tech", "MBA"
    private List<Skill> skills; // List is like Array in JS
    private List<String> certifications;
    
    /**
     * Constructor with all fields
     * JAVA vs JS: Must specify types for all parameters
     */
    public Candidate(String name, String email, int yearsOfExperience, 
                     String education, List<Skill> skills, List<String> certifications) {
        this.name = name;
        this.email = email;
        this.yearsOfExperience = yearsOfExperience;
        this.education = education;
        // Initialize empty lists if null to avoid NullPointerException
        this.skills = skills != null ? skills : new ArrayList<>();
        this.certifications = certifications != null ? certifications : new ArrayList<>();
    }
    
    /**
     * Simplified constructor for basic info
     * JAVA vs JS: Java supports method overloading (multiple constructors)
     * JS typically uses default parameters instead
     */
    public Candidate(String name, String email) {
        this(name, email, 0, "", new ArrayList<>(), new ArrayList<>());
    }
    
    // Getters
    public String getName() {
        return name;
    }
    
    public String getEmail() {
        return email;
    }
    
    public int getYearsOfExperience() {
        return yearsOfExperience;
    }
    
    public String getEducation() {
        return education;
    }
    
    public List<Skill> getSkills() {
        return skills;
    }
    
    public List<String> getCertifications() {
        return certifications;
    }
    
    // Setters
    public void setName(String name) {
        this.name = name;
    }
    
    public void setEmail(String email) {
        this.email = email;
    }
    
    public void setYearsOfExperience(int yearsOfExperience) {
        this.yearsOfExperience = yearsOfExperience;
    }
    
    public void setEducation(String education) {
        this.education = education;
    }
    
    public void setSkills(List<Skill> skills) {
        this.skills = skills;
    }
    
    public void setCertifications(List<String> certifications) {
        this.certifications = certifications;
    }
    
    /**
     * Add a single skill to the candidate
     * JAVA vs JS: Similar to array.push() in JS
     */
    public void addSkill(Skill skill) {
        this.skills.add(skill);
    }
    
    /**
     * Add a certification
     */
    public void addCertification(String certification) {
        this.certifications.add(certification);
    }
    
    /**
     * Check if candidate has a specific skill
     * JAVA vs JS: Uses stream API (similar to JS array methods like .some())
     */
    public boolean hasSkill(String skillName) {
        return skills.stream()
                    .anyMatch(skill -> skill.matches(skillName));
    }
    
    /**
     * Get a specific skill by name
     * JAVA vs JS: Uses stream API (similar to JS .find())
     * Returns null if not found (Java doesn't have undefined)
     */
    public Skill getSkill(String skillName) {
        return skills.stream()
                    .filter(skill -> skill.matches(skillName))
                    .findFirst()
                    .orElse(null);
    }
    
    @Override
    public String toString() {
        return String.format("Candidate{name='%s', email='%s', experience=%d years, education='%s', skills=%d, certs=%d}",
                           name, email, yearsOfExperience, education, skills.size(), certifications.size());
    }
}

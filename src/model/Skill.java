package model;

/**
 * Represents a skill with a name and proficiency level.
 * 
 * JAVA vs JS: In Java, we use classes with explicit types.
 * In JS, you might use: { name: "Java", level: "Expert" }
 * Java enforces type safety at compile time!
 */
public class Skill {
    // Private fields - encapsulation (data hiding)
    // In JS, you'd just use this.name = name in constructor
    private String name;
    private String level; // Beginner, Intermediate, Expert
    
    /**
     * Constructor - special method to create objects
     * JAVA vs JS: Similar to constructor() in JS classes
     */
    public Skill(String name, String level) {
        this.name = name;
        this.level = level;
    }
    
    /**
     * Getter methods - controlled access to private fields
     * JAVA vs JS: In JS, you might just access obj.name directly
     * Java uses getters for encapsulation and validation
     */
    public String getName() {
        return name;
    }
    
    public String getLevel() {
        return level;
    }
    
    /**
     * Setter methods - controlled modification of fields
     */
    public void setName(String name) {
        this.name = name;
    }
    
    public void setLevel(String level) {
        this.level = level;
    }
    
    /**
     * Override toString() for readable output
     * JAVA vs JS: Similar to toString() in JS, but more commonly used
     */
    @Override
    public String toString() {
        return name + " (" + level + ")";
    }
    
    /**
     * Check if this skill matches a required skill (case-insensitive)
     */
    public boolean matches(String requiredSkill) {
        return this.name.equalsIgnoreCase(requiredSkill);
    }
    
    /**
     * Get numeric score based on proficiency level
     */
    public int getProficiencyScore() {
        // Switch expression (Java 14+) - cleaner than if-else
        // JAVA vs JS: Similar to switch in JS, but returns a value
        return switch (level.toLowerCase()) {
            case "expert" -> 10;
            case "intermediate" -> 7;
            case "beginner" -> 4;
            default -> 0;
        };
    }
}

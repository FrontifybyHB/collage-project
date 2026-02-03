package rules;

import model.Candidate;
import model.ScoreReport;
import java.util.HashMap;
import java.util.Map;

/**
 * Rule to evaluate candidate's education level.
 * Uses a scoring map to assign points to different education levels.
 */
public class EducationRule extends Rule {
    // Map of education level to score
    // JAVA vs JS: Map is like a JS object/Map - key-value pairs
    // But types are enforced: Map<KeyType, ValueType>
    private Map<String, Integer> educationScores;
    
    /**
     * Constructor with default education scoring
     */
    public EducationRule(int maxScore, double weight) {
        super("Education", maxScore, weight);
        initializeDefaultScores();
    }
    
    /**
     * Initialize default education scores
     * JAVA vs JS: HashMap is like a JS object for key-value storage
     */
    private void initializeDefaultScores() {
        educationScores = new HashMap<>();
        educationScores.put("PhD", 10);
        educationScores.put("M.Tech", 9);
        educationScores.put("MBA", 9);
        educationScores.put("M.Sc", 8);
        educationScores.put("B.Tech", 7);
        educationScores.put("B.E", 7);
        educationScores.put("B.Sc", 6);
        educationScores.put("Diploma", 4);
        educationScores.put("12th", 2);
    }
    
    /**
     * Evaluate candidate's education
     */
    @Override
    public void evaluate(Candidate candidate, ScoreReport report) {
        String education = candidate.getEducation();
        int rawScore = 0;
        String explanation;
        
        // Find matching education level (case-insensitive)
        // JAVA vs JS: entrySet() gives key-value pairs, like Object.entries() in JS
        for (Map.Entry<String, Integer> entry : educationScores.entrySet()) {
            if (education.toLowerCase().contains(entry.getKey().toLowerCase())) {
                rawScore = entry.getValue();
                break;
            }
        }
        
        // Scale to maxScore
        int finalScore = (rawScore * maxScore) / 10;
        
        if (rawScore > 0) {
            explanation = String.format("Education: %s (score: %d/%d)", 
                education, finalScore, maxScore);
        } else {
            explanation = String.format("Education: %s (not in standard categories)", education);
        }
        
        // Update score report
        report.setEducationScore(finalScore, maxScore);
        report.addExplanation(explanation);
    }
    
    /**
     * Add or update education score mapping
     * Allows customization without changing code
     */
    public void setEducationScore(String educationLevel, int score) {
        educationScores.put(educationLevel, score);
    }
    
    /**
     * Get all education scores
     */
    public Map<String, Integer> getEducationScores() {
        return educationScores;
    }
}

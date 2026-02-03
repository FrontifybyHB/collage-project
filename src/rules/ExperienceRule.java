package rules;

import model.Candidate;
import model.ScoreReport;

/**
 * Rule to evaluate candidate's years of experience.
 * Scores based on how close they are to the ideal experience range.
 */
public class ExperienceRule extends Rule {
    private int minYears;
    private int idealYears;
    
    /**
     * Constructor
     * @param minYears Minimum years required
     * @param idealYears Ideal years of experience
     * @param maxScore Maximum score for this rule
     * @param weight Weight/importance of this rule
     */
    public ExperienceRule(int minYears, int idealYears, int maxScore, double weight) {
        super("Experience", maxScore, weight);
        this.minYears = minYears;
        this.idealYears = idealYears;
    }
    
    /**
     * Evaluate candidate's experience
     */
    @Override
    public void evaluate(Candidate candidate, ScoreReport report) {
        int years = candidate.getYearsOfExperience();
        int score = 0;
        String explanation;
        
        if (years < minYears) {
            // Below minimum - low score
            score = (years * maxScore) / (minYears * 2);
            explanation = String.format("Experience: %d years (below minimum of %d years)", 
                years, minYears);
        } else if (years >= minYears && years <= idealYears) {
            // In ideal range - scale linearly to max score
            score = minYears == idealYears ? maxScore : 
                    ((years - minYears) * maxScore) / (idealYears - minYears);
            explanation = String.format("Experience: %d years (meets requirements, ideal: %d years)", 
                years, idealYears);
        } else {
            // Above ideal - full score but note over-qualification
            score = maxScore;
            explanation = String.format("Experience: %d years (exceeds ideal of %d years)", 
                years, idealYears);
        }
        
        // Ensure score doesn't exceed max
        score = Math.min(score, maxScore);
        
        // Update score report
        report.setExperienceScore(score, maxScore);
        report.addExplanation(explanation);
    }
    
    // Getters and setters for configuration
    public int getMinYears() {
        return minYears;
    }
    
    public void setMinYears(int minYears) {
        this.minYears = minYears;
    }
    
    public int getIdealYears() {
        return idealYears;
    }
    
    public void setIdealYears(int idealYears) {
        this.idealYears = idealYears;
    }
}

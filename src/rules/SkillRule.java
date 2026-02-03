package rules;

import model.Candidate;
import model.ScoreReport;
import model.Skill;
import java.util.List;

/**
 * Rule to evaluate candidate's skills against required skills.
 * This extends the abstract Rule class.
 * 
 * JAVA vs JS: Inheritance using 'extends' keyword (same as JS)
 * But Java enforces that abstract methods MUST be implemented
 */
public class SkillRule extends Rule {
    private List<String> requiredSkills;
    
    /**
     * Constructor
     * JAVA vs JS: super() calls parent constructor (same as JS)
     */
    public SkillRule(List<String> requiredSkills, int maxScore, double weight) {
        super("Skill Match", maxScore, weight);
        this.requiredSkills = requiredSkills;
    }
    
    /**
     * Evaluate candidate's skills
     * Implementation of abstract method from Rule class
     */
    @Override
    public void evaluate(Candidate candidate, ScoreReport report) {
        int score = 0;
        int matchedSkills = 0;
        StringBuilder explanation = new StringBuilder();
        explanation.append("Skill Evaluation: ");
        
        // Check each required skill
        for (String requiredSkill : requiredSkills) {
            Skill candidateSkill = candidate.getSkill(requiredSkill);
            
            if (candidateSkill != null) {
                // Skill found - award points based on proficiency
                int proficiencyScore = candidateSkill.getProficiencyScore();
                score += proficiencyScore;
                matchedSkills++;
                
                explanation.append(String.format("%s (%s), ", 
                    requiredSkill, candidateSkill.getLevel()));
            }
        }
        
        // Calculate final score (proportional to max score)
        int finalScore = 0;
        if (requiredSkills.size() > 0) {
            // Scale score to maxScore range
            finalScore = Math.min((score * maxScore) / (requiredSkills.size() * 10), maxScore);
        }
        
        // Add explanation
        if (matchedSkills == 0) {
            explanation.append("No matching skills found");
        } else {
            explanation.append(String.format("Matched %d/%d required skills", 
                matchedSkills, requiredSkills.size()));
        }
        
        // Update score report
        report.setSkillScore(finalScore, maxScore);
        report.addExplanation(explanation.toString());
    }
    
    /**
     * Get required skills
     */
    public List<String> getRequiredSkills() {
        return requiredSkills;
    }
    
    /**
     * Set required skills (allows dynamic configuration)
     */
    public void setRequiredSkills(List<String> requiredSkills) {
        this.requiredSkills = requiredSkills;
    }
}

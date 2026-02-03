package rules;

import model.Candidate;
import model.ScoreReport;

/**
 * Abstract base class for all scoring rules.
 * This is the Rule Engine pattern - each rule is independent and pluggable.
 * 
 * JAVA vs JS: Abstract classes cannot be instantiated directly.
 * Similar to abstract classes in TypeScript, but enforced at compile time.
 * In plain JS, you might use a base class and throw errors in methods.
 */
public abstract class Rule {
    protected String name;
    protected int maxScore;
    protected double weight; // Multiplier for importance (0.0 to 1.0)
    
    /**
     * Constructor for base rule
     */
    public Rule(String name, int maxScore, double weight) {
        this.name = name;
        this.maxScore = maxScore;
        this.weight = weight;
    }
    
    /**
     * Abstract method - MUST be implemented by subclasses
     * JAVA vs JS: Abstract methods have no body, subclasses must provide implementation
     * Similar to interface methods in TypeScript
     * 
     * @param candidate The candidate to evaluate
     * @param report The score report to update
     */
    public abstract void evaluate(Candidate candidate, ScoreReport report);
    
    /**
     * Get the rule name
     */
    public String getName() {
        return name;
    }
    
    /**
     * Get maximum possible score for this rule
     */
    public int getMaxScore() {
        return maxScore;
    }
    
    /**
     * Get the weight/importance of this rule
     */
    public double getWeight() {
        return weight;
    }
    
    /**
     * Set the weight
     */
    public void setWeight(double weight) {
        this.weight = weight;
    }
    
    /**
     * Calculate weighted score
     * JAVA vs JS: Type casting to int truncates decimal
     */
    protected int calculateWeightedScore(int rawScore) {
        return (int) (rawScore * weight);
    }
    
    @Override
    public String toString() {
        return String.format("Rule{name='%s', maxScore=%d, weight=%.2f}", name, maxScore, weight);
    }
}

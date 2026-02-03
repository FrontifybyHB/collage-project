package engine;

import model.Candidate;
import model.ScoreReport;
import rules.Rule;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Main scoring engine that applies all rules to candidates.
 * This is the heart of the system - coordinates all evaluation.
 * 
 * JAVA vs JS: This class orchestrates the entire scoring process
 * Uses composition (has-a relationship) with Rules
 */
public class ScoringEngine {
    private List<Rule> rules;
    
    /**
     * Constructor
     * JAVA vs JS: ArrayList is like Array in JS, but type-safe
     */
    public ScoringEngine() {
        this.rules = new ArrayList<>();
    }
    
    /**
     * Add a rule to the engine
     * JAVA vs JS: Method chaining by returning 'this'
     */
    public ScoringEngine addRule(Rule rule) {
        this.rules.add(rule);
        return this; // Allows chaining: engine.addRule(r1).addRule(r2)
    }
    
    /**
     * Evaluate a single candidate
     * @param candidate The candidate to evaluate
     * @return ScoreReport with detailed breakdown
     */
    public ScoreReport evaluateCandidate(Candidate candidate) {
        ScoreReport report = new ScoreReport(candidate);
        
        // Apply each rule
        // JAVA vs JS: forEach is similar to JS array.forEach()
        rules.forEach(rule -> rule.evaluate(candidate, report));
        
        return report;
    }
    
    /**
     * Evaluate multiple candidates and return sorted results
     * JAVA vs JS: Stream API is similar to JS array methods (map, filter, sort)
     * 
     * @param candidates List of candidates to evaluate
     * @return List of score reports, sorted by total score (highest first)
     */
    public List<ScoreReport> evaluateAndRank(List<Candidate> candidates) {
        return candidates.stream()
            // Map each candidate to their score report
            .map(this::evaluateCandidate)
            // Sort by total score in descending order
            .sorted(Comparator.comparingInt(ScoreReport::getTotalScore).reversed())
            // Collect back to a list
            .collect(Collectors.toList());
    }
    
    /**
     * Get candidates above a minimum score threshold
     * 
     * @param candidates List of candidates
     * @param minScore Minimum score threshold
     * @return Filtered and ranked list
     */
    public List<ScoreReport> getQualifiedCandidates(List<Candidate> candidates, int minScore) {
        return candidates.stream()
            .map(this::evaluateCandidate)
            .filter(report -> report.getTotalScore() >= minScore)
            .sorted(Comparator.comparingInt(ScoreReport::getTotalScore).reversed())
            .collect(Collectors.toList());
    }
    
    /**
     * Get top N candidates
     * 
     * @param candidates List of candidates
     * @param topN Number of top candidates to return
     * @return Top N candidates by score
     */
    public List<ScoreReport> getTopCandidates(List<Candidate> candidates, int topN) {
        return candidates.stream()
            .map(this::evaluateCandidate)
            .sorted(Comparator.comparingInt(ScoreReport::getTotalScore).reversed())
            .limit(topN) // Take only top N
            .collect(Collectors.toList());
    }
    
    /**
     * Print summary of all rules
     */
    public void printRulesSummary() {
        System.out.println("=== Scoring Rules Configuration ===");
        int totalMaxScore = 0;
        
        for (Rule rule : rules) {
            System.out.printf("- %s: Max Score = %d, Weight = %.2f\n", 
                rule.getName(), rule.getMaxScore(), rule.getWeight());
            totalMaxScore += rule.getMaxScore();
        }
        
        System.out.printf("Total Maximum Score: %d\n", totalMaxScore);
        System.out.println("===================================\n");
    }
    
    /**
     * Get all rules
     */
    public List<Rule> getRules() {
        return rules;
    }
}

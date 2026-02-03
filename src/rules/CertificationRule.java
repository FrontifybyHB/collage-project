package rules;

import model.Candidate;
import model.ScoreReport;
import java.util.List;

/**
 * Rule to evaluate candidate's certifications.
 * Awards points for relevant certifications.
 */
public class CertificationRule extends Rule {
    private List<String> valuedCertifications;
    private int pointsPerCertification;
    
    /**
     * Constructor
     * @param valuedCertifications List of certifications that are valued
     * @param pointsPerCertification Points awarded per matching certification
     * @param maxScore Maximum score for this rule
     * @param weight Weight/importance of this rule
     */
    public CertificationRule(List<String> valuedCertifications, 
                            int pointsPerCertification, 
                            int maxScore, 
                            double weight) {
        super("Certifications", maxScore, weight);
        this.valuedCertifications = valuedCertifications;
        this.pointsPerCertification = pointsPerCertification;
    }
    
    /**
     * Evaluate candidate's certifications
     */
    @Override
    public void evaluate(Candidate candidate, ScoreReport report) {
        List<String> candidateCerts = candidate.getCertifications();
        int matchedCount = 0;
        StringBuilder matchedCerts = new StringBuilder();
        
        // Check each valued certification
        // JAVA vs JS: Enhanced for loop, similar to for...of in JS
        for (String valuedCert : valuedCertifications) {
            // Check if candidate has this certification (case-insensitive)
            for (String candidateCert : candidateCerts) {
                if (candidateCert.toLowerCase().contains(valuedCert.toLowerCase())) {
                    matchedCount++;
                    if (matchedCerts.length() > 0) {
                        matchedCerts.append(", ");
                    }
                    matchedCerts.append(candidateCert);
                    break; // Don't count same certification twice
                }
            }
        }
        
        // Calculate score
        int score = Math.min(matchedCount * pointsPerCertification, maxScore);
        
        // Build explanation
        String explanation;
        if (matchedCount == 0) {
            explanation = "Certifications: None of the valued certifications found";
        } else {
            explanation = String.format("Certifications: %d relevant certification(s) - %s", 
                matchedCount, matchedCerts.toString());
        }
        
        // Update score report
        report.setCertificationScore(score, maxScore);
        report.addExplanation(explanation);
    }
    
    // Getters and setters
    public List<String> getValuedCertifications() {
        return valuedCertifications;
    }
    
    public void setValuedCertifications(List<String> valuedCertifications) {
        this.valuedCertifications = valuedCertifications;
    }
    
    public int getPointsPerCertification() {
        return pointsPerCertification;
    }
    
    public void setPointsPerCertification(int pointsPerCertification) {
        this.pointsPerCertification = pointsPerCertification;
    }
}

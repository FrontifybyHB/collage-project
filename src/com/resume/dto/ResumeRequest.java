package com.resume.dto;

/**
 * Request DTO for resume evaluation
 */
public class ResumeRequest {
    private String resumeText;
    private String jobRole;
    
    public ResumeRequest() {}
    
    public ResumeRequest(String resumeText, String jobRole) {
        this.resumeText = resumeText;
        this.jobRole = jobRole;
    }
    
    public String getResumeText() {
        return resumeText;
    }
    
    public void setResumeText(String resumeText) {
        this.resumeText = resumeText;
    }
    
    public String getJobRole() {
        return jobRole;
    }
    
    public void setJobRole(String jobRole) {
        this.jobRole = jobRole;
    }
}

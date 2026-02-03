const API_BASE_URL = 'http://localhost:8080/api';

/**
 * Evaluate resume text via backend API
 */
export async function evaluateResume(resumeText) {
    const response = await fetch(`${API_BASE_URL}/resume/evaluate`, {
        method: 'POST',
        headers: {
            'Content-Type': 'application/json',
        },
        body: JSON.stringify({
            resumeText: resumeText,
            jobRole: 'Backend Developer'
        }),
    });

    if (!response.ok) {
        const error = await response.json();
        throw new Error(error.error || 'Failed to evaluate resume');
    }

    return await response.json();
}

/**
 * Check API health
 */
export async function checkHealth() {
    const response = await fetch(`${API_BASE_URL}/health`);
    return await response.json();
}

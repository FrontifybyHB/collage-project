import { useState } from 'react';
import './App.css';
import UploadZone from './components/UploadZone';
import ScoreCard from './components/ScoreCard';
import ScoreBreakdown from './components/ScoreBreakdown';
import ExplanationList from './components/ExplanationList';
import LoadingSpinner from './components/LoadingSpinner';
import { evaluateResume } from './services/api';

function App() {
  const [loading, setLoading] = useState(false);
  const [scoreData, setScoreData] = useState(null);
  const [error, setError] = useState(null);

  const handleFileUpload = async (file) => {
    setLoading(true);
    setError(null);
    setScoreData(null);

    try {
      // Read file content
      const text = await file.text();
      
      // Call API
      const response = await evaluateResume(text);
      setScoreData(response);
    } catch (err) {
      setError(err.message || 'Failed to evaluate resume. Please try again.');
      console.error('Error:', err);
    } finally {
      setLoading(false);
    }
  };

  const handleReset = () => {
    setScoreData(null);
    setError(null);
  };

  return (
    <div className="app">
      <header className="app-header">
        <div className="header-content">
          <h1>🎯 Resume Shortlisting Engine</h1>
          <p>Upload your resume and get instant, explainable scoring</p>
        </div>
      </header>

      <main className="app-main">
        {!scoreData && !loading && (
          <UploadZone onFileUpload={handleFileUpload} />
        )}

        {loading && <LoadingSpinner />}

        {error && (
          <div className="error-message">
            <span className="error-icon">⚠️</span>
            <p>{error}</p>
            <button onClick={handleReset} className="btn-secondary">
              Try Again
            </button>
          </div>
        )}

        {scoreData && !loading && (
          <div className="results-container">
            <div className="results-header">
              <h2>Evaluation Results</h2>
              <button onClick={handleReset} className="btn-secondary">
                Upload Another Resume
              </button>
            </div>

            <div className="candidate-info">
              <h3>📋 Candidate Information</h3>
              <div className="info-grid">
                <div className="info-item">
                  <span className="info-label">Name:</span>
                  <span className="info-value">{scoreData.candidate.name}</span>
                </div>
                <div className="info-item">
                  <span className="info-label">Email:</span>
                  <span className="info-value">{scoreData.candidate.email}</span>
                </div>
                <div className="info-item">
                  <span className="info-label">Experience:</span>
                  <span className="info-value">{scoreData.candidate.yearsOfExperience} years</span>
                </div>
                <div className="info-item">
                  <span className="info-label">Education:</span>
                  <span className="info-value">{scoreData.candidate.education}</span>
                </div>
              </div>
            </div>

            <ScoreCard 
              totalScore={scoreData.totalScore}
              maxScore={scoreData.maxTotalScore}
              percentage={scoreData.percentage}
            />

            <ScoreBreakdown scores={scoreData.scores} />

            <ExplanationList explanations={scoreData.explanations} />
          </div>
        )}
      </main>

      <footer className="app-footer">
        <p>Powered by Explainable AI • Built with Java & React</p>
      </footer>
    </div>
  );
}

export default App;

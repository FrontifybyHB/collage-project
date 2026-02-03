import './ScoreBreakdown.css';

function ScoreBreakdown({ scores }) {
    const scoreItems = [
        { key: 'skill', label: 'Skills', icon: '💼' },
        { key: 'experience', label: 'Experience', icon: '📅' },
        { key: 'education', label: 'Education', icon: '🎓' },
        { key: 'certification', label: 'Certifications', icon: '📜' }
    ];

    const getProgressPercentage = (score, maxScore) => {
        return (score / maxScore) * 100;
    };

    return (
        <div className="score-breakdown">
            <h3>📊 Score Breakdown</h3>
            <div className="breakdown-grid">
                {scoreItems.map(item => {
                    const scoreData = scores[item.key];
                    const percentage = getProgressPercentage(scoreData.score, scoreData.maxScore);

                    return (
                        <div key={item.key} className="breakdown-item">
                            <div className="breakdown-header">
                                <span className="breakdown-icon">{item.icon}</span>
                                <span className="breakdown-label">{item.label}</span>
                                <span className="breakdown-score">
                                    {scoreData.score}/{scoreData.maxScore}
                                </span>
                            </div>
                            <div className="progress-bar">
                                <div
                                    className="progress-fill"
                                    style={{
                                        width: `${percentage}%`,
                                        backgroundColor: percentage >= 80 ? '#10B981' : percentage >= 60 ? '#F59E0B' : '#EF4444'
                                    }}
                                />
                            </div>
                            <div className="breakdown-percentage">{percentage.toFixed(0)}%</div>
                        </div>
                    );
                })}
            </div>
        </div>
    );
}

export default ScoreBreakdown;

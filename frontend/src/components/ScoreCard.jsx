import { useEffect, useState } from 'react';
import './ScoreCard.css';

function ScoreCard({ totalScore, maxScore, percentage }) {
    const [animatedScore, setAnimatedScore] = useState(0);

    useEffect(() => {
        // Animate score counting up
        let start = 0;
        const duration = 2000; // 2 seconds
        const increment = totalScore / (duration / 16); // 60fps

        const timer = setInterval(() => {
            start += increment;
            if (start >= totalScore) {
                setAnimatedScore(totalScore);
                clearInterval(timer);
            } else {
                setAnimatedScore(Math.floor(start));
            }
        }, 16);

        return () => clearInterval(timer);
    }, [totalScore]);

    const getScoreColor = () => {
        if (percentage >= 80) return '#10B981'; // Green
        if (percentage >= 60) return '#F59E0B'; // Amber
        return '#EF4444'; // Red
    };

    const getScoreLabel = () => {
        if (percentage >= 80) return 'Excellent Match! 🎉';
        if (percentage >= 60) return 'Good Match 👍';
        return 'Needs Improvement 📈';
    };

    return (
        <div className="score-card">
            <h3>Overall Score</h3>
            <div className="score-circle" style={{ borderColor: getScoreColor() }}>
                <div className="score-value" style={{ color: getScoreColor() }}>
                    {animatedScore}
                    <span className="score-max">/{maxScore}</span>
                </div>
                <div className="score-percentage" style={{ color: getScoreColor() }}>
                    {percentage.toFixed(1)}%
                </div>
            </div>
            <div className="score-label" style={{ color: getScoreColor() }}>
                {getScoreLabel()}
            </div>
        </div>
    );
}

export default ScoreCard;

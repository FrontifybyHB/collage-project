import './ExplanationList.css';

function ExplanationList({ explanations }) {
    return (
        <div className="explanation-list">
            <h3>💡 Detailed Explanation</h3>
            <p className="explanation-intro">
                Here's why this score was given - complete transparency in every decision:
            </p>
            <div className="explanations">
                {explanations.map((explanation, index) => (
                    <div key={index} className="explanation-card">
                        <div className="explanation-number">{index + 1}</div>
                        <div className="explanation-text">{explanation}</div>
                    </div>
                ))}
            </div>
        </div>
    );
}

export default ExplanationList;

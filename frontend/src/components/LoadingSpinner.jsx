import './LoadingSpinner.css';

function LoadingSpinner() {
    return (
        <div className="loading-container">
            <div className="spinner"></div>
            <h3>Analyzing Resume...</h3>
            <p>Evaluating skills, experience, education, and certifications</p>
        </div>
    );
}

export default LoadingSpinner;

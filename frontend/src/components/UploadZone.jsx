import { useState } from 'react';
import './UploadZone.css';

function UploadZone({ onFileUpload }) {
    const [isDragging, setIsDragging] = useState(false);

    const handleDragOver = (e) => {
        e.preventDefault();
        setIsDragging(true);
    };

    const handleDragLeave = () => {
        setIsDragging(false);
    };

    const handleDrop = (e) => {
        e.preventDefault();
        setIsDragging(false);

        const files = e.dataTransfer.files;
        if (files.length > 0) {
            handleFile(files[0]);
        }
    };

    const handleFileInput = (e) => {
        const files = e.target.files;
        if (files.length > 0) {
            handleFile(files[0]);
        }
    };

    const handleFile = (file) => {
        // Validate file type
        if (!file.name.endsWith('.txt')) {
            alert('Please upload a .txt file');
            return;
        }

        onFileUpload(file);
    };

    return (
        <div
            className={`upload-zone ${isDragging ? 'dragging' : ''}`}
            onDragOver={handleDragOver}
            onDragLeave={handleDragLeave}
            onDrop={handleDrop}
        >
            <div className="upload-icon">📄</div>
            <h2>Upload Your Resume</h2>
            <p>Drag and drop your resume here, or click to browse</p>
            <p className="file-info">Supported format: .txt</p>

            <input
                type="file"
                id="file-input"
                accept=".txt"
                onChange={handleFileInput}
                style={{ display: 'none' }}
            />

            <label htmlFor="file-input" className="btn-primary">
                Choose File
            </label>
        </div>
    );
}

export default UploadZone;

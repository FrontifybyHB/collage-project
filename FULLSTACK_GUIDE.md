# 🚀 Full-Stack Resume Shortlisting Application

## Quick Start Guide

### Prerequisites
1. **Java 17+** installed
2. **Maven** installed
3. **Node.js 18+** and npm installed

### Running the Application

#### 1. Start the Backend (Spring Boot API)
```bash
cd /Users/himanshu/Documents/Collage/resume-shortlisting-engine

# Using Maven
mvn spring-boot:run

# Backend will start on http://localhost:8080
```

#### 2. Start the Frontend (React + Vite)
```bash
cd frontend

# If not already installed
npm install

# Start dev server
npm run dev

# Frontend will start on http://localhost:5173
```

#### 3. Open in Browser
Navigate to: **http://localhost:5173**

---

## How to Use

1. **Upload Resume**: Drag and drop a `.txt` resume file or click to browse
2. **Wait for Analysis**: The system evaluates skills, experience, education, and certifications
3. **View Results**: 
   - Overall score with percentage
   - Detailed breakdown by category
   - Complete explanations for each score

---

## API Endpoints

### Health Check
```bash
GET http://localhost:8080/api/health
```

### Evaluate Resume
```bash
POST http://localhost:8080/api/resume/evaluate
Content-Type: application/json

{
  "resumeText": "Name: John Doe\nSkills: Java, Spring Boot...",
  "jobRole": "Backend Developer"
}
```

---

## Project Structure

```
resume-shortlisting-engine/
├── backend (Spring Boot)
│   ├── src/com/resume/
│   │   ├── ResumeApplication.java
│   │   ├── controller/
│   │   ├── service/
│   │   ├── dto/
│   │   └── config/
│   └── pom.xml
│
├── frontend (React + Vite)
│   ├── src/
│   │   ├── App.jsx
│   │   ├── components/
│   │   │   ├── UploadZone.jsx
│   │   │   ├── ScoreCard.jsx
│   │   │   ├── ScoreBreakdown.jsx
│   │   │   ├── ExplanationList.jsx
│   │   │   └── LoadingSpinner.jsx
│   │   └── services/
│   │       └── api.js
│   └── package.json
│
└── Original Java Engine
    ├── model/
    ├── rules/
    ├── engine/
    └── parser/
```

---

## Features

### ✨ Frontend
- 🎨 Beautiful gradient UI with animations
- 📤 Drag-and-drop file upload
- 📊 Animated score display with circular progress
- 📈 Color-coded progress bars for each category
- 💡 Detailed explanations for transparency
- 📱 Fully responsive design

### ⚙️ Backend
- 🔌 RESTful API with Spring Boot
- 🔄 CORS enabled for frontend integration
- 📝 Clean DTO pattern
- 🎯 Service layer wrapping existing scoring engine
- ✅ Error handling and validation

---

## Sample Resume Format

Create a `.txt` file with this format:

```
Name: John Doe
Email: john@example.com

EXPERIENCE: 5 years

EDUCATION: B.Tech

SKILLS: Java (Expert), Spring Boot (Intermediate), SQL (Intermediate)

CERTIFICATIONS: AWS Certified Developer

SUMMARY
Your professional summary here...
```

---

## Troubleshooting

### Backend won't start
- Ensure Java 17+ is installed: `java -version`
- Check if port 8080 is available
- Run `mvn clean install` first

### Frontend won't start
- Ensure Node.js is installed: `node -v`
- Delete `node_modules` and run `npm install` again
- Check if port 5173 is available

### CORS errors
- Ensure backend is running on port 8080
- Check `CorsConfig.java` allows your frontend port

---

## Tech Stack

**Backend:**
- Java 17
- Spring Boot 3.2.1
- Maven

**Frontend:**
- React 18
- Vite
- Vanilla CSS (no frameworks)

**Original Engine:**
- Pure Java
- Rule Engine pattern
- Stream API

---

## For Your Presentation

### Demo Flow
1. Show the beautiful landing page
2. Upload a sample resume
3. Watch the loading animation
4. Reveal the animated score
5. Scroll through the breakdown
6. Highlight the explanations

### Key Talking Points
- "Full-stack application with modern tech"
- "Beautiful, responsive UI"
- "Real-time scoring with explanations"
- "Enterprise-ready architecture"

---

**Enjoy your full-stack Resume Shortlisting Engine! 🎉**

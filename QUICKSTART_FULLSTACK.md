# 🚀 Quick Start - Full-Stack Resume Shortlisting Application

## What You Have Now

✅ **Backend**: Spring Boot REST API (Java)  
✅ **Frontend**: Beautiful React UI with animations  
✅ **Integration**: Complete end-to-end flow  

---

## Run the Application

### Step 1: Install Prerequisites (One-Time Setup)

```bash
# Install Java 17+
brew install openjdk@17

# Install Maven
brew install maven

# Verify installations
java -version   # Should show 17+
mvn -version    # Should show Maven
```

### Step 2: Start Backend (Terminal 1)

```bash
cd /Users/himanshu/Documents/Collage/resume-shortlisting-engine
mvn spring-boot:run
```

Wait for: `🚀 Resume Shortlisting API is running!`

### Step 3: Start Frontend (Terminal 2)

```bash
cd /Users/himanshu/Documents/Collage/resume-shortlisting-engine/frontend
npm run dev
```

### Step 4: Open Browser

Navigate to: **http://localhost:5173**

---

## How to Use

1. **Upload Resume**: Drag `.txt` file or click "Choose File"
2. **Wait**: Loading animation while processing
3. **View Results**:
   - Animated overall score
   - Category breakdown with progress bars
   - Detailed explanations

---

## Sample Resume Format

Create a `.txt` file:

```
Name: John Doe
Email: john@example.com

EXPERIENCE: 5 years

EDUCATION: B.Tech

SKILLS: Java (Expert), Spring Boot (Intermediate), SQL (Intermediate)

CERTIFICATIONS: AWS Certified Developer

SUMMARY
Your summary here...
```

---

## Troubleshooting

**Backend won't start?**
- Ensure Java 17+ installed: `java -version`
- Install Maven: `brew install maven`

**Frontend won't start?**
- Run `npm install` in frontend folder first
- Ensure Node.js installed: `node -v`

**Can't upload file?**
- Ensure backend is running on port 8080
- Check file is `.txt` format

---

## For Your Presentation

### Demo Flow (5 minutes)
1. Show landing page (beautiful gradient UI)
2. Upload sample resume
3. Show loading animation
4. Reveal animated score
5. Scroll through breakdown
6. Highlight explanations

### One-Liner Pitch
> "A full-stack Resume Shortlisting Application with Spring Boot backend and React frontend, featuring explainable AI and beautiful animations."

---

## Documentation

- **FULLSTACK_GUIDE.md** - Complete technical guide
- **walkthrough.md** - Detailed walkthrough with screenshots
- **PRESENTATION_GUIDE.md** - PPT slides and Q&A prep

---

**You're ready to impress! 🎉**

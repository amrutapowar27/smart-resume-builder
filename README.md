# Smart Resume Builder & Management System

Smart Resume Builder is a full-stack web application designed to help students create professional resumes and provide an Admin / Recruiter Panel for managing student and recruitment-related information.

The project is organized into three main technical components:

- **Frontend:** React + Vite
- **Backend:** Java + Spring Boot
- **AI Services:** Python + FastAPI

## Main Panels

The application contains two main panels:

### 1. Student Panel

The Student Panel is designed for students who want to create and manage their resumes.

Features:
- Create and manage resumes.
- Generate professional resumes.
- Use AI-assisted resume-related features.
- Generate and download resumes in PDF format.
- Manage student profile information.

### 2. Admin / Recruiter Panel

The Admin / Recruiter Panel is designed for administrators and recruiters to access management features.

Features:
- Access the admin/recruiter dashboard.
- Manage student-related information.
- Access job-related management features.
- View student rankings and related information.

*The availability of individual features depends on the implemented modules and backend integrations.*

## Project Architecture

The project consists of three runnable components:

| Component | Technology | Port |
|---|---|---|
| Frontend | React, Vite | 5173 |
| Backend | Java, Spring Boot | 8081 |
| AI Services | Python, FastAPI | 8000 |

## Technology Stack

**Frontend**
- React.js
- Vite
- JavaScript
- HTML
- CSS

**Backend**
- Java
- Spring Boot
- Maven
- MongoDB

**AI Services**
- Python
- FastAPI
- AI-based resume services
- PDF generation

## Project Structure

```text
Smart-Resume-Builder/
│
├── Frontend/
│
├── smart-resume-builder/
│   └── smart-resume-builder/
│
├── AI Services Module/
│   └── AI Services Module/
│
├── .env.example
├── .gitignore
└── README.md
```

## Prerequisites

Make sure the following tools are installed:

- Java JDK
- Node.js and npm
- Python
- MongoDB
- Git

## Getting Started

### 1. Clone the Repository

```bash
git clone https://github.com/amrutapowar27/smart-resume-builder.git
cd smart-resume-builder
```

### 2. Configure Environment Variables

Refer to `.env.example` for the required environment variables.

Configure the following values in your local environment:

| Variable | Purpose |
|---|---|
| `VITE_BACKEND_BASE_URL` | Spring Boot backend URL |
| `VITE_AI_BASE_URL` | FastAPI service URL |
| `MONGODB_URI` | MongoDB connection string |
| `JWT_SECRET` | JWT signing secret |
| `AI_SERVICE_URL` | AI service URL used by the backend |
| `AI_ALLOWED_ORIGINS` | Allowed frontend origins for CORS |

For local development, use the following URLs:

```text
Frontend: http://localhost:5173
Backend:  http://localhost:8081
AI:       http://localhost:8000
```

Keep real passwords, database credentials, and secret keys in local environment variables. Never commit them to GitHub.

### 3. Start the AI Services

Open a terminal:

```powershell
cd "AI Services Module\AI Services Module"

python -m venv venv
.\venv\Scripts\Activate.ps1

pip install -r requirements.txt

uvicorn app.main:app --reload --port 8000
```

API documentation:

```text
http://localhost:8000/docs
```

### 4. Start the Spring Boot Backend

Open another terminal:

```powershell
cd "smart-resume-builder\smart-resume-builder"
```

Set your local environment variables:

```powershell
$env:MONGODB_URI="your_mongodb_connection_string"
$env:JWT_SECRET="your_secure_jwt_secret"
$env:AI_SERVICE_URL="http://localhost:8000"
```

Run the backend:

```powershell
.\mvnw.cmd spring-boot:run
```

Backend:

```text
http://localhost:8081
```

### 5. Start the Frontend

Open another terminal:

```powershell
cd Frontend
npm install
```

Create a local `Frontend/.env` file if custom URLs are required:

```env
VITE_BACKEND_BASE_URL=http://localhost:8081
VITE_AI_BASE_URL=http://localhost:8000
```

Start the development server:

```bash
npm run dev
```

Frontend:

```text
http://localhost:5173
```

## Integration

The three components communicate as follows:

- The React frontend communicates with the Spring Boot backend.
- The Spring Boot backend uses MongoDB for data storage.
- The backend communicates with the FastAPI service for supported AI and PDF-related operations.
- The frontend uses the configured API URLs to connect to the backend and AI services.

## Future Enhancements

- Improve resume customization options.
- Enhance AI-assisted resume features.
- Add more student and recruiter management capabilities.
- Improve application performance and user experience.

## Learning Outcomes

Working on this project provides practical experience with:

- Full-stack application development.
- Java and Spring Boot backend development.
- React frontend development.
- MongoDB database integration.
- Python FastAPI services.
- API integration between multiple technologies.
- Git and GitHub collaboration.

## Repository

GitHub: https://github.com/amrutapowar27/smart-resume-builder

---

**Smart Resume Builder**  
A full-stack project focused on simplifying resume creation for students and supporting recruitment-related management through an Admin / Recruiter Panel.

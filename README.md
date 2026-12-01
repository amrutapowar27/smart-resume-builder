# Smart Resume Builder

This workspace is now organized as one project with three runnable parts:

- `Frontend` - React/Vite UI on port `5173`
- `smart-resume-builder/smart-resume-builder` - Spring Boot backend on port `8081`
- `AI Services Module/AI Services Module` - FastAPI AI/PDF service on port `8000`

## Local Setup

Copy `.env.example` values into your local environment if you need custom URLs.

### 1. Start the AI service

```powershell
cd "AI Services Module\AI Services Module"
.\venv\Scripts\Activate.ps1
uvicorn app.main:app --reload --port 8000
```

Swagger: `http://localhost:8000/docs`

### 2. Start the Spring Boot backend

Set `MONGODB_URI` to your MongoDB connection string, then run:

```powershell
cd "smart-resume-builder\smart-resume-builder"
.\mvnw.cmd spring-boot:run
```

Backend: `http://localhost:8081`

### 3. Start the frontend

```powershell
cd Frontend
npm install
npm run dev
```

Frontend: `http://localhost:5173`

## Integration Notes

The frontend reads:

- `VITE_BACKEND_BASE_URL` for Spring Boot APIs
- `VITE_AI_BASE_URL` for FastAPI AI APIs

The Spring Boot backend reads:

- `AI_SERVICE_URL` when exporting resumes through the AI PDF service
- `MONGODB_URI` for database connection

The AI service reads:

- `AI_ALLOWED_ORIGINS` for browser CORS access

Avoid committing real database passwords. Put them in local environment variables instead.

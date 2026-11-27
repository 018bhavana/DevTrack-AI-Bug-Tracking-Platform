# DevTrack — AI-Powered Bug Tracking Platform

A runnable full-stack starter project using Java 17, Spring Boot, MySQL, vanilla HTML/CSS/JS, Python, Flask and Scikit-learn.

## Fastest run (recommended): Docker Desktop
1. Install and start **Docker Desktop**.
2. Extract this ZIP folder.
3. Open a terminal (PowerShell) inside the `devtrack-ai` folder.
4. Run: `docker compose up --build`
5. Wait until the backend starts, then open **http://localhost:8080**.
6. Register an account and create a project before reporting bugs.

The first build needs internet access to download Maven and Docker dependencies. Initial ML model training happens automatically when the Python service starts. MySQL data is persisted in the `mysql_data` Docker volume.

## Local run without Docker
Requirements: Java 17+, Maven 3.9+, MySQL 8+, Python 3.11+.

1. Create a MySQL database named `devtrack` (or let the JDBC URL create it) and set environment variables if needed:
   - `DB_URL=jdbc:mysql://localhost:3306/devtrack?createDatabaseIfNotExist=true&useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC`
   - `DB_USER=root`
   - `DB_PASSWORD=your_mysql_password`
2. Start the ML service in one terminal:
   ```powershell
   cd ml-service
   py -m venv .venv
   .venv\Scripts\activate
   pip install -r requirements.txt
   python app.py
   ```
3. Start the Spring Boot app in another terminal:
   ```powershell
   cd backend
   mvn spring-boot:run
   ```
4. Visit http://localhost:8080.

## Features
- Register, login and logout (server-side session; BCrypt password hashing)
- Create, list, update and delete projects
- Create, list, update and delete bug reports
- Dashboard counts and severity breakdown
- Search and filter bugs by status and severity
- ML severity prediction using TF-IDF + Logistic Regression
- Similarity-based duplicate detection using TF-IDF cosine similarity
- Responsive dashboard UI

## API overview
- `POST /api/auth/register`, `POST /api/auth/login`, `GET /api/auth/me`, `POST /api/auth/logout`
- `GET/POST /api/projects`, `PUT/DELETE /api/projects/{id}`
- `GET/POST /api/bugs`, `PUT/DELETE /api/bugs/{id}`
- `POST /api/bugs/predict`, `POST /api/bugs/duplicate-check`
- `GET /api/dashboard`
- ML health: `GET http://localhost:5001/health`

## Notes / limitations
- The ML service uses a small illustrative labelled dataset included in `ml-service/app.py`. It demonstrates a real Scikit-learn training and inference pipeline, but it is not production-grade. Replace the starter examples with a larger, reviewed historical bug dataset and evaluate precision/recall before making operational decisions.
- Duplicate detection compares new reports with the starter reference corpus, not yet with all persisted bug reports. Extend it to vectorize stored bug descriptions for project-wide duplicate matching.
- This is a portfolio/demo application. For production, add role-based authorization, CSRF protection, rate limiting, audit logs, secrets management, migrations and automated tests.
- Default Docker MySQL credentials are `root/root` for local development only. Change them before deployment.

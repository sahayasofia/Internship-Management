# 🎓 InternSphere — Student Internship Management Portal

InternSphere is a full-stack internship management system that connects students with internship opportunities and gives administrators the tools to publish internships, review applications and keep students informed.

It is built with **React (Vite)** on the frontend, **Spring Boot** on the backend, **MySQL** for data and **Cloudinary** for resume storage.

---

## 🌐 Live Demo

| | Link |
|---|---|
| 🎓 **Website** | **https://internshipmanagement-delta.vercel.app** |
| 👤 Student sign-up | https://internshipmanagement-delta.vercel.app/register |
| 👨‍💼 Admin login | https://internshipmanagement-delta.vercel.app/admin/login |
| ⚙️ Backend API (health check) | https://internship-management-x748.onrender.com/api/health |

Hosted on **Vercel** (frontend), **Render** (Spring Boot API, Docker) and **Aiven** (MySQL), with resumes on **Cloudinary**.

> The backend runs on Render's free plan, which sleeps after about 15 minutes without visitors. The first visit after that can take up to a minute or two while it wakes up; the site shows *"Waking up the server…"* and continues automatically.

---

## 📸 Screenshots

| Landing page | Student dashboard |
|---|---|
| ![Landing Page](screenshots/landing-page.png) | ![Student Dashboard](screenshots/student-dashboard.png) |

| Browse internships | Internship details |
|---|---|
| ![Browse Internships](screenshots/browse-internships.png) | ![Internship Details](screenshots/internship-details.png) |

| Student profile | Notifications |
|---|---|
| ![Student Profile](screenshots/profile.png) | ![Notifications](screenshots/notification.png) |

| Admin dashboard | Manage internships |
|---|---|
| ![Admin Dashboard](screenshots/admin-dashboard.png) | ![Manage Internships](screenshots/manage-internships.png) |

---

## ✨ Features

### Public visitors
- Browse, search and filter internships (by keyword, location, remote)
- View internship details
- About, Contact and Support pages
- Registration is required before applying

### Students
- Register and log in
- Build a profile: college, degree, graduation year, skills, bio and education history
- Profile completion tracker
- Upload a PDF resume (stored on Cloudinary, max 5 MB)
- Recommended internships and a skill-match score for each internship
- Save internships for later
- Apply for internships (duplicate applications are blocked)
- Track application status: **Pending → Shortlisted → Accepted / Rejected**
- In-portal notifications and email updates
- Account settings and password change

### Administrators
- Separate admin login (`/admin/login`)
- Dashboard with totals, charts, recent applications, students and internships
- Create, edit and delete internships
- View students, their profiles and resumes
- Review applications and update their status (the student is notified in the portal and by email)
- Admin profile, password change and portal settings

---

## ⚙ Technology Stack

| Layer | Technologies |
|---|---|
| Frontend | React 19, Vite, React Router, Axios, Tailwind CSS, Lucide icons, Recharts, React Hook Form + Yup, React Hot Toast, Outfit font |
| Backend | Java 17, Spring Boot 3.5, Spring Web, Spring Data JPA (Hibernate), Spring Security, JWT (jjwt), Bean Validation, Java Mail Sender, Thymeleaf (email templates) |
| Database | MySQL 8 |
| File storage | Cloudinary |
| Tools | Maven Wrapper, npm, Git, Postman, MySQL Workbench |

---

## 🏗 Architecture

```
 React + Vite (port 5173)
          │  REST / JSON (Axios)
          ▼
 Spring Boot API (port 8081)  ──►  Gmail SMTP (email notifications)
          │                  ──►  Cloudinary (resume PDFs)
          ▼
 MySQL (internship_portal_db)
```

---

## 📁 Project Structure

```
Internship-Management/
├── backend/                      Spring Boot application
│   ├── src/main/java/com/shriya/backend/
│   │   ├── config/               Security, CORS, Cloudinary, admin seeding
│   │   ├── controller/           REST controllers
│   │   ├── dto/                  Request / response objects
│   │   ├── entity/               JPA entities
│   │   ├── enums/                Role, ApplicationStatus, InternshipStatus
│   │   ├── repository/           Spring Data repositories
│   │   ├── security/             JWT service
│   │   └── service/              Business logic and email
│   ├── src/main/resources/
│   │   ├── application.properties
│   │   └── templates/email/      Thymeleaf email templates
│   ├── Dockerfile
│   └── mvnw / mvnw.cmd           Maven Wrapper (no Maven install needed)
├── frontend/                     React + Vite application
│   ├── src/
│   │   ├── components/           UI, layout, dashboard and admin components
│   │   ├── layouts/              Public, student and admin layouts
│   │   ├── pages/                public/, auth/, student/, admin/
│   │   └── services/             Axios API clients
│   └── package.json
├── screenshots/
├── internship_portal_db.sql      Database schema and sample data
└── README.md
```

---

## 🚀 Running Locally

### Prerequisites
- **Java 17** or later
- **Node.js 18** or later and npm
- **MySQL 8** running locally
- A **Cloudinary** account (only needed for resume upload)
- A **Gmail app password** (only needed for email notifications)

### 1. Clone the repository

```bash
git clone https://github.com/sahayasofia/Internship-Management.git
cd Internship-Management
```

### 2. Create the database

Import the included dump. It creates `internship_portal_db` with tables and sample data:

```bash
mysql -u root -p -e "source internship_portal_db.sql"
```

You can also open the file in MySQL Workbench and run it there. Hibernate (`ddl-auto=update`) keeps the schema in sync after that.

### 3. Start the backend

The backend reads its settings from environment variables. Set them in the **same terminal** you start it from.

**Windows (Command Prompt):**

```bat
cd backend

set DB_URL=jdbc:mysql://localhost:3306/internship_portal_db
set DB_USERNAME=root
set DB_PASSWORD=your-mysql-password
set MAIL_USERNAME=your-gmail@gmail.com
set MAIL_PASSWORD=your-gmail-app-password
set CLOUDINARY_CLOUD_NAME=your-cloud-name
set CLOUDINARY_API_KEY=your-api-key
set CLOUDINARY_API_SECRET=your-api-secret

mvnw.cmd spring-boot:run
```

**Windows (PowerShell):** use `$env:DB_URL = "..."` instead of `set`, then run `.\mvnw.cmd spring-boot:run`.

**macOS / Linux / Git Bash:** use `export DB_URL="..."`, then run `./mvnw spring-boot:run`.

The API starts on **http://localhost:8081**. You can change the port with the `PORT` variable.

> If you don't need email or resume upload, you can set the `MAIL_*` and `CLOUDINARY_*` variables to placeholder values such as `dummy`. The backend still starts; emails are skipped and resume upload returns an error.

### 4. Start the frontend

Create `frontend/.env.local` (git ignores it) so the frontend talks to your local backend:

```env
VITE_API_URL=http://localhost:8081/api
```

Then run:

```bash
cd frontend
npm install
npm run dev
```

Open **http://localhost:5173**.

> Without `VITE_API_URL`, the frontend uses `http://localhost:8081/api`.

### 5. Log in

| Role | Where | Credentials |
|---|---|---|
| Admin | http://localhost:5173/admin/login | `ADMIN_EMAIL` / `ADMIN_PASSWORD` (see below) |
| Student | http://localhost:5173/register | Register a new account |

On an empty database, `AdminSeeder` creates the admin account from `ADMIN_EMAIL` (default `admin@internsphere.com`) and `ADMIN_PASSWORD`. If `ADMIN_PASSWORD` is not set, a random password is printed once in the backend log. An existing admin is never changed, so a password changed in the admin profile stays changed.

---

## 🔐 Environment Variables

### Backend

| Variable | Required | Description |
|---|---|---|
| `DB_URL` | Yes | JDBC URL, e.g. `jdbc:mysql://localhost:3306/internship_portal_db` |
| `DB_USERNAME` | Yes | MySQL user |
| `DB_PASSWORD` | Yes | MySQL password |
| `MAIL_USERNAME` | Yes* | Gmail address used to send emails |
| `MAIL_PASSWORD` | Yes* | Gmail **app password** (not your normal password) |
| `CLOUDINARY_CLOUD_NAME` | Yes* | Cloudinary cloud name |
| `CLOUDINARY_API_KEY` | Yes* | Cloudinary API key |
| `CLOUDINARY_API_SECRET` | Yes* | Cloudinary API secret (must belong to the same key) |
| `JWT_SECRET` | Cloud | Token signing secret, at least 32 characters (a local-only default is built in) |
| `CORS_ALLOWED_ORIGINS` | Cloud | Allowed frontend origins, comma-separated (default `http://localhost:5173,https://*.vercel.app`) |
| `ADMIN_EMAIL` | No | First admin account (default `admin@internsphere.com`) |
| `ADMIN_PASSWORD` | Cloud | Password for that admin; random and logged once if empty |
| `MAIL_HOST` / `MAIL_PORT` | No | SMTP server (default `smtp.gmail.com` / `587`) |
| `PORT` | No | Server port (default `8081`) |
| `SPRING_PROFILES_ACTIVE` | No | Spring profile (default `local`) |

\* Must be set for the backend to start; placeholder values work if you don't use that feature.

### Frontend

| Variable | Description |
|---|---|
| `VITE_API_URL` | Base URL of the backend API, e.g. `http://localhost:8081/api` |

**Never commit real passwords or API keys.** Keep them in environment variables or in git-ignored files such as `frontend/.env.local`.

---

## 📡 API Overview

All endpoints are under `/api`.

| Area | Endpoints |
|---|---|
| Public | `GET /health`, `GET /public/stats` |
| Auth | `POST /auth/register`, `POST /auth/login` |
| Internships | `GET /internships`, `GET /internships/{id}`, `GET /internships/search`, `GET /internships/location`, `GET /internships/remote`, `GET /internships/latest`, `GET /internships/count`, `GET /internships/recommended/{userId}`, `GET /internships/{internshipId}/match/{userId}`, `POST /internships`, `PUT /internships/{id}`, `DELETE /internships/{id}` |
| Applications | `POST /applications`, `GET /applications`, `GET /applications/user/{userId}`, `GET /applications/user/{userId}/summary`, `GET /applications/filter`, `PUT /applications/{id}/status` |
| Student profile | `GET/POST/PUT /profile/{userId}`, `GET /profile/{userId}/completion` |
| Resume | `POST /resume/upload/{userId}` (multipart, field `file`, PDF only) |
| Saved internships | `POST /saved`, `GET /saved/user/{userId}`, `GET /saved/check/{userId}/{internshipId}`, `DELETE /saved/{userId}/{internshipId}` |
| Notifications | `POST /notifications`, `GET /notifications/user/{userId}`, `GET /notifications/count/{userId}`, `PUT /notifications/{id}/read` |
| Users | `GET/PUT /users/{userId}`, `PUT /users/{userId}/password` |
| Admin | `GET /admin/dashboard`, `GET /admin/analytics`, `GET /admin/students`, `GET /admin/students/{id}`, `PUT /admin/applications/{id}/status`, `GET/PUT /admin/profile/{id}`, `PUT /admin/change-password/{id}`, `GET/PUT /admin/settings` |

---

## 📊 Application Workflow

```
Register → Log in → Complete profile → Upload resume → Browse internships
   → Save / Apply → Admin reviews → Status updated → Student notified (portal + email)
```

---

## ☁ Deployment

The system is deployed in the cloud:

| Part | Platform | Live |
|---|---|---|
| Frontend | Vercel | https://internshipmanagement-delta.vercel.app |
| Backend API | Render (Docker) | https://internship-management-x748.onrender.com |
| Database | Aiven for MySQL | – |
| Resume files | Cloudinary | – |

Pushing to `main` redeploys the frontend and backend automatically.

Deployment files: [`vercel.json`](vercel.json), [`render.yaml`](render.yaml), [`backend/Dockerfile`](backend/Dockerfile), [`database/sample-internships.sql`](database/sample-internships.sql) (sample internships, safe to import) and [`database/cloud-import.sql`](database/cloud-import.sql) (full dump; replaces all data).

👉 Follow the step-by-step guide in **[DEPLOYMENT.md](DEPLOYMENT.md)**.

---

## 🔐 Security

- Login returns a **JWT** that is checked on every API request (Spring Security filter, stateless sessions).
- **Role-based access:** admin APIs require the `ADMIN` role; browsing internships is public.
- **Data ownership:** students can only read and change their own data (`{userId}` in a URL must match the logged-in user).
- Secrets (database, JWT, SMTP, Cloudinary, admin password) come only from environment variables.

---

## ⚠ Known Limitations

- The JWT is stored in `localStorage`; an HttpOnly cookie would be more resistant to XSS.
- No automated tests yet.

---

## 🔮 Future Enhancements

- Employer / company portal and company logo upload
- Student profile photo stored on the server
- Projects, certifications and experience sections
- Interview scheduling
- Resume builder
- Advanced analytics

---

## 👩‍💻 Credits

Originally created by **Shriya Kushte** ([GitHub](https://github.com/shriyakushte28-lgtm)), with later fixes and improvements in this repository.

---

## 📄 License

This project is released under the **MIT License**.

# ☁ Deploying InternSphere to the Cloud

This guide puts the whole system online using free tiers:

```
 Students / Admins (browser)
          │
          ▼
 Vercel ── React frontend (frontend/)
          │  HTTPS + JWT
          ▼
 Render ── Spring Boot API (backend/, Docker)
          │            │              │
          ▼            ▼              ▼
   Cloud MySQL     Cloudinary     SMTP email
   (Aiven)         (resumes)      (Gmail / Brevo)
```

| Part | Service | What you need |
|---|---|---|
| Database | Aiven for MySQL (free plan) | Host, port, user, password |
| Backend API | Render web service (free plan) | This GitHub repo |
| Frontend | Vercel (Hobby plan) | This GitHub repo |
| Resume files | Cloudinary (free plan) | Cloud name, API key, API secret |
| Email | Gmail app password or Brevo SMTP | SMTP login |

Do the steps **in order**: each one gives you a value the next one needs.
Keep the values in a private note: **never commit them to git**.

---

## 1. Cloudinary (resume storage)

1. Sign up at https://cloudinary.com.
2. Open **Settings → API Keys** and note the **Cloud name**, **API Key** and **API Secret** (all three from the same row).

## 2. Cloud MySQL database (Aiven)

1. Sign up at https://aiven.io and create a **MySQL** service on the **Free** plan (pick a region close to you).
2. When it is running, open the service **Overview** and note **Host**, **Port**, **User** (`avnadmin`), **Password** and **Database** (`defaultdb`).
3. Your JDBC URL is:
   ```
   jdbc:mysql://HOST:PORT/defaultdb?sslMode=REQUIRED
   ```
4. **Sample data (optional).** The backend creates all tables itself on first start. To also load the sample internships and applications, import `database/cloud-import.sql`:
   - MySQL Workbench: new connection with the values above, **SSL → Use SSL: Require**, then *File → Run SQL Script*; or
   - command line:
     ```bash
     mysql -h HOST -P PORT -u avnadmin -p --ssl-mode=REQUIRED defaultdb < database/cloud-import.sql
     ```

Any other managed MySQL 8 (Railway, TiDB Cloud, AWS RDS…) works the same way: only the JDBC URL changes.

## 3. Backend API on Render

1. Sign up at https://render.com with your GitHub account and allow access to this repository.
2. Click **New → Blueprint**, choose this repository and the branch you deploy from. Render reads [`render.yaml`](render.yaml) and creates the `internsphere-api` service.
3. Fill in the values Render asks for:

   | Variable | Value |
   |---|---|
   | `DB_URL` | JDBC URL from step 2 |
   | `DB_USERNAME` / `DB_PASSWORD` | Database user and password |
   | `CORS_ALLOWED_ORIGINS` | Leave `https://*.vercel.app` for now; set your exact Vercel URL in step 5 |
   | `ADMIN_EMAIL` / `ADMIN_PASSWORD` | The admin login to create (use a strong password) |
   | `MAIL_USERNAME` / `MAIL_PASSWORD` | SMTP login (Gmail: address + **app password**) |
   | `CLOUDINARY_*` | Values from step 1 |

   `JWT_SECRET` is generated automatically by Render.
4. Click **Apply**. The first Docker build takes a few minutes.
5. When it is live, open `https://YOUR-SERVICE.onrender.com/api/health`: it must show `{"status":"UP"}`.

> **Free plan notes.** The service sleeps after ~15 minutes without traffic; the first request afterwards can take up to a minute while it wakes up (the frontend waits up to 60 seconds).
> Some hosts block outgoing SMTP on free plans. If emails are not sent, use an email service such as Brevo (set `MAIL_HOST`, `MAIL_PORT`, `MAIL_USERNAME`, `MAIL_PASSWORD` to its SMTP values).

## 4. Frontend on Vercel

1. Sign in at https://vercel.com with GitHub and click **Add New → Project**, then **Import** this repository.
2. **Root Directory → Edit → `frontend`**. Framework, build command and output folder come from [`frontend/vercel.json`](frontend/vercel.json).
3. **Environment Variables**:

   | Name | Value |
   |---|---|
   | `VITE_API_URL` | `https://YOUR-SERVICE.onrender.com/api` |

4. Click **Deploy** and note your address, e.g. `https://internship-management.vercel.app`.

Vercel deploys the repository's **production branch** (usually `main`). To deploy another branch, change *Project → Settings → Git → Production Branch*, or merge it into `main`.

## 5. Lock CORS to your frontend

In Render, set `CORS_ALLOWED_ORIGINS` to your exact Vercel address (no trailing slash), for example:

```
https://internship-management.vercel.app
```

Several origins can be separated with commas. Save; Render redeploys automatically.

## 6. Check everything works

- [ ] `https://YOUR-SERVICE.onrender.com/api/health` shows `{"status":"UP"}`
- [ ] The home page shows internships and statistics
- [ ] Refreshing a deep link such as `/internships` does **not** give a 404
- [ ] Register a student, log in, complete the profile
- [ ] Upload a PDF resume (Cloudinary)
- [ ] Apply for an internship
- [ ] Log in at `/admin/login` with `ADMIN_EMAIL` / `ADMIN_PASSWORD` and change the application status
- [ ] The student sees the notification (and receives the email)

After this, every `git push` redeploys the frontend (Vercel) and backend (Render) automatically.

---

## Environment variables reference

### Backend

| Variable | Required | Default | Purpose |
|---|---|---|---|
| `DB_URL` | ✔ | – | JDBC URL of the MySQL database |
| `DB_USERNAME` | ✔ | – | Database user |
| `DB_PASSWORD` | ✔ | – | Database password |
| `JWT_SECRET` | ✔ in cloud | local dev value | Token signing secret, at least 32 characters |
| `JWT_EXPIRATION_HOURS` | | `24` | How long a login stays valid |
| `CORS_ALLOWED_ORIGINS` | ✔ in cloud | `http://localhost:5173,https://*.vercel.app` | Frontend origins allowed to call the API |
| `ADMIN_EMAIL` | | `admin@internsphere.com` | First admin account (created only if missing) |
| `ADMIN_PASSWORD` | ✔ in cloud | random, printed in the log | Password for that admin |
| `MAIL_HOST` / `MAIL_PORT` | | `smtp.gmail.com` / `587` | SMTP server |
| `MAIL_USERNAME` / `MAIL_PASSWORD` | ✔ | – | SMTP login |
| `CLOUDINARY_CLOUD_NAME` / `_API_KEY` / `_API_SECRET` | ✔ | – | Resume storage |
| `JPA_DDL_AUTO` | | `update` | Hibernate schema mode |
| `PORT` | | `8081` | Set automatically by Render |

### Frontend

| Variable | Purpose |
|---|---|
| `VITE_API_URL` | Backend API base URL, ending in `/api` |

---

## Security model

- Logging in returns a **JWT**; the frontend sends it as `Authorization: Bearer …` on every request.
- **Public:** register, login, browsing and searching internships, landing-page statistics, health check.
- **Students:** only their own data: any `{userId}` in a URL must be their own, and applications/saved items are always created for the logged-in student.
- **Admins:** everything under `/api/admin/**`, creating/editing/deleting internships, all applications and status changes, sending notifications.
- An expired or invalid token returns **401** and the frontend sends the user back to the login page.

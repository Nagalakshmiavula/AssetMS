<<<<<<< HEAD
# Corporate Asset Management System

Beginner-friendly full-stack project using:
- Angular 19 Standalone Components (frontend)
- Spring Boot + Spring Security + JWT + JPA (backend)
- MySQL (database)

## Project Structure

- `frontend/` Angular app (Standalone components, plain CSS)
- `backend/` Spring Boot REST API
- `database/asset_management_db.sql` SQL tables

## Backend Setup

1. Create MySQL database and tables:
   - Run `database/asset_management_db.sql`
2. Update DB values in `backend/src/main/resources/application.properties` if needed.
3. Run Spring Boot app from IDE (main class: `AssetManagementApplication`).

Default Admin account is auto-created on backend startup:
- Email: admin@gmail.com
- Password: admin123

## Frontend Setup

1. Open terminal in `frontend`
2. Install dependencies:
   - `npm install`
3. Start frontend:
   - `npm start`
4. App runs on `http://localhost:4200`

## Main Features

- Employee registration with `PENDING` status
- Admin approval/rejection of employees
- Login with JWT token
- Admin dashboard with counts and recent tables
- Asset CRUD and search
- Manual asset assignment by admin
- Asset tracking with overdue logic and colors
- Ticket creation by employee for damaged assets
- Ticket close action by admin

## API Endpoints

### Auth
- `POST /register`
- `POST /login`

### Employees
- `GET /employees`
- `GET /employees/pending`
- `PUT /employees/approve/{id}`
- `PUT /employees/reject/{id}`

### Assets
- `GET /assets`
- `POST /assets`
- `PUT /assets/{id}`
- `DELETE /assets/{id}`

### Allocations
- `POST /allocations`
- `GET /allocations`
- `GET /allocations/overdue`

### Tickets
- `POST /tickets`
- `GET /tickets`
- `PUT /tickets/{id}`

## Simple Workflow

1. Employee registers
2. Admin approves employee
3. Employee logs in after approval
4. Admin adds assets
5. Admin assigns assets manually
6. Tracking page shows active/due/overdue
7. Employee raises damage ticket
8. Admin closes ticket
=======
# CAMS
>>>>>>> 734df13dfa0a98d28a517cfa1160cb7113ef211c

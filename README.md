# Java Full Stack Development – Real-World Project
**Project:** Smart Campus Service & Maintenance Management System  
**Type:** Industry-Level CRUD Project (Spring Boot + Frontend + MySQL)

---

## Scenario
A college has multiple departments, classrooms, laboratories, computer systems, projectors, ACs, and other equipment. Whenever a student or faculty member identifies an issue, they should be able to raise a maintenance request. The maintenance team assigns technicians, tracks the repair progress, and updates the request status.

Build a web application to manage the entire maintenance process.

---

## 1. Project Objectives
The application should support three roles:
1. **Admin:** Manages users, departments, assets, technicians, and all service requests.
2. **Faculty/Student:** Creates maintenance requests and tracks their status.
3. **Technician:** Views assigned requests and updates repair progress.

---

## 2. Technology Stack
* **Frontend:** HTML, CSS, JavaScript
* **Backend:** Java, Spring Boot
* **API:** Spring Boot REST API
* **Database:** MySQL
* **ORM:** Spring Data JPA, Hibernate
* **API Testing:** Postman
* **Build Tool:** Maven
* **IDE:** IntelliJ IDEA / Eclipse
* **Version Control:** Git & GitHub

---

## 3. Database Design
**Database Name:** `campus_maintenance_db`

### Table 1: `users`
Stores students, faculty, administrators, and technicians.
* `user_id` (`BIGINT`) – Primary Key
* `name` (`VARCHAR(100)`) – User name
* `email` (`VARCHAR(100)`) – Email
* `password` (`VARCHAR(255)`) – Password
* `phone` (`VARCHAR(15)`) – Contact
* `role` (`VARCHAR(30)`) – ADMIN / STUDENT / FACULTY / TECHNICIAN
* `department_id` (`BIGINT`) – Department ID (Foreign Key)

### Table 2: `departments`
* `department_id` (`BIGINT`) – Primary Key
* `department_name` (`VARCHAR(100)`) – Department name
* `building` (`VARCHAR(100)`) – Building name
* `floor` (`INT`) – Floor number

### Table 3: `assets`
Stores college equipment and infrastructure.
* `asset_id` (`BIGINT`) – Primary Key
* `asset_name` (`VARCHAR(100)`) – Equipment name
* `asset_code` (`VARCHAR(50)`) – Unique asset code
* `asset_type` (`VARCHAR(50)`) – Computer / AC / Projector
* `department_id` (`BIGINT`) – Department ID (Foreign Key)
* `location` (`VARCHAR(100)`) – Asset location
* `purchase_date` (`DATE`) – Purchase date
* `asset_status` (`VARCHAR(30)`) – ACTIVE / INACTIVE

### Table 4: `service_requests`
* `request_id` (`BIGINT`) – Primary Key
* `title` (`VARCHAR(150)`) – Issue title
* `description` (`TEXT`) – Issue details
* `priority` (`VARCHAR(20)`) – LOW / MEDIUM / HIGH
* `status` (`VARCHAR(30)`) – Request status
* `user_id` (`BIGINT`) – Created by (Foreign Key)
* `asset_id` (`BIGINT`) – Related asset (Foreign Key)
* `technician_id` (`BIGINT`) – Assigned technician (Foreign Key)
* `created_at` (`DATETIME`) – Request date
* `resolved_at` (`DATETIME`) – Resolution date

### Table 5: `maintenance_updates`
Maintains repair history.
* `update_id` (`BIGINT`) – Primary Key
* `request_id` (`BIGINT`) – Service request ID (Foreign Key)
* `technician_id` (`BIGINT`) – Technician ID (Foreign Key)
* `update_description` (`TEXT`) – Work performed
* `updated_status` (`VARCHAR(30)`) – Updated status
* `updated_at` (`DATETIME`) – Update timestamp

---

## 4. Spring Boot REST API Endpoints

### Module 1: User Management (`/api/users`)
* `POST /api/users` – Add new user
* `GET /api/users` – Get all users
* `GET /api/users/{id}` – Get user by ID
* `PUT /api/users/{id}` – Update user
* `DELETE /api/users/{id}` – Delete user
* `GET /api/users/role/{role}` – Get users by role
* `GET /api/users/department/{id}` – Get users by department

### Module 2: Department Management (`/api/departments`)
* `POST /api/departments` – Add department
* `GET /api/departments` – Get all departments
* `GET /api/departments/{id}` – Get department by ID
* `PUT /api/departments/{id}` – Update department
* `DELETE /api/departments/{id}` – Delete department

### Module 3: Asset Management (`/api/assets`)
* `POST /api/assets` – Register new asset
* `GET /api/assets` – Get all assets
* `GET /api/assets/{id}` – Get asset by ID
* `PUT /api/assets/{id}` – Update asset
* `DELETE /api/assets/{id}` – Delete asset
* `GET /api/assets/department/{id}` – Get assets by department
* `GET /api/assets/type/{type}` – Get assets by type
* `GET /api/assets/status/{status}` – Get assets by status

### Module 4: Service Request Management (`/api/requests`)
* `POST /api/requests` – Create service request
* `GET /api/requests` – Get all requests
* `GET /api/requests/{id}` – Get request by ID
* `PUT /api/requests/{id}` – Update request
* `DELETE /api/requests/{id}` – Delete request
* `GET /api/requests/user/{userId}` – Get requests by user
* `GET /api/requests/status/{status}` – Filter by status
* `GET /api/requests/priority/{priority}` – Filter by priority
* `PUT /api/requests/{id}/assign/{technicianId}` – Assign technician
* `PUT /api/requests/{id}/status/{status}` – Update request status

### Module 5: Maintenance Updates (`/api/maintenance-updates`)
* `POST /api/maintenance-updates` – Add repair update
* `GET /api/maintenance-updates` – Get all updates
* `GET /api/maintenance-updates/{id}` – Get update by ID
* `PUT /api/maintenance-updates/{id}` – Edit update
* `DELETE /api/maintenance-updates/{id}` – Delete update
* `GET /api/maintenance-updates/request/{requestId}` – Get repair history

---

## 5. Sample JSON Data for Postman

### A. Create Department – `POST /api/departments`
{
  "departmentName": "Computer Science",
  "building": "Block A",
  "floor": 2
}

### B. Create User – `POST /api/users`
{
  "name": "Rahul Sharma",
  "email": "rahul@gmail.com",
  "password": "Rahul@123",
  "phone": "9876543210",
  "role": "FACULTY",
  "departmentId": 1
}

### C. Register Asset – `POST /api/assets`
{
  "assetName": "Dell Desktop",
  "assetCode": "CS-DESK-101",
  "assetType": "COMPUTER",
  "departmentId": 1,
  "location": "Lab 1",
  "purchaseDate": "2025-06-15",
  "assetStatus": "ACTIVE"
}

### D. Create Service Request – `POST /api/requests`
{
  "title": "Computer Not Starting",
  "description": "Desktop is not booting after power on.",
  "priority": "HIGH",
  "userId": 1,
  "assetId": 1
}

### E. Assign Technician
`PUT /api/requests/1/assign/4`

### F. Update Status
`PUT /api/requests/1/status/IN_PROGRESS`

### G. Add Maintenance Update – `POST /api/maintenance-updates`
{
  "requestId": 1,
  "technicianId": 4,
  "updateDescription": "Checked power supply and replaced faulty cable.",
  "updatedStatus": "IN_PROGRESS"
}

---

## 6. Spring Boot Project Architecture
Project: `CampusMaintenanceApplication`
Base Package: `src/main/java/com/campus/maintenance`

* `controller/` -> UserController, AssetController, RequestController, DepartmentController, MaintenanceUpdateController
* `service/` -> Business logic and validations
* `repository/` -> JpaRepository interfaces
* `model/` -> User, Department, Asset, ServiceRequest, MaintenanceUpdate
* `dto/` -> Request and response DTOs
* `exception/` -> Custom exceptions and global exception handler
* `config/` -> Application configuration
* `CampusMaintenanceApplication.java`
* `src/main/resources/application.properties`

**Request Flow:**  
Frontend (Forms, Tables, Dashboard) -> Controller Layer (REST API) -> Service Layer (Business Logic & Validations) -> Repository Layer (Spring Data JPA) -> MySQL Database

---

## 7. Business Logic Requirements
1. A user cannot create a request without selecting a valid asset.
2. Only active assets can receive new service requests.
3. Every service request must have a unique request ID.
4. Admin can assign only users with the `TECHNICIAN` role.
5. A technician can update only the requests assigned to them.
6. A resolved request must have a resolution date.
7. A completed request cannot be reopened without admin authorization.
8. A request must maintain its maintenance update history.
9. Deleting a department with existing assets should be prevented.
10. Request status must follow valid transitions: `OPEN -> ASSIGNED -> IN_PROGRESS -> RESOLVED -> CLOSED`.

---

## 8. Frontend Requirements

### Admin Dashboard
* Total users
* Total assets
* Pending requests
* Resolved requests

### Request Management
* Create request
* View requests
* Edit request
* Delete request

### Technician Dashboard
* Assigned tasks
* Update status
* Add work notes

### Request Tracking
* Track request
* View history
* Check resolution

---

## Submission Requirements
* Complete Spring Boot source code
* Frontend source code
* MySQL database schema and sample data
* Postman collection containing all endpoints
* GitHub repository with README
* Project demonstration with a real-world scenario

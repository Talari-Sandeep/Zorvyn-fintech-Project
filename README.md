# 💰 Zorvyn Finance - Full Stack Personal Finance Management System

Zorvyn Finance is a **full-stack finance management application** that allows users to track transactions, analyze spending, and manage users with **secure role-based access control (RBAC)**.

This project is built using **Java Spring Boot (Microservices-ready architecture)** for the backend and **React + Tailwind CSS** for the frontend.

---

## 🚀 Features

### 🔐 Authentication & Security

* JWT-based authentication
* Role-Based Access Control (ADMIN, ANALYST, VIEWER)
* Secure API endpoints using Spring Security

---

### 👑 Role-Based Access

| Role    | Permissions                                           |
| ------- | ----------------------------------------------------- |
| ADMIN   | Manage users, full access to transactions & analytics |
| ANALYST | Manage transactions, view analytics                   |
| VIEWER  | View dashboard & analytics only                       |

---

### 📊 Dashboard & Analytics

* Total Income, Expense, and Balance
* Category-wise spending (Pie Chart)
* Income vs Expense comparison (Bar Chart)

---

### 💳 Transaction Management

* Add new transactions
* Delete transactions
* Filter-ready backend architecture
* Supports income & expense tracking

---

### 👥 User Management (ADMIN)

* Create new users
* Delete users
* Assign roles dynamically

---

### 🎨 UI/UX

* Modern fintech-style UI using Tailwind CSS
* Sidebar navigation with active state
* Responsive layout
* Toast notifications
* Loading states & smooth interactions

---

## 🛠️ Tech Stack

### Backend

* Java
* Spring Boot
* Spring Security
* JWT Authentication
* MySQL
* REST APIs

### Frontend

* React.js
* Tailwind CSS
* Recharts (for data visualization)
* Axios
* React Hot Toast

---

## ⚙️ Project Structure

```
Backend (Spring Boot)
├── Controller
├── Service
├── DAO
├── DTO
├── Security (JWT + RBAC)
└── Repository

Frontend (React)
├── pages/
├── components/
├── services/
└── App.js
```

---

## 🔧 Setup Instructions

### 🔹 Backend Setup

1. Clone the repository
2. Configure MySQL database in `application.properties`
3. Run the Spring Boot application

```
mvn spring-boot:run
```

---

### 🔹 Frontend Setup

```
cd zorvyn-frontend
npm install
npm start
```

---

## 🔑 API Endpoints (Sample)

| Method | Endpoint               | Description        |
| ------ | ---------------------- | ------------------ |
| POST   | /auth/login            | Generate JWT token |
| GET    | /api/users             | Get all users      |
| POST   | /api/users             | Create user        |
| DELETE | /api/users/{id}        | Delete user        |
| GET    | /api/transactions      | Get transactions   |
| POST   | /api/transactions      | Add transaction    |
| DELETE | /api/transactions/{id} | Delete transaction |
| GET    | /api/analytics/*       | Analytics APIs     |

---

## 📸 Screenshots

* Login Page (Modern UI)
* Dashboard with Charts
* Transactions Management
* User Management Panel

---

## 🧠 Key Highlights

* Clean layered architecture (Controller → Service → DAO → Repository)
* Secure JWT implementation with role extraction
* Fully functional RBAC (frontend + backend)
* Production-style UI and UX
* Real-world project structure

---

## 🚀 Future Enhancements

* Update/Edit functionality
* Export reports (PDF/CSV)
* Dark mode
* Microservices deployment
* Docker & CI/CD integration

---

## 👨‍💻 Author

**Sandeep Talari**

---

## ⭐ Conclusion

This project demonstrates strong skills in:

* Full Stack Development
* Secure API Design
* System Architecture
* UI/UX Development

---

⭐ If you like this project, consider giving it a star!

# 🎓 ProjectNest

**ProjectNest** is a full-stack academic project management web application built with **Spring Boot**, **Thymeleaf**, **Spring Security**, and **MySQL**. It enables students to submit and track academic projects, faculty to review and provide feedback, and admins to manage the entire ecosystem.

\---

## 🚀 Features

### 👨‍🎓 Student Portal

* Register, login, and manage profile
* Submit academic projects with file uploads (PDF/ZIP up to 20MB)
* Upload and manage portfolio
* Track project status and view faculty feedback

### 👨‍🏫 Faculty Portal

* Register and login with faculty credentials
* View assigned student projects by department
* Provide feedback and update project status
* View student portfolios and profiles

### 🛡️ Admin Dashboard

* Full control over student and faculty accounts
* Assign faculty to projects
* Approve/reject registrations and manage account status
* View all projects, portfolios, and system activity

\---

## 🛠️ Tech Stack

|Layer|Technology|
|-|-|
|Backend|Spring Boot 3.5.7, Spring MVC|
|Security|Spring Security (role-based auth)|
|Frontend|Thymeleaf, Tailwind CSS (CDN)|
|Database|MySQL 8+|
|ORM|Spring Data JPA / Hibernate|
|Build Tool|Maven|
|Java Version|Java 17|

\---

## 📁 Project Structure

```
ProjectNestMain/
├── src/
│   └── main/
│       ├── java/com/projectnest/
│       │   ├── config/          # Spring Security \& MVC config
│       │   ├── controller/      # Admin, Faculty, Student, Login controllers
│       │   ├── exception/       # Global exception handler
│       │   ├── model/           # JPA entities (Admin, Student, Faculty, Project, Portfolio)
│       │   ├── repository/      # Spring Data JPA repositories
│       │   ├── service/         # Service interfaces + implementations
│       │   └── utility/         # Helper utilities (HashGenerator)
│       └── resources/
│           ├── templates/       # Thymeleaf HTML pages + fragments
│           ├── static/          # CSS, JS, Images
│           └── application.properties
├── pom.xml
└── README.md
```

\---

## ⚙️ Getting Started

### Prerequisites

* Java 17+
* Maven 3.8+
* MySQL 8+

```

## 🔐 Roles \& Access

|Role|Login URL|Capabilities|
|-|-|-|
|Admin|`/adminlogin`|Full system management|
|Faculty|`/facultylogin`|View \& review assigned projects|
|Student|`/studentlogin`|Submit projects, upload portfolio|

\---

## 🗄️ Database Schema

The application uses `spring.jpa.hibernate.ddl-auto=update`, so Hibernate automatically creates/updates tables on startup. Key tables:

* `student\_table` — Student profiles and credentials
* `faculty\_table` — Faculty profiles and credentials
* `project\_table` — Project submissions with file blobs and status
* `portfolio\_table` — Student portfolios

\---

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch: `git checkout -b feature/your-feature-name`
3. Commit your changes: `git commit -m "feat: add your feature"`
4. Push to the branch: `git push origin feature/your-feature-name`
5. Open a Pull Request

\---

## 📄 License

This project is licensed under the MIT License.

\---

## 👤 Author

**Shreelaxmi Manjunath Bhat** 
[GitHub](https://github.com/ShreeeBhat06) • [LinkedIn](https://www.linkedin.com/in/shreelaxmibhat/)


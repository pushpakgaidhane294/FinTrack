# 💰 FinTrack – Smart Financial Management System

**FinTrack** is a web-based personal finance management application developed using Java and Spring Boot. It helps users manage their daily income and expenses, track monthly budgets, analyze spending patterns, and maintain financial records in one place.

The application provides an interactive dashboard with real-time financial summaries, transaction management, budget monitoring, analytics, and CSV export functionality.

---

## 🚀 Key Features

### 1. Dashboard
- View total income, total expenses, and available balance.
- Get a quick overview of financial activities.
- View recent transactions.
- Monitor monthly budget progress.

### 2. Transaction Management
- Add new income and expense transactions.
- Edit existing transactions.
- Delete unwanted transactions.
- Store transaction details such as title, amount, category, date, and description.
- Automatically update financial summaries after changes.

### 3. Monthly Budget Management
- Set a monthly spending limit.
- Track monthly expenses against the budget.
- View remaining budget.
- Monitor budget utilization through a progress bar.
- Get a visual indication when spending exceeds the budget.

### 4. Analytics
- View total income and expenses.
- Analyze expenses category-wise.
- Monitor monthly spending trends.
- Understand financial patterns through analytics.

### 5. CSV Export
- Export transaction records into a CSV file.
- Download financial records for offline access.
- Open exported data in Microsoft Excel or other spreadsheet applications.

### 6. Modern User Interface
- Dark-themed dashboard.
- Responsive layout for different screen sizes.
- Smooth hover effects and button animations.
- User-friendly navigation.

---

## 🛠️ Technologies Used

| Technology | Purpose |
|---|---|
| Java 25 | Backend programming |
| Spring Boot | Application framework |
| Spring MVC | Request handling and routing |
| Spring Data JPA | Database operations |
| Hibernate | ORM |
| Thymeleaf | Dynamic HTML rendering |
| HTML5 | Web page structure |
| CSS3 | Styling and responsive design |
| JavaScript | Interactive UI elements |
| PostgreSQL | Relational database |
| Maven | Dependency and build management |
| Docker | Application containerization |
| Git & GitHub | Version control and source code management |
| Render | Application deployment |
| Neon | Cloud PostgreSQL database |

---

## 🏗️ Project Architecture

```text
                  USER
                   |
                   v
            Web Browser
                   |
                   v
          Thymeleaf Frontend
          (HTML + CSS + JS)
                   |
                   v
           Spring Boot App
                   |
          +--------+--------+
          |                 |
          v                 v
    Controllers          Services
          |                 |
          +--------+--------+
                   |
                   v
             Repositories
              (Spring Data JPA)
                   |
                   v
              Hibernate
                   |
                   v
             PostgreSQL
```

---

## 📂 Project Structure

```text
FinTrack/
│
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/fintrack/
│   │   │       ├── controller/
│   │   │       │   ├── TransactionController.java
│   │   │       │   ├── AnalyticsController.java
│   │   │       │   └── BudgetController.java
│   │   │       │
│   │   │       ├── entity/
│   │   │       │   ├── Transaction.java
│   │   │       │   ├── Budget.java
│   │   │       │   └── Category.java
│   │   │       │
│   │   │       ├── repository/
│   │   │       │   ├── TransactionRepository.java
│   │   │       │   └── BudgetRepository.java
│   │   │       │
│   │   │       ├── service/
│   │   │       │   ├── TransactionService.java
│   │   │       │   └── BudgetService.java
│   │   │       │
│   │   │       └── FintrackApplication.java
│   │   │
│   │   └── resources/
│   │       ├── templates/
│   │       │   ├── dashboard.html
│   │       │   ├── add-transaction.html
│   │       │   ├── analytics.html
│   │       │   └── budget.html
│   │       │
│   │       └── application.properties
│   │
│   ├── test/
│   │
├── .mvn/
├── Dockerfile
├── mvnw
├── mvnw.cmd
├── pom.xml
└── README.md
```

---

## ⚙️ Installation and Setup

### Prerequisites

Install the following software:

- Java JDK 25
- IntelliJ IDEA
- PostgreSQL
- Git
- Maven (optional, as Maven Wrapper is included)

### Step 1: Clone the Repository

```bash
git clone https://github.com/pushpakgaidhane294/FinTrack.git
```

### Step 2: Open the Project

Open the cloned `FinTrack` folder in IntelliJ IDEA and allow Maven to download the required dependencies.

### Step 3: Configure PostgreSQL

Create a PostgreSQL database:

```sql
CREATE DATABASE fintrack;
```

### Step 4: Configure Environment Variables

Set the following environment variables before running the application:

```properties
DB_URL=jdbc:postgresql://localhost:5432/fintrack
DB_USERNAME=your_postgresql_username
DB_PASSWORD=your_postgresql_password
```

The application reads these values through `application.properties`.

**Important:** Never commit database passwords or other private credentials to GitHub.

### Step 5: Build the Project

On Windows PowerShell, run:

```powershell
.\mvnw.cmd clean install
```

### Step 6: Run the Application

```powershell
.\mvnw.cmd spring-boot:run
```

### Step 7: Open in Browser

```text
http://localhost:8080
```

---

## 🌐 Application Pages

| Page | URL |
|---|---|
| Dashboard | `/` |
| Add Transaction | `/transactions/add` |
| Analytics | `/analytics` |
| Monthly Budget | `/budget` |
| Export CSV | `/transactions/export` |

---
## 🧪 Testing

The following application features have been manually tested:

- Adding income and expense transactions.
- Editing existing transactions.
- Deleting transactions.
- Checking dashboard calculations.
- Saving monthly budgets.
- Monitoring remaining budget.
- Viewing analytics and category-wise expenses.
- Exporting transaction records to CSV.
- Checking form validation.
- Checking dashboard responsiveness.

---

## ☁️ Deployment

The application is prepared for cloud deployment using:

- **Render:** Spring Boot application hosting.
- **Neon:** Cloud-hosted PostgreSQL database.
- **Docker:** Containerizing the Spring Boot application.
- **GitHub:** Source code repository and deployment integration.

---
## 🔮 Future Enhancements

- User registration and secure login.
- Individual financial dashboards for multiple users.
- Password encryption and role-based access.
- Income and expense visualization using interactive charts.
- Recurring transaction management.
- Monthly financial reports.
- Downloadable PDF reports.
- Email notifications for budget limits.
- AI-based spending analysis and financial recommendations.

---

## 🎯 Learning Outcomes

Through this project, I gained practical experience in:

- Developing a full-stack Java web application.
- Building REST/MVC-based application workflows using Spring Boot.
- Implementing CRUD operations.
- Connecting PostgreSQL using Spring Data JPA and Hibernate.
- Working with Thymeleaf templates.
- Managing application configuration using environment variables.
- Using Git and GitHub for version control.
- Containerizing and preparing applications for cloud deployment.

---

## 👨‍💻 Developer

**Pushpak Gaidhane**

- GitHub: [@pushpakgaidhane294](https://github.com/pushpakgaidhane294)
- Project Repository: [FinTrack](https://github.com/pushpakgaidhane294/FinTrack)

---

## 📄 License

This project is developed for educational and portfolio purposes.

---

**FinTrack – Track Your Money. Understand Your Spending. Manage Your Future.**

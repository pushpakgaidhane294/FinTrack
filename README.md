# 💰 FinTrack – Smart Financial Management System

<p align="center">
  <strong>A Simple and Smart Way to Manage Your Personal Finances</strong>
</p>

<p align="center">
  Built using Java, Spring Boot, Thymeleaf and PostgreSQL
</p>

---

## 📌 Project Overview

**FinTrack** is a web-based personal financial management application developed using Java Spring Boot. It helps users track their income, expenses, monthly budgets and financial activities through a centralized dashboard.

The application provides transaction management, budget monitoring, financial analytics and CSV export functionality to make personal finance management easier and more organized.

## 🎯 Objectives

- Manage daily income and expenses efficiently.
- Track total income, expenses and available balance.
- Set monthly budgets and monitor spending.
- Analyze expenses based on categories.
- Maintain organized financial transaction records.
- Export transaction data for further analysis.

## ✨ Key Features

### 1. Dashboard
- View total income, total expenses and current balance.
- Get an overview of monthly budget and expenses.
- View recent financial transactions.

### 2. Transaction Management
- Add new income and expense transactions.
- Edit existing transaction details.
- Delete unwanted transactions.
- Validate transaction inputs.

### 3. Monthly Budget Management
- Set a monthly spending limit.
- Track monthly expenses.
- Calculate remaining budget.
- View budget utilization through a progress indicator.

### 4. Financial Analytics
- View total income and expenses.
- Analyze category-wise expenses.
- Monitor monthly spending patterns.
- Compare financial summaries.

### 5. CSV Export
- Export transaction records into CSV format.
- Open exported records in Microsoft Excel or other spreadsheet applications.

### 6. Responsive User Interface
- Modern dark-themed dashboard.
- Responsive layout for different screen sizes.
- Smooth button transitions and animations.
- User-friendly navigation.

## 🛠️ Technologies Used

| Technology | Purpose |
|---|---|
| Java 25 | Backend programming |
| Spring Boot | Application framework |
| Spring MVC | Web request handling |
| Spring Data JPA | Database operations |
| Hibernate | ORM |
| PostgreSQL | Relational database |
| Thymeleaf | Dynamic HTML rendering |
| HTML5 | Web page structure |
| CSS3 | Styling and responsive design |
| Maven | Dependency and build management |
| IntelliJ IDEA | Development environment |
| Git & GitHub | Version control |

## 🏗️ Project Architecture

The application follows a layered architecture.

```text
             User
               |
               v
        Thymeleaf UI
               |
               v
        Spring MVC
          Controller
               |
               v
          Service Layer
               |
               v
        Repository Layer
               |
               v
          Hibernate / JPA
               |
               v
           PostgreSQL
```

### Architecture Explanation

1. **Presentation Layer:** Displays the dashboard, transaction forms, budget and analytics pages using Thymeleaf.
2. **Controller Layer:** Handles HTTP requests and connects the user interface with application logic.
3. **Service Layer:** Processes transactions, calculates balances and manages budgets.
4. **Repository Layer:** Performs database operations using Spring Data JPA.
5. **Database Layer:** Stores transaction and budget information in PostgreSQL.

## 📂 Project Structure

```text
FinTrack/
│
├── src/
│   └── main/
│       ├── java/
│       │   └── com/fintrack/
│       │       ├── controller/
│       │       │   ├── TransactionController.java
│       │       │   ├── AnalyticsController.java
│       │       │   └── BudgetController.java
│       │       │
│       │       ├── entity/
│       │       │   ├── Transaction.java
│       │       │   ├── Category.java
│       │       │   └── Budget.java
│       │       │
│       │       ├── repository/
│       │       │   ├── TransactionRepository.java
│       │       │   └── BudgetRepository.java
│       │       │
│       │       └── service/
│       │           ├── TransactionService.java
│       │           └── BudgetService.java
│       │
│       └── resources/
│           ├── templates/
│           │   ├── dashboard.html
│           │   ├── add-transaction.html
│           │   ├── analytics.html
│           │   └── budget.html
│           │
│           └── application.properties
│
├── pom.xml
└── README.md
```

## ⚙️ Installation and Setup

### Prerequisites

Install the following software:

- Java Development Kit (JDK 25)
- PostgreSQL
- IntelliJ IDEA
- Git

### Step 1: Clone the Repository

```bash
git clone https://github.com/pushpakgaidhane294/FinTrack.git
```

### Step 2: Open the Project

Open the cloned FinTrack folder in IntelliJ IDEA.

### Step 3: Configure PostgreSQL

Create a PostgreSQL database for the application.

Configure the following environment variables:

```text
DB_URL=jdbc:postgresql://localhost:5432/YOUR_DATABASE_NAME
DB_USERNAME=YOUR_DATABASE_USERNAME
DB_PASSWORD=YOUR_DATABASE_PASSWORD
```

The application reads these values through `application.properties`.

### Step 4: Build the Project

Open the terminal in the project directory and execute:

```bash
mvnw.cmd clean install
```

### Step 5: Run the Application

```bash
mvnw.cmd spring-boot:run
```

### Step 6: Open in Browser

```text
http://localhost:8080
```

## 📊 Application Modules

| Module | Description |
|---|---|
| Dashboard | Financial summary and transaction overview |
| Transactions | Add, edit and delete transactions |
| Budget | Monthly budget management |
| Analytics | Financial analysis and expense breakdown |
| CSV Export | Download transaction records |

## 🚀 Future Enhancements

- User registration and secure authentication.
- Multiple user accounts.
- Interactive financial charts.
- Recurring transaction management.
- Email notifications for budget limits.
- Cloud deployment.
- Advanced financial reports.

## 🔐 Security Note

Database credentials are configured through environment variables instead of being stored directly in the source code.

Never upload passwords, API keys or other sensitive information to a public repository.

## 👨‍💻 Author

**Pushpak Gaidhane**

GitHub: [@pushpakgaidhane294](https://github.com/pushpakgaidhane294)

Project: [FinTrack Repository](https://github.com/pushpakgaidhane294/FinTrack)

---

<p align="center">
  <strong>FinTrack – Track Your Money, Manage Your Future.</strong>
</p>

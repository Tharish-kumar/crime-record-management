# 🚓 Crime Record Management System (CRMS)

![Java](https://img.shields.io/badge/Java-JDK_21-orange?style=for-the-badge&logo=java)
![MySQL](https://img.shields.io/badge/MySQL-8.0-blue?style=for-the-badge&logo=mysql)
![IDE](https://img.shields.io/badge/IDE-Eclipse-2C2255?style=for-the-badge&logo=eclipse)
![Status](https://img.shields.io/badge/Status-Completed-success?style=for-the-badge)

## 📋 Executive Summary
The **Crime Record Management System** is a robust backend application engineered to digitize and automate the workflow of modern police stations. 

Unlike standard template projects, this system was **re-architected from scratch in Eclipse IDE** (adapting concepts from a NetBeans-based SkillEcted webinar). It utilizes the **DAO (Data Access Object) Design Pattern** to ensure a clean separation of concerns between the business logic and the persistence layer.

## 🚀 Key Features

### 🔐 Security & Access Control
* **Role-Based Authentication:** Secure login module restricting access to authorized officers and administrators.

### 🗄️ Case Management (CRUD)
* **Comprehensive Tracking:** Full lifecycle management for **Crimes**, **Criminals**, **Suspects**, **Victims**, and **Officers**.
* **Status Updates:** Track case progress (Open, Pending, Closed) in real-time.
* **Search Functionality:** Optimized SQL queries to retrieve case details by ID or category.

### 📄 Automated Reporting Engine
* **File I/O Integration:** A custom-built engine that auto-generates persistent text reports (e.g., `Case_23_Report.txt`) containing full case summaries for external auditing.

### 🔗 Data Integrity
* **Relational Design:** Implements **Foreign Key constraints** to prevent orphan records (e.g., a Suspect cannot be added without a valid Case ID).
* **Input Validation:** Strict type-checking in the Service layer to prevent SQL injection and data corruption.

## 🛠️ Technology Stack

| Component | Technology | Description |
| :--- | :--- | :--- |
| **Language** | Java SE (JDK 21) | Core logic and I/O operations |
| **Database** | MySQL 8.0 | Relational Data Storage |
| **Architecture** | MVC Pattern | Model-View-Controller structure |
| **Design Pattern** | DAO Pattern | Data Access Object for persistence |
| **Connectivity** | JDBC | Java Database Connectivity |
| **IDE** | Eclipse 2024 | Development Environment |

## 📐 Database Schema
The system relies on a **3NF (Third Normal Form)** normalized database schema.

* **`crime`**: The core entity storing case descriptions, types, and locations.
* **`criminal`**: Stores verified criminal history mapped to specific cases.
* **`suspect`**: Tracks potential suspects currently under investigation.
* **`victim`**: Stores victim details linked to case IDs.
* **`officer`**: Manages police personnel and case assignments.
* **`login`**: Handles secure user credentials.

> *Refer to the ER Diagram in the `docs/` folder for a visual representation of the table relationships.*

## ⚙️ Installation & Setup Guide

### Prerequisites
* Java Development Kit (JDK) 21 or higher.
* MySQL Server running on localhost.
* Eclipse IDE (or IntelliJ IDEA).

### Step 1: Clone the Repository
```bash
git clone [https://github.com/Tharish-kumar/crime-record-management.git](https://github.com/Tharish-kumar/crime-record-management.git)

### Step 2: Database Configuration
1.  Open MySQL Workbench or your terminal.
2.  Create the database:
    ```sql
    CREATE DATABASE crime_db;
    ```
3.  Execute the provided SQL script (located in `src/db/schema.sql` or similar) to create the tables.

### Step 3: Configure Connection
1.  Open the project in Eclipse.
2.  Navigate to `src/crimerecords/db/DAOConnection.java`.
3.  Update the credentials to match your local environment:
    ```java
    // Example Configuration
    private static final String URL = "jdbc:mysql://localhost:3306/crime_db";
    private static final String USER = "root"; 
    private static final String PASS = "your_password";
    ```

### Step 4: Run the Application
* Right-click `Main.java` inside the `src/crimerecords/main` package.
* Select **Run As** > **Java Application**.

## 📸 Project Visuals

### Entity-Relationship (ER) Diagram
*(Upload your ER Diagram image to the repo and link it here, e.g., `![ER Diagram](images/er_diagram.jpg)`)*

### Console Output
*(Upload your Console screenshot here)*

## 📜 Certification & Attribution
This project was built as a capstone implementation following the **SkillEcted** specialized webinar.
* **Original Concept:** SkillEcted NetBeans Webinar.
* **Implementation:** Re-engineered in **Eclipse** with custom architecture by Tharish Kumar.

## 👤 Author
**Tharish Kumar**
* **LinkedIn:** [Connect with me](https://www.linkedin.com/in/tharish-kumar-a54131230/)
* **Role:** Backend Java Engineer

---
*⭐️ If you found this project useful, please consider giving it a star!*


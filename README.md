
# ReTech — Electronic Device Repair & Service Center Management System

![Java](https://img.shields.io/badge/Java-21-orange?style=for-the-badge&logo=java)
![JavaFX](https://img.shields.io/badge/JavaFX-21-blue?style=for-the-badge&logo=javafx)
![MySQL](https://img.shields.io/badge/MySQL-8.4-00758F?style=for-the-badge&logo=mysql)
![Hibernate](https://img.shields.io/badge/Hibernate-6.2-59666C?style=for-the-badge&logo=hibernate)
![Maven](https://img.shields.io/badge/Maven-3.8+-C71A36?style=for-the-badge&logo=apache-maven)

> A complete JavaFX desktop application for managing a local electronic device repair and service center — from customer registration and device intake to repair tracking, spare parts inventory, invoicing, and reporting.

---

## 📖 Table of Contents

1. [Overview](#-overview)
2. [Features](#-features)
3. [Tech Stack](#-tech-stack)
4. [Architecture](#-architecture)
5. [Database Schema](#-database-schema)
6. [Setup & Installation](#-setup--installation)
7. [Usage Guide](#-usage-guide)
8. [Business Rules](#-business-rules)
9. [Calculations](#-calculations)
10. [Screenshots](#-screenshots)
11. [Project Structure](#-project-structure)
12. [Author](#-author)

---

## 📌 Overview

**ReTech** is a standalone desktop application designed for a local electronic device repair center that previously managed customer details, repair requests, spare parts, service charges, and payments manually.

The system records every job from **device intake to collection**, controls **spare part stock**, prepares **invoices**, and summarises **daily business activity** — all in one unified, modern interface.

### 🎯 Objectives

- Register customers and the devices they bring in for repair.
- Track each repair through a defined status sequence.
- Manage spare part stock and warn when stock is low.
- Calculate invoices, record payments, and report revenue.

---

## ✨ Features

### 🔐 Login & Authentication
- Username and password validation
- BCrypt password hashing
- Default demo account: `admin / admin123`
- Clear / reset fields

### 📊 Main Dashboard
- Sidebar navigation with Logout
- Summary cards: Total Customers, Active Repairs, Ready for Collection, Today's Revenue, Low Stock Parts
- Recent repairs table with **color-coded status badges**
- Repair status **Pie Chart** with dynamic legend
- Low stock alert banner
- Quick actions panel (New Customer, New Repair, Create Invoice)
- Refresh button and live "Last Updated" timestamp

### 👥 Customer Management
- Full CRUD operations (Add, Update, Delete)
- Auto-generated Customer IDs (`CUST001`, `CUST002`, ...)
- Search by ID, name, email, or phone
- Duplicate ID and email validation
- Delete guard: customers with repair history cannot be deleted

### 📋 Device Intake / Repair Registration
- Auto-generated Repair IDs (`REP-1`, `REP-2`, ...)
- Link repair to an existing customer (searchable ComboBox)
- Device details: type, brand, model, serial number
- Date pickers for received and estimated completion dates
- Technician assignment and estimated charge
- Fault description
- Date validation: estimated date cannot be before received date

### 🔧 Repair Management
- Filter repairs by status
- Search by Repair ID or Customer
- Update diagnosis, service charge, and status
- Status workflow:
  `Received → Diagnosing → In Progress → Ready for Collection → Collected`
  (or `Cancelled` before invoicing)

### 📦 Spare Parts Management
- Full CRUD operations
- Auto-generated Part IDs (`SP001`, `SP002`, ...)
- Unit price, stock quantity, reorder level
- Low-stock highlighting (rows where `stockQty ≤ reorderLevel`)
- Restock dialog with quick quantity entry

### 🧩 Repair Parts Allocation
- Assign parts to a selected repair
- Transaction-based allocation (atomic — either all succeed or all rollback)
- Automatic stock reduction on confirmation
- Insufficient stock detection with rollback
- Live line total and grand total calculation
- Remove part from allocation before confirming

### 💰 Invoice & Payment
- Select a repair (invoice created per repair)
- Auto-loaded parts total from allocations
- Service charge input
- Payment method: Cash or Card
- Change calculation for Cash payments
- Card payment validation (must equal grand total)
- **Duplicate invoice prevention**
- Automatic status update to `Collected` on payment

### 🕒 Repair History
- Date range filter (From / To)
- Status filter (All, Received, Diagnosing, In Progress, Ready for Collection, Collected, Cancelled)
- Total Amount column loaded from invoice records
- View completed repairs with full details

### 📈 Reports
- **Revenue Summary**: Total Revenue, Total Repairs, Completed Repairs
- **Low Stock Report**: Parts needing restock
- **Repair Status Count Bar Chart**
- Date range selection

---

## 🛠 Tech Stack

| Area | Technology |
|---|---|
| **Language** | Java 21 |
| **UI Framework** | JavaFX 21, FXML, CSS |
| **ORM** | Hibernate 6.2 (JPA) |
| **Database** | MySQL 8.4 |
| **Build Tool** | Maven 3.8+ |
| **Password Hashing** | BCrypt (`org.mindrot:jbcrypt`) |
| **Architecture** | MVC-style: Controllers, Models, DAO, Services |
| **Version Control** | Git & GitHub |

---

## 🏗 Architecture

The project follows a **clean layered MVC-style architecture**:

```
org.example
├── App.java                    # JavaFX Application entry point
├── Main.java                   # Main entry (calls Starter)
├── Starter.java                # JavaFX Application starter
│
├── controllers/                # FXML controllers (UI logic)
│   ├── LoginController.java
│   ├── DashboardController.java
│   ├── CustomerController.java
│   ├── DeviceIntakeController.java
│   ├── RepairManagementController.java
│   ├── SparePartsController.java
│   ├── PartsAllocationController.java
│   ├── InvoiceController.java
│   ├── RepairHistoryController.java
│   └── ReportsController.java
│
├── model/                      # JPA Entity classes
│   ├── User.java
│   ├── Customer.java
│   ├── Repair.java
│   ├── SparePart.java
│   ├── RepairPart.java
│   └── Invoice.java
│
├── dao/                        # Data Access Objects
│   ├── UserDAO.java
│   ├── CustomerDAO.java
│   ├── RepairDAO.java
│   ├── SparePartDAO.java
│   ├── InvoiceDAO.java
│   └── ...
│
├── service/                    # Business logic
│   └── PartsAllocationService.java
│
└── util/                       # Utility classes
    ├── HibernateUtil.java      # SessionFactory singleton
    ├── NavigationUtil.java     # Scene navigation helper
    └── Theme.java              # Centralized UI theme
```

---

## 🗄 Database Schema

### Tables (6)

| Table | Purpose |
|---|---|
| `users` | System users (admin/staff) with BCrypt passwords |
| `customers` | Customer records |
| `spare_parts` | Spare parts inventory |
| `repairs` | Repair jobs |
| `repair_parts` | Parts allocated to repairs (join table) |
| `invoices` | Payment invoices (one per repair) |

### ER Diagram

> See `docs/er-diagram.png` or the Report for the full ER diagram.

### Relationships

| Relationship | Meaning |
|---|---|
| `customers` → `repairs` (1:M) | One customer can have many repairs |
| `repairs` → `repair_parts` (1:M) | One repair can use many parts |
| `spare_parts` → `repair_parts` (1:M) | One part can be used in many repairs |
| `repairs` → `invoices` (1:0..1) | A repair has at most one invoice |

---

## 🚀 Setup & Installation

### Prerequisites

- **Java JDK 21** — [Download](https://www.oracle.com/java/technologies/downloads/#java21)
- **JavaFX 21** (included via Maven)
- **Maven 3.8+** — [Download](https://maven.apache.org/download.cgi)
- **MySQL 8.4** — [Download](https://dev.mysql.com/downloads/mysql/)

### Steps

#### 1. Clone the Repository
```bash
git clone https://github.com/MKDGThathsarani/ReTech.git
cd ReTech
```

#### 2. Create the Database
Open MySQL Workbench or Command Line and run:

```sql
CREATE DATABASE IF NOT EXISTS retech_db;
USE retech_db;
```

Then run `src/main/resources/schema.sql` to create the tables (or let Hibernate auto-create them on first run).

#### 3. Configure Database Credentials
Copy the template file and fill in your MySQL password:

```bash
# Windows
copy src\main\resources\hibernate.cfg.xml.example src\main\resources\hibernate.cfg.xml

# macOS/Linux
cp src/main/resources/hibernate.cfg.xml.example src/main/resources/hibernate.cfg.xml
```

Edit `hibernate.cfg.xml` and set your MySQL password:

```xml
<property name="hibernate.connection.password">YOUR_MYSQL_PASSWORD</property>
```

> ⚠️ **Do not commit real passwords.** The `hibernate.cfg.xml` file is ignored by Git.

#### 4. Build & Run
```bash
mvn clean javafx:run
```

Or in IntelliJ IDEA:
1. Open the project.
2. Wait for Maven to download dependencies.
3. Run `org.example.Main` as the main class.

#### 5. Sign In
Use the default demo account:

```
Username: admin
Password: admin123
```

---

## 📖 Usage Guide

### Typical Workflow

1. **Sign in** to the system.
2. **Add the customer** (if not already registered).
3. **Register the device** and fault via **Device Intake**.
4. **Diagnose** the fault and update progress in **Repair Management**.
5. **Allocate the required spare parts**.
6. **Create the invoice** and record payment.
7. **Review** completed work in **Repair History** and **Reports**.

### Status Sequence

```
Received → Diagnosing → In Progress → Ready for Collection → Collected
```

A repair may be **Cancelled** before invoicing, and any allocated stock is then restored.

---

## 📋 Business Rules

- ✅ The estimated completion date **cannot be earlier** than the received date.
- ✅ Customers and parts **linked to repair history cannot be deleted**.
- ✅ Allocation is **rejected** if stock is insufficient (transaction rollback).
- ✅ Removing an allocation before invoicing **restores the stock**.
- ✅ **Duplicate payments** are not allowed — one invoice per repair.
- ✅ Recorded part prices are **kept** even if current prices change.
- ✅ Card payment must **equal** the grand total; Cash must be **≥** grand total.

---

## 🧮 Calculations

| Calculation | Formula |
|---|---|
| Part line total | Quantity × recorded unit price |
| Parts total | Sum of all part line totals |
| Grand total | Parts total + final service charge |
| Change (Cash) | Amount paid − grand total |
| Card payment | Amount paid must equal the grand total |
| Revenue | Sum of paid invoice totals (excluding change) |
| Low stock | `stock_qty ≤ reorder_level` |

### Worked Example

> Two USB-C Charging Ports at Rs. 1,200.00 → line total **Rs. 2,400.00**
> Service charge **Rs. 1,500.00**
> Grand total **Rs. 3,900.00**
> Customer pays **Rs. 5,000.00** in cash → change **Rs. 1,100.00**

---

## 📸 Screenshots

| Screen | Preview |
|---|---|
| **Login** | `docs/screenshots/login.png` |
| **Dashboard** | `docs/screenshots/dashboard.png` |
| **Customer Management** | `docs/screenshots/customers.png` |
| **Device Intake** | `docs/screenshots/device-intake.png` |
| **Repair Management** | `docs/screenshots/repair-management.png` |
| **Spare Parts** | `docs/screenshots/spare-parts.png` |
| **Parts Allocation** | `docs/screenshots/parts-allocation.png` |
| **Invoice & Payment** | `docs/screenshots/invoice.png` |
| **Repair History** | `docs/screenshots/repair-history.png` |
| **Reports** | `docs/screenshots/reports.png` |

*(Add screenshots to `docs/screenshots/` folder and update paths if needed.)*

---

## 📁 Project Structure

```
ReTech/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── org/example/
│   │   │       ├── App.java
│   │   │       ├── Main.java
│   │   │       ├── Starter.java
│   │   │       ├── controllers/
│   │   │       ├── model/
│   │   │       ├── dao/
│   │   │       ├── service/
│   │   │       └── util/
│   │   └── resources/
│   │       ├── fxml/
│   │       │   ├── Login.fxml
│   │       │   ├── Dashboard.fxml
│   │       │   ├── Customer.fxml
│   │       │   ├── DeviceIntake.fxml
│   │       │   ├── RepairManagement.fxml
│   │       │   ├── SpareParts.fxml
│   │       │   ├── PartsAllocation.fxml
│   │       │   ├── Invoice.fxml
│   │       │   ├── RepairHistory.fxml
│   │       │   └── Reports.fxml
│   │       ├── img/
│   │       ├── hibernate.cfg.xml.example
│   │       └── schema.sql
│   └── test/
├── pom.xml
├── README.md
└── .gitignore
```

---

## 👩‍💻 Author

**M.K.D.G. Thathsarani**
- Student ID: PR121077
- Module: iCD121 — JavaFX Final Coursework
- Institute: Institute of Computer Engineering Technology (iCET)

---

## 📄 License

This project is developed for academic purposes as part of the iCET JavaFX Final Coursework (iCD121).

---

## 🙏 Acknowledgements

- JavaFX documentation and community
- Hibernate ORM documentation
- MySQL documentation
- iCET instructors and peers

> **ReTech** — *Simplifying electronic device repair management, one repair at a time.*


# IIMS UniVerse – Campus Resource & Study Space Booking System

> **Phase 1 Skeleton** – Project structure, MVC scaffolding, and empty implementations only.
> No business logic, authentication, services, repositories, or models are included in this phase.

---

## Table of Contents

1. [Project Overview](#project-overview)
2. [Technology Stack](#technology-stack)
3. [Architecture](#architecture)
4. [Package Structure](#package-structure)
5. [Resource Directory Layout](#resource-directory-layout)
6. [CSV Data Schema](#csv-data-schema)
7. [Getting Started](#getting-started)
8. [Phase Roadmap](#phase-roadmap)

---

## Project Overview

**IIMS UniVerse** is a desktop JavaFX application built for IIMS College to manage the booking of campus resources (study rooms, computer labs, seminar halls, equipment, etc.) by students and staff.

### Key Roles

| Role    | Capabilities (Phase 2+) |
|---------|-------------------------|
| Student | Browse resources, create/cancel bookings, view booking history |
| Staff   | Approve/reject booking requests, manage resource availability |
| Admin   | Full CRUD on users and resources, view activity logs, system reports |

---

## Technology Stack

| Component        | Technology / Version        |
|------------------|-----------------------------|
| **Language**     | Java **21** (LTS)           |
| **UI Framework** | JavaFX **21.0.2**           |
| **Build Tool**   | Apache Maven **3.9+**       |
| **IDE**          | IntelliJ IDEA               |
| **Java Modules** | JPMS (`module-info.java`)   |
| **Persistence**  | CSV flat files (no database)|
| **Styling**      | JavaFX CSS (`main.css`)     |

---

## Architecture

This project follows the **Model-View-Controller (MVC)** pattern:

```
┌──────────┐   user events   ┌────────────┐   calls   ┌─────────┐
│   View   │ ──────────────► │ Controller │ ─────────► │ Service │
│  (FXML)  │                 │  (Java)    │            │ (Java)  │
└──────────┘ ◄────────────── └────────────┘ ◄───────── └─────────┘
            UI updates                          data         │
                                                            ▼
                                                    ┌────────────┐
                                                    │ Repository │
                                                    │  (CSV I/O) │
                                                    └────────────┘
                                                            │
                                                           ▼
                                                    ┌────────────┐
                                                    │   Model    │
                                                    │  (POJOs)   │
                                                    └────────────┘
```

### Layer Responsibilities

| Layer          | Package        | Responsibility                               |
|----------------|----------------|----------------------------------------------|
| **View**       | `fxml/`, `css/`| FXML layouts and stylesheets                 |
| **Controller** | `controller`   | Handles UI events, calls service layer       |
| **Service**    | `service`      | Business logic and validation (Phase 2)      |
| **Repository** | `repository`   | CSV file read/write operations (Phase 2)     |
| **Model**      | `model`        | Plain Java domain objects (Phase 2)          |
| **Utility**    | `util`         | Cross-cutting helpers (encoding, I/O, etc.)  |
| **Exception**  | `exception`    | Typed, domain-specific exceptions            |

---

## Package Structure

```
com.campusbookingsystem
├── main
│   └── CampusBookingApplication.java     ← JavaFX Application entry point
├── controller
│   ├── LoginController.java
│   ├── StudentDashboardController.java
│   ├── StaffDashboardController.java
│   ├── AdminDashboardController.java
│   ├── ResourceController.java
│   ├── BookingController.java
│   └── UserManagementController.java
├── service                               ← Phase 2
├── repository                            ← Phase 2
├── model                                 ← Phase 2
├── exception
│   ├── ResourceUnavailableException.java
│   ├── InvalidBookingDurationException.java
│   ├── UnauthorizedAccessException.java
│   ├── AuthenticationException.java
│   ├── DuplicateBookingException.java
│   └── FileStorageException.java
├── util
│   ├── SceneManager.java
│   ├── PasswordEncoder.java
│   ├── CSVUtil.java
│   ├── FileUtil.java
│   ├── ValidationUtil.java
│   ├── AlertUtil.java
│   ├── IDGenerator.java
│   ├── DateTimeUtil.java
│   ├── SessionManager.java
│   └── Constants.java
└── view                                  ← Phase 2
```

---

## Resource Directory Layout

```
src/main/resources/
├── fxml/
│   ├── Login.fxml
│   ├── student_dashboard.fxml
│   ├── staff_dashboard.fxml
│   ├── admin_dashboard.fxml
│   ├── booking.fxml
│   ├── resource.fxml
│   └── user_management.fxml
├── css/
│   └── main.css
├── images/        ← place PNG/JPG assets here
├── icons/         ← place icon PNGs here
└── data/
    ├── users.csv
    ├── resources.csv
    ├── bookings.csv
    └── activity_logs.csv
```

---

## CSV Data Schema

### `users.csv`

| Column         | Description                           |
|----------------|---------------------------------------|
| `userId`       | Unique ID, e.g. `USR-0001`           |
| `fullName`     | User's full display name              |
| `username`     | Unique login username                 |
| `email`        | Institutional email address           |
| `passwordHash` | Hashed password (Phase 2)            |
| `role`         | `STUDENT`, `STAFF`, or `ADMIN`        |
| `status`       | `ACTIVE` or `INACTIVE`               |
| `createdAt`    | ISO-8601 creation timestamp           |

### `resources.csv`

| Column        | Description                           |
|---------------|---------------------------------------|
| `resourceId`  | Unique ID, e.g. `RES-0001`           |
| `name`        | Resource display name                 |
| `type`        | e.g. Study Room, Lab, Hall            |
| `location`    | Building and floor                    |
| `capacity`    | Maximum number of occupants           |
| `status`      | `AVAILABLE`, `MAINTENANCE`, etc.      |
| `description` | Optional free-text notes              |
| `createdAt`   | ISO-8601 creation timestamp           |

### `bookings.csv`

| Column        | Description                                              |
|---------------|----------------------------------------------------------|
| `bookingId`   | Unique ID, e.g. `BKG-0001`                             |
| `userId`      | FK → `users.userId`                                      |
| `resourceId`  | FK → `resources.resourceId`                              |
| `bookingDate` | ISO date, e.g. `2026-08-01`                             |
| `startTime`   | 24-hour time, e.g. `09:00`                              |
| `endTime`     | 24-hour time, e.g. `11:00`                              |
| `purpose`     | Optional booking purpose                                 |
| `status`      | `PENDING`, `CONFIRMED`, `CANCELLED`, or `COMPLETED`     |
| `createdAt`   | ISO-8601 creation timestamp                              |

### `activity_logs.csv`

| Column      | Description                           |
|-------------|---------------------------------------|
| `logId`     | Unique ID, e.g. `LOG-0001`           |
| `timestamp` | ISO-8601 event timestamp              |
| `userId`    | FK → `users.userId`                   |
| `username`  | Denormalized for quick display        |
| `action`    | e.g. `LOGIN`, `CREATE_BOOKING`        |
| `details`   | Human-readable action description     |
| `ipAddress` | Client IP (optional)                  |

---

## Getting Started

### Prerequisites

- **JDK 21** installed and `JAVA_HOME` configured
- **Apache Maven 3.9+** on the system `PATH`
- **IntelliJ IDEA** (Community or Ultimate)

### Running in IntelliJ IDEA

1. Open `C:\Projects\Campus-Resource-Booking-System` as a Maven project
2. Set SDK to **Java 21**: *File → Project Structure → SDK*
3. Run via Maven panel: **Plugins → javafx → javafx:run**
   — or right-click `CampusBookingApplication` → **Run**

### Running from the Terminal

```bash
mvn javafx:run
```

---

## Phase Roadmap

| Phase | Focus                                                               | Status      |
|-------|---------------------------------------------------------------------|-------------|
| **1** | Project scaffold, MVC skeleton, FXML placeholders, CSS theme        | ✅ Complete  |
| **2** | Model classes, Repository layer (CSV I/O), Service layer logic      | 🔲 Planned  |
| **3** | Controller wiring, full UI interactions, form validation            | 🔲 Planned  |
| **4** | Reporting, activity logs, admin analytics, polish & testing         | 🔲 Planned  |

---

*IIMS Development Team · IIMS UniVerse v1.0-SNAPSHOT · Phase 1*

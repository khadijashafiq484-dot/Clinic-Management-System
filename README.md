# 🏥 Clinic Management System

A **Java Swing desktop application** that digitizes the day-to-day operations of a small clinic: patient and doctor management, appointment scheduling, medical records, and billing, all behind a login screen with data saved to files.

Built as my **2nd semester Object-Oriented Programming (OOP) project**.

![Java](https://img.shields.io/badge/Java-100%25-orange?logo=openjdk&logoColor=white)
![GUI](https://img.shields.io/badge/GUI-Java%20Swing-blue)
![Project](https://img.shields.io/badge/Project-OOP%20Semester%20Project-green)

---

## 📌 Overview

Managing patients, appointments, and bills on paper is slow and error-prone. This system brings everything into one application where clinic staff can log in, manage records through simple forms, and keep their data saved between sessions.

The project is built around the four pillars of OOP, with a clear separation between **model classes** (data), **GUI frames** (screens), and a dedicated **file manager** (storage).

---

## ✨ Features

- 🔐 **Login Screen**: access the system through authentication
- 📊 **Dashboard**: a central menu to navigate every module
- 🧑 **Patient Management**: full CRUD (add, view, update, delete)
- 🧑‍⚕️ **Doctor Management**: full CRUD for doctor records
- 📅 **Appointment Scheduling**: book and manage appointments
- 📋 **Medical Records**: create and handle patient medical records
- 💳 **Billing System**: generate and manage bills
- 🔍 **Search & Delete**: quickly find and remove records
- 💾 **Persistent Storage**: data is saved and reloaded automatically using Java object serialization
- 🗃️ **Saved Data Viewer**: view all saved records in one place
- 🎨 **Theme Support**: customizable UI look via `ThemeUtil`

---

## 🧠 OOP Concepts Demonstrated

| Concept | How it is used |
|---|---|
| **Abstraction** | `Person` is an abstract class that holds what every person in the clinic shares (`id`, `name`) and cannot be instantiated directly |
| **Inheritance** | `Patient` and `Doctor` extend `Person` and reuse its fields and getters |
| **Encapsulation** | Data is kept inside the model classes and accessed through getter methods, not directly from the GUI |
| **Polymorphism** | `Patient` and `Doctor` objects can be used through the common `Person` type |
| **Serialization** | `Person` implements `Serializable`, so every subclass can be saved to a file as an object |

Other concepts: event handling, file I/O, static utility methods, exception handling, modular multi-screen design.

---

## 🗂️ Project Structure

```
com.mycompany.clinicmanagementsystem
│
├── ClinicManagementSystem.java   # Main class, starts the application
│
├── LoginFrame.java               # Login screen
├── DashboardFrame.java           # Main menu / dashboard
├── PatientFrame.java             # Patient CRUD operations
├── DoctorFrame.java              # Doctor CRUD operations
├── AppointmentFrame.java         # Appointment scheduling
├── MedicalRecordFrame.java       # Medical records handling
├── BillingFrame.java             # Billing system
├── ShowSavedDataFrame.java       # Displays all saved records
│
├── Person.java                   # Abstract parent class
├── Patient.java                  # Patient model
├── Doctor.java                   # Doctor model
├── Appointment.java              # Appointment model
├── MedicalRecord.java            # Medical record model
├── Bill.java                     # Billing model
│
├── FileManager.java              # Saves and loads data using object serialization
└── ThemeUtil.java                # UI theme utilities
```

---

## 💾 How Data Is Stored

All records are kept in `ArrayList`s and written to disk by `FileManager`:

- `FileManager.saveData(list, fileName)` writes a whole list to a file using `ObjectOutputStream`
- `FileManager.loadData(fileName)` reads the list back with `ObjectInputStream`
- If no saved file exists yet (first run), it simply returns an empty list, so the app starts cleanly

Because `Person` implements `Serializable`, `Patient` and `Doctor` objects can be stored directly without any extra conversion. Saved files are binary, so they are not meant to be opened in a text editor. Use the **Saved Data Viewer** screen inside the app instead.

---

## 🛠️ Tech Stack

- **Language:** Java
- **GUI:** Java Swing
- **Storage:** Java object serialization via `ObjectOutputStream` / `ObjectInputStream` (no external database needed)
- **Paradigm:** Object-Oriented Programming

---

## 🚀 Getting Started

### Prerequisites
- Java Development Kit (JDK) **8 or higher**
- An IDE such as NetBeans, IntelliJ IDEA, or Eclipse (the `com.mycompany...` package naming suggests a NetBeans/Maven setup)

### Run with an IDE
1. Clone the repository
   ```bash
   git clone https://github.com/Khadijahbee/Clinic-Management-System.git
   ```
2. Open it in your IDE (place the files inside the `com.mycompany.clinicmanagementsystem` package)
3. Run `ClinicManagementSystem.java`

---

## 🔑 Default Login

> Add your login details here, e.g.
> **Username:** `admin`  **Password:** `1234`

---

## 📸 Screenshots

> Add screenshots of the Login, Dashboard, Patient, and Billing screens here:
> `![Dashboard](screenshots/dashboard.png)`

---

## 🔮 Future Improvements

- Database integration (MySQL / SQLite) in place of file storage
- Role-based access (admin, doctor, receptionist)
- Password hashing for stronger security
- Export bills and records as PDF
- Appointment reminders

---

## 👩‍💻 Author

**Khadijah Shafiq**
BS Cyber Security, Riphah International University, Islamabad

---

## 📄 License

Created for educational purposes as part of university coursework.

# 🏥 Hospital Management System

A RESTful API built with **Spring Boot** to manage core hospital operations — patients, doctors, appointments, and billing.

---

## 🛠️ Tech Stack

| Layer | Technology |
|-------|-----------|
| Language | Java 17 |
| Framework | Spring Boot |
| ORM | Spring Data JPA |
| Database | MySQL |
| Build Tool | Maven |
| API Style | REST |

---

## ✨ Features

- **Patient Management** — Register, view, update, and delete patient records
- **Doctor Management** — Manage doctor profiles and specializations
- **Appointment Scheduling** — Book and manage appointments between patients and doctors
- **Billing** — Generate and manage bills for patient visits

---

## 📁 Project Structure

```
src/
├── main/
│   ├── java/com/example/demo/
│   │   ├── controller/
│   │   │   ├── AppointmentController.java
│   │   │   ├── BillController.java
│   │   │   ├── DoctorController.java
│   │   │   └── PatientController.java
│   │   ├── model/
│   │   │   ├── Appointment.java
│   │   │   ├── Bill.java
│   │   │   ├── Doctor.java
│   │   │   └── Patient.java
│   │   └── HospitalManagementApplication.java
│   └── resources/
│       └── application.properties  ← not tracked (see setup)
└── test/
```

---

## ⚙️ Setup & Run Locally

### Prerequisites
- Java 17+
- MySQL
- Maven

### Steps

1. **Clone the repository**
   ```bash
   git clone https://github.com/DarshanaSonawane/HosptialManagement.git
   cd HosptialManagement
   ```

2. **Create a MySQL database**
   ```sql
   CREATE DATABASE hospital_db;
   ```

3. **Configure application.properties**

   Create the file `src/main/resources/application.properties` (this file is not tracked for security):
   ```properties
   spring.datasource.url=jdbc:mysql://localhost:3306/hospital_db
   spring.datasource.username=your_mysql_username
   spring.datasource.password=your_mysql_password
   spring.jpa.hibernate.ddl-auto=update
   spring.jpa.show-sql=true
   ```

4. **Run the application**
   ```bash
   mvn spring-boot:run
   ```

   The API will start at `http://localhost:8080`

---

## 📬 API Endpoints

### Patients
| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/patients` | Get all patients |
| GET | `/patients/{id}` | Get patient by ID |
| POST | `/patients` | Add new patient |
| PUT | `/patients/{id}` | Update patient |
| DELETE | `/patients/{id}` | Delete patient |

### Doctors
| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/doctors` | Get all doctors |
| POST | `/doctors` | Add new doctor |
| PUT | `/doctors/{id}` | Update doctor |
| DELETE | `/doctors/{id}` | Delete doctor |

### Appointments
| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/appointments` | Get all appointments |
| POST | `/appointments` | Book appointment |
| DELETE | `/appointments/{id}` | Cancel appointment |

### Bills
| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/bills` | Get all bills |
| POST | `/bills` | Generate a bill |
| GET | `/bills/{id}` | Get bill by ID |

---

## 🔒 Security Note

`application.properties` is excluded from version control via `.gitignore` to protect database credentials. Never commit sensitive credentials to GitHub.

---

## 👩‍💻 Author

**Darshana Sonawane**
- GitHub: [@DarshanaSonawane](https://github.com/DarshanaSonawane)

---

## 📄 License

This project is open source and available under the [MIT License](LICENSE).

# Dental Clinic Management System

A comprehensive JavaFX-based desktop application for managing dental clinic operations, including patient records, doctor schedules, appointments, treatments, prescriptions, and payments.

## Features

### 👥 Patient Management
- Add and manage patient records
- Store patient information including name, contact details, address, and date of birth
- View all patients in an organized table format
- Sort patients alphabetically by name

### 🩺 Doctor Management
- Register doctors with their specialties
- Define working hours for each doctor
- Set visit prices per doctor
- Track doctor availability

### 🦷 Treatment Management
- Add various dental treatments (cleaning, filling, etc.)
- Set prices for each treatment
- Include detailed descriptions of treatments

### 📅 Appointment Scheduling
- Book appointments for patients with doctors
- Assign treatments to appointments
- Automatic time validation to prevent overlapping appointments
- Verify appointments are within doctor's working hours
- Calculate total cost (doctor visit price + treatment price)

### 💊 Prescription Management
- Create prescriptions linked to appointments
- Add multiple prescription items with:
  - Medicine name
  - Quantity
  - Dosage instructions
  - Unit price
- Automatic calculation of prescription totals
- Track prescription history by patient

### 💳 Payment Processing
- Support for multiple payment methods:
  - Cash payments
  - Card payments (with card last 4 digits tracking)
- Link payments to appointments
- Automatic calculation including:
  - Doctor visit fees
  - Treatment costs
  - Prescription medication costs
- View complete payment history

## Technologies Used

- **Java 17** - Core programming language
- **JavaFX 17.0.13** - UI framework for desktop application
- **Maven** - Build and dependency management
- **JUnit 5.12.1** - Testing framework

## System Requirements

- Java Development Kit (JDK) 17 or higher
- Maven 3.6+
- Operating System: Windows, macOS, or Linux

## Installation & Setup

1. **Clone the repository:**
   ```bash
   git clone https://github.com/mazen001111/denatl-.git
   cd denatl-
   ```

2. **Build the project:**
   ```bash
   ./mvnw clean install
   ```
   
   On Windows:
   ```cmd
   mvnw.cmd clean install
   ```

3. **Run the application:**
   ```bash
   ./mvnw javafx:run
   ```
   
   On Windows:
   ```cmd
   mvnw.cmd javafx:run
   ```

## Project Structure

```
src/
├── main/
│   ├── java/
│   │   ├── admin/
│   │   │   └── ClinicManager.java      # Core business logic manager
│   │   ├── enums/
│   │   │   └── AppointmentStatus.java  # Appointment status enumeration
│   │   ├── exceptions/
│   │   │   ├── DoctorOutOfWorkingHoursException.java
│   │   │   ├── InvalidAppointmentException.java
│   │   │   └── OverlappingAppointmentException.java
│   │   ├── model/
│   │   │   ├── Person.java             # Abstract base class
│   │   │   ├── Patient.java            # Patient entity
│   │   │   ├── Doctor.java             # Doctor entity
│   │   │   ├── Treatment.java          # Treatment entity
│   │   │   ├── Appointment.java        # Appointment entity
│   │   │   ├── Prescription.java       # Prescription entity
│   │   │   ├── PrescriptionItem.java   # Prescription items
│   │   │   ├── Payment.java            # Abstract payment base
│   │   │   ├── CashPayment.java        # Cash payment implementation
│   │   │   └── CardPayment.java        # Card payment implementation
│   │   └── ui/
│   │       ├── Launcher.java           # Application launcher
│   │       ├── MainApp.java            # Main JavaFX application
│   │       └── MainViewController.java # Main UI controller
│   └── resources/
│       └── ui/
│           ├── MainView.fxml           # Main UI layout
│           └── dental-clinic.css       # Application styling
└── test/
    └── java/                           # Unit tests (to be added)
```

## Architecture & Design Patterns

### Object-Oriented Principles

1. **Inheritance**: 
   - `Person` is an abstract base class for `Patient` and `Doctor`
   - `Payment` is an abstract base class for `CashPayment` and `CardPayment`

2. **Polymorphism**:
   - Abstract `displayInfo()` method implemented differently in subclasses
   - Payment processing handled through the abstract `Payment` interface

3. **Encapsulation**:
   - All model classes use private fields with public getters/setters
   - Business logic encapsulated in `ClinicManager`

4. **Interfaces**:
   - `Comparable<T>` interface implemented for sorting patients and appointments

### Exception Handling

Custom exceptions provide clear error messages for:
- Appointments scheduled outside doctor's working hours
- Overlapping appointments
- Invalid appointment data

## Usage Guide

### Adding a Patient
1. Navigate to the "Patients" tab
2. Fill in patient information (name, phone, email, address, date of birth)
3. Click "Add Patient"

### Booking an Appointment
1. Navigate to the "Appointments" tab
2. Enter Patient ID and Doctor ID
3. Select a treatment from the dropdown
4. Enter date and time (ensuring it's within doctor's working hours)
5. Click "Book Appointment"

### Creating a Prescription
1. Navigate to the "Prescriptions" tab
2. Enter the Appointment ID
3. Add prescription notes
4. Add individual prescription items with medicine details
5. Click "Save Prescription"

### Processing Payment
1. Navigate to the "Payments" tab
2. Enter the Appointment ID
3. Select payment type (Cash or Card)
4. If paying by card, enter the last 4 digits
5. Click "Create Payment"

## Data Management

Currently, the application uses in-memory storage. All data is stored in memory during runtime and will be lost when the application closes. Future enhancements could include:
- Database integration (MySQL, PostgreSQL, or SQLite)
- Data export/import functionality
- Persistent storage

## Future Enhancements

- [ ] Database integration for persistent storage
- [ ] User authentication and role-based access control
- [ ] Appointment reminders and notifications
- [ ] Reporting and analytics dashboard
- [ ] Patient medical history tracking
- [ ] Insurance claim processing
- [ ] Multi-language support
- [ ] Dark mode theme
- [ ] Export data to PDF/Excel

## Contributing

Contributions are welcome! Please feel free to submit a Pull Request.

1. Fork the repository
2. Create your feature branch (`git checkout -b feature/AmazingFeature`)
3. Commit your changes (`git commit -m 'Add some AmazingFeature'`)
4. Push to the branch (`git push origin feature/AmazingFeature`)
5. Open a Pull Request

## License

This project is available for educational purposes.

## Contact

Project Link: [https://github.com/mazen001111/denatl-](https://github.com/mazen001111/denatl-)

## Acknowledgments

- JavaFX community for excellent UI framework
- Maven for build management
- All contributors and testers

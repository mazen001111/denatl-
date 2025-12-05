package ui;

import exceptions.DoctorOutOfWorkingHoursException;
import exceptions.InvalidAppointmentException;
import exceptions.OverlappingAppointmentException;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import model.*;
import admin.ClinicManager;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeParseException;

public class MainViewController {

    // ================= BACKEND =================

    private final ClinicManager clinicManager = new ClinicManager();

    // Treatments are stored locally in the controller
    private final ObservableList<Treatment> treatmentsObservable = FXCollections.observableArrayList();
    private int nextTreatmentId = 1;

    // ================= PATIENT CONTROLS =================

    @FXML private TextField patientNameField;
    @FXML private TextField patientPhoneField;
    @FXML private TextField patientEmailField;
    @FXML private TextField patientAddressField;
    @FXML private DatePicker patientDobPicker;

    @FXML private TableView<Patient> patientsTable;
    @FXML private TableColumn<Patient, String> colPatientId;
    @FXML private TableColumn<Patient, String> colPatientName;
    @FXML private TableColumn<Patient, String> colPatientPhone;
    @FXML private TableColumn<Patient, String> colPatientAddress;

    private final ObservableList<Patient> patientsObservable = FXCollections.observableArrayList();

    // ================= DOCTOR CONTROLS =================

    @FXML private TextField doctorNameField;
    @FXML private TextField doctorPhoneField;
    @FXML private TextField doctorEmailField;
    @FXML private TextField doctorSpecialtyField;
    @FXML private TextField doctorWorkStartField;   // HH:MM
    @FXML private TextField doctorWorkEndField;     // HH:MM
    @FXML private TextField doctorVisitPriceField;

    @FXML private TableView<Doctor> doctorsTable;
    @FXML private TableColumn<Doctor, String> colDoctorId;
    @FXML private TableColumn<Doctor, String> colDoctorName;
    @FXML private TableColumn<Doctor, String> colDoctorSpecialty;
    @FXML private TableColumn<Doctor, String> colDoctorWorkHours;
    @FXML private TableColumn<Doctor, String> colDoctorVisitPrice;

    private final ObservableList<Doctor> doctorsObservable = FXCollections.observableArrayList();

    // ================= TREATMENT CONTROLS =================

    @FXML private TextField treatmentNameField;
    @FXML private TextField treatmentPriceField;
    @FXML private TextField treatmentDescriptionField;

    @FXML private TableView<Treatment> treatmentsTable;
    @FXML private TableColumn<Treatment, String> colTreatmentId;
    @FXML private TableColumn<Treatment, String> colTreatmentName;
    @FXML private TableColumn<Treatment, String> colTreatmentPrice;

    // ================= APPOINTMENT CONTROLS =================

    @FXML private TextField apptPatientIdField;
    @FXML private TextField apptDoctorIdField;
    @FXML private ComboBox<Treatment> apptTreatmentCombo;
    @FXML private TextField apptTreatmentPriceField;   // auto-filled, read-only
    @FXML private TextField apptDateField;             // YYYY-MM-DD
    @FXML private TextField apptStartTimeField;        // HH:MM
    @FXML private TextField apptEndTimeField;          // HH:MM

    @FXML private TableView<Appointment> appointmentsTable;
    @FXML private TableColumn<Appointment, String> colApptId;
    @FXML private TableColumn<Appointment, String> colApptPatient;
    @FXML private TableColumn<Appointment, String> colApptDoctor;
    @FXML private TableColumn<Appointment, String> colApptStart;

    private final ObservableList<Appointment> appointmentsObservable = FXCollections.observableArrayList();

    // ================= PRESCRIPTION CONTROLS =================

    @FXML private TextField prescriptionAppointmentIdField;
    @FXML private TextField prescriptionNotesField;

    @FXML private TextField itemMedicineNameField;
    @FXML private TextField itemQuantityField;
    @FXML private TextField itemInstructionsField;
    @FXML private TextField itemUnitPriceField;

    @FXML private TableView<PrescriptionItem> prescriptionItemsTable;
    @FXML private TableColumn<PrescriptionItem, String> colItemMedicine;
    @FXML private TableColumn<PrescriptionItem, String> colItemQty;
    @FXML private TableColumn<PrescriptionItem, String> colItemUnitPrice;
    @FXML private TableColumn<PrescriptionItem, String> colItemLineTotal;

    private final ObservableList<PrescriptionItem> currentPrescriptionItems =
            FXCollections.observableArrayList();

    @FXML private TableView<Prescription> prescriptionsTable;
    @FXML private TableColumn<Prescription, String> colPrescriptionId;
    @FXML private TableColumn<Prescription, String> colPrescriptionPatient;
    @FXML private TableColumn<Prescription, String> colPrescriptionTotal;

    private final ObservableList<Prescription> prescriptionsObservable =
            FXCollections.observableArrayList();

    // ================= PAYMENT CONTROLS =================

    @FXML private TextField paymentAppointmentIdField;
    @FXML private RadioButton rbCash;
    @FXML private RadioButton rbCard;
    @FXML private ToggleGroup paymentTypeGroup;
    @FXML private TextField paymentCardLast4Field;
    @FXML private Label paymentCardLast4Label;

    @FXML private TableView<Payment> paymentsTable;
    @FXML private TableColumn<Payment, String> colPaymentId;
    @FXML private TableColumn<Payment, String> colPaymentType;
    @FXML private TableColumn<Payment, String> colPaymentAmount;
    @FXML private TableColumn<Payment, String> colPaymentPatient;
    @FXML private TableColumn<Payment, String> colPaymentDoctor;
    @FXML private TableColumn<Payment, String> colPaymentPrescriptionTotal;

    private final ObservableList<Payment> paymentsObservable =
            FXCollections.observableArrayList();

    // ================= MESSAGE LABEL =================

    @FXML private Label messageLabel;

    // ================= INITIALIZE =================

    @FXML
    private void initialize() {
        initPatientsTable();
        initDoctorsTable();
        initTreatmentsTable();
        initAppointmentsTable();
        initPrescriptionTables();
        initPaymentsTable();
        initTreatmentComboBox();
        initPaymentToggleBehaviour();

        createSampleDoctor();   // one default doctor

        refreshAllTables();

        showInfoMessage("Ready.");
    }

    // ---------- Tables init ----------

    private void initPatientsTable() {
        colPatientId.setCellValueFactory(c -> new SimpleStringProperty("" + c.getValue().getId()));
        colPatientName.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getName()));
        colPatientPhone.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getPhone()));
        colPatientAddress.setCellValueFactory(c -> new SimpleStringProperty(
                c.getValue().getAddress() != null ? c.getValue().getAddress() : ""));
        patientsTable.setItems(patientsObservable);
    }

    private void initDoctorsTable() {
        colDoctorId.setCellValueFactory(c -> new SimpleStringProperty("" + c.getValue().getId()));
        colDoctorName.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getName()));
        colDoctorSpecialty.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getSpecialty()));
        colDoctorWorkHours.setCellValueFactory(c -> new SimpleStringProperty(
                c.getValue().getWorkStart() + " - " + c.getValue().getWorkEnd()
        ));
        colDoctorVisitPrice.setCellValueFactory(c -> new SimpleStringProperty("" + c.getValue().getVisitPrice()));
        doctorsTable.setItems(doctorsObservable);
    }

    private void initTreatmentsTable() {
        colTreatmentId.setCellValueFactory(c -> new SimpleStringProperty("" + c.getValue().getId()));
        colTreatmentName.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getName()));
        colTreatmentPrice.setCellValueFactory(c -> new SimpleStringProperty("" + c.getValue().getPrice()));
        treatmentsTable.setItems(treatmentsObservable);
    }

    private void initAppointmentsTable() {
        colApptId.setCellValueFactory(c -> new SimpleStringProperty("" + c.getValue().getId()));
        colApptPatient.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getPatient().getName()));
        colApptDoctor.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getDoctor().getName()));
        colApptStart.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getStartTime().toString()));
        appointmentsTable.setItems(appointmentsObservable);
    }

    private void initPrescriptionTables() {
        colItemMedicine.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getMedicineName()));
        colItemQty.setCellValueFactory(c -> new SimpleStringProperty("" + c.getValue().getQuantity()));
        colItemUnitPrice.setCellValueFactory(c -> new SimpleStringProperty("" + c.getValue().getUnitPrice()));
        colItemLineTotal.setCellValueFactory(c -> new SimpleStringProperty("" + c.getValue().getLineTotal()));
        prescriptionItemsTable.setItems(currentPrescriptionItems);

        colPrescriptionId.setCellValueFactory(c -> new SimpleStringProperty("" + c.getValue().getId()));
        colPrescriptionPatient.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getPatient().getName()));
        colPrescriptionTotal.setCellValueFactory(c -> new SimpleStringProperty("" + c.getValue().getTotalCost()));
        prescriptionsTable.setItems(prescriptionsObservable);
    }

    private void initPaymentsTable() {
        colPaymentId.setCellValueFactory(c -> new SimpleStringProperty("" + c.getValue().getId()));
        colPaymentType.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getPaymentType()));
        colPaymentAmount.setCellValueFactory(c -> new SimpleStringProperty("" + c.getValue().getAmount()));
        colPaymentPatient.setCellValueFactory(c ->
                new SimpleStringProperty(c.getValue().getAppointment().getPatient().getName()));
        colPaymentDoctor.setCellValueFactory(c ->
                new SimpleStringProperty(c.getValue().getAppointment().getDoctor().getName()));
        colPaymentPrescriptionTotal.setCellValueFactory(c -> {
            Prescription pres = c.getValue().getPrescription();
            double val = (pres != null) ? pres.getTotalCost() : 0.0;
            return new SimpleStringProperty("" + val);
        });
        paymentsTable.setItems(paymentsObservable);
    }

    private void initTreatmentComboBox() {
        apptTreatmentCombo.setItems(treatmentsObservable);

        // how treatments appear in dropdown
        apptTreatmentCombo.setCellFactory(cb -> new ListCell<>() {
            @Override
            protected void updateItem(Treatment item, boolean empty) {
                super.updateItem(item, empty);
                setText(empty || item == null ? "" : item.getName());
            }
        });

        apptTreatmentCombo.setButtonCell(new ListCell<>() {
            @Override
            protected void updateItem(Treatment item, boolean empty) {
                super.updateItem(item, empty);
                setText(empty || item == null ? "" : item.getName());
            }
        });

        // update price field when selection changes
        apptTreatmentCombo.valueProperty().addListener((obs, oldVal, newVal) -> {
            if (newVal != null) {
                apptTreatmentPriceField.setText(String.valueOf(newVal.getPrice()));
            } else {
                apptTreatmentPriceField.clear();
            }
        });
    }

    private void initPaymentToggleBehaviour() {
        updateCardFieldVisibility();
        rbCash.selectedProperty().addListener((o, oldV, newV) -> updateCardFieldVisibility());
        rbCard.selectedProperty().addListener((o, oldV, newV) -> updateCardFieldVisibility());
    }

    private void updateCardFieldVisibility() {
        boolean card = rbCard.isSelected();
        paymentCardLast4Field.setVisible(card);
        paymentCardLast4Field.setManaged(card);
        paymentCardLast4Label.setVisible(card);
        paymentCardLast4Label.setManaged(card);
    }

    private void createSampleDoctor() {
        Doctor doc = new Doctor(
                clinicManager.generateDoctorId(),
                "Dr. Default",
                "0111111111",
                "doctor@clinic.com",
                "Dentist",
                LocalTime.of(10, 0),
                LocalTime.of(17, 0),
                300.0
        );
        clinicManager.addDoctor(doc);
        refreshDoctorsTable();
        showInfoMessage("Sample doctor created with ID: " + doc.getId());
    }

    private void refreshAllTables() {
        refreshPatientsTable();
        refreshDoctorsTable();
        refreshTreatmentsTable();
        refreshAppointmentsTable();
        refreshPrescriptionsTable();
        refreshPaymentsTable();
    }

    private void refreshPatientsTable() {
        patientsObservable.setAll(clinicManager.getPatients());
    }

    private void refreshDoctorsTable() {
        doctorsObservable.setAll(clinicManager.getDoctors());
    }

    private void refreshTreatmentsTable() {
        treatmentsTable.refresh();
    }

    private void refreshAppointmentsTable() {
        appointmentsObservable.setAll(clinicManager.getAppointments());
    }

    private void refreshPrescriptionsTable() {
        prescriptionsObservable.setAll(clinicManager.getPrescriptions());
    }

    private void refreshPaymentsTable() {
        paymentsObservable.setAll(clinicManager.getPayments());
    }

    // ================= HANDLERS =================

    // ----- Patients -----
    @FXML
    private void handleAddPatient() {
        try {
            String name = patientNameField.getText();
            String phone = patientPhoneField.getText();
            String email = patientEmailField.getText();
            String address = patientAddressField.getText();
            LocalDate dob = patientDobPicker.getValue();

            if (name == null || name.isBlank()) {
                showErrorMessage("Name cannot be empty.");
                return;
            }
            if (phone == null || phone.isBlank()) {
                showErrorMessage("Phone cannot be empty.");
                return;
            }

            int id = clinicManager.generatePatientId();
            Patient p = new Patient(id, name, phone, email, address, dob);
            clinicManager.addPatient(p);

            refreshPatientsTable();
            clearPatientForm();
            showInfoMessage("Patient added with ID: " + id);
        } catch (Exception e) {
            showErrorMessage("Error adding patient: " + e.getMessage());
        }
    }

    private void clearPatientForm() {
        patientNameField.clear();
        patientPhoneField.clear();
        patientEmailField.clear();
        patientAddressField.clear();
        patientDobPicker.setValue(null);
    }

    // ----- Doctors -----
    @FXML
    private void handleAddDoctor() {
        try {
            String name = doctorNameField.getText();
            String phone = doctorPhoneField.getText();
            String email = doctorEmailField.getText();
            String specialty = doctorSpecialtyField.getText();
            String workStartText = doctorWorkStartField.getText();
            String workEndText = doctorWorkEndField.getText();
            String visitPriceText = doctorVisitPriceField.getText();

            if (name == null || name.isBlank()) {
                showErrorMessage("Doctor name cannot be empty.");
                return;
            }

            LocalTime workStart = parseTimeFlexible(workStartText);
            LocalTime workEnd = parseTimeFlexible(workEndText);
            double visitPrice = Double.parseDouble(visitPriceText);

            int id = clinicManager.generateDoctorId();
            Doctor d = new Doctor(id, name, phone, email, specialty, workStart, workEnd, visitPrice);
            clinicManager.addDoctor(d);

            refreshDoctorsTable();
            clearDoctorForm();
            showInfoMessage("Doctor added with ID: " + id);
        } catch (DateTimeParseException e) {
            showErrorMessage("Working hours must be like 10:00 or 9:30.");
        } catch (NumberFormatException e) {
            showErrorMessage("Visit price must be a number.");
        } catch (Exception e) {
            showErrorMessage("Error adding doctor: " + e.getMessage());
        }
    }

    private LocalTime parseTimeFlexible(String text) {
        if (text == null || text.isBlank()) {
            throw new DateTimeParseException("Empty time", text == null ? "" : text, 0);
        }
        String trimmed = text.trim();
        if (!trimmed.contains(":")) {
            trimmed = trimmed + ":00";
        }
        return LocalTime.parse(trimmed);
    }

    private void clearDoctorForm() {
        doctorNameField.clear();
        doctorPhoneField.clear();
        doctorEmailField.clear();
        doctorSpecialtyField.clear();
        doctorWorkStartField.clear();
        doctorWorkEndField.clear();
        doctorVisitPriceField.clear();
    }

    // ----- Treatments -----
    @FXML
    private void handleAddTreatment() {
        try {
            String name = treatmentNameField.getText();
            String priceText = treatmentPriceField.getText();
            String desc = treatmentDescriptionField.getText();

            if (name == null || name.isBlank()) {
                showErrorMessage("Treatment name cannot be empty.");
                return;
            }

            double price = Double.parseDouble(priceText);
            int id = nextTreatmentId++;

            Treatment t = new Treatment(id, name, price, desc);
            treatmentsObservable.add(t);
            refreshTreatmentsTable();
            clearTreatmentForm();
            showInfoMessage("Treatment added with ID: " + id);
        } catch (NumberFormatException e) {
            showErrorMessage("Treatment price must be a number.");
        } catch (Exception e) {
            showErrorMessage("Error adding treatment: " + e.getMessage());
        }
    }

    private void clearTreatmentForm() {
        treatmentNameField.clear();
        treatmentPriceField.clear();
        treatmentDescriptionField.clear();
    }

    // ----- Appointments -----
    @FXML
    private void handleBookAppointment() {
        try {
            int patientId = Integer.parseInt(apptPatientIdField.getText());
            int doctorId = Integer.parseInt(apptDoctorIdField.getText());
            Treatment selectedTreatment = apptTreatmentCombo.getValue();

            if (selectedTreatment == null) {
                showErrorMessage("Please select a treatment from the dropdown.");
                return;
            }

            LocalDate date = LocalDate.parse(apptDateField.getText());
            LocalTime start = LocalTime.parse(apptStartTimeField.getText());
            LocalTime end = LocalTime.parse(apptEndTimeField.getText());

            Appointment appointment = clinicManager.bookAppointment(
                    patientId,
                    doctorId,
                    selectedTreatment,
                    LocalDateTime.of(date, start),
                    LocalDateTime.of(date, end)
            );

            refreshAppointmentsTable();

            double doctorFee = appointment.getDoctor().getVisitPrice();
            double treatmentPrice = selectedTreatment.getPrice();
            showInfoMessage("Appointment booked, ID: " + appointment.getId()
                    + " | Doctor fee=" + doctorFee
                    + " | Treatment=" + treatmentPrice
                    + " | Total=" + appointment.calculateCost());

        } catch (NumberFormatException ex) {
            showErrorMessage("Patient ID and Doctor ID must be numbers.");
        } catch (InvalidAppointmentException |
                 OverlappingAppointmentException |
                 DoctorOutOfWorkingHoursException ex) {
            showErrorMessage(ex.getMessage());
        } catch (Exception ex) {
            showErrorMessage("Unexpected error: " + ex.getMessage());
        }
    }

    // ----- Prescription items -----
    @FXML
    private void handleAddPrescriptionItem() {
        try {
            String medName = itemMedicineNameField.getText();
            int qty = Integer.parseInt(itemQuantityField.getText());
            String inst = itemInstructionsField.getText();
            double unitPrice = Double.parseDouble(itemUnitPriceField.getText());

            if (medName == null || medName.isBlank()) {
                showErrorMessage("Medicine name cannot be empty.");
                return;
            }

            PrescriptionItem item = new PrescriptionItem(medName, qty, inst, unitPrice);
            currentPrescriptionItems.add(item);
            prescriptionItemsTable.refresh();

            clearPrescriptionItemForm();
            showInfoMessage("Item added to current prescription.");
        } catch (NumberFormatException e) {
            showErrorMessage("Quantity and unit price must be numbers.");
        } catch (Exception e) {
            showErrorMessage("Error adding item: " + e.getMessage());
        }
    }

    private void clearPrescriptionItemForm() {
        itemMedicineNameField.clear();
        itemQuantityField.clear();
        itemInstructionsField.clear();
        itemUnitPriceField.clear();
    }

    // ----- Save Prescription (by appointment ID) -----
    @FXML
    private void handleSavePrescription() {
        try {
            int appointmentId = Integer.parseInt(prescriptionAppointmentIdField.getText());
            String notes = prescriptionNotesField.getText();

            Appointment appt = clinicManager.findAppointmentById(appointmentId);
            if (appt == null) {
                showErrorMessage("Appointment not found with ID: " + appointmentId);
                return;
            }

            Patient p = appt.getPatient();
            Doctor d = appt.getDoctor();
            LocalDate date = appt.getStartTime().toLocalDate();

            int id = clinicManager.generatePrescriptionId();
            Prescription prescription = new Prescription(id, p, d, date, notes);
            prescription.setAppointment(appt);

            for (PrescriptionItem item : currentPrescriptionItems) {
                prescription.addItem(item);
            }

            clinicManager.addPrescription(prescription);
            currentPrescriptionItems.clear();
            refreshPrescriptionsTable();
            prescriptionItemsTable.refresh();

            showInfoMessage("Prescription saved with ID: " + id +
                    " for appointment " + appointmentId +
                    ", total=" + prescription.getTotalCost());
        } catch (NumberFormatException e) {
            showErrorMessage("Appointment ID must be a number.");
        } catch (Exception e) {
            showErrorMessage("Error saving prescription: " + e.getMessage());
        }
    }

    // ----- Payments (only appointment ID, auto-link prescription) -----
    @FXML
    private void handleMakePayment() {
        try {
            int appointmentId = Integer.parseInt(paymentAppointmentIdField.getText());

            Appointment appt = clinicManager.findAppointmentById(appointmentId);
            if (appt == null) {
                showErrorMessage("Appointment not found with ID: " + appointmentId);
                return;
            }

            // auto-link prescription for this appointment (if any)
            Prescription prescription = clinicManager.findPrescriptionByAppointment(appt);
            if (prescription == null) {
                showInfoMessage("No prescription found for this appointment. Payment will be for visit + treatment only.");
            }

            Payment payment;
            if (rbCard.isSelected()) {
                String last4 = paymentCardLast4Field.getText();
                payment = clinicManager.makeCardPaymentForAppointment(appt, prescription, last4);
            } else {
                payment = clinicManager.makeCashPaymentForAppointment(appt, prescription);
            }

            refreshPaymentsTable();

            Patient p = appt.getPatient();
            Doctor d = appt.getDoctor();
            double doctorVisit = d.getVisitPrice();
            double treatmentPrice = (appt.getTreatment() != null) ? appt.getTreatment().getPrice() : 0.0;
            double prescriptionTotal = (prescription != null) ? prescription.getTotalCost() : 0.0;
            double total = payment.getAmount();

            showInfoMessage("Payment created, ID: " + payment.getId()
                    + " | Patient: " + p.getName()
                    + " | Doctor: " + d.getName()
                    + " | Visit=" + doctorVisit
                    + " | Treatment=" + treatmentPrice
                    + " | Prescription=" + prescriptionTotal
                    + " | Total=" + total);

        } catch (NumberFormatException e) {
            showErrorMessage("Appointment ID must be a number.");
        } catch (Exception e) {
            showErrorMessage("Error creating payment: " + e.getMessage());
        }
    }

    // ================= MESSAGES =================

    private void showErrorMessage(String msg) {
        messageLabel.setStyle("-fx-text-fill: red; -fx-font-weight: bold;");
        messageLabel.setText(msg);
    }

    private void showInfoMessage(String msg) {
        messageLabel.setStyle("-fx-text-fill: green; -fx-font-weight: bold;");
        messageLabel.setText(msg);
    }
}
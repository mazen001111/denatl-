/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package admin;

import exceptions.DoctorOutOfWorkingHoursException;
import exceptions.InvalidAppointmentException;
import exceptions.OverlappingAppointmentException;
import model.Appointment;
import model.CashPayment;
import model.CardPayment;
import model.Doctor;
import model.Patient;
import model.Payment;
import model.Prescription;
import model.Treatment;
import enums.AppointmentStatus;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
/**
 *
 * @author Som3aa
 */

public class ClinicManager
{

    // ====== In-memory storage ======
    private final List<Patient> patients = new ArrayList<>();
    private final List<Doctor> doctors = new ArrayList<>();
    private final List<Appointment> appointments = new ArrayList<>();
    private final List<Prescription> prescriptions = new ArrayList<>();
    private final List<Payment> payments = new ArrayList<>();

    // ====== ID counters ======
    private int nextPatientId = 1;
    private int nextDoctorId = 1;
    private int nextAppointmentId = 1;
    private int nextPrescriptionId = 1;
    private int nextPaymentId = 1;

    // ====== ID generators ======
    public int generatePatientId()
    {
        return nextPatientId++;
    }

    public int generateDoctorId()
    {
        return nextDoctorId++;
    }

    public int generateAppointmentId()
    {
        return nextAppointmentId++;
    }

    public int generatePrescriptionId()
    {
        return nextPrescriptionId++;
    }

    public int generatePaymentId()
    {
        return nextPaymentId++;
    }

    // ====== Add methods ======
    public void addPatient(Patient patient)
    {
        patients.add(patient);
    }

    public void addDoctor(Doctor doctor)
    {
        doctors.add(doctor);
    }

    /**
     * Use this only if appointment is already validated.
     * Prefer bookAppointment(...) for normal use.
     */
    public void addAppointment(Appointment appointment)
    {
        appointments.add(appointment);
    }

    public void addPrescription(Prescription prescription)
    {
        prescriptions.add(prescription);
    }

    public void addPayment(Payment payment) {
        payments.add(payment);
    }

    // ====== Get all lists (defensive copies) ======
    public List<Patient> getPatients() {
        List<Patient> copy = new ArrayList<>(patients);
        Collections.sort(copy); // Patient implements Comparable (by name)
        return copy;
    }

    public List<Doctor> getDoctors() {
        return new ArrayList<>(doctors);
    }

    public List<Appointment> getAppointments() {
        List<Appointment> copy = new ArrayList<>(appointments);
        Collections.sort(copy); // Appointment implements Comparable (by startTime)
        return copy;
    }

    public List<Prescription> getPrescriptions() {
        List<Prescription> copy = new ArrayList<>(prescriptions);
        Collections.sort(copy); // Prescription implements Comparable (by date)
        return copy;
    }

    public List<Payment> getPayments() {
        return new ArrayList<>(payments);
    }

    // ====== Basic find-by-id methods ======
    public Patient findPatientById(int id)
    {
        return patients.stream()
                .filter(p -> p.getId() == id)
                .findFirst()
                .orElse(null);
    }

    public Doctor findDoctorById(int id) {
        return doctors.stream()
                .filter(d -> d.getId() == id)
                .findFirst()
                .orElse(null);
    }

    public Appointment findAppointmentById(int id) {
        return appointments.stream()
                .filter(a -> a.getId() == id)
                .findFirst()
                .orElse(null);
    }

    public Prescription findPrescriptionById(int id) {
        return prescriptions.stream()
                .filter(p -> p.getId() == id)
                .findFirst()
                .orElse(null);
    }

    public Payment findPaymentById(int id) {
        return payments.stream()
                .filter(p -> p.getId() == id)
                .findFirst()
                .orElse(null);
    }

    // ====== Filter helpers ======
    public List<Appointment> getAppointmentsForDoctor(int doctorId) {
        List<Appointment> result = new ArrayList<>();
        for (Appointment a : appointments) {
            if (a.getDoctor() != null && a.getDoctor().getId() == doctorId) {
                result.add(a);
            }
        }
        Collections.sort(result);
        return result;
    }

    public List<Appointment> getAppointmentsForPatient(int patientId)
    {
        List<Appointment> result = new ArrayList<>();
        for (Appointment a : appointments)
        {
            if (a.getPatient() != null && a.getPatient().getId() == patientId)
            {
                result.add(a);
            }
        }
        Collections.sort(result);
        return result;
    }

    // ====== Appointment booking with validation & exceptions ======

    /**
     * Main method to create an appointment.
     *
     * @throws InvalidAppointmentException          for invalid data (missing patient/doctor, bad times)
     * @throws OverlappingAppointmentException      if doctor already has appointment in that time
     * @throws DoctorOutOfWorkingHoursException     if time is outside doctor's working hours
     */
    public Appointment bookAppointment(int patientId, int doctorId, Treatment treatment, LocalDateTime startTime, LocalDateTime endTime)
            throws InvalidAppointmentException, OverlappingAppointmentException, DoctorOutOfWorkingHoursException
    {

        // === Validate patient & doctor existence ===
        Patient patient = findPatientById(patientId);
        if (patient == null)
        {
            throw new InvalidAppointmentException("Patient with ID " + patientId + " not found.");
        }

        Doctor doctor = findDoctorById(doctorId);
        if (doctor == null)
        {
            throw new InvalidAppointmentException("Doctor with ID " + doctorId + " not found.");
        }

        // === Validate time ===
        if (startTime == null || endTime == null || !endTime.isAfter(startTime)) {
            throw new InvalidAppointmentException("Invalid start/end time for appointment.");
        }

        // === Validate doctor's working hours ===
        validateWithinWorkingHours(doctor, startTime, endTime);

        // === Validate no overlapping appointment ===
        validateNoOverlap(doctor, startTime, endTime);

        // === All good: create appointment ===
        int appointmentId = generateAppointmentId();

        Appointment appointment = new Appointment(
                appointmentId,
                patient,
                doctor,
                treatment,
                startTime,
                endTime,
                AppointmentStatus.SCHEDULED
        );

        appointments.add(appointment);
        return appointment;
    }

    private void validateWithinWorkingHours(Doctor doctor,
                                            LocalDateTime startTime,
                                            LocalDateTime endTime)
            throws DoctorOutOfWorkingHoursException {

        LocalTime start = startTime.toLocalTime();
        LocalTime end = endTime.toLocalTime();

        if (start.isBefore(doctor.getWorkStart()) || end.isAfter(doctor.getWorkEnd())) {
            throw new DoctorOutOfWorkingHoursException(
                    "Appointment is outside doctor's working hours (" +
                            doctor.getWorkStart() + " - " + doctor.getWorkEnd() + ")."
            );
        }
    }

    private void validateNoOverlap(Doctor doctor,
                                   LocalDateTime startTime,
                                   LocalDateTime endTime)
            throws OverlappingAppointmentException {

        for (Appointment existing : appointments) {
            if (existing.getDoctor() == null) continue;
            if (existing.getDoctor().getId() != doctor.getId()) continue;

            if (existing.getStatus() == AppointmentStatus.CANCELLED) continue;

            LocalDateTime existingStart = existing.getStartTime();
            LocalDateTime existingEnd = existing.getEndTime();

            boolean overlap = startTime.isBefore(existingEnd)
                    && endTime.isAfter(existingStart);

            if (overlap) {
                throw new OverlappingAppointmentException(
                        "Doctor already has an appointment from " +
                                existingStart.toLocalTime() + " to " +
                                existingEnd.toLocalTime() + "."
                );
            }
        }
    }

    // ====== Payments (Appointment + Prescription total) ======

    /**
     * Create and store a cash payment.
     * Prescription can be null if none exists.
     */
    public Payment makeCashPaymentForAppointment(Appointment appointment, Prescription prescription) {

        int paymentId = generatePaymentId();
        Payment payment = new CashPayment(
                paymentId,
                appointment,
                prescription,
                LocalDateTime.now()
        );
        addPayment(payment);
        return payment;
    }

    /**
     * Create and store a card payment.
     */
    public Payment makeCardPaymentForAppointment(Appointment appointment, Prescription prescription, String cardLast4Digits)
    {

        int paymentId = generatePaymentId();
        Payment payment = new CardPayment(paymentId, appointment, prescription, LocalDateTime.now(), cardLast4Digits);
        addPayment(payment);
        return payment;
    }
    public Prescription findPrescriptionByAppointment(Appointment appointment) {
        if (appointment == null) {
            return null;
        }
        for (Prescription p : prescriptions) {
            if (p.getAppointment() != null &&
                    p.getAppointment().getId() == appointment.getId()) {
                return p;
            }
        }
        return null;
    }
}
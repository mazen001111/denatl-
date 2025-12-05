package model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Prescription implements Comparable<Prescription> {

    private int id;
    private Patient patient;
    private Doctor doctor;
    private Appointment appointment;   // NEW: link to appointment
    private LocalDate date;
    private String notes;
    private List<PrescriptionItem> items = new ArrayList<>();

    public Prescription(int id,
                        Patient patient,
                        Doctor doctor,
                        LocalDate date,
                        String notes) {
        this.id = id;
        this.patient = patient;
        this.doctor = doctor;
        this.date = date;
        this.notes = notes;
    }

    // Optional convenience constructor if you ever want:
    public Prescription(int id,
                        Appointment appointment,
                        String notes) {
        this(id,
                appointment.getPatient(),
                appointment.getDoctor(),
                appointment.getStartTime().toLocalDate(),
                notes);
        this.appointment = appointment;
    }

    // ===== getters/setters =====

    public int getId() {
        return id;
    }

    public Patient getPatient() {
        return patient;
    }

    public Doctor getDoctor() {
        return doctor;
    }

    public Appointment getAppointment() {
        return appointment;
    }

    public void setAppointment(Appointment appointment) {
        this.appointment = appointment;
    }

    public LocalDate getDate() {
        return date;
    }

    public String getNotes() {
        return notes;
    }

    public List<PrescriptionItem> getItems() {
        return items;
    }

    public void addItem(PrescriptionItem item) {
        items.add(item);
    }

    public double getTotalCost() {
        double total = 0.0;
        for (PrescriptionItem item : items) {
            total += item.getLineTotal();
        }
        return total;
    }

    @Override
    public int compareTo(Prescription other) {
        return this.date.compareTo(other.date);
    }

    @Override
    public String toString() {
        return String.format("Prescription #%d for %s - %d items, Total: $%.2f",
                id, patient.getName(), items.size(), getTotalCost());
    }
}
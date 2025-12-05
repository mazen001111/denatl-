package model;

import enums.AppointmentStatus;
import java.time.LocalDateTime;

/**
 * Represents an appointment between a patient and a doctor.
 * Includes treatment information and implements Comparable for sorting by time.
 *
 * @author Som3aa
 */
public class Appointment implements Comparable<Appointment>
{

    private int id;
    private Patient patient;
    private Doctor doctor;
    private Treatment treatment;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private AppointmentStatus status;

    public Appointment(int id, Patient patient, Doctor doctor, Treatment treatment, LocalDateTime startTime, LocalDateTime endTime, AppointmentStatus status)
    {
        this.id = id;
        this.patient = patient;
        this.doctor = doctor;
        this.treatment = treatment;
        this.startTime = startTime;
        this.endTime = endTime;
        this.status = status;
    }

    public int getId() {
        return id;
    }

    public Patient getPatient()
    {
        return patient;
    }

    public Doctor getDoctor()
    {
        return doctor;
    }

    public Treatment getTreatment()
    {
        return treatment;
    }

    public LocalDateTime getStartTime()
    {
        return startTime;
    }

    public LocalDateTime getEndTime()
    {
        return endTime;
    }

    public AppointmentStatus getStatus()
    {
        return status;
    }

    public void setStatus(AppointmentStatus status)
    {
        this.status = status;
    }

    // doctor visit price + treatment price = total cost without prescription
    public double calculateCost()
    {
        double doctorFee = doctor.getVisitPrice();
        double treatmentFee = (treatment != null) ? treatment.getPrice() : 0.0;
        return doctorFee + treatmentFee;
    }

    @Override
    public int compareTo(Appointment other)
    {
        return this.startTime.compareTo(other.startTime);
    }

    @Override
    public String toString()
    {
        return String.format("Appointment #%d: %s with Dr. %s on %s",
                id, patient.getName(), doctor.getName(), startTime);
    }
}

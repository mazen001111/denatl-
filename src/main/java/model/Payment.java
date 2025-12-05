/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.time.LocalDateTime;

/**
 *
 * @author Som3aa
 */

public abstract class Payment { // Abstract

    protected int id;
    protected Appointment appointment;     //(doctor + treatment + cost+patient)
    protected Prescription prescription;   // prescription cost
    protected double amount;               // total amount = appointment + prescription cost
    protected LocalDateTime paymentDateTime;

    public Payment(int id, Appointment appointment, Prescription prescription, LocalDateTime paymentDateTime)
    {
        this.id = id;
        this.appointment = appointment;
        this.prescription = prescription;
        this.paymentDateTime = paymentDateTime;
        this.amount = calculateTotalAmount();
    }

    protected double calculateTotalAmount()
    {
        double total = 0.0;

        if (appointment != null)
        {
            total += appointment.calculateCost();
        }

        if (prescription != null)
        {
            total += prescription.getTotalCost();
        }

        return total;
    }

    public int getId()
    {
        return id;
    }

    public Appointment getAppointment()
    {
        return appointment;
    }

    public Prescription getPrescription()
    {
        return prescription;
    }

    public double getAmount()
    {
        return amount;
    }

    public LocalDateTime getPaymentDateTime()
    {
        return paymentDateTime;
    }

    public abstract String getPaymentType(); //cash or visa

    @Override
    public String toString()
    {
        return String.format("%s Payment #%d - $%.2f",
                getPaymentType(), id, amount);
    }
}

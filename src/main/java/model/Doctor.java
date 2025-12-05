/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.time.LocalTime;

/**
 *
 * @author Som3aa
 */

public class Doctor extends Person
{

    private String specialty;
    private LocalTime workStart;
    private LocalTime workEnd;
    private double visitPrice; // basic price per visit

    public Doctor(int id, String name, String phone, String email, String specialty, LocalTime workStart, LocalTime workEnd, double visitPrice)
    {
        super(id, name, phone, email);
        this.specialty = specialty;
        this.workStart = workStart;
        this.workEnd = workEnd;
        this.visitPrice = visitPrice;
    }

    public String getSpecialty()
    {
        return specialty;
    }

    public void setSpecialty(String specialty)
    {
        this.specialty = specialty;
    }

    public LocalTime getWorkStart()
    {
        return workStart;
    }

    public void setWorkStart(LocalTime workStart) //18:45:12.331 hou.min.sec.nan    
    {
        this.workStart = workStart;
    }

    public LocalTime getWorkEnd()
    {
        return workEnd;
    }

    public void setWorkEnd(LocalTime workEnd)
    {
        this.workEnd = workEnd;
    }

    public double getVisitPrice()
    {
        return visitPrice;
    }

    public void setVisitPrice(double visitPrice)
    {
        this.visitPrice = visitPrice;
    }

    @Override
    public void displayInfo()
    {
        System.out.println("Doctor #" + id + " - " + name + " (" + specialty + "), works " + workStart + " to " + workEnd + ", visit price=" + visitPrice);
    }

    @Override
    public String toString()
    {
        return String.format("Dr. %s (%s) - Hours: %s to %s",
                name, specialty, workStart, workEnd);
    }
}
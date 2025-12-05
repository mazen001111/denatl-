/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.time.LocalDate;

/**
 *
 * @author Som3aa
 */

public class Patient extends Person implements Comparable<Patient>
{

    private String address;
    private LocalDate dateOfBirth;

    public Patient(int id, String name, String phone, String email, String address, LocalDate dateOfBirth)
    {
        super(id, name, phone, email);
        this.address = address;
        this.dateOfBirth = dateOfBirth;
    }

    public String getAddress()
    {
        return address;
    }

    public void setAddress(String address)
    {
        this.address = address;
    }

    public LocalDate getDateOfBirth()
    {
        return dateOfBirth;
    }

    public void setDateOfBirth(LocalDate dateOfBirth)
    {
        this.dateOfBirth = dateOfBirth;
    }

    @Override
    public void displayInfo()
    {
        System.out.println("Patient #" + id + " - " + name + ", phone=" + phone + ", email=" + email);
    }


    @Override
    public int compareTo(Patient other)
    {
        return this.name.compareToIgnoreCase(other.name);
    }

    @Override
    public String toString()
    {
        return String.format("Patient #%d: %s (DOB: %s)", id, name, dateOfBirth);
    }
}

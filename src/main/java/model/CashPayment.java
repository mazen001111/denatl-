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

public class CashPayment extends Payment
{

    public CashPayment(int id, Appointment appointment, Prescription prescription, LocalDateTime paymentDateTime)
    {
        super(id, appointment, prescription, paymentDateTime);
    }

    @Override
    public String getPaymentType()
    {
        return "Cash";
    }

    @Override
    public String toString()
    {
        return String.format("Cash Payment #%d - $%.2f on %s",
                id, amount, paymentDateTime);
    }
}
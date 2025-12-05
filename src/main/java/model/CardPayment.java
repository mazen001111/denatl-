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

public class CardPayment extends Payment
{

    private String cardLast4Digits;

    public CardPayment(int id, Appointment appointment, Prescription prescription, LocalDateTime paymentDateTime, String cardLast4Digits)
    {
        super(id, appointment, prescription, paymentDateTime);
        this.cardLast4Digits = cardLast4Digits;
    }

    public String getCardLast4Digits()
    {
        return cardLast4Digits;
    }

    @Override
    public String getPaymentType()
    {
        return "Card";
    }

    @Override
    public String toString()
    {
        return String.format("Card Payment #%d - $%.2f (****%s) on %s",
                id, amount, cardLast4Digits, paymentDateTime);
    }
}
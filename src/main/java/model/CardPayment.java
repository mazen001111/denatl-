package model;

import java.time.LocalDateTime;

/**
 * Represents a card payment in the dental clinic system.
 * Includes tracking of the last 4 digits of the card used.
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
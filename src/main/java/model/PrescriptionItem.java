/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author Som3aa
 */

public class PrescriptionItem
{
    private String medicineName;
    private int quantity;
    private String instructions; // ياخد الدوا كام مره فاليوم
    private double unitPrice;    // for payment calc

    public PrescriptionItem(String medicineName, int quantity, String instructions, double unitPrice)
    {
        this.medicineName = medicineName;
        this.quantity = quantity;
        this.instructions = instructions;
        this.unitPrice = unitPrice;
    }

    public String getMedicineName()
    {
        return medicineName;
    }

    public void setMedicineName(String medicineName)
    {
        this.medicineName = medicineName;
    }

    public int getQuantity()
    {
        return quantity;
    }

    public void setQuantity(int quantity)
    {
        this.quantity = quantity;
    }

    public String getInstructions()
    {
        return instructions;
    }

    public void setInstructions(String instructions)
    {
        this.instructions = instructions;
    }

    public double getUnitPrice()
    {
        return unitPrice;
    }

    public void setUnitPrice(double unitPrice)
    {
        this.unitPrice = unitPrice;
    }

    public double getLineTotal()
    {
        return quantity * unitPrice;
    }

    @Override
    public String toString()
    {
        return String.format("%s x%d @ $%.2f = $%.2f",
                medicineName, quantity, unitPrice, getLineTotal());
    }
}

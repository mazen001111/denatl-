package model;

/**
 * Represents a dental treatment with pricing information.
 *
 * @author Som3aa
 */
public class Treatment
{
    private int id;
    private String name;      // e.g. "Cleaning", "Filling"
    private double price;     // base treatment price
    private String description;

    public Treatment(int id, String name, double price, String description)
    {
        this.id = id;
        this.name = name;
        this.price = price;
        this.description = description;
    }

    public int getId()
    {
        return id;
    }

    public String getName()
    {
        return name;
    }

    public void setName(String name)
    {
        this.name = name;
    }

    public double getPrice()
    {
        return price;
    }

    public void setPrice(double price)
    {
        this.price = price;
    }

    public String getDescription()
    {
        return description;
    }

    public void setDescription(String description)
    {
        this.description = description;
    }

    /**
     * Returns the treatment name for display in UI components like ComboBox.
     * For debugging with more details, use: id + " - " + name + " ($" + price + ")"
     */
    @Override
    public String toString()
    {
        return name;
    }
}

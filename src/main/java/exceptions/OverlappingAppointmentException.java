package exceptions;

/**
 * Exception thrown when a new appointment conflicts with an existing appointment.
 *
 * @author Som3aa
 */
public class OverlappingAppointmentException extends Exception
{

    public OverlappingAppointmentException(String message)
    {
        super(message);
    }
}

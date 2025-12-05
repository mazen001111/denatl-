package exceptions;

/**
 * Exception thrown when appointment data is invalid or malformed.
 *
 * @author Som3aa
 */
public class InvalidAppointmentException extends Exception
{

    public InvalidAppointmentException(String message)
    {
        super(message);
    }
}

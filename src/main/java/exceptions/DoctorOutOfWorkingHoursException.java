package exceptions;

/**
 * Exception thrown when an appointment is scheduled outside of a doctor's working hours.
 *
 * @author Som3aa
 */
public class DoctorOutOfWorkingHoursException extends Exception
{

    public DoctorOutOfWorkingHoursException(String message)
    {
        super(message);
    }
}

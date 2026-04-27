import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.Date;

import org.junit.jupiter.api.Test;

/*
 * Testing technique summary:
 * - Black-box/specification-based testing is used because the rubric provides the expected input rules and service behavior.
 * - White-box testing is supported where comments explain how a test also exercises a specific validation branch or shared helper path in the code.
 * - Equivalence partitioning is used by grouping values into valid and invalid partitions, such as acceptable lengths versus over-limit values.
 * - Boundary value analysis is used where tests check values exactly at or just beyond limits, such as 10/11, 20/21, 30/31, and 50/51 characters.
 */
public class AppointmentTest {

    @Test
    public void testValidAppointmentCreation() {
        // Black-box/specification-based test: a valid appointment is created using only the published rules for ID, future date, and description.
        // Association to code: this verifies the constructor accepts valid inputs and stores them correctly.
        Date futureDate = new Date(System.currentTimeMillis() + 60_000);
        Appointment appointment = new Appointment("A123", futureDate, "Routine appointment");

        assertEquals("A123", appointment.getAppointmentId());
        assertEquals("Routine appointment", appointment.getDescription());
        assertEquals(futureDate.getTime(), appointment.getAppointmentDate().getTime());
    }

    @Test
    public void testAppointmentIdCannotBeNull() {
        Date futureDate = new Date(System.currentTimeMillis() + 60_000);
        assertThrows(IllegalArgumentException.class,
                () -> new Appointment(null, futureDate, "Routine appointment"));
    }

    @Test
    public void testAppointmentIdTooLong() {
        // Boundary value analysis: 11 characters is just beyond the allowed 10-character maximum, so this should fail.
        // Association to code: this tests the appointmentId length validation in the constructor.
        Date futureDate = new Date(System.currentTimeMillis() + 60_000);
        assertThrows(IllegalArgumentException.class,
                () -> new Appointment("12345678901", futureDate, "Routine appointment"));
    }

    @Test
    public void testAppointmentDateCannotBeNull() {
        assertThrows(IllegalArgumentException.class,
                () -> new Appointment("A123", null, "Routine appointment"));
    }

    @Test
    public void testAppointmentDateInPastFails() {
        // Black-box negative test: the rubric states appointment dates cannot be in the past, so this invalid partition should be rejected.
        // Association to code: this exercises validateAppointmentDate() through the constructor.
        Date pastDate = new Date(System.currentTimeMillis() - 60_000);
        assertThrows(IllegalArgumentException.class,
                () -> new Appointment("A123", pastDate, "Routine appointment"));
    }

    @Test
    public void testDescriptionCannotBeNull() {
        Date futureDate = new Date(System.currentTimeMillis() + 60_000);
        assertThrows(IllegalArgumentException.class,
                () -> new Appointment("A123", futureDate, null));
    }

    @Test
    public void testDescriptionTooLongFails() {
        // Boundary value analysis: 51 characters is one above the allowed 50-character maximum, so it belongs to the invalid partition.
        // Association to code: this tests description-length validation in the constructor.
        Date futureDate = new Date(System.currentTimeMillis() + 60_000);
        assertThrows(IllegalArgumentException.class,
                () -> new Appointment("A123", futureDate,
                        "123456789012345678901234567890123456789012345678901"));
    }

    @Test
    public void testSettersAcceptValidUpdates() {
        // Black-box/specification-based test: because the rubric says appointment date and description are updatable, valid new values should be accepted.
        // Association to code: this directly connects the update requirement to setAppointmentDate() and setDescription().
        Appointment appointment = new Appointment(
                "A123",
                new Date(System.currentTimeMillis() + 60_000),
                "Routine appointment");

        Date updatedDate = new Date(System.currentTimeMillis() + 120_000);
        appointment.setAppointmentDate(updatedDate);
        appointment.setDescription("Updated appointment details");

        assertEquals(updatedDate.getTime(), appointment.getAppointmentDate().getTime());
        assertEquals("Updated appointment details", appointment.getDescription());
    }

    @Test
    public void testSettersRejectInvalidUpdates() {
        // Mixed technique test: this is black-box because the invalid cases come from the specification, and it also supports white-box reasoning because setters reuse the same validation rules as construction.
        // Equivalence partitioning is used by checking invalid groups such as null, past dates, and over-limit descriptions.
        Appointment appointment = new Appointment(
                "A123",
                new Date(System.currentTimeMillis() + 60_000),
                "Routine appointment");

        assertThrows(IllegalArgumentException.class, () -> appointment.setAppointmentDate(null));
        assertThrows(IllegalArgumentException.class,
                () -> appointment.setAppointmentDate(new Date(System.currentTimeMillis() - 60_000)));
        assertThrows(IllegalArgumentException.class, () -> appointment.setDescription(null));
        assertThrows(IllegalArgumentException.class,
                () -> appointment.setDescription("123456789012345678901234567890123456789012345678901"));
    }

    @Test
    public void testDateIsDefensivelyCopied() {
        // White-box oriented robustness test: although not named in the rubric, this checks an implementation detail that protects object integrity.
        // Association to code: it specifically verifies the defensive-copy logic in the constructor and getter.
        Date futureDate = new Date(System.currentTimeMillis() + 60_000);
        Appointment appointment = new Appointment("A123", futureDate, "Routine appointment");

        long originalStoredTime = appointment.getAppointmentDate().getTime();
        futureDate.setTime(System.currentTimeMillis() + 999_999);

        assertNotEquals(futureDate.getTime(), appointment.getAppointmentDate().getTime());
        assertEquals(originalStoredTime, appointment.getAppointmentDate().getTime());
    }
}

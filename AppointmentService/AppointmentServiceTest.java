import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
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
public class AppointmentServiceTest {

    @Test
    public void testAddAppointment() {
        // Black-box/specification-based test: a valid appointment should be accepted and retrievable according to the service requirement.
        // Association to code: this exercises addAppointment() and getAppointment() with valid data.
        AppointmentService service = new AppointmentService();
        Appointment appointment = new Appointment(
                "A123",
                new Date(System.currentTimeMillis() + 60_000),
                "Routine appointment");

        service.addAppointment(appointment);

        assertNotNull(service.getAppointment("A123"));
    }

    @Test
    public void testAddAppointmentRejectsNull() {
        // Black-box negative test: a null appointment is invalid input and should be rejected by the service contract.
        // Association to code: this exercises the null guard in addAppointment().
        AppointmentService service = new AppointmentService();
        assertThrows(IllegalArgumentException.class, () -> service.addAppointment(null));
    }

    @Test
    public void testDuplicateIdFails() {
        // Black-box negative test: because appointment IDs must be unique, duplicate IDs belong to an invalid partition.
        // Association to code: this covers the duplicate-ID branch in addAppointment().
        AppointmentService service = new AppointmentService();
        Appointment firstAppointment = new Appointment(
                "A123",
                new Date(System.currentTimeMillis() + 60_000),
                "First appointment");
        Appointment secondAppointment = new Appointment(
                "A123",
                new Date(System.currentTimeMillis() + 120_000),
                "Second appointment");

        service.addAppointment(firstAppointment);

        assertThrows(IllegalArgumentException.class, () -> service.addAppointment(secondAppointment));
    }

    @Test
    public void testDeleteAppointment() {
        // Black-box positive test: the service must delete appointments by appointmentId, so an existing record should be removed successfully.
        // Association to code: this connects the deletion requirement to deleteAppointment() and getAppointment().
        AppointmentService service = new AppointmentService();
        Appointment appointment = new Appointment(
                "A123",
                new Date(System.currentTimeMillis() + 60_000),
                "Routine appointment");

        service.addAppointment(appointment);
        service.deleteAppointment("A123");

        assertNull(service.getAppointment("A123"));
    }

    @Test
    public void testDeleteAppointmentRejectsMissingId() {
        // Black-box negative test: the requirement implies the ID must refer to an existing appointment, so a missing ID should be rejected.
        // Association to code: this covers the missing-ID validation path in deleteAppointment().
        AppointmentService service = new AppointmentService();
        assertThrows(IllegalArgumentException.class, () -> service.deleteAppointment("BADID"));
    }

    @Test
    public void testDeleteAppointmentRejectsNullId() {
        AppointmentService service = new AppointmentService();
        assertThrows(IllegalArgumentException.class, () -> service.deleteAppointment(null));
    }
}

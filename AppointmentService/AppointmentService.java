import java.util.HashMap;
import java.util.Map;

public class AppointmentService {
    // HashMap provides efficient in-memory storage keyed by the unique appointment ID.
    private final Map<String, Appointment> appointments = new HashMap<>();

    public void addAppointment(Appointment appointment) {
        // Reject null because the service cannot manage a missing object reference.
        if (appointment == null) {
            throw new IllegalArgumentException("Appointment cannot be null.");
        }

        // Duplicate IDs must be blocked to preserve uniqueness.
        if (appointments.containsKey(appointment.getAppointmentId())) {
            throw new IllegalArgumentException("Appointment ID must be unique.");
        }

        appointments.put(appointment.getAppointmentId(), appointment);
    }

    public void deleteAppointment(String appointmentId) {
        // The rubric requires deletion by appointmentId, so the ID must identify an existing record.
        if (appointmentId == null || !appointments.containsKey(appointmentId)) {
            throw new IllegalArgumentException("Appointment ID not found.");
        }

        appointments.remove(appointmentId);
    }

    public Appointment getAppointment(String appointmentId) {
        return appointments.get(appointmentId);
    }
}

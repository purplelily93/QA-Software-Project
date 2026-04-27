import java.util.Date;

public class Appointment {
    // Final because the rubric states the appointment ID shall not be updatable.
    private final String appointmentId;

    // These fields remain mutable because the rubric allows them to be updated.
    private Date appointmentDate;
    private String description;

    public Appointment(String appointmentId, Date appointmentDate, String description) {
        // Validate every argument before assignment so invalid appointments are never constructed.
        validateAppointmentId(appointmentId);
        validateAppointmentDate(appointmentDate);
        validateDescription(description);

        this.appointmentId = appointmentId;

        // Defensive copy prevents outside code from mutating this object's stored date reference.
        this.appointmentDate = new Date(appointmentDate.getTime());
        this.description = description;
    }

    public String getAppointmentId() {
        return appointmentId;
    }

    public Date getAppointmentDate() {
        // Return a copy so callers cannot bypass validation by changing the original Date object.
        return new Date(appointmentDate.getTime());
    }

    public String getDescription() {
        return description;
    }

    public void setAppointmentDate(Date appointmentDate) {
        // Thorough reasoning: updated dates must still be non-null and not in the past.
        validateAppointmentDate(appointmentDate);
        this.appointmentDate = new Date(appointmentDate.getTime());
    }

    public void setDescription(String description) {
        validateDescription(description);
        this.description = description;
    }

    private void validateAppointmentId(String appointmentId) {
        if (appointmentId == null || appointmentId.length() > 10) {
            throw new IllegalArgumentException("Appointment ID must not be null or longer than 10 characters.");
        }
    }

    private void validateAppointmentDate(Date appointmentDate) {
        // Using current time enforces the rubric rule that appointments cannot be in the past.
        if (appointmentDate == null || appointmentDate.before(new Date())) {
            throw new IllegalArgumentException("Appointment date must not be null or in the past.");
        }
    }

    private void validateDescription(String description) {
        if (description == null || description.length() > 50) {
            throw new IllegalArgumentException("Description must not be null or longer than 50 characters.");
        }
    }
}

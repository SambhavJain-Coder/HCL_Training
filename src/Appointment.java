import java.time.LocalDate;
import java.time.LocalTime;

public record Appointment(
        int id,
        Patient patient,
        Doctor doctor,
        LocalDate date,
        LocalTime time,
        AppointmentState state
) {
    public Appointment cancel() {
        return new Appointment(id, patient, doctor, date, time, new Cancelled());
    }

    public boolean isBooked() {
        return state instanceof Booked;
    }

    public String statusText() {
        // Pattern matching with instanceof.
        if (state instanceof Booked) {
            return "BOOKED";
        } else if (state instanceof Cancelled) {
            return "CANCELLED";
        }
        return "UNKNOWN";
    }

    @Override
    public String toString() {
        return """
                Appointment ID : %d
                Patient        : %s (ID: %d)
                Doctor         : %s (ID: %d)
                Date           : %s
                Time           : %s
                Fee            : Rs.%.2f
                Status         : %s
                """.formatted(
                id, patient.name(), patient.id(), doctor.name(), doctor.id(),
                date, time, doctor.fee(), statusText()
        );
    }
}

// A sealed interface restricts the possible appointment states.
public sealed interface AppointmentState permits Booked, Cancelled {
}

record Booked() implements AppointmentState {
}

record Cancelled() implements AppointmentState {
}

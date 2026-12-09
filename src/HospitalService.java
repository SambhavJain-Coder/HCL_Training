import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Predicate;
import java.util.function.Function;
import java.util.function.Consumer;
import java.util.function.Supplier;
import java.util.stream.Collectors;

public class HospitalService {
    // The assessment's five predefined doctor records.
    private final List<Doctor> doctors = List.of(
            new Doctor(101, "Dr. Amit", "Cardiologist", 800),
            new Doctor(102, "Dr. Priya", "Dermatologist", 600),
            new Doctor(103, "Dr. Rahul", "Neurologist", 1000),
            new Doctor(104, "Dr. Neha", "Dentist", 500),
            new Doctor(105, "Dr. Karan", "Orthopedic", 700)
    );

    // Sample patients are added because the assessment PDF does not supply patient records.
    private final Map<Integer, Patient> patients = Map.of(
            201, new Patient(201, "Rahul", 25, "9876543210"),
            202, new Patient(202, "Priya", 30, "9876543211"),
            203, new Patient(203, "Aarav", 22, "9876543212"),
            204, new Patient(204, "Ananya", 28, "9876543213")
    );

    private final List<Appointment> appointments = new ArrayList<>();
    private int nextAppointmentId = 5001;

    public List<Doctor> getDoctors() {
        return doctors;
    }

    public List<Appointment> getAppointments() {
        return List.copyOf(appointments);
    }

    public void displayDoctors() {
        System.out.println("\n========== DOCTOR LIST ==========");
        Supplier<List<Doctor>> doctorSupplier = () -> doctors;
        Function<Doctor, String> formatter = doctor -> doctor.toString();
        Consumer<String> printer = System.out::println;
        doctorSupplier.get().stream()
                .map(formatter)
                .forEach(printer);
    }

    public void searchDoctorBySpecialization(String specialization) {
        String search = specialization.strip();
        Predicate<Doctor> matches = doctor ->
                doctor.specialization().equalsIgnoreCase(search);

        List<Doctor> result = doctors.stream()
                .filter(matches)
                .toList();

        if (result.isEmpty()) {
            System.out.println("No doctor found for this specialization.");
        } else {
            result.forEach(System.out::println);
        }
    }

    public void searchPatientById(int patientId) {
        Optional<Patient> patient = Optional.ofNullable(patients.get(patientId));
        patient.ifPresentOrElse(
                System.out::println,
                () -> System.out.println("Patient not found.")
        );
    }

    public void displayDoctorsWithFeeAbove600() {
        System.out.println("\nDoctors with consultation fee above Rs.600:");
        doctors.stream()
                .filter(doctor -> doctor.fee() > 600)
                .forEach(System.out::println);
    }

    public void displayDoctorsSortedByFee() {
        System.out.println("\nDoctors sorted by consultation fee:");
        doctors.stream()
                .sorted(Comparator.comparingDouble(Doctor::fee))
                .forEach(System.out::println);
    }

    public void bookAppointment(int patientId, int doctorId,
                                LocalDate date, LocalTime time) {
        Optional<Patient> patientOptional = Optional.ofNullable(patients.get(patientId));
        Optional<Doctor> doctorOptional = doctors.stream()
                .filter(doctor -> doctor.id() == doctorId)
                .findFirst();

        if (patientOptional.isEmpty()) {
            System.out.println("Invalid patient ID. Appointment not booked.");
            return;
        }
        if (doctorOptional.isEmpty()) {
            System.out.println("Invalid doctor ID. Appointment not booked.");
            return;
        }

        Patient patient = patientOptional.get();
        Doctor doctor = doctorOptional.get();

        boolean duplicate = appointments.stream().anyMatch(existing ->
                existing.isBooked()
                        && existing.doctor().id() == doctorId
                        && existing.date().equals(date)
                        && existing.time().equals(time)
        );

        if (duplicate) {
            System.out.println("This doctor already has a booked appointment at that date and time.");
            return;
        }

        Appointment appointment = new Appointment(
                nextAppointmentId++, patient, doctor, date, time, new Booked()
        );
        appointments.add(appointment);

        System.out.println("\n========== CONFIRMATION ==========");
        System.out.println(appointment);
        System.out.println("Appointment booked successfully!");
    }

    public void searchAppointmentById(int appointmentId) {
        Optional<Appointment> result = appointments.stream()
                .filter(appointment -> appointment.id() == appointmentId)
                .findFirst();

        result.ifPresentOrElse(
                System.out::println,
                () -> System.out.println("Appointment not found.")
        );
    }

    public void displayAllAppointments() {
        if (appointments.isEmpty()) {
            System.out.println("No appointments available.");
            return;
        }
        appointments.forEach(System.out::println);
    }

    public void cancelAppointment(int appointmentId) {
        for (int i = 0; i < appointments.size(); i++) {
            Appointment current = appointments.get(i);
            if (current.id() == appointmentId) {
                if (!current.isBooked()) {
                    System.out.println("This appointment is already cancelled.");
                    return;
                }
                appointments.set(i, current.cancel());
                System.out.println("Appointment cancelled successfully.");
                return;
            }
        }
        System.out.println("Appointment not found.");
    }

    public void displayTodaysAppointments() {
        List<Appointment> todays = appointments.stream()
                .filter(appointment -> appointment.date().equals(LocalDate.now()))
                .toList();

        if (todays.isEmpty()) {
            System.out.println("No appointments scheduled for today.");
        } else {
            todays.forEach(System.out::println);
        }
    }

    public long countTotalAppointments() {
        return appointments.size();
    }

    public long countBookedAppointments() {
        return appointments.stream().filter(Appointment::isBooked).count();
    }

    public long countCancelledAppointments() {
        return appointments.stream().filter(a -> !a.isBooked()).count();
    }

    public double calculateRevenue() {
        return appointments.stream()
                .filter(Appointment::isBooked)
                .mapToDouble(appointment -> appointment.doctor().fee())
                .sum();
    }

    public Map<String, Long> appointmentsGroupedByDoctor() {
        return appointments.stream()
                .collect(Collectors.groupingBy(
                        appointment -> appointment.doctor().name(),
                        Collectors.counting()
                ));
    }

    public Optional<Map.Entry<String, Long>> busiestDoctor() {
        return appointmentsGroupedByDoctor().entrySet().stream()
                .max(Map.Entry.comparingByValue());
    }

    public String createStatisticsReport() {
        return """
                ========== HOSPITAL REPORT ==========
                Total Appointments     : %d
                Booked Appointments    : %d
                Cancelled Appointments : %d
                Busiest Doctor         : %s
                Doctor-wise Appointments:
                %s
                """.formatted(
                countTotalAppointments(),
                countBookedAppointments(),
                countCancelledAppointments(),
                busiestDoctor().map(e -> e.getKey() + " (" + e.getValue() + ")")
                        .orElse("No appointments yet"),
                appointmentsGroupedByDoctor()
        );
    }
}

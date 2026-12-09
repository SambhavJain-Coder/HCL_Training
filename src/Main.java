import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        HospitalService hospital = new HospitalService();
        ReportService reports = new ReportService(hospital);

        boolean running = true;
        while (running) {
            printMenu();
            int choice = readInt("Enter your choice: ");

            // Switch expression (arrow-style switch).
            String action = switch (choice) {
                case 1 -> "Display all doctors";
                case 2 -> "Search doctor";
                case 3 -> "Search patient";
                case 4 -> "Book appointment";
                case 5 -> "Display appointments";
                case 6 -> "Search appointment";
                case 7 -> "Cancel appointment";
                case 8 -> "Today's appointments";
                case 9 -> "Hospital report";
                case 10 -> "Async report";
                case 11 -> "Exit";
                case 12 -> "Filter doctors by fee";
                case 13 -> "Sort doctors by fee";
                default -> "Invalid choice";
            };

            if (choice < 1 || choice > 13) {
                System.out.println(action + ". Please choose 1 to 13.");
                continue;
            }

            switch (choice) {
                case 1 -> hospital.displayDoctors();
                case 2 -> {
                    System.out.print("Enter specialization: ");
                    hospital.searchDoctorBySpecialization(scanner.nextLine().strip());
                }
                case 3 -> hospital.searchPatientById(readInt("Enter patient ID: "));
                case 4 -> bookAppointment(hospital);
                case 5 -> hospital.displayAllAppointments();
                case 6 -> hospital.searchAppointmentById(readInt("Enter appointment ID: "));
                case 7 -> hospital.cancelAppointment(readInt("Enter appointment ID: "));
                case 8 -> hospital.displayTodaysAppointments();
                case 9 -> reports.generateHospitalReport();
                case 10 -> reports.generateAsyncReport();
                case 11 -> {
                    running = false;
                    System.out.println("Thank you for using Smart Hospital Appointment Management!");
                }
                case 12 -> hospital.displayDoctorsWithFeeAbove600();
                case 13 -> hospital.displayDoctorsSortedByFee();
                default -> System.out.println(action);
            }
        }
    }

    private static void printMenu() {
        System.out.println("""

                =====================================
                   HOSPITAL APPOINTMENT MANAGEMENT
                =====================================
                1. Display All Doctors
                2. Search Doctor By Specialization
                3. Search Patient By ID
                4. Book Appointment
                5. Display All Appointments
                6. Search Appointment By ID
                7. Cancel Appointment
                8. Display Today's Appointments
                9. Generate Hospital Report
                10. Generate Async Report
                11. Exit
                12. Filter Doctors With Fee Above Rs.600
                13. Sort Doctors By Consultation Fee
                """);
    }

    private static void bookAppointment(HospitalService hospital) {
        System.out.println("\n========== BOOK APPOINTMENT ==========");
        int patientId = readInt("Enter Patient ID: ");
        int doctorId = readInt("Enter Doctor ID: ");

        try {
            System.out.print("Enter date (YYYY-MM-DD): ");
            LocalDate date = LocalDate.parse(scanner.nextLine().strip());

            System.out.print("Enter time (HH:MM, 24-hour format): ");
            LocalTime time = LocalTime.parse(scanner.nextLine().strip());

            hospital.bookAppointment(patientId, doctorId, date, time);
        } catch (DateTimeParseException exception) {
            System.out.println("Invalid date or time format. Please try again.");
        }
    }

    private static int readInt(String message) {
        while (true) {
            System.out.print(message);
            String input = scanner.nextLine().strip();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException exception) {
                System.out.println("Please enter a valid whole number.");
            }
        }
    }
}

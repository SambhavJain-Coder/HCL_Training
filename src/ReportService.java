import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class ReportService {
    private final HospitalService hospitalService;

    public ReportService(HospitalService hospitalService) {
        this.hospitalService = hospitalService;
    }

    public void generateHospitalReport() {
        System.out.println(hospitalService.createStatisticsReport());
        System.out.printf("Total Revenue : Rs.%.2f%n", hospitalService.calculateRevenue());
        System.out.println("Report Generated Successfully!");
    }

    public void generateAsyncReport() {
        System.out.println("\nGenerating report asynchronously...");

        ExecutorService executor = Executors.newFixedThreadPool(2);
        try {
            // Callable + Future: submit one background task and retrieve its result.
            Future<Long> totalAppointmentsFuture =
                    executor.submit(() -> hospitalService.countTotalAppointments());

            // Two separate asynchronous tasks: statistics and revenue.
            CompletableFuture<String> statisticsTask =
                    CompletableFuture.supplyAsync(
                            hospitalService::createStatisticsReport, executor);

            CompletableFuture<Double> revenueTask =
                    CompletableFuture.supplyAsync(
                            hospitalService::calculateRevenue, executor);

            // Future.get() retrieves the Callable result. The two CompletableFuture tasks
            // continue independently while that result is collected.
            long totalFromCallable = totalAppointmentsFuture.get();

            // thenApply transforms a result; thenAccept displays the final combined report.
            CompletableFuture<Void> finalReport = statisticsTask
                    .thenCombine(revenueTask,
                            (statistics, revenue) -> statistics
                                    + "Total Revenue : Rs."
                                    + String.format("%.2f", revenue)
                                    + "\n")
                    .thenApply(report -> report
                            + "Total appointments verified using Future: "
                            + totalFromCallable + "\n")
                    .thenAccept(System.out::println);

            finalReport.join();
            System.out.println("Async report generated successfully!");
        } catch (Exception exception) {
            System.out.println("Could not generate async report: " + exception.getMessage());
        } finally {
            executor.shutdown();
        }
    }
}

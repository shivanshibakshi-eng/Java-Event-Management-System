
package event;

import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

interface Reportable {
    void generateReport();
}

public class ReportManagement implements Reportable {

    // 1. Financial Report
    public static void financialReport(Scanner sc) {
        System.out.println("\n========== FINANCIAL REPORT ==========");
        System.out.println("Total Sponsorship: Rs. "+ SponsorManagement.getTotalSponsorship());
        System.out.println("Total Expenses: Rs. "+ ExpenseManagement.getTotalExpenses());
        System.out.println("Approved Expenses: Rs. "+ ExpenseManagement.getApprovedExpenses());
        System.out.println("Pending Expenses: Rs. "+ ExpenseManagement.getPendingExpenses());
        System.out.println("======================================");
    }

    // 2. Event Budget Report
    public static void eventBudgetReport(Scanner sc) {
        int eventId = readInt(sc, "Enter Event ID: ");

        System.out.println("\n========== EVENT BUDGET REPORT ==========");
        System.out.println("Event ID: " + eventId);
        System.out.println("Approved Expenses: Rs. "+ BudgetManagement.getEventApprovedExpense(eventId));
        System.out.println("=========================================");
    }

    // 3. Sponsorship Report
    public static void sponsorshipReport() {
        System.out.println("\n========== SPONSORSHIP REPORT ==========");
        SponsorManagement.displaySponsors();
        System.out.println("Total Sponsorship: Rs. "+ SponsorManagement.getTotalSponsorship());
        System.out.println("========================================");
    }

    // 4. Expense Report
    public static void expenseReport() {
        System.out.println("\n========== EXPENSE REPORT ==========");
        ExpenseManagement.displayExpenses();
        System.out.println("Total Expenses: Rs. "+ ExpenseManagement.getTotalExpenses());
        System.out.println("Approved Expenses: Rs. "+ ExpenseManagement.getApprovedExpenses());
        System.out.println("Pending Expenses: Rs. "+ ExpenseManagement.getPendingExpenses());
        System.out.println("===================================");
    }

    // 5. Volunteer Report
    public static void volunteerReport() {
        System.out.println("\n========== VOLUNTEER REPORT ==========");
        VolunteerManagement.displayVolunteers();
        System.out.println("Total Volunteers: "+ VolunteerManagement.volunteers.size());
        System.out.println("======================================");
    }

    // 6. Attendance Report
    public static void attendanceReport() {
        System.out.println("\n========== ATTENDANCE REPORT ==========");
        AttendanceManagement.displayAttendance();
        System.out.println("Total Attendance Records: "+ AttendanceManagement.attendanceList.size());
        System.out.println("=======================================");
    }

    // 7. Certificate Report
    public static void certificateReport() {
        System.out.println("\n========== CERTIFICATE REPORT ==========");
        CertificateManagement.displayCertificates();
        System.out.println("Total Certificates: "+ CertificateManagement.certificates.size());
        System.out.println("========================================");
    }

    // 8. Build the complete report as text
    public static String buildCompleteReport() {
        StringBuilder report = new StringBuilder();

        report.append("====================================\n");
        report.append("     EVENT MANAGEMENT REPORT\n");
        report.append("====================================\n\n");

        report.append("FINANCIAL SUMMARY\n");
        report.append("-----------------\n");
        report.append("Total Sponsorship: Rs. ")
                .append(SponsorManagement.getTotalSponsorship())
                .append("\n");
        report.append("Total Expenses: Rs. ")
                .append(ExpenseManagement.getTotalExpenses())
                .append("\n");
        report.append("Approved Expenses: Rs. ")
                .append(ExpenseManagement.getApprovedExpenses())
                .append("\n");
        report.append("Pending Expenses: Rs. ")
                .append(ExpenseManagement.getPendingExpenses())
                .append("\n\n");

        report.append("RESOURCE SUMMARY\n");
        report.append("----------------\n");
        report.append("Number of Budgets: ")
                .append(BudgetManagement.budgets.size())
                .append("\n");
        report.append("Total Volunteers: ")
                .append(VolunteerManagement.volunteers.size())
                .append("\n");
        report.append("Attendance Records: ")
                .append(AttendanceManagement.attendanceList.size())
                .append("\n");
        report.append("Certificates Generated: ")
                .append(CertificateManagement.certificates.size())
                .append("\n");

        report.append("\n====================================\n");
        report.append("          END OF REPORT\n");
        report.append("====================================\n");

        return report.toString();
    }

    // 9. Display Complete Report
    public static void completeReport() {
        System.out.println(buildCompleteReport());
    }

    // 10. Export Complete Report to a Text File
    public static void exportCompleteReport() {
        try (FileWriter writer = new FileWriter("event_report.txt")) {
            writer.write(buildCompleteReport());

            System.out.println(
                    "Report exported successfully to event_report.txt");
        } catch (IOException e) {
            System.out.println("Error exporting report: " + e.getMessage());
        }
    }

    // 11. Multithreading Demonstration
    public static void generateReportsUsingThreads() {

        System.out.println("\nStarting report threads...");

        // Thread 1: Financial Report
        Thread financialThread = new Thread(() -> {
            System.out.println("\n[Thread 1] Financial Summary");
            System.out.println("Total Sponsorship: Rs. "+ SponsorManagement.getTotalSponsorship());
            System.out.println("Total Expenses: Rs. "+ ExpenseManagement.getTotalExpenses());
            System.out.println("Approved Expenses: Rs. "+ ExpenseManagement.getApprovedExpenses());
            System.out.println("Pending Expenses: Rs. "+ ExpenseManagement.getPendingExpenses());
        }, "FinancialReportThread");

        // Thread 2: Event Activity Report
        Thread activityThread = new Thread(() -> {
            System.out.println("\n[Thread 2] Event Activity Summary");
            System.out.println("Number of Budgets: "+ BudgetManagement.budgets.size());
            System.out.println("Total Volunteers: "+ VolunteerManagement.volunteers.size());
            System.out.println("Attendance Records: "+ AttendanceManagement.attendanceList.size());
            System.out.println("Certificates Generated: "+ CertificateManagement.certificates.size());
        }, "ActivityReportThread");

        // Start both threads
        financialThread.start();
        activityThread.start();

        // Wait for both threads to finish
        try {
            financialThread.join();
            activityThread.join();

            System.out.println("\nBoth report threads completed successfully.");

        } catch (InterruptedException e) {
            System.out.println("Report generation was interrupted.");
            Thread.currentThread().interrupt();
        }
    }

    // Interface implementation
    @Override
    public void generateReport() {
        completeReport();
    }

    // Read integer input safely using the shared Scanner
    private static int readInt(Scanner sc, String message) {
        while (true) {
            System.out.print(message);
            String input = sc.nextLine().trim();

            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
            }
        }
    }

    // 12. Report Management Menu
    public static void run(Scanner sc) {

        int choice;

        do {
            System.out.println("\n================================");
            System.out.println("       REPORT MANAGEMENT");
            System.out.println("================================");
            System.out.println("1. Financial Report");
            System.out.println("2. Event Budget Report");
            System.out.println("3. Sponsorship Report");
            System.out.println("4. Expense Report");
            System.out.println("5. Volunteer Report");
            System.out.println("6. Attendance Report");
            System.out.println("7. Certificate Report");
            System.out.println("8. Complete Report");
            System.out.println("9. Export Complete Report");
            System.out.println("10. Generate Reports Using Multithreading");
            System.out.println("11. Back to Main Menu");
            System.out.println("================================");

            choice = readInt(sc, "Enter your choice: ");

            switch (choice) {
                case 1:
                    financialReport(sc);
                    break;

                case 2:
                    eventBudgetReport(sc);
                    break;

                case 3:
                    sponsorshipReport();
                    break;

                case 4:
                    expenseReport();
                    break;

                case 5:
                    volunteerReport();
                    break;

                case 6:
                    attendanceReport();
                    break;

                case 7:
                    certificateReport();
                    break;

                case 8:
                    completeReport();
                    break;

                case 9:
                    exportCompleteReport();
                    break;

                case 10:
                    generateReportsUsingThreads();
                    break;

                case 11:
                    System.out.println("Returning to Main Menu...");
                    break;

                default:
                    System.out.println("Invalid choice. Please enter a number from 1 to 11.");
            }

        } while (choice != 11);
    }

    // Allows this class to run independently for testing
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            run(sc);
        }
    }
}

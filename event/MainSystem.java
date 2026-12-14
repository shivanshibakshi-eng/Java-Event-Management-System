package event;

import java.util.Scanner;

public class MainSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int choice = 0;

        do {
            System.out.println("\n==============================================");
            System.out.println("   EVENT, CONFERENCE & RESOURCE MANAGEMENT");
            System.out.println("==============================================");

            System.out.println("\n--- EVENT & REGISTRATION ---");
            System.out.println("1. Event Management");
            System.out.println("2. Participant Registration");
            System.out.println("3. Ticket Management");
            System.out.println("4. Waiting List Management");
            System.out.println("5. Registration Statistics");

            System.out.println("\n--- VENUE & SCHEDULING ---");
            System.out.println("6. Speaker Management");
            System.out.println("7. Venue Management");
            System.out.println("8. Schedule Management");

            System.out.println("\n--- VOLUNTEER & ATTENDANCE ---");
            System.out.println("9. Volunteer Management");
            System.out.println("10. Attendance Management");
            System.out.println("11. Certificate Management");

            System.out.println("\n--- SPONSORSHIP & FINANCE ---");
            System.out.println("12. Sponsor Management");
            System.out.println("13. Expense Management");
            System.out.println("14. Budget Management");
            System.out.println("15. Report Management");

            System.out.println("\n16. Exit");
            System.out.println("==============================================");
            System.out.print("Enter your choice: ");

            try {
                String input = sc.nextLine();

                // Check whether input contains only digits
                if (!input.matches("[0-9]+")) {
                    throw new MenuInputException("Please enter numbers only.");
                }

                choice = Integer.parseInt(input);

                // Check the menu range
                if (choice < 1 || choice > 16) {
                    throw new MenuInputException("Please enter a choice between 1 and 16.");
                }

                switch (choice) {

                    case 1:
                        EventManagement.run(sc);
                        break;

                    case 2:
                        ParticipantManagement.run(sc);
                        break;

                    case 3:
                        TicketManagement.run(sc);
                        break;

                    case 4:
                        WaitingListManagement.run(sc);
                        break;

                    case 5:
                        RegistrationStatistics.run(sc);
                        break;

                    case 6:
                        SpeakerManagement.run(sc);
                        break;

                    case 7:
                        VenueManagement.run(sc);
                        break;

                    case 8:
                        ScheduleManager.run(sc);
                        break;

                    case 9:
                        VolunteerManagement.run(sc);
                        break;

                    case 10:
                        AttendanceManagement.run(sc);
                        break;

                    case 11:
                        CertificateManagement.run(sc);
                        break;

                    case 12:
                        SponsorManagement.run(sc);
                        break;

                    case 13:
                        ExpenseManagement.run(sc);
                        break;

                    case 14:
                        BudgetManagement.run(sc);
                        break;

                    case 15:
                        ReportManagement.run(sc);
                        break;

                    case 16:
                        System.out.println("Exiting.....");
                        break;
                }

            } catch (MenuInputException e) {
                System.out.println("Exception: " + e.getMessage());
                choice = 0;

            } catch (NumberFormatException e) {
                System.out.println("Exception: Number is too large.");
                choice = 0;

            } finally {
                System.out.println("Operation completed.");
            }

        } while (choice != 16);

        sc.close();
    }
}
// User-defined exception
class MenuInputException extends Exception {

    public MenuInputException(String message) {
        super(message);
    }
}
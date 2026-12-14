package event;

import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

class Attendance {

    private int attendanceId;
    private int participantId;
    private int eventId;
    private String date;
    private String status;

    public Attendance(int attendanceId, int participantId,int eventId, String date, String status) {

        this.attendanceId = attendanceId;
        this.participantId = participantId;
        this.eventId = eventId;
        this.date = date;
        this.status = status;
    }

    public int getAttendanceId() {
        return attendanceId;
    }

    public int getParticipantId() {
        return participantId;
    }

    public int getEventId() {
        return eventId;
    }

    public String getDate() {
        return date;
    }

    public String getStatus() {
        return status;
    }

    public void display() {

        System.out.println("--------------------------------------");
        System.out.println("Attendance ID : " + attendanceId);
        System.out.println("Participant ID : " + participantId);
        System.out.println("Event ID       : " + eventId);
        System.out.println("Date           : " + date);
        System.out.println("Status         : " + status);
        System.out.println("--------------------------------------");
    }

    public String toFileFormat() {

        return attendanceId + "," +
               participantId + "," +
               eventId + "," +
               date + "," +
               status;
    }
}

public class AttendanceManagement {

    static ArrayList<Attendance> attendanceList =
            new ArrayList<>();

    static int attendanceCounter = 1;

    static final String FILE_NAME = "attendance.txt";

    // Mark attendance
    public static void markAttendance(Scanner sc) {

        System.out.println("\n===== MARK ATTENDANCE =====");

        System.out.print("Enter Participant ID: ");
        int participantId = sc.nextInt();

        System.out.print("Enter Event ID: ");
        int eventId = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter date (DD-MM-YYYY): ");
        String date = sc.nextLine();

        System.out.println("\nSelect Attendance Status:");
        System.out.println("1. Present");
        System.out.println("2. Absent");

        System.out.print("Enter choice: ");
        int statusChoice = sc.nextInt();
        sc.nextLine();

        String status;

        if (statusChoice == 1) {
            status = "Present";
        } else if (statusChoice == 2) {
            status = "Absent";
        } else {
            System.out.println("Invalid attendance status.");
            return;
        }

        Attendance attendance = new Attendance(
                attendanceCounter++,
                participantId,
                eventId,
                date,
                status
        );

        attendanceList.add(attendance);

        saveAttendance(attendance);

        System.out.println("\nAttendance marked successfully!");
    }

    // Save attendance
    public static void saveAttendance(Attendance attendance) {

        try (FileWriter fw = new FileWriter(FILE_NAME, true);
             BufferedWriter bw = new BufferedWriter(fw)) {

            bw.write(attendance.toFileFormat());
            bw.newLine();

        } catch (IOException e) {

            System.out.println(
                    "Error saving attendance: " + e.getMessage()
            );
        }
    }

    // Display all attendance
    public static void displayAttendance() {

        System.out.println("\n===== ALL ATTENDANCE RECORDS =====");

        if (attendanceList.isEmpty()) {

            System.out.println("No attendance records found.");
            return;
        }

        for (Attendance attendance : attendanceList) {
            attendance.display();
        }
    }

    // Search attendance
    public static void searchAttendance(Scanner sc) {

        System.out.println("\n===== SEARCH ATTENDANCE =====");

        System.out.print("Enter Participant ID: ");
        int participantId = sc.nextInt();

        System.out.print("Enter Event ID: ");
        int eventId = sc.nextInt();
        sc.nextLine();

        boolean found = false;

        for (Attendance attendance : attendanceList) {

            if (attendance.getParticipantId() == participantId &&
                attendance.getEventId() == eventId) {

                attendance.display();
                found = true;
            }
        }

        if (!found) {
            System.out.println("Attendance record not found.");
        }
    }

    // Attendance summary
    public static void attendanceSummary(Scanner sc) {

        System.out.println("\n===== ATTENDANCE SUMMARY =====");

        System.out.print("Enter Event ID: ");
        int eventId = sc.nextInt();
        sc.nextLine();

        int present = 0;
        int absent = 0;

        for (Attendance attendance : attendanceList) {

            if (attendance.getEventId() == eventId) {

                if (attendance.getStatus().equalsIgnoreCase("Present")) {
                    present++;
                } else {
                    absent++;
                }
            }
        }

        System.out.println("\nEvent ID : " + eventId);
        System.out.println("Present  : " + present);
        System.out.println("Absent   : " + absent);
        System.out.println("Total    : " + (present + absent));
    }

    // Main menu
    public static void run(Scanner sc) {

        int choice;

        do {

            System.out.println("\n=================================");
            System.out.println("     ATTENDANCE MANAGEMENT");
            System.out.println("=================================");
            System.out.println("1. Mark Attendance");
            System.out.println("2. Display Attendance");
            System.out.println("3. Search Attendance");
            System.out.println("4. Attendance Summary");
            System.out.println("5. Back to Main Menu");
            System.out.println("=================================");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    markAttendance(sc);
                    break;

                case 2:
                    displayAttendance();
                    break;

                case 3:
                    searchAttendance(sc);
                    break;

                case 4:
                    attendanceSummary(sc);
                    break;

                case 5:
                    System.out.println("Returning to Main Menu...");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }

        } while (choice != 5);
    }
}
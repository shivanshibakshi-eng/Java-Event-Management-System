package event;

import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

class Schedule {

    private int scheduleId;
    private int eventId;
    private int speakerId;
    private int venueId;
    private String date;
    private String startTime;
    private String endTime;

    public Schedule(int scheduleId, int eventId, int speakerId,
                    int venueId, String date,
                    String startTime, String endTime) {

        this.scheduleId = scheduleId;
        this.eventId = eventId;
        this.speakerId = speakerId;
        this.venueId = venueId;
        this.date = date;
        this.startTime = startTime;
        this.endTime = endTime;
    }

    public int getScheduleId() {
        return scheduleId;
    }

    public int getEventId() {
        return eventId;
    }

    public int getSpeakerId() {
        return speakerId;
    }

    public int getVenueId() {
        return venueId;
    }

    public String getDate() {
        return date;
    }

    public String getStartTime() {
        return startTime;
    }

    public String getEndTime() {
        return endTime;
    }

    public void displaySchedule() {

        System.out.println("----------------------------------------");
        System.out.println("Schedule ID : " + scheduleId);
        System.out.println("Event ID    : " + eventId);
        System.out.println("Speaker ID  : " + speakerId);
        System.out.println("Venue ID    : " + venueId);
        System.out.println("Date        : " + date);
        System.out.println("Start Time  : " + startTime);
        System.out.println("End Time    : " + endTime);
    }

    public String toFileFormat() {

        return scheduleId + "," + eventId + "," +
               speakerId + "," + venueId + "," +
               date + "," + startTime + "," + endTime;
    }
}

public class ScheduleManager {

    static ArrayList<Schedule> schedules = new ArrayList<>();

    static int scheduleCounter = 1;

    // Check time overlap
    public static boolean timeOverlap(
            String start1,
            String end1,
            String start2,
            String end2) {

        return start1.compareTo(end2) < 0 &&
               start2.compareTo(end1) < 0;
    }

    // Check speaker conflict
    public static boolean speakerConflict(
            int speakerId,
            String date,
            String startTime,
            String endTime) {

        for (Schedule schedule : schedules) {

            if (schedule.getSpeakerId() == speakerId &&
                schedule.getDate().equals(date)) {

                if (timeOverlap(
                        startTime,
                        endTime,
                        schedule.getStartTime(),
                        schedule.getEndTime())) {

                    return true;
                }
            }
        }

        return false;
    }

    // Check venue conflict
    public static boolean venueConflict(
            int venueId,
            String date,
            String startTime,
            String endTime) {

        for (Schedule schedule : schedules) {

            if (schedule.getVenueId() == venueId &&
                schedule.getDate().equals(date)) {

                if (timeOverlap(
                        startTime,
                        endTime,
                        schedule.getStartTime(),
                        schedule.getEndTime())) {

                    return true;
                }
            }
        }

        return false;
    }

    // Create schedule
    public static void createSchedule(Scanner sc) {

        System.out.println("\n========== CREATE SCHEDULE ==========");

        System.out.print("Enter Event ID: ");
        int eventId = sc.nextInt();

        System.out.print("Enter Speaker ID: ");
        int speakerId = sc.nextInt();

        System.out.print("Enter Venue ID: ");
        int venueId = sc.nextInt();

        sc.nextLine();

        // Check speaker
        if (SpeakerManagement.findSpeaker(speakerId) == null) {

            System.out.println("Speaker not found!");
            return;
        }

        // Check venue
        if (VenueManagement.findVenue(venueId) == null) {

            System.out.println("Venue not found!");
            return;
        }

        System.out.print("Enter Date (YYYY-MM-DD): ");
        String date = sc.nextLine();

        System.out.print("Enter Start Time (HH:MM): ");
        String startTime = sc.nextLine();

        System.out.print("Enter End Time (HH:MM): ");
        String endTime = sc.nextLine();

        // Check speaker conflict
        if (speakerConflict(
                speakerId,
                date,
                startTime,
                endTime)) {

            System.out.println(
                "ERROR: Speaker is already scheduled during this time."
            );

            return;
        }

        // Check venue conflict
        if (venueConflict(
                venueId,
                date,
                startTime,
                endTime)) {

            System.out.println(
                "ERROR: Venue is already booked during this time."
            );

            return;
        }

        Schedule schedule = new Schedule(
                scheduleCounter++,
                eventId,
                speakerId,
                venueId,
                date,
                startTime,
                endTime
        );

        schedules.add(schedule);

        saveScheduleToFile(schedule);

        System.out.println("\nSchedule created successfully!");
    }

    // Save schedule
    public static void saveScheduleToFile(Schedule schedule) {

        try (FileWriter fw =
                new FileWriter("schedules.txt", true)) {

            fw.write(schedule.toFileFormat() + "\n");

        } catch (IOException e) {

            System.out.println(
                "Error saving schedule: " +
                e.getMessage()
            );
        }
    }

    // Display schedules
    public static void displaySchedules() {

        System.out.println("\n========== ALL SCHEDULES ==========");

        if (schedules.isEmpty()) {

            System.out.println("No schedules available.");
            return;
        }

        for (Schedule schedule : schedules) {

            schedule.displaySchedule();
        }
    }

    // Search schedule
    public static void searchSchedule(Scanner sc) {

        System.out.print("\nEnter Schedule ID: ");

        int id = sc.nextInt();

        for (Schedule schedule : schedules) {

            if (schedule.getScheduleId() == id) {

                schedule.displaySchedule();
                return;
            }
        }

        System.out.println("Schedule not found!");
    }

    // Main menu
    public static void run(Scanner sc) {

        int choice;

        do {

            System.out.println("\n================================");
            System.out.println("       SCHEDULE MANAGEMENT");
            System.out.println("================================");
            System.out.println("1. Create Schedule");
            System.out.println("2. Display All Schedules");
            System.out.println("3. Search Schedule");
            System.out.println("4. Back to Main Menu");
            System.out.println("================================");

            System.out.print("Enter your choice: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    createSchedule(sc);
                    break;

                case 2:
                    displaySchedules();
                    break;

                case 3:
                    searchSchedule(sc);
                    break;

                case 4:
                    System.out.println(
                        "\nReturning to Main Menu..."
                    );
                    return;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 4);
    }
}
package event;

import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

class Venue {

    private int venueId;
    private String venueName;
    private String location;
    private int capacity;
    private String type;

    public Venue(int venueId, String venueName, String location,
                 int capacity, String type) {

        this.venueId = venueId;
        this.venueName = venueName;
        this.location = location;
        this.capacity = capacity;
        this.type = type;
    }

    public int getVenueId() {
        return venueId;
    }

    public String getVenueName() {
        return venueName;
    }

    public String getLocation() {
        return location;
    }

    public int getCapacity() {
        return capacity;
    }

    public String getType() {
        return type;
    }

    public void displayVenue() {

        System.out.println("----------------------------------------");
        System.out.println("Venue ID       : " + venueId);
        System.out.println("Venue Name     : " + venueName);
        System.out.println("Location       : " + location);
        System.out.println("Capacity       : " + capacity);
        System.out.println("Venue Type     : " + type);
    }

    public String toFileFormat() {

        return venueId + "," + venueName + "," + location + ","
                + capacity + "," + type;
    }
}

public class VenueManagement {

    static ArrayList<Venue> venues = new ArrayList<>();

    // Add Venue
    public static void addVenue(Scanner sc) {

        System.out.println("\n========== ADD VENUE ==========");

        System.out.print("Enter Venue ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        if (findVenue(id) != null) {

            System.out.println("Venue ID already exists!");
            return;
        }

        System.out.print("Enter Venue Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Location: ");
        String location = sc.nextLine();

        System.out.print("Enter Capacity: ");
        int capacity = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Venue Type: ");
        String type = sc.nextLine();

        Venue venue = new Venue(
                id,
                name,
                location,
                capacity,
                type
        );

        venues.add(venue);

        saveVenueToFile(venue);

        System.out.println("\nVenue added successfully!");
    }

    // Save Venue
    public static void saveVenueToFile(Venue venue) {

        try (FileWriter fw = new FileWriter("venues.txt", true)) {

            fw.write(venue.toFileFormat() + "\n");

        } catch (IOException e) {

            System.out.println("Error saving venue: " + e.getMessage());
        }
    }

    // Find Venue
    public static Venue findVenue(int id) {

        for (Venue venue : venues) {

            if (venue.getVenueId() == id) {
                return venue;
            }
        }

        return null;
    }

    // Display venues
    public static void displayAllVenues() {

        System.out.println("\n========== ALL VENUES ==========");

        if (venues.isEmpty()) {

            System.out.println("No venues available.");
            return;
        }

        for (Venue venue : venues) {

            venue.displayVenue();
        }
    }

    // Search venue
    public static void searchVenue(Scanner sc) {

        System.out.print("\nEnter Venue ID to search: ");

        int id = sc.nextInt();

        Venue venue = findVenue(id);

        if (venue != null) {

            venue.displayVenue();

        } else {

            System.out.println("Venue not found!");
        }
    }

    // Find suitable venue based on capacity
    public static Venue findSuitableVenue(int requiredCapacity) {

        Venue suitableVenue = null;

        for (Venue venue : venues) {

            if (venue.getCapacity() >= requiredCapacity) {

                if (suitableVenue == null ||
                    venue.getCapacity() < suitableVenue.getCapacity()) {

                    suitableVenue = venue;
                }
            }
        }

        return suitableVenue;
    }

    // Allocate venue according to capacity
    public static void allocateVenue(Scanner sc) {

        System.out.println("\n========== VENUE ALLOCATION ==========");

        System.out.print("Enter required capacity: ");

        int requiredCapacity = sc.nextInt();

        Venue venue = findSuitableVenue(requiredCapacity);

        if (venue == null) {

            System.out.println(
                "No suitable venue found for " +
                requiredCapacity + " participants."
            );

        } else {

            System.out.println("\nSuitable Venue Found:");

            venue.displayVenue();
        }
    }

    // Main menu
    public static void run(Scanner sc) {

        int choice;

        do {

            System.out.println("\n================================");
            System.out.println("        VENUE MANAGEMENT");
            System.out.println("================================");
            System.out.println("1. Add Venue");
            System.out.println("2. Display All Venues");
            System.out.println("3. Search Venue");
            System.out.println("4. Allocate Venue by Capacity");
            System.out.println("5. Back to Main Menu");
            System.out.println("================================");

            System.out.print("Enter your choice: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    addVenue(sc);
                    break;

                case 2:
                    displayAllVenues();
                    break;

                case 3:
                    searchVenue(sc);
                    break;

                case 4:
                    allocateVenue(sc);
                    break;

                case 5:
                    System.out.println("\nReturning to Main Menu...");
                    return;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 5);
    }
}
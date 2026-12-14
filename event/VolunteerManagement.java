package event;

import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

class Volunteer {

    private int volunteerId;
    private String name;
    private String email;
    private String phone;
    private String role;
    private String availability;

    public Volunteer(int volunteerId, String name, String email,
                     String phone, String role, String availability) {

        this.volunteerId = volunteerId;
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.role = role;
        this.availability = availability;
    }

    public int getVolunteerId() {
        return volunteerId;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getPhone() {
        return phone;
    }

    public String getRole() {
        return role;
    }

    public String getAvailability() {
        return availability;
    }

    public void display() {
        System.out.println("--------------------------------------");
        System.out.println("Volunteer ID  : " + volunteerId);
        System.out.println("Name          : " + name);
        System.out.println("Email         : " + email);
        System.out.println("Phone         : " + phone);
        System.out.println("Role          : " + role);
        System.out.println("Availability  : " + availability);
        System.out.println("--------------------------------------");
    }

    public String toFileFormat() {
        return volunteerId + "," + name + "," + email + "," +
               phone + "," + role + "," + availability;
    }
}

public class VolunteerManagement {

    static ArrayList<Volunteer> volunteers = new ArrayList<>();

    static int volunteerCounter = 1;

    static final String FILE_NAME = "volunteers.txt";

    // Add volunteer
    public static void addVolunteer(Scanner sc) {

        System.out.println("\n===== ADD VOLUNTEER =====");

        System.out.print("Enter volunteer name: ");
        String name = sc.nextLine();

        System.out.print("Enter email: ");
        String email = sc.nextLine();

        System.out.print("Enter phone: ");
        String phone = sc.nextLine();

        System.out.print("Enter role: ");
        String role = sc.nextLine();

        System.out.print("Enter availability: ");
        String availability = sc.nextLine();

        Volunteer volunteer = new Volunteer(
                volunteerCounter++,
                name,
                email,
                phone,
                role,
                availability
        );

        volunteers.add(volunteer);

        saveVolunteer(volunteer);

        System.out.println("\nVolunteer added successfully!");
        System.out.println("Volunteer ID: " + volunteer.getVolunteerId());
    }

    // Save volunteer
    public static void saveVolunteer(Volunteer volunteer) {

        try (FileWriter fw = new FileWriter(FILE_NAME, true);
             BufferedWriter bw = new BufferedWriter(fw)) {

            bw.write(volunteer.toFileFormat());
            bw.newLine();

        } catch (IOException e) {
            System.out.println("Error saving volunteer: " + e.getMessage());
        }
    }

    // Display all volunteers
    public static void displayVolunteers() {

        System.out.println("\n===== ALL VOLUNTEERS =====");

        if (volunteers.isEmpty()) {
            System.out.println("No volunteers found.");
            return;
        }

        for (Volunteer volunteer : volunteers) {
            volunteer.display();
        }
    }

    // Search volunteer
    public static void searchVolunteer(Scanner sc) {

        System.out.println("\n===== SEARCH VOLUNTEER =====");

        System.out.print("Enter Volunteer ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        for (Volunteer volunteer : volunteers) {

            if (volunteer.getVolunteerId() == id) {
                volunteer.display();
                return;
            }
        }

        System.out.println("Volunteer not found.");
    }

    // Delete volunteer
    public static void deleteVolunteer(Scanner sc) {

        System.out.println("\n===== DELETE VOLUNTEER =====");

        System.out.print("Enter Volunteer ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        for (int i = 0; i < volunteers.size(); i++) {

            if (volunteers.get(i).getVolunteerId() == id) {

                volunteers.remove(i);

                System.out.println("Volunteer deleted successfully.");
                return;
            }
        }

        System.out.println("Volunteer not found.");
    }

    // Main menu for Member 3 - Volunteer
    public static void run(Scanner sc) {

        int choice;

        do {

            System.out.println("\n=================================");
            System.out.println("     VOLUNTEER MANAGEMENT");
            System.out.println("=================================");
            System.out.println("1. Add Volunteer");
            System.out.println("2. Display All Volunteers");
            System.out.println("3. Search Volunteer");
            System.out.println("4. Delete Volunteer");
            System.out.println("5. Back to Main Menu");
            System.out.println("=================================");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    addVolunteer(sc);
                    break;

                case 2:
                    displayVolunteers();
                    break;

                case 3:
                    searchVolunteer(sc);
                    break;

                case 4:
                    deleteVolunteer(sc);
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
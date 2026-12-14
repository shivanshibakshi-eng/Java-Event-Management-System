package event;

import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

class Speaker {

    private int speakerId;
    private String name;
    private String email;
    private String phone;
    private String specialization;

    public Speaker(int speakerId, String name, String email,
                   String phone, String specialization) {

        this.speakerId = speakerId;
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.specialization = specialization;
    }

    public int getSpeakerId() {
        return speakerId;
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

    public String getSpecialization() {
        return specialization;
    }

    public void displaySpeaker() {

        System.out.println("----------------------------------------");
        System.out.println("Speaker ID      : " + speakerId);
        System.out.println("Name            : " + name);
        System.out.println("Email           : " + email);
        System.out.println("Phone           : " + phone);
        System.out.println("Specialization  : " + specialization);
    }

    public String toFileFormat() {

        return speakerId + "," + name + "," + email + ","
                + phone + "," + specialization;
    }
}

public class SpeakerManagement {

    static ArrayList<Speaker> speakers = new ArrayList<>();

    // Add Speaker
    public static void addSpeaker(Scanner sc) {

        System.out.println("\n========== ADD SPEAKER ==========");

        System.out.print("Enter Speaker ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        if (findSpeaker(id) != null) {
            System.out.println("Speaker ID already exists!");
            return;
        }

        System.out.print("Enter Speaker Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Email: ");
        String email = sc.nextLine();

        System.out.print("Enter Phone: ");
        String phone = sc.nextLine();

        System.out.print("Enter Specialization: ");
        String specialization = sc.nextLine();

        Speaker speaker = new Speaker(
                id,
                name,
                email,
                phone,
                specialization
        );

        speakers.add(speaker);

        saveSpeakerToFile(speaker);

        System.out.println("\nSpeaker added successfully!");
    }

    // Save speaker
    public static void saveSpeakerToFile(Speaker speaker) {

        try (FileWriter fw = new FileWriter("speakers.txt", true)) {

            fw.write(speaker.toFileFormat() + "\n");

        } catch (IOException e) {

            System.out.println("Error saving speaker: " + e.getMessage());
        }
    }

    // Find speaker
    public static Speaker findSpeaker(int id) {

        for (Speaker speaker : speakers) {

            if (speaker.getSpeakerId() == id) {
                return speaker;
            }
        }

        return null;
    }

    // Display all speakers
    public static void displayAllSpeakers() {

        System.out.println("\n========== ALL SPEAKERS ==========");

        if (speakers.isEmpty()) {

            System.out.println("No speakers available.");
            return;
        }

        for (Speaker speaker : speakers) {

            speaker.displaySpeaker();
        }
    }

    // Search speaker
    public static void searchSpeaker(Scanner sc) {

        System.out.print("\nEnter Speaker ID to search: ");

        int id = sc.nextInt();

        Speaker speaker = findSpeaker(id);

        if (speaker != null) {

            speaker.displaySpeaker();

        } else {

            System.out.println("Speaker not found!");
        }
    }

    // Delete speaker
    public static void deleteSpeaker(Scanner sc) {

        System.out.print("\nEnter Speaker ID to delete: ");

        int id = sc.nextInt();

        Speaker speaker = findSpeaker(id);

        if (speaker == null) {

            System.out.println("Speaker not found!");
            return;
        }

        speakers.remove(speaker);

        System.out.println("Speaker deleted successfully!");

        // Note:
        // This removes the speaker from memory.
        // Existing file records are not deleted.
    }

    // Main menu for Speaker Management
    public static void run(Scanner sc) {

        int choice;

        do {

            System.out.println("\n================================");
            System.out.println("       SPEAKER MANAGEMENT");
            System.out.println("================================");
            System.out.println("1. Add Speaker");
            System.out.println("2. Display All Speakers");
            System.out.println("3. Search Speaker");
            System.out.println("4. Delete Speaker");
            System.out.println("5. Back to Main Menu");
            System.out.println("================================");

            System.out.print("Enter your choice: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    addSpeaker(sc);
                    break;

                case 2:
                    displayAllSpeakers();
                    break;

                case 3:
                    searchSpeaker(sc);
                    break;

                case 4:
                    deleteSpeaker(sc);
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
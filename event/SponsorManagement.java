package event;

import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

class Sponsor {

    private int sponsorId;
    private String name;
    private String company;
    private String email;
    private String phone;
    private double amount;

    public Sponsor(int sponsorId, String name, String company,
                   String email, String phone, double amount) {

        this.sponsorId = sponsorId;
        this.name = name;
        this.company = company;
        this.email = email;
        this.phone = phone;
        this.amount = amount;
    }

    public int getSponsorId() {
        return sponsorId;
    }

    public String getName() {
        return name;
    }

    public String getCompany() {
        return company;
    }

    public double getAmount() {
        return amount;
    }

    public void display() {

        System.out.println("--------------------------------------");
        System.out.println("Sponsor ID : " + sponsorId);
        System.out.println("Name       : " + name);
        System.out.println("Company    : " + company);
        System.out.println("Email      : " + email);
        System.out.println("Phone      : " + phone);
        System.out.println("Amount     : ₹" + amount);
        System.out.println("--------------------------------------");
    }

    public String toFileFormat() {

        return sponsorId + "," +
               name + "," +
               company + "," +
               email + "," +
               phone + "," +
               amount;
    }
}

public class SponsorManagement {

    static ArrayList<Sponsor> sponsors = new ArrayList<>();

    static int sponsorCounter = 1;

    static final String FILE_NAME = "sponsors.txt";

    // Add Sponsor
    public static void addSponsor(Scanner sc) {

        System.out.println("\n===== ADD SPONSOR =====");

        System.out.print("Enter sponsor name: ");
        String name = sc.nextLine();

        System.out.print("Enter company name: ");
        String company = sc.nextLine();

        System.out.print("Enter email: ");
        String email = sc.nextLine();

        System.out.print("Enter phone: ");
        String phone = sc.nextLine();

        System.out.print("Enter sponsorship amount: ");
        double amount = sc.nextDouble();
        sc.nextLine();

        Sponsor sponsor = new Sponsor(
                sponsorCounter++,
                name,
                company,
                email,
                phone,
                amount
        );

        sponsors.add(sponsor);

        saveSponsor(sponsor);

        System.out.println("\nSponsor added successfully!");
        System.out.println("Sponsor ID: " + sponsor.getSponsorId());
    }

    // Save Sponsor
    public static void saveSponsor(Sponsor sponsor) {

        try (FileWriter fw = new FileWriter(FILE_NAME, true);
             BufferedWriter bw = new BufferedWriter(fw)) {

            bw.write(sponsor.toFileFormat());
            bw.newLine();

        } catch (IOException e) {

            System.out.println(
                    "Error saving sponsor: " + e.getMessage()
            );
        }
    }

    // Display Sponsors
    public static void displaySponsors() {

        System.out.println("\n===== ALL SPONSORS =====");

        if (sponsors.isEmpty()) {
            System.out.println("No sponsors found.");
            return;
        }

        for (Sponsor sponsor : sponsors) {
            sponsor.display();
        }
    }

    // Search Sponsor
    public static void searchSponsor(Scanner sc) {

        System.out.println("\n===== SEARCH SPONSOR =====");

        System.out.print("Enter Sponsor ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        for (Sponsor sponsor : sponsors) {

            if (sponsor.getSponsorId() == id) {
                sponsor.display();
                return;
            }
        }

        System.out.println("Sponsor not found.");
    }

    // Delete Sponsor
    public static void deleteSponsor(Scanner sc) {

        System.out.println("\n===== DELETE SPONSOR =====");

        System.out.print("Enter Sponsor ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        for (int i = 0; i < sponsors.size(); i++) {

            if (sponsors.get(i).getSponsorId() == id) {

                sponsors.remove(i);

                System.out.println(
                        "Sponsor deleted successfully."
                );

                return;
            }
        }

        System.out.println("Sponsor not found.");
    }

    // Get total sponsorship
    public static double getTotalSponsorship() {

        double total = 0;

        for (Sponsor sponsor : sponsors) {
            total += sponsor.getAmount();
        }

        return total;
    }

    // Menu
    public static void run(Scanner sc) {

        int choice;

        do {

            System.out.println("\n=================================");
            System.out.println("       SPONSOR MANAGEMENT");
            System.out.println("=================================");
            System.out.println("1. Add Sponsor");
            System.out.println("2. Display Sponsors");
            System.out.println("3. Search Sponsor");
            System.out.println("4. Delete Sponsor");
            System.out.println("5. Total Sponsorship");
            System.out.println("6. Back to Main Menu");
            System.out.println("=================================");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    addSponsor(sc);
                    break;

                case 2:
                    displaySponsors();
                    break;

                case 3:
                    searchSponsor(sc);
                    break;

                case 4:
                    deleteSponsor(sc);
                    break;

                case 5:
                    System.out.println(
                            "Total Sponsorship: ₹" +
                            getTotalSponsorship()
                    );
                    break;

                case 6:
                    System.out.println(
                            "Returning to Main Menu..."
                    );
                    break;

                default:
                    System.out.println("Invalid choice.");
            }

        } while (choice != 6);
    }
}
package event;

import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

class Certificate {

    private int certificateId;
    private int participantId;
    private int eventId;
    private String certificateType;
    private String issueDate;

    public Certificate(int certificateId,
                       int participantId,
                       int eventId,
                       String certificateType,
                       String issueDate) {

        this.certificateId = certificateId;
        this.participantId = participantId;
        this.eventId = eventId;
        this.certificateType = certificateType;
        this.issueDate = issueDate;
    }

    public int getCertificateId() {
        return certificateId;
    }

    public int getParticipantId() {
        return participantId;
    }

    public int getEventId() {
        return eventId;
    }

    public String getCertificateType() {
        return certificateType;
    }

    public String getIssueDate() {
        return issueDate;
    }

    public void display() {

        System.out.println("--------------------------------------");
        System.out.println("Certificate ID : " + certificateId);
        System.out.println("Participant ID : " + participantId);
        System.out.println("Event ID       : " + eventId);
        System.out.println("Certificate    : " + certificateType);
        System.out.println("Issue Date     : " + issueDate);
        System.out.println("--------------------------------------");
    }

    public String toFileFormat() {

        return certificateId + "," +
               participantId + "," +
               eventId + "," +
               certificateType + "," +
               issueDate;
    }
}

public class CertificateManagement {

    static ArrayList<Certificate> certificates =
            new ArrayList<>();

    static int certificateCounter = 1;

    static final String FILE_NAME = "certificates.txt";

    // Generate certificate
    public static void generateCertificate(Scanner sc) {

        System.out.println("\n===== GENERATE CERTIFICATE =====");

        System.out.print("Enter Participant ID: ");
        int participantId = sc.nextInt();

        System.out.print("Enter Event ID: ");
        int eventId = sc.nextInt();
        sc.nextLine();

        // Check whether certificate already exists
        for (Certificate certificate : certificates) {

            if (certificate.getParticipantId() == participantId &&
                certificate.getEventId() == eventId) {

                System.out.println(
                    "Certificate already generated for this participant."
                );

                return;
            }
        }

        System.out.println("\nCertificate Type:");
        System.out.println("1. Participation");
        System.out.println("2. Volunteer");
        System.out.println("3. Speaker");

        System.out.print("Enter choice: ");
        int typeChoice = sc.nextInt();
        sc.nextLine();

        String certificateType;

        switch (typeChoice) {

            case 1:
                certificateType = "Participation";
                break;

            case 2:
                certificateType = "Volunteer";
                break;

            case 3:
                certificateType = "Speaker";
                break;

            default:
                System.out.println("Invalid certificate type.");
                return;
        }

        System.out.print("Enter issue date (DD-MM-YYYY): ");
        String issueDate = sc.nextLine();

        Certificate certificate = new Certificate(
                certificateCounter++,
                participantId,
                eventId,
                certificateType,
                issueDate
        );

        certificates.add(certificate);

        saveCertificate(certificate);

        System.out.println("\nCertificate generated successfully!");
        System.out.println(
                "Certificate ID: " +
                certificate.getCertificateId()
        );
    }

    // Save certificate
    public static void saveCertificate(Certificate certificate) {

        try (FileWriter fw = new FileWriter(FILE_NAME, true);
             BufferedWriter bw = new BufferedWriter(fw)) {

            bw.write(certificate.toFileFormat());
            bw.newLine();

        } catch (IOException e) {

            System.out.println(
                    "Error saving certificate: " +
                    e.getMessage()
            );
        }
    }

    // Display certificates
    public static void displayCertificates() {

        System.out.println("\n===== ALL CERTIFICATES =====");

        if (certificates.isEmpty()) {

            System.out.println("No certificates found.");
            return;
        }

        for (Certificate certificate : certificates) {
            certificate.display();
        }
    }

    // Search certificate
    public static void searchCertificate(Scanner sc) {

        System.out.println("\n===== SEARCH CERTIFICATE =====");

        System.out.print("Enter Certificate ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        for (Certificate certificate : certificates) {

            if (certificate.getCertificateId() == id) {

                certificate.display();
                return;
            }
        }

        System.out.println("Certificate not found.");
    }

    // Search by participant
    public static void searchByParticipant(Scanner sc) {

        System.out.println("\n===== PARTICIPANT CERTIFICATES =====");

        System.out.print("Enter Participant ID: ");
        int participantId = sc.nextInt();
        sc.nextLine();

        boolean found = false;

        for (Certificate certificate : certificates) {

            if (certificate.getParticipantId() == participantId) {

                certificate.display();
                found = true;
            }
        }

        if (!found) {
            System.out.println("No certificates found.");
        }
    }

    // Main menu
    public static void run(Scanner sc) {

        int choice;

        do {

            System.out.println("\n=================================");
            System.out.println("     CERTIFICATE MANAGEMENT");
            System.out.println("=================================");
            System.out.println("1. Generate Certificate");
            System.out.println("2. Display All Certificates");
            System.out.println("3. Search Certificate");
            System.out.println("4. Search by Participant");
            System.out.println("5. Back to Main Menu");
            System.out.println("=================================");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    generateCertificate(sc);
                    break;

                case 2:
                    displayCertificates();
                    break;

                case 3:
                    searchCertificate(sc);
                    break;

                case 4:
                    searchByParticipant(sc);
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
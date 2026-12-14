package event;

import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

// Parent class
abstract class Person {
    private int participantId;
    private String name;
    private String email;
    private String phone;

    public Person(int participantId, String name, String email, String phone) {
        this.participantId = participantId;
        this.name = name;
        this.email = email;
        this.phone = phone;
    }

    public int getParticipantId() {
        return participantId;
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

    public abstract void displayParticipant();

    public abstract String toFileFormat();
}

// Participant class
class Participant extends Person {

    public Participant(int id, String name, String email, String phone) {
        super(id, name, email, phone);
    }

    @Override
    public void displayParticipant() {
        System.out.println("Participant ID : " + getParticipantId());
        System.out.println("Name           : " + getName());
        System.out.println("Email          : " + getEmail());
        System.out.println("Phone          : " + getPhone());
        System.out.println("----------------------------------");
    }

    @Override
    public String toFileFormat() {
        return getParticipantId() + "," + getName() + ","+ getEmail() + "," + getPhone();
    }
}

// Registration class
class Registration {
    private int registrationId;
    private int participantId;
    private int eventId;

    public Registration(int registrationId, int participantId, int eventId) {
        this.registrationId = registrationId;
        this.participantId = participantId;
        this.eventId = eventId;
    }

    public int getRegistrationId() {
        return registrationId;
    }

    public int getParticipantId() {
        return participantId;
    }

    public int getEventId() {
        return eventId;
    }

    public String toFileFormat() {
        return registrationId + "," + participantId + "," + eventId;
    }

    public void displayRegistration() {
        System.out.println("Registration ID : " + registrationId);
        System.out.println("Participant ID  : " + participantId);
        System.out.println("Event ID        : " + eventId);
        System.out.println("----------------------------------");
    }
}

// User-defined exception
class ParticipantInputException extends Exception {
    public ParticipantInputException(String message) {
        super(message);
    }
}

// Main participant management class
public class ParticipantManagement {

    private static ArrayList<Participant> participants = new ArrayList<>();
    private static ArrayList<Registration> registrations = new ArrayList<>();

    private static final String PARTICIPANT_FILE = "participants.txt";
    private static final String REGISTRATION_FILE = "registrations.txt";
    private static final String EVENT_FILE = "events.txt";

    private static int registrationCounter = 1;

    // Read a number safely
    private static int readNumber(Scanner sc, String message)
            throws ParticipantInputException {

        System.out.print(message);
        String input = sc.nextLine().trim();

        try {
            return Integer.parseInt(input);
        } catch (NumberFormatException e) {
            throw new ParticipantInputException("Please enter a valid whole number.");
        }
    }

    // Load participants from file
    private static void loadParticipantsFromFile() {
        participants.clear();

        File file = new File(PARTICIPANT_FILE);

        if (!file.exists()) {
            return;
        }

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;

            while ((line = br.readLine()) != null) {
                String[] data = line.split(",", -1);

                if (data.length == 4) {
                    try {
                        int id = Integer.parseInt(data[0].trim());

                        if (findParticipant(id) == null) {
                            participants.add(new Participant(
                                    id,
                                    data[1].trim(),
                                    data[2].trim(),
                                    data[3].trim()
                            ));
                        }
                    } catch (NumberFormatException e) {
                        System.out.println(
                                "Skipping invalid participant record.");
                    }
                }
            }

        } catch (IOException e) {
            System.out.println("Error reading participants file.");
        }
    }

    // Load registrations from file
    private static void loadRegistrationsFromFile() {
        registrations.clear();
        registrationCounter = 1;

        File file = new File(REGISTRATION_FILE);

        if (!file.exists()) {
            return;
        }

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;

            while ((line = br.readLine()) != null) {
                String[] data = line.split(",", -1);

                if (data.length == 3) {
                    try {
                        int registrationId =
                                Integer.parseInt(data[0].trim());
                        int participantId =
                                Integer.parseInt(data[1].trim());
                        int eventId =
                                Integer.parseInt(data[2].trim());

                        registrations.add(new Registration(
                                registrationId, participantId, eventId));

                        if (registrationId >= registrationCounter) {
                            registrationCounter = registrationId + 1;
                        }

                    } catch (NumberFormatException e) {
                        System.out.println(
                                "Skipping invalid registration record.");
                    }
                }
            }

        } catch (IOException e) {
            System.out.println("Error reading registrations file.");
        }
    }

    // Save participants to file
    private static void saveParticipantsToFile() {
        try (PrintWriter pw =
                     new PrintWriter(new FileWriter(PARTICIPANT_FILE))) {

            for (Participant p : participants) {
                pw.println(p.toFileFormat());
            }

        } catch (IOException e) {
            System.out.println("Error saving participants.");
        }
    }

    // Save registrations to file
    private static void saveRegistrationsToFile() {
        try (PrintWriter pw =
                     new PrintWriter(new FileWriter(REGISTRATION_FILE))) {

            for (Registration r : registrations) {
                pw.println(r.toFileFormat());
            }

        } catch (IOException e) {
            System.out.println("Error saving registrations.");
        }
    }

    // Find participant by ID
    private static Participant findParticipant(int id) {
        for (Participant p : participants) {
            if (p.getParticipantId() == id) {
                return p;
            }
        }

        return null;
    }

    // Add a participant using input
    private static void addParticipant(Scanner sc) {
        try {
            int id = readNumber(sc, "Enter participant ID: ");

            if (id <= 0) {
                throw new ParticipantInputException(
                        "Participant ID must be positive.");
            }

            if (findParticipant(id) != null) {
                throw new ParticipantInputException(
                        "This participant ID already exists.");
            }

            System.out.print("Enter name: ");
            String name = sc.nextLine().trim();

            System.out.print("Enter email: ");
            String email = sc.nextLine().trim();

            System.out.print("Enter phone number: ");
            String phone = sc.nextLine().trim();

            if (name.isEmpty() || email.isEmpty() || phone.isEmpty()) {
                throw new ParticipantInputException(
                        "All fields are required.");
            }

            if (name.contains(",") || email.contains(",")
                    || phone.contains(",")) {
                throw new ParticipantInputException(
                        "Commas are not allowed in these fields.");
            }

            Participant p = new Participant(id, name, email, phone);
            participants.add(p);
            saveParticipantsToFile();

            System.out.println("\nParticipant added successfully.");

        } catch (ParticipantInputException e) {
            System.out.println("Exception: " + e.getMessage());
        } finally {
            System.out.println("Add participant operation completed.");
        }
    }

    // Overloaded method: add participant directly using values
    public static void addParticipant(int id, String name, String email, String phone) {

        if (id <= 0 || findParticipant(id) != null) {
            System.out.println("Invalid or existing participant ID.");
            return;
        }

        Participant p = new Participant(id, name, email, phone);
        participants.add(p);
        saveParticipantsToFile();

        System.out.println("Participant added successfully.");
    }

    // Check whether an event exists and get its capacity
    private static int getEventCapacity(int eventId) {
        File file = new File(EVENT_FILE);

        if (!file.exists()) {
            return -1;
        }

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;

            while ((line = br.readLine()) != null) {
                String[] data = line.split(",", -1);

                // Expected format:
                // eventId,eventName,date,time,venue,capacity
                if (data.length >= 6) {
                    try {
                        int id = Integer.parseInt(data[0].trim());

                        if (id == eventId) {
                            return Integer.parseInt(data[5].trim());
                        }
                    } catch (NumberFormatException e) {
                        // Ignore invalid event records
                    }
                }
            }

        } catch (IOException e) {
            System.out.println("Error reading events file.");
        }

        return -1;
    }

    // Count registrations for one event
    private static int countRegistrations(int eventId) {
        int count = 0;

        for (Registration r : registrations) {
            if (r.getEventId() == eventId) {
                count++;
            }
        }

        return count;
    }

    // Check duplicate registration
    private static boolean alreadyRegistered(int participantId, int eventId) {
        for (Registration r : registrations) {
            if (r.getParticipantId() == participantId
                    && r.getEventId() == eventId) {
                return true;
            }
        }

        return false;
    }

    // Register a participant for an event
    private static void registerParticipant(Scanner sc) {
        try {
            int participantId =
                    readNumber(sc, "Enter participant ID: ");

            Participant p = findParticipant(participantId);

            if (p == null) {
                throw new ParticipantInputException(
                        "Participant not found. Add the participant first.");
            }

            int eventId = readNumber(sc, "Enter event ID: ");

            int capacity = getEventCapacity(eventId);

            if (capacity < 0) {
                throw new ParticipantInputException(
                        "Event not found or its capacity is invalid.");
            }

            if (alreadyRegistered(participantId, eventId)) {
                throw new ParticipantInputException(
                        "This participant is already registered for the event.");
            }

            if (countRegistrations(eventId) >= capacity) {
                throw new ParticipantInputException(
                        "Event is full. Registration is not possible.");
            }

            Registration registration = new Registration(
                    registrationCounter++, participantId, eventId);

            registrations.add(registration);
            saveRegistrationsToFile();

            System.out.println("\nRegistration successful!");

        } catch (ParticipantInputException e) {
            System.out.println("Exception: " + e.getMessage());
        } finally {
            System.out.println("Registration operation completed.");
        }
    }

    // Display all participants
    private static void displayParticipants() {
        if (participants.isEmpty()) {
            System.out.println("No participants found.");
            return;
        }

        System.out.println("\n------ PARTICIPANT LIST ------");

        for (Participant p : participants) {
            p.displayParticipant();
        }
    }

    // Display all registrations
    private static void displayRegistrations() {
        if (registrations.isEmpty()) {
            System.out.println("No registrations found.");
            return;
        }

        System.out.println("\n------ REGISTRATION LIST ------");

        for (Registration r : registrations) {
            r.displayRegistration();
        }
    }

    // Search participant
    private static void searchParticipant(Scanner sc) {
        try {
            int id = readNumber(sc, "Enter participant ID to search: ");

            Participant p = findParticipant(id);

            if (p == null) {
                System.out.println("Participant not found.");
            } else {
                System.out.println("\nParticipant found:");
                p.displayParticipant();
            }

        } catch (ParticipantInputException e) {
            System.out.println("Exception: " + e.getMessage());
        } finally {
            System.out.println("Search operation completed.");
        }
    }

    // Participant management menu
    public static void run(Scanner sc) {
        loadParticipantsFromFile();
        loadRegistrationsFromFile();

        int choice = 0;

        do {
            System.out.println("\n==================================");
            System.out.println("     PARTICIPANT MANAGEMENT");
            System.out.println("==================================");
            System.out.println("1. Add Participant");
            System.out.println("2. Register Participant for Event");
            System.out.println("3. Display Participants");
            System.out.println("4. Display Registrations");
            System.out.println("5. Search Participant");
            System.out.println("6. Back to Main Menu");
            System.out.print("Enter your choice: ");

            try {
                String input = sc.nextLine().trim();

                if (!input.matches("[0-9]+")) {
                    throw new ParticipantInputException("Please enter a number.");
                }

                choice = Integer.parseInt(input);

                if (choice < 1 || choice > 6) {
                    throw new ParticipantInputException("Please enter a choice between 1 and 6.");
                }

                switch (choice) {
                    case 1:
                        addParticipant(sc);
                        break;

                    case 2:
                        registerParticipant(sc);
                        break;

                    case 3:
                        displayParticipants();
                        break;

                    case 4:
                        displayRegistrations();
                        break;

                    case 5:
                        searchParticipant(sc);
                        break;

                    case 6:
                        System.out.println("Returning to Main Menu...");
                        break;
                }

            } catch (ParticipantInputException e) {
                System.out.println("Exception: " + e.getMessage());
                choice = 0;

            } catch (NumberFormatException e) {
                System.out.println("Exception: Number is too large.");
                choice = 0;

            } finally {
                System.out.println("Operation completed.");
            }

        } while (choice != 6);
    }
}
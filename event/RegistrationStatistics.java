package event;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Paths;
import java.util.Arrays;
import java.util.Optional;
import java.util.Scanner;
import java.util.function.Predicate;
import java.util.stream.Stream;

public class RegistrationStatistics {
    // Read a file as a stream of comma-split rows (empty stream if file is missing)
    private static Stream<String[]> readRows(String fileName) throws IOException {
        try {
            return Files.lines(Paths.get(fileName))
                    .map(line -> line.split(","))
                    .map(row -> Arrays.stream(row).map(String::trim).toArray(String[]::new));
        } catch (NoSuchFileException e) {
            return Stream.empty();
        }
    }
    // True if the row has enough columns and the integer at idx equals eventId
    private static Predicate<String[]> matchesEvent(int idx, int minColumns, int eventId) {
        return row -> {
            if (row.length < minColumns) {
                return false;
            }
            try {
                return Integer.parseInt(row[idx]) == eventId;
            } catch (NumberFormatException e) {
                return false;
            }
        };
    }
    // Find the events.txt row for an event
    private static Optional<String[]> findEvent(int eventId) {
        try (Stream<String[]> rows = readRows("events.txt")) {
            return rows.filter(matchesEvent(0, 6, eventId)).findFirst();
        } catch (IOException e) {
            System.out.println("Error reading events.txt");
            return Optional.empty();
        }
    }
    // Find event name
    static String getEventName(int eventId) {
        return findEvent(eventId)
                .map(row -> row[1])
                .orElse("Unknown");
    }
    // Get event capacity
    static int getEventCapacity(int eventId) {
        return findEvent(eventId)
                .map(row -> {
                    try {
                        return Integer.parseInt(row[5]);
                    } catch (NumberFormatException e) {
                        System.out.println("Error reading event capacity!");
                        return 0;
                    }
                })
                .orElse(0);
    }
    // Count rows in a file whose event ID (column 3) matches
    private static int countByEvent(String fileName, int eventId) {
        try (Stream<String[]> rows = readRows(fileName)) {
            return (int) rows.filter(matchesEvent(2, 3, eventId)).count();
        } catch (IOException e) {
            System.out.println("Error reading " + fileName);
            return 0;
        }
    }
    // Count registrations for an event
    static int countRegistrations(int eventId) {
        return countByEvent("registrations.txt", eventId);
    }
    // Count waiting-list participants
    static int countWaitingList(int eventId) {
        return countByEvent("waitinglist.txt", eventId);
    }
    // Display statistics
    static void showStatistics(Scanner sc) {
        System.out.println();
        System.out.println("===== REGISTRATION STATISTICS =====");
        System.out.print("Enter Event ID: ");
        int eventId = sc.nextInt();
        Optional<String[]> event = findEvent(eventId);
        if (event.isEmpty()) {
            System.out.println("Event not found!");
            return;
        }
        String eventName = event.get()[1];
        int capacity = getEventCapacity(eventId);
        int registered = countRegistrations(eventId);
        int waiting = countWaitingList(eventId);
        int available = Math.max(capacity - registered, 0);
        double occupancy = capacity > 0
                ? ((double) registered / capacity) * 100
                : 0;
        System.out.println();
        System.out.println("Event ID       : " + eventId);
        System.out.println("Event Name     : " + eventName);
        System.out.println("Capacity       : " + capacity);
        System.out.println("Registered     : " + registered);
        System.out.println("Available      : " + available);
        System.out.println("Waiting List   : " + waiting);
        System.out.printf("Occupancy      : %.2f%%\n", occupancy);
        System.out.println("==================================");
    }
    public static void run(Scanner sc) {
        while (true) {
            System.out.println();
            System.out.println("===== REGISTRATION STATISTICS =====");
            System.out.println("1. View Registration Statistics");
            System.out.println("2. Back to Main Menu");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            switch (choice) {
                case 1:
                    showStatistics(sc);
                    break;
                case 2:
                    System.out.println("Returning to Main Menu...");
                    return;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}

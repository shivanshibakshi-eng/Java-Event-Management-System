
package event;

import java.util.ArrayList;
import java.util.Scanner;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

// EVENT CLASS
class Event {
    private int eventId;
    private String eventName;
    private String date;
    private String time;
    private String venue;
    private int capacity;
    private String status;

    // Default constructor
    public Event() {
        eventId = 0;
        eventName = "Not Assigned";
        date = "Not Assigned";
        time = "Not Assigned";
        venue = "Not Assigned";
        capacity = 0;
        status = "SCHEDULED";
    }

    // Parameterized constructor
    public Event(int eventId, String eventName, String date,
                 String time, String venue, int capacity) {
        this.eventId = eventId;
        this.eventName = eventName;
        this.date = date;
        this.time = time;
        this.venue = venue;
        this.capacity = capacity;
        status = "SCHEDULED";
    }

    // Copy constructor
    public Event(Event other) {
        this.eventId = other.eventId;
        this.eventName = other.eventName;
        this.date = other.date;
        this.time = other.time;
        this.venue = other.venue;
        this.capacity = other.capacity;
        this.status = other.status;
    }

    public int getEventId() {
        return eventId;
    }

    public String getEventName() {
        return eventName;
    }

    public String getDate() {
        return date;
    }

    public String getTime() {
        return time;
    }

    public String getVenue() {
        return venue;
    }

    public int getCapacity() {
        return capacity;
    }

    public String getStatus() {
        return status;
    }

    // Convert event details into a text-file record
    public String toFileFormat() {
        return eventId + "," + eventName + "," + date + ","
                + time + "," + venue + "," + capacity + "," + status;
    }

    // Restore status when loading an existing event
    public void setStatus(String status) {
        this.status = status;
    }

    public void updateEvent(String eventName, String date,
                            String time, String venue, int capacity) {
        this.eventName = eventName;
        this.date = date;
        this.time = time;
        this.venue = venue;
        this.capacity = capacity;
        this.status = "SCHEDULED";
    }

    public void cancelEvent() {
        status = "CANCELLED";
    }

    public void postponeEvent(String newDate, String newTime) {
        date = newDate;
        time = newTime;
        status = "POSTPONED";
    }

    public void displayEvent() {
        System.out.println("\n------------------------------");
        System.out.println("Event ID   : " + eventId);
        System.out.println("Event Name : " + eventName);
        System.out.println("Date       : " + date);
        System.out.println("Time       : " + time);
        System.out.println("Venue      : " + venue);
        System.out.println("Capacity   : " + capacity);
        System.out.println("Status     : " + status);
        System.out.println("------------------------------");
    }
}

// EVENT MANAGER CLASS
class EventManager {
    private ArrayList<Event> events = new ArrayList<>();
    private final String fileName = "events.txt";

    public EventManager() {
        loadEventsFromFile();
    }

    // Method overloading: accept an Event object
    public void createEvent(Event event) {
        if (findEvent(event.getEventId()) != null) {
            System.out.println("An event with this ID already exists!");
            return;
        }

        events.add(event);
        saveEventsToFile();
        System.out.println("Event created successfully!");
    }

    // Method overloading: accept individual event details
    public void createEvent(int id, String name, String date,
                            String time, String venue, int capacity) {
        Event event = new Event(id, name, date, time, venue, capacity);
        createEvent(event);
    }

    public Event findEvent(int id) {
        for (Event event : events) {
            if (event.getEventId() == id) {
                return event;
            }
        }
        return null;
    }

    // Load events, including files created by the older version
    private void loadEventsFromFile() {
        events.clear();

        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {
            String line;

            while ((line = br.readLine()) != null) {
                String[] data = line.split(",", -1);

                // Six fields are supported by the older file format.
                if (data.length >= 6) {
                    try {
                        int id = Integer.parseInt(data[0].trim());
                        String name = data[1].trim();
                        String date = data[2].trim();
                        String time = data[3].trim();
                        String venue = data[4].trim();
                        int capacity = Integer.parseInt(data[5].trim());

                        if (id <= 0 || capacity < 0 || findEvent(id) != null) {
                            continue;
                        }

                        Event event = new Event(
                                id, name, date, time, venue, capacity);

                        if (data.length >= 7 && !data[6].trim().isEmpty()) {
                            event.setStatus(data[6].trim());
                        }

                        events.add(event);

                    } catch (NumberFormatException e) {
                        System.out.println("Skipping an invalid event record.");
                    }
                }
            }

        } catch (IOException e) {
            // The file may not exist on the first run.
        }
    }

    // Save the complete event list, including changes
    private void saveEventsToFile() {
        try (PrintWriter pw = new PrintWriter(new FileWriter(fileName))) {
            for (Event event : events) {
                pw.println(event.toFileFormat());
            }
        } catch (IOException e) {
            System.out.println("Error saving events: " + e.getMessage());
        }
    }

    public void updateEvent(int id, String name, String date,
                            String time, String venue, int capacity) {
        Event event = findEvent(id);

        if (event == null) {
            System.out.println("Event not found!");
            return;
        }

        event.updateEvent(name, date, time, venue, capacity);
        saveEventsToFile();
        System.out.println("Event updated successfully!");
    }

    public void postponeEvent(int id, String date, String time) {
        Event event = findEvent(id);

        if (event == null) {
            System.out.println("Event not found!");
            return;
        }

        event.postponeEvent(date, time);
        saveEventsToFile();
        System.out.println("Event postponed successfully!");
    }

    public void cancelEvent(int id) {
        Event event = findEvent(id);

        if (event == null) {
            System.out.println("Event not found!");
            return;
        }

        event.cancelEvent();
        saveEventsToFile();
        System.out.println("Event cancelled successfully!");
    }

    public void deleteEvent(int id) {
        Event event = findEvent(id);

        if (event == null) {
            System.out.println("Event not found!");
            return;
        }

        events.remove(event);
        saveEventsToFile();
        System.out.println("Event deleted successfully!");
    }

    public void displayAllEvents() {
        if (events.isEmpty()) {
            System.out.println("No events available.");
            return;
        }

        for (Event event : events) {
            event.displayEvent();
        }
    }

    // Demonstrate an array of objects
    public void displayEventsArray() {
        Event[] eventArray = events.toArray(new Event[0]);

        if (eventArray.length == 0) {
            System.out.println("No events available for the array.");
            return;
        }

        System.out.println("\n===== ARRAY OF EVENT OBJECTS =====");

        for (int i = 0; i < eventArray.length; i++) {
            System.out.println("Array index: " + i);
            eventArray[i].displayEvent();
        }
    }
}

// MAIN EVENT MANAGEMENT MODULE
public class EventManagement {

    // Read integer input without crashing on letters
    private static int readInt(Scanner sc, String message) {
        while (true) {
            System.out.print(message);
            String input = sc.nextLine().trim();

            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Please enter a whole number.");
            }
        }
    }

    // Read non-empty text
    private static String readText(Scanner sc, String message) {
        while (true) {
            System.out.print(message);
            String input = sc.nextLine().trim();

            if (input.isEmpty()) {
                System.out.println("This field cannot be empty.");
            } else if (input.contains(",")) {
                System.out.println("Please do not enter commas.");
            } else {
                return input;
            }
        }
    }

    private static int readPositiveId(Scanner sc) {
        while (true) {
            int id = readInt(sc, "Enter Event ID: ");

            if (id > 0) {
                return id;
            }

            System.out.println("Event ID must be greater than zero.");
        }
    }

    private static int readCapacity(Scanner sc) {
        while (true) {
            int capacity = readInt(sc, "Enter Capacity: ");

            if (capacity >= 0) {
                return capacity;
            }

            System.out.println("Capacity cannot be negative.");
        }
    }

    public static void run(Scanner sc) {
        EventManager manager = new EventManager();

        while (true) {
            System.out.println("\n====================================");
            System.out.println("       EVENT CREATION MENU");
            System.out.println("====================================");
            System.out.println("1. Create Event");
            System.out.println("2. Display All Events");
            System.out.println("3. Update Event");
            System.out.println("4. Postpone Event");
            System.out.println("5. Cancel Event");
            System.out.println("6. Delete Event");
            System.out.println("7. Demonstrate Constructors");
            System.out.println("8. Display Event[] Array");
            System.out.println("9. Back to Main Menu");
            System.out.println("====================================");

            int choice = readInt(sc, "Enter your choice: ");

            try {
                if (choice < 1 || choice > 9) {
                    throw new EventInputException(
                            "Please enter a choice between 1 and 9.");
                }

                switch (choice) {
                    case 1: {
                        int id = readPositiveId(sc);
                        String name = readText(sc, "Enter Event Name: ");
                        String date = readText(sc, "Enter Date: ");
                        String time = readText(sc, "Enter Time: ");
                        String venue = readText(sc, "Enter Venue: ");
                        int capacity = readCapacity(sc);

                        manager.createEvent(id, name, date, time, venue, capacity);
                        break;
                    }

                    case 2:
                        manager.displayAllEvents();
                        break;

                    case 3: {
                        int id = readPositiveId(sc);

                        if (manager.findEvent(id) == null) {
                            System.out.println("Event not found!");
                            break;
                        }

                        String name = readText(sc, "Enter New Event Name: ");
                        String date = readText(sc, "Enter New Date: ");
                        String time = readText(sc, "Enter New Time: ");
                        String venue = readText(sc, "Enter New Venue: ");
                        int capacity = readCapacity(sc);

                        manager.updateEvent(
                                id, name, date, time, venue, capacity);
                        break;
                    }

                    case 4: {
                        int id = readPositiveId(sc);
                        String date = readText(sc, "Enter New Date: ");
                        String time = readText(sc, "Enter New Time: ");

                        manager.postponeEvent(id, date, time);
                        break;
                    }

                    case 5: {
                        int id = readPositiveId(sc);
                        manager.cancelEvent(id);
                        break;
                    }

                    case 6: {
                        int id = readPositiveId(sc);
                        manager.deleteEvent(id);
                        break;
                    }

                    case 7:
                        demonstrateConstructors();
                        break;

                    case 8:
                        manager.displayEventsArray();
                        break;

                    case 9:
                        System.out.println("Returning to Main Menu...");
                        return;
                }

            } catch (EventInputException e) {
                System.out.println("Exception: " + e.getMessage());
            }

            // The loop displays the menu again.
            // Do not read another choice here.
        }
    }

    // Constructor demonstration
    public static void demonstrateConstructors() {
        System.out.println("\n===== CONSTRUCTOR DEMONSTRATION =====");

        Event defaultEvent = new Event();
        System.out.println("\n1. Default Constructor:");
        defaultEvent.displayEvent();

        Event parameterizedEvent = new Event(
                901, "Sample Tech Fest", "15-10-2026",
                "10:00 AM", "Seminar Hall", 200);

        System.out.println("\n2. Parameterized Constructor:");
        parameterizedEvent.displayEvent();

        Event copiedEvent = new Event(parameterizedEvent);
        System.out.println("\n3. Copy Constructor:");
        copiedEvent.displayEvent();

        System.out.println("The copied event has the same details.");
        System.out.println("Demo events are not added to events.txt.");
    }

    // Run this module independently for testing
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        run(sc);
        sc.close();
    }
}

// USER-DEFINED EXCEPTION
class EventInputException extends Exception {
    public EventInputException(String message) {
        super(message);
    }
}

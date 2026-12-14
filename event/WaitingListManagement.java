package event;
import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;
// ================= WAITING LIST CLASS =================
class WaitingEntry {
    private int waitingId;
    private int participantId;
    private int eventId;
    public WaitingEntry(int waitingId,int participantId,int eventId) {
        this.waitingId = waitingId;
        this.participantId = participantId;
        this.eventId = eventId;
    }
    public int getWaitingId() {
        return waitingId;
    }
    public int getParticipantId() {
        return participantId;
    }
    public int getEventId() {
        return eventId;
    }
    public String toFileFormat() {
        return waitingId + "," + participantId + "," + eventId;
    }
}
// ================= WAITING LIST MANAGEMENT =================
public class WaitingListManagement {
    static ArrayList<WaitingEntry> waitingList = new ArrayList<>();
    static int waitingCounter = 1;
    // CHECK PARTICIPANT
    static boolean participantExists(int participantId) {
    try {
        File file = new File("participants.txt");
        if (!file.exists()) {
            System.out.println("participants.txt not found!");
            return false;
        }
        BufferedReader br = new BufferedReader(new FileReader(file));
        String line;
        while ((line = br.readLine()) != null) {
            line = line.trim();
            if (line.isEmpty()) {
                continue;
            }
            String[] data = line.split(",");
            if (data.length > 0) {
                int id = Integer.parseInt(data[0].trim());
                if (id == participantId) {
                    br.close();
                    return true;
                }
            }
        }
        br.close();
    } catch (Exception e) {
        System.out.println("Error reading participants.txt");
        System.out.println(e.getMessage());
    }
    return false;
}
    // CHECK EVENT
    public static boolean eventExists(int eventId) {
        File file = new File("events.txt");
        if (!file.exists()) {
            return false;
        }
        try {
            BufferedReader br = new BufferedReader(new FileReader(file));
            String line;
            while ((line = br.readLine()) != null) {
                if (line.trim().isEmpty()) {
                    continue;
                }
                String[] data = line.split(",");
                if (data.length >= 1) {
                    int id = Integer.parseInt(data[0]);
                    if (id == eventId) {
                        br.close();
                        return true;
                    }
                }
            }
            br.close();
        } catch (IOException e) {
            System.out.println("Error reading events.txt");
        } catch (NumberFormatException e) {
            System.out.println("Invalid event data!");
        }
        return false;
    }
    // GET EVENT CAPACITY
    public static int getEventCapacity(int eventId) {
        File file = new File("events.txt");
        if (!file.exists()) {
            return -1;
        }
        try {
            BufferedReader br = new BufferedReader(new FileReader(file));
            String line;
            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");
                if (data.length >= 6) {
                    int id = Integer.parseInt(data[0]);
                    if (id == eventId) {
                        int capacity = Integer.parseInt(data[5]);
                        br.close();
                        return capacity;
                    }
                }
            }
            br.close();
        } catch (IOException e) {
            System.out.println("Error reading events.txt");
        } catch (NumberFormatException e) {
            System.out.println("Invalid event data!");
        }
        return -1;
    }
    // COUNT CURRENT REGISTRATIONS
    public static int countRegistrations(int eventId) {
        File file = new File("registrations.txt");
        if (!file.exists()) {
            return 0;
        }
        int count = 0;
        try {
            BufferedReader br =new BufferedReader(new FileReader(file));
            String line;
            while ((line = br.readLine()) != null) {
                if (line.trim().isEmpty()) {
                    continue;
                }
                String[] data = line.split(",");
                if (data.length >= 3) {
                    int registeredEventId = Integer.parseInt(data[2]);
                    if (registeredEventId == eventId) {
                        count++;
                    }
                }
            }
            br.close();
        } catch (IOException e) {
            System.out.println("Error reading registrations.txt");
        } catch (NumberFormatException e) {
            System.out.println("Invalid registration data!");
        }
        return count;
    }
    // CHECK IF ALREADY IN WAITING LIST
    public static boolean alreadyWaiting(
            int participantId,
            int eventId) {
        for (WaitingEntry w : waitingList) {
            if (w.getParticipantId() == participantId && w.getEventId() == eventId) {
                return true;
            }
        }
        return false;
    }
    // ADD TO WAITING LIST
    public static void addToWaitingList(Scanner sc) {
        System.out.println("\n===== ADD TO WAITING LIST =====");
        System.out.print("Enter Participant ID: ");
        int participantId = sc.nextInt();
        System.out.print("Enter Event ID: ");
        int eventId = sc.nextInt();
        sc.nextLine();
        // Check participant
        if (!participantExists(participantId)) {
            System.out.println("\nParticipant not found!");
            return;
        }
        // Check event
        if (!eventExists(eventId)) {
            System.out.println("\nEvent not found!");
            return;
        }
        // Check if already registered
        if (isRegistered(participantId,eventId)) {
            System.out.println("\nParticipant is already registered for this event!");
            return;
        }
        // Check if already waiting
        if (alreadyWaiting(participantId,eventId)) {
            System.out.println("\nParticipant is already in the waiting list!");
            return;
        }
        // Check event capacity
        int capacity = getEventCapacity(eventId);
        int registrations = countRegistrations(eventId);
        if (registrations < capacity) {
            System.out.println("\nEvent still has available seats.");
            System.out.println("Participant should register normally.");
            return;
        }
        // Add to waiting list
        WaitingEntry waiting =new WaitingEntry(waitingCounter,participantId,eventId);
        waitingList.add(waiting);
        saveWaitingEntry(waiting);
        System.out.println("\nEvent is full!");
        System.out.println("Participant added to waiting list.");
        System.out.println("Waiting List ID : " + waitingCounter);
        waitingCounter++;
    }
    // CHECK REGISTRATION
    public static boolean isRegistered(int participantId,int eventId) {
        File file = new File("registrations.txt");
        if (!file.exists()) {
            return false;
        }
        try {
            BufferedReader br = new BufferedReader(new FileReader(file));
            String line;
            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");
                if (data.length >= 3) {
                    int pId = Integer.parseInt(data[1]);
                    int eId = Integer.parseInt(data[2]);
                    if (pId == participantId && eId == eventId) {
                        br.close();
                        return true;
                    }
                }
            }
            br.close();
        } catch (Exception e) {
            System.out.println("Error checking registration!");
        }
        return false;
    }
    // SAVE WAITING ENTRY
    public static void saveWaitingEntry(WaitingEntry waiting) {
        try {
            FileWriter fw = new FileWriter("waitinglist.txt",true);
            fw.write(waiting.toFileFormat());
            fw.write("\n");
            fw.close();
            System.out.println("Waiting list saved to waitinglist.txt");
        } catch (IOException e) {
            System.out.println("Error saving waiting list!");
        }
    }
    // LOAD WAITING LIST
    public static void loadWaitingList() {
        File file = new File("waitinglist.txt");
        if (!file.exists()) {
            return;
        }
        try {
            BufferedReader br = new BufferedReader(new FileReader(file));
            String line;
            int highestId = 0;
            while ((line = br.readLine()) != null) {
                if (line.trim().isEmpty()) {
                    continue;
                }
                String[] data = line.split(",");
                if (data.length >= 3) {
                    int waitingId = Integer.parseInt(data[0]);
                    int participantId = Integer.parseInt(data[1]);
                    int eventId = Integer.parseInt(data[2]);
                    WaitingEntry waiting = new WaitingEntry(waitingId,participantId,eventId);
                    waitingList.add(waiting);
                    if (waitingId > highestId) {
                        highestId = waitingId;
                    }
                }
            }
            br.close();
            waitingCounter = highestId + 1;
        } catch (IOException e) {
            System.out.println("Error loading waitinglist.txt");
        } catch (NumberFormatException e) {
            System.out.println("Invalid waiting list data!");
        }
    }
    // DISPLAY WAITING LIST
    public static void displayWaitingList() {
        if (waitingList.isEmpty()) {
            System.out.println("\nWaiting list is empty.");
            return;
        }
        System.out.println("\n===== WAITING LIST =====");
        for (WaitingEntry w : waitingList) {
            System.out.println("------------------------------");
            System.out.println("Waiting List ID : " + w.getWaitingId());
            System.out.println("Participant ID  : " + w.getParticipantId());
            System.out.println("Event ID        : " + w.getEventId());
        }
        System.out.println("------------------------------");
    }
    // SEARCH WAITING LIST
    public static void searchWaitingParticipant(Scanner sc) {
        System.out.print("\nEnter Participant ID: ");
        int participantId =sc.nextInt();
        sc.nextLine();
        boolean found = false;
        for (WaitingEntry w : waitingList) {
            if (w.getParticipantId() == participantId) {
                System.out.println("\nParticipant is in waiting list.");
                System.out.println("Waiting List ID : " +w.getWaitingId());
                System.out.println("Event ID        : " +w.getEventId());
                found = true;
            }
        }
        if (!found) {
            System.out.println("\nParticipant is not in the waiting list.");
        }
    }
    // MAIN METHOD
    public static void run(Scanner sc) {
        // Load previous waiting-list data
        loadWaitingList();
        int choice;
        do {
            System.out.println("\n==================================");
            System.out.println("       WAITING LIST MANAGEMENT");
            System.out.println("==================================");
            System.out.println("1. Add Participant to Waiting List");
            System.out.println("2. Display Waiting List");
            System.out.println("3. Search Waiting Participant");
            System.out.println("4. Back to Main Menu");
            System.out.print("\nEnter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();
            switch (choice) {
                case 1:
                    addToWaitingList(sc);
                    break;
                case 2:
                    displayWaitingList();
                    break;
                case 3:
                    searchWaitingParticipant(sc);
                    break;
                case 4:
                    System.out.println("\nReturning to Main Menu...");
                    return;
                default:
                    System.out.println("\nInvalid choice!");
            }
        } while (choice != 4);
    }
}
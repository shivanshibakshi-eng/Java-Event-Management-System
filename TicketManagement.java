package event;
import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;
// ================= TICKET CLASS =================
class Ticket {
    private int ticketId;
    private int participantId;
    private int eventId;
    private String ticketType;
    private String status;
    public Ticket(int ticketId, int participantId,int eventId, String ticketType) {
        this.ticketId = ticketId;
        this.participantId = participantId;
        this.eventId = eventId;
        this.ticketType = ticketType;
        this.status = "ACTIVE";
    }
    public int getTicketId() {
        return ticketId;
    }
    public int getParticipantId() {
        return participantId;
    }
    public int getEventId() {
        return eventId;
    }
    public String toFileFormat() {
        return ticketId + "," + participantId + "," + eventId + "," + ticketType + "," + status;
    }
    public void displayTicket() {
        System.out.println("------------------------------");
        System.out.println("Ticket ID       : " + ticketId);
        System.out.println("Participant ID  : " + participantId);
        System.out.println("Event ID        : " + eventId);
        System.out.println("Ticket Type     : " + ticketType);
        System.out.println("Status          : " + status);
        System.out.println("------------------------------");
    }
}
// ================= TICKET MANAGEMENT =================
public class TicketManagement {
    static ArrayList<Ticket> tickets = new ArrayList<>();
    static int ticketCounter = 1;
    // ================= GENERATE TICKET =================
    public static void generateTicket(Scanner sc) {
        System.out.println("\n===== GENERATE TICKET =====");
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
        // Check registration
        if (!registrationExists(participantId, eventId)) {
            System.out.println("\nParticipant is not registered for this event!");
            return;
        }
        // Check existing ticket
        if (ticketExists(participantId, eventId)) {
            System.out.println("\nTicket already generated for this participant!");
            return;
        }
        System.out.print("Enter Ticket Type: ");
        String ticketType = sc.nextLine();
        Ticket ticket = new Ticket(ticketCounter,participantId,eventId,ticketType);
        tickets.add(ticket);
        // Save ticket
        saveTicketToFile(ticket);
        System.out.println("\nTicket generated successfully!");
        System.out.println("Ticket ID : " + ticketCounter);
        ticketCounter++;
    }
    // ================= PARTICIPANT CHECK =================
    public static boolean participantExists(int participantId) {
        File file = new File("participants.txt");
        if (!file.exists()) {
            return false;
        }
        try {
            BufferedReader br =new BufferedReader(new FileReader(file));
            String line;
            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");
                if (data.length >= 1) {
                    int id = Integer.parseInt(data[0]);
                    if (id == participantId) {
                        br.close();
                        return true;
                    }
                }
            }
            br.close();
        } catch (Exception e) {
            System.out.println("Error reading participants.txt");
        }
        return false;
    }
    // ================= EVENT CHECK =================
    public static boolean eventExists(int eventId) {
        File file = new File("events.txt");
        if (!file.exists()) {
            return false;
        }
        try {
            BufferedReader br = new BufferedReader(new FileReader(file));
            String line;
            while ((line = br.readLine()) != null) {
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
        } catch (Exception e) {
            System.out.println("Error reading events.txt");
        }
        return false;
    }
    // ================= REGISTRATION CHECK =================
    public static boolean registrationExists(
            int participantId, int eventId) {
        File file = new File("registrations.txt");
        if (!file.exists()) {
            return false;
        }
        try {
            BufferedReader br =new BufferedReader(new FileReader(file));
            String line;
            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");
                if (data.length >= 3) {
                    int pId =Integer.parseInt(data[1]);
                    int eId =Integer.parseInt(data[2]);
                    if (pId == participantId && eId == eventId) {
                        br.close();
                        return true;
                    }
                }
            }
            br.close();
        } catch (Exception e) {
            System.out.println("Error reading registrations.txt");
        }
        return false;
    }
    // ================= DUPLICATE TICKET CHECK =================
    public static boolean ticketExists(
            int participantId, int eventId) {
        for (Ticket t : tickets) {
            if (t.getParticipantId() == participantId &&
                t.getEventId() == eventId) {
                return true;
            }
        }
        return false;
    }
    // ================= SAVE TICKET =================
    public static void saveTicketToFile(Ticket ticket) {
        try {
            FileWriter fw = new FileWriter("tickets.txt", true);
            fw.write(ticket.toFileFormat());
            fw.write("\n");
            fw.close();
            System.out.println("Ticket saved to tickets.txt");
        } catch (IOException e) {
            System.out.println("Error saving ticket!");
        }
    }
    // ================= DISPLAY TICKETS =================
    public static void displayTickets() {
        File file = new File("tickets.txt");
        if (!file.exists()) {
            System.out.println("\nNo tickets available.");
            return;
        }
        System.out.println("\n===== ALL TICKETS =====");
        try {
            BufferedReader br = new BufferedReader(new FileReader(file));
            String line;
            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");
                if (data.length >= 5) {
                    System.out.println("------------------------------");
                    System.out.println("Ticket ID      : " + data[0]);
                    System.out.println("Participant ID : " + data[1]);
                    System.out.println("Event ID       : " + data[2]);
                    System.out.println("Ticket Type    : " + data[3]);
                    System.out.println("Status         : " + data[4]);
                }
            }
            br.close();
        } catch (IOException e) {
            System.out.println("Error reading tickets.txt");
        }
    }
    // ================= SEARCH TICKET =================
    public static void searchTicket(Scanner sc) {
        System.out.print("\nEnter Ticket ID: ");
        int ticketId = sc.nextInt();
        sc.nextLine();
        File file = new File("tickets.txt");
        if (!file.exists()) {
            System.out.println("\nNo tickets available.");
            return;
        }
        try {
            BufferedReader br = new BufferedReader(new FileReader(file));
            String line;
            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");
                if (data.length >= 5) {
                    int id = Integer.parseInt(data[0]);
                    if (id == ticketId) {
                        System.out.println("\n===== TICKET FOUND =====");
                        System.out.println("Ticket ID      : " + data[0]);
                        System.out.println("Participant ID : " + data[1]);
                        System.out.println("Event ID       : " + data[2]);
                        System.out.println("Ticket Type    : " + data[3]);
                        System.out.println("Status         : " + data[4]);
                        br.close();
                        return;
                    }
                }
            }
            br.close();
            System.out.println("\nTicket not found!");
        } catch (Exception e) {
            System.out.println("Error reading tickets.txt");
        }
    }
    // ================= MAIN =================
    // ================= RUN MODULE =================
    public static void run(Scanner sc) {
        int choice;
        do {
            System.out.println("\n==================================");
            System.out.println("       TICKET MANAGEMENT");
            System.out.println("==================================");
            System.out.println("1. Generate Ticket");
            System.out.println("2. Display All Tickets");
            System.out.println("3. Search Ticket");
            System.out.println("4. Back to Main Menu");
            System.out.print("\nEnter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();
            switch (choice) {
                case 1:
                    generateTicket(sc);
                    break;
                case 2:
                    displayTickets();
                    break;
                case 3:
                    searchTicket(sc);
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
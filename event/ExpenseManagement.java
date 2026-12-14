package event;

import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

class Expense {

    private int expenseId;
    private int eventId;
    private String category;
    private String description;
    private double amount;
    private String status;

    public Expense(int expenseId, int eventId,
                   String category, String description,
                   double amount, String status) {

        this.expenseId = expenseId;
        this.eventId = eventId;
        this.category = category;
        this.description = description;
        this.amount = amount;
        this.status = status;
    }

    public int getExpenseId() {
        return expenseId;
    }

    public int getEventId() {
        return eventId;
    }

    public String getCategory() {
        return category;
    }

    public double getAmount() {
        return amount;
    }

    public String getStatus() {
        return status;
    }

    public void display() {

        System.out.println("--------------------------------------");
        System.out.println("Expense ID   : " + expenseId);
        System.out.println("Event ID     : " + eventId);
        System.out.println("Category     : " + category);
        System.out.println("Description  : " + description);
        System.out.println("Amount       : ₹" + amount);
        System.out.println("Status       : " + status);
        System.out.println("--------------------------------------");
    }

    public String toFileFormat() {

        return expenseId + "," +
               eventId + "," +
               category + "," +
               description + "," +
               amount + "," +
               status;
    }
}

public class ExpenseManagement {

    static ArrayList<Expense> expenses = new ArrayList<>();

    static int expenseCounter = 1;

    static final String FILE_NAME = "expenses.txt";

    // Add Expense
    public static void addExpense(Scanner sc) {

        System.out.println("\n===== ADD EXPENSE =====");

        System.out.print("Enter Event ID: ");
        int eventId = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter expense category: ");
        String category = sc.nextLine();

        System.out.print("Enter description: ");
        String description = sc.nextLine();

        System.out.print("Enter amount: ");
        double amount = sc.nextDouble();
        sc.nextLine();

        System.out.println("\nExpense Status:");
        System.out.println("1. Pending");
        System.out.println("2. Approved");
        System.out.println("3. Rejected");

        System.out.print("Enter choice: ");
        int statusChoice = sc.nextInt();
        sc.nextLine();

        String status;

        switch (statusChoice) {

            case 1:
                status = "Pending";
                break;

            case 2:
                status = "Approved";
                break;

            case 3:
                status = "Rejected";
                break;

            default:
                System.out.println("Invalid status.");
                return;
        }

        Expense expense = new Expense(
                expenseCounter++,
                eventId,
                category,
                description,
                amount,
                status
        );

        expenses.add(expense);

        saveExpense(expense);

        System.out.println("\nExpense added successfully!");
        System.out.println("Expense ID: " + expense.getExpenseId());
    }

    // Save Expense
    public static void saveExpense(Expense expense) {

        try (FileWriter fw = new FileWriter(FILE_NAME, true);
             BufferedWriter bw = new BufferedWriter(fw)) {

            bw.write(expense.toFileFormat());
            bw.newLine();

        } catch (IOException e) {

            System.out.println(
                    "Error saving expense: " + e.getMessage()
            );
        }
    }

    // Display expenses
    public static void displayExpenses() {

        System.out.println("\n===== ALL EXPENSES =====");

        if (expenses.isEmpty()) {

            System.out.println("No expenses found.");
            return;
        }

        for (Expense expense : expenses) {
            expense.display();
        }
    }

    // Search expense
    public static void searchExpense(Scanner sc) {

        System.out.println("\n===== SEARCH EXPENSE =====");

        System.out.print("Enter Expense ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        for (Expense expense : expenses) {

            if (expense.getExpenseId() == id) {

                expense.display();
                return;
            }
        }

        System.out.println("Expense not found.");
    }

    // Calculate approved expenses
    public static double getApprovedExpenses() {

        double total = 0;

        for (Expense expense : expenses) {

            if (expense.getStatus().equalsIgnoreCase("Approved")) {
                total += expense.getAmount();
            }
        }

        return total;
    }

    // Calculate pending expenses
    public static double getPendingExpenses() {

        double total = 0;

        for (Expense expense : expenses) {

            if (expense.getStatus().equalsIgnoreCase("Pending")) {
                total += expense.getAmount();
            }
        }

        return total;
    }

    // Total expenses
    public static double getTotalExpenses() {

        double total = 0;

        for (Expense expense : expenses) {

            if (!expense.getStatus().equalsIgnoreCase("Rejected")) {
                total += expense.getAmount();
            }
        }

        return total;
    }

    // Menu
    public static void run(Scanner sc) {

        int choice;

        do {

            System.out.println("\n=================================");
            System.out.println("       EXPENSE MANAGEMENT");
            System.out.println("=================================");
            System.out.println("1. Add Expense");
            System.out.println("2. Display Expenses");
            System.out.println("3. Search Expense");
            System.out.println("4. Approved Expenses");
            System.out.println("5. Pending Expenses");
            System.out.println("6. Total Expenses");
            System.out.println("7. Back to Main Menu");
            System.out.println("=================================");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    addExpense(sc);
                    break;

                case 2:
                    displayExpenses();
                    break;

                case 3:
                    searchExpense(sc);
                    break;

                case 4:
                    System.out.println(
                            "Approved Expenses: ₹" +
                            getApprovedExpenses()
                    );
                    break;

                case 5:
                    System.out.println(
                            "Pending Expenses: ₹" +
                            getPendingExpenses()
                    );
                    break;

                case 6:
                    System.out.println(
                            "Total Expenses: ₹" +
                            getTotalExpenses()
                    );
                    break;

                case 7:
                    System.out.println(
                            "Returning to Main Menu..."
                    );
                    break;

                default:
                    System.out.println("Invalid choice.");
            }

        } while (choice != 7);
    }
}
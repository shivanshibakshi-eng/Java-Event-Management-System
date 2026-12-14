package event;

import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

class Budget {

    private int budgetId;
    private int eventId;
    private double totalBudget;

    public Budget(int budgetId, int eventId, double totalBudget) {

        this.budgetId = budgetId;
        this.eventId = eventId;
        this.totalBudget = totalBudget;
    }

    public int getBudgetId() {
        return budgetId;
    }

    public int getEventId() {
        return eventId;
    }

    public double getTotalBudget() {
        return totalBudget;
    }

    public void display() {

        System.out.println("--------------------------------------");
        System.out.println("Budget ID    : " + budgetId);
        System.out.println("Event ID     : " + eventId);
        System.out.println("Total Budget : ₹" + totalBudget);
        System.out.println("--------------------------------------");
    }

    public String toFileFormat() {

        return budgetId + "," +
               eventId + "," +
               totalBudget;
    }
}

public class BudgetManagement {

    static ArrayList<Budget> budgets = new ArrayList<>();

    static int budgetCounter = 1;

    static final String FILE_NAME = "budgets.txt";

    // Create budget
    public static void createBudget(Scanner sc) {

        System.out.println("\n===== CREATE EVENT BUDGET =====");

        System.out.print("Enter Event ID: ");
        int eventId = sc.nextInt();

        // Prevent duplicate budget
        for (Budget budget : budgets) {

            if (budget.getEventId() == eventId) {

                System.out.println(
                        "Budget already exists for this event."
                );

                return;
            }
        }

        System.out.print("Enter total budget: ₹");
        double totalBudget = sc.nextDouble();
        sc.nextLine();

        if (totalBudget <= 0) {

            System.out.println(
                    "Budget must be greater than zero."
            );

            return;
        }

        Budget budget = new Budget(
                budgetCounter++,
                eventId,
                totalBudget
        );

        budgets.add(budget);

        saveBudget(budget);

        System.out.println("\nBudget created successfully!");
        System.out.println("Budget ID: " + budget.getBudgetId());
    }

    // Save budget
    public static void saveBudget(Budget budget) {

        try (FileWriter fw = new FileWriter(FILE_NAME, true);
             BufferedWriter bw = new BufferedWriter(fw)) {

            bw.write(budget.toFileFormat());
            bw.newLine();

        } catch (IOException e) {

            System.out.println(
                    "Error saving budget: " +
                    e.getMessage()
            );
        }
    }

    // Display budgets
    public static void displayBudgets() {

        System.out.println("\n===== ALL EVENT BUDGETS =====");

        if (budgets.isEmpty()) {

            System.out.println("No budgets found.");
            return;
        }

        for (Budget budget : budgets) {
            budget.display();
        }
    }

    // Search budget
    public static void searchBudget(Scanner sc) {

        System.out.println("\n===== SEARCH BUDGET =====");

        System.out.print("Enter Event ID: ");
        int eventId = sc.nextInt();
        sc.nextLine();

        for (Budget budget : budgets) {

            if (budget.getEventId() == eventId) {

                budget.display();

                double totalBudget =
                        budget.getTotalBudget();

                double approved =
                        getEventApprovedExpense(eventId);

                double pending =
                        getEventPendingExpense(eventId);

                double remaining =
                        totalBudget - approved;

                System.out.println(
                        "Approved Expense : ₹" + approved
                );

                System.out.println(
                        "Pending Expense  : ₹" + pending
                );

                System.out.println(
                        "Remaining Budget : ₹" + remaining
                );

                return;
            }
        }

        System.out.println("Budget not found.");
    }

    // Get approved expense for event
    public static double getEventApprovedExpense(int eventId) {

        double total = 0;

        for (Expense expense :
                ExpenseManagement.expenses) {

            if (expense.getEventId() == eventId &&
                expense.getStatus()
                       .equalsIgnoreCase("Approved")) {

                total += expense.getAmount();
            }
        }

        return total;
    }

    // Get pending expense for event
    public static double getEventPendingExpense(int eventId) {

        double total = 0;

        for (Expense expense :
                ExpenseManagement.expenses) {

            if (expense.getEventId() == eventId &&
                expense.getStatus()
                       .equalsIgnoreCase("Pending")) {

                total += expense.getAmount();
            }
        }

        return total;
    }

    // Budget summary
    public static void budgetSummary(Scanner sc) {

        System.out.println("\n===== BUDGET SUMMARY =====");

        System.out.print("Enter Event ID: ");
        int eventId = sc.nextInt();
        sc.nextLine();

        for (Budget budget : budgets) {

            if (budget.getEventId() == eventId) {

                double totalBudget =
                        budget.getTotalBudget();

                double approved =
                        getEventApprovedExpense(eventId);

                double pending =
                        getEventPendingExpense(eventId);

                double remaining =
                        totalBudget - approved;

                System.out.println(
                        "\nTotal Budget      : ₹" +
                        totalBudget
                );

                System.out.println(
                        "Approved Expenses : ₹" +
                        approved
                );

                System.out.println(
                        "Pending Expenses  : ₹" +
                        pending
                );

                System.out.println(
                        "Remaining Budget  : ₹" +
                        remaining
                );

                if (remaining < 0) {

                    System.out.println(
                            "WARNING: Budget exceeded!"
                    );

                } else {

                    System.out.println(
                            "Budget is within limit."
                    );
                }

                return;
            }
        }

        System.out.println("Budget not found.");
    }

    // Menu
    public static void run(Scanner sc) {

        int choice;

        do {

            System.out.println("\n=================================");
            System.out.println("        BUDGET MANAGEMENT");
            System.out.println("=================================");
            System.out.println("1. Create Budget");
            System.out.println("2. Display Budgets");
            System.out.println("3. Search Budget");
            System.out.println("4. Budget Summary");
            System.out.println("5. Back to Main Menu");
            System.out.println("=================================");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    createBudget(sc);
                    break;

                case 2:
                    displayBudgets();
                    break;

                case 3:
                    searchBudget(sc);
                    break;

                case 4:
                    budgetSummary(sc);
                    break;

                case 5:
                    System.out.println(
                            "Returning to Main Menu..."
                    );
                    break;

                default:
                    System.out.println("Invalid choice.");
            }

        } while (choice != 5);
    }
}
package personal_expense_tracker;

import java.util.ArrayList;
import java.util.Scanner;

// Base class for a Transaction
class Transaction {
    private String description;
    private double amount;

    public Transaction(String description, double amount) {
        this.description = description;
        this.amount = amount;
    }

    public String getDescription() {
        return description;
    }

    public double getAmount() {
        return amount;
    }

    public String toString() {
        return description + " : $" + amount;
    }
}

// Income class inherits Transaction
class Income extends Transaction {
    public Income(String description, double amount) {
        super(description, amount);
    }
}

// Expense class inherits Transaction
class Expense extends Transaction {
    public Expense(String description, double amount) {
        super(description, amount);
    }
}

// ExpenseTracker main class
class ExpenseTracker {
    private ArrayList<Income> incomes;
    private ArrayList<Expense> expenses;

    public ExpenseTracker() {
        incomes = new ArrayList<>();
        expenses = new ArrayList<>();
    }

    public void addIncome(String description, double amount) {
        incomes.add(new Income(description, amount));
    }

    public void addExpense(String description, double amount) {
        expenses.add(new Expense(description, amount));
    }

    public void showSummary() {
        double totalIncome = incomes.stream().mapToDouble(Income::getAmount).sum();
        double totalExpense = expenses.stream().mapToDouble(Expense::getAmount).sum();
        double balance = totalIncome - totalExpense;

        System.out.println("\n--- Income ---");
        for (Income income : incomes) {
            System.out.println(income);
        }

        System.out.println("\n--- Expenses ---");
        for (Expense expense : expenses) {
            System.out.println(expense);
        }

        System.out.println("\nTotal Income: $" + totalIncome);
        System.out.println("Total Expenses: $" + totalExpense);
        System.out.println("Balance: $" + balance);
    }
}

// Main program
public class PersonalExpenseTracker {
    public static void main(String[] args) {
        ExpenseTracker tracker = new ExpenseTracker();
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\nPersonal Expense Tracker");
            System.out.println("1. Add Income");
            System.out.println("2. Add Expense");
            System.out.println("3. View Summary");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    System.out.print("Enter income description: ");
                    String incDesc = sc.nextLine();
                    System.out.print("Enter amount: ");
                    double incAmount = sc.nextDouble();
                    tracker.addIncome(incDesc, incAmount);
                    break;
                case 2:
                    System.out.print("Enter expense description: ");
                    String expDesc = sc.nextLine();
                    System.out.print("Enter amount: ");
                    double expAmount = sc.nextDouble();
                    tracker.addExpense(expDesc, expAmount);
                    break;
                case 3:
                    tracker.showSummary();
                    break;
                case 4:
                    System.out.println("Exiting... Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        } while (choice != 4);

        sc.close();
    }
}

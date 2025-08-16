package com.expensetracker;
import java.time.LocalDate;
import java.util.Scanner;

public class ExpenseTrackerApp {

	public static void main(String[] args) {
		 Scanner scanner = new Scanner(System.in);
	        ExpenseManager manager = new ExpenseManager();

	        while (true) {
	            System.out.println("\n===== Expense Tracker =====");
	            System.out.println("1. Add Expense");
	            System.out.println("2. View Expenses");
	            System.out.println("3. Search Expenses by Category");
	            System.out.println("4. Monthly Summary");
	            System.out.println("5. Exit");
	            System.out.print("Enter choice: ");
	            int choice = scanner.nextInt();
	            scanner.nextLine(); // consume newline

	            switch (choice) {
	                case 1:
	                    System.out.print("Enter date (yyyy-mm-dd): ");
	                    LocalDate date = LocalDate.parse(scanner.nextLine());
	                    System.out.print("Enter category: ");
	                    String category = scanner.nextLine();
	                    System.out.print("Enter description: ");
	                    String description = scanner.nextLine();
	                    System.out.print("Enter amount: ");
	                    double amount = scanner.nextDouble();
	                    manager.addExpense(new Expense(date, category, description, amount));
	                    break;

	                case 2:
	                    manager.viewExpenses();
	                    break;

	                case 3:
	                    System.out.print("Enter category: ");
	                    String searchCat = scanner.nextLine();
	                    manager.searchByCategory(searchCat);
	                    break;

	                case 4:
	                    System.out.print("Enter month (1-12): ");
	                    int month = scanner.nextInt();
	                    System.out.print("Enter year: ");
	                    int year = scanner.nextInt();
	                    manager.monthlySummary(month, year);
	                    break;

	                case 5:
	                    System.out.println("Exiting... Goodbye!");
	                    System.exit(0);

	                default:
	                    System.out.println("Invalid choice.");
	            }
	        }

	}

}

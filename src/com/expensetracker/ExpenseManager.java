package com.expensetracker;
import java.io.*;
import java.time.LocalDate;
import java.util.*;


public class ExpenseManager {
	private List<Expense> expenses = new ArrayList<>();
	private final String FILE_NAME="expenses.csv";
	public ExpenseManager() {
		loadFromFile();
	}
	public void addExpense(Expense expense) {
        expenses.add(expense);
        saveToFile();
    }

    public void viewExpenses() {
        if (expenses.isEmpty()) {
            System.out.println("No expenses recorded.");
            return;
        }
        System.out.printf("%-12s | %-12s | %-30s | %10s%n",
                "Date", "Category", "Description", "Amount");
        expenses.forEach(System.out::println);
    }
    public void searchByCategory(String category) {
        expenses.stream()
                .filter(e -> e.getCategory().equalsIgnoreCase(category))
                .forEach(System.out::println);
    }

    public void monthlySummary(int month, int year) {
        double total = 0;
        System.out.println("===== Monthly Summary (" + month + "/" + year + ") =====");
        for (Expense e : expenses) {
            if (e.getDate().getMonthValue() == month && e.getDate().getYear() == year) {
                System.out.println(e);
                total += e.getAmount();
            }
        }
        System.out.println("Total Spent: $" + total);
    }

    private void saveToFile() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (Expense e : expenses) {
                writer.write(e.toCSV());
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error saving expenses: " + e.getMessage());
        }
    }

    private void loadFromFile() {
        File file = new File(FILE_NAME);
        if (!file.exists()) return;

        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = reader.readLine()) != null) {
                expenses.add(Expense.fromCSV(line));
            }
        } catch (IOException e) {
            System.out.println("Error loading expenses: " + e.getMessage());
        }
    }

}

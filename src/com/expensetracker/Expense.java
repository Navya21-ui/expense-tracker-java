package com.expensetracker;
import java.time.LocalDate;


public class Expense {
	private LocalDate date;
	private String category;
	private String description;
	private double amount ;
	public Expense(LocalDate date,String category,String description,double amount) {
		this.date=date;
		this.category=category;
		this.description=description;
		this.amount=amount;
	}
	public LocalDate getDate() {
		return date;
	}
	public String getCategory() {
		return category;
	}
	public String getDescription() {
		return description;
	}
	public double getAmount() {
		return amount;
	}
	@Override
	public String toString() {
	    return String.format("%-12s | %-12s | %-30s | $%10.2f",
	                         date, category, description, amount);
	}
	public String toCSV() {
        return date + "," + category + "," + description + "," + amount;
    }
	public static Expense fromCSV(String line) {
        String[] parts = line.split(",");
        LocalDate date = LocalDate.parse(parts[0]);
        String category = parts[1];
        String description = parts[2];
        double amount = Double.parseDouble(parts[3]);
        return new Expense(date, category, description, amount);

	}

}

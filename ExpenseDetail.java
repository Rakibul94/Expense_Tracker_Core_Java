import java.util.*;
import java.io.*;

public class ExpenseDetail {
    private int id;
    private String name;
    private String category;
    private int ammount;
    private static ArrayList<String> expenseList = new ArrayList<>();

    public ExpenseDetail(int id, String name, String category, int ammount) {
        this.id = id;
        this.name = name;
        this.category = category;
        this.ammount = ammount;
        expenseList.add(id + " - " + name + " - " + category + " - " + ammount);
    }

    public ExpenseDetail(int id, String name, int amount) {
        this.id = id;
        this.name = name;
        this.ammount = amount;
        this.category = null;
        expenseList.add(id + " - " + name + " - " + "Miscellaneous" + " - " + ammount);

    }

    public String editInrease(int id, int increaseBy) {
        for (int i = 0; i < expenseList.size(); i++) {
            String[] parts = expenseList.get(i).split(" - ");
            if (parts[0].equals(String.valueOf(id))) {
                int currentAmount = Integer.parseInt(parts[3]);
                int newAmount = currentAmount + increaseBy;
                parts[3] = String.valueOf(newAmount);
                expenseList.set(i, String.join(" - ", parts));
                return "Expense updated: " + expenseList.get(i);
            }
        }
        return "Expense not found.";
    }

    public String editDecrease(int id, int decreaseBy) {
        for (int i = 0; i < expenseList.size(); i++) {
            String[] parts = expenseList.get(i).split(" - ");
            if (parts[0].equals(String.valueOf(id))) {
                int currentAmount = Integer.parseInt(parts[3]);
                int newAmount = currentAmount - decreaseBy;
                parts[3] = String.valueOf(newAmount);
                expenseList.set(i, String.join(" - ", parts));
                return "Expense updated: " + expenseList.get(i);
            }
        }
        return "Expense not found.";
    }

    public void getExpenses() {
        for (String expense : expenseList) {
            System.out.println(expense);
        }

    }

    public void showTotalExpense() {
        int total = 0;
        for (String expense : expenseList) {
            String[] parts = expense.split(" - ");
            total += Integer.parseInt(parts[3]);
        }
        System.out.println("Total Expense: " + total);
    }

    public void showAverageExpense() {
        int total = 0;
        for (String expense : expenseList) {
            String[] parts = expense.split(" - ");
            total += Integer.parseInt(parts[3]);
        }
        double average = (double) total / expenseList.size();
        System.out.println("Average Expense: " + String.format("%.2f", average));
    }

    public void saveExpensesToCSV(String fileName) {

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName))) {

            // Optional: CSV header
            writer.write("ID - Name - Category - Amount");
            writer.newLine();

            for (String expense : expenseList) {
                // Convert "1 - Coffee - Food - 120" → "1,Coffee,Food,120"
                // String csvLine = expense.replace(" - ", ",");
                writer.write(expense);
                writer.newLine();
            }

            System.out.println("Expenses saved to CSV successfully.");

        } catch (IOException e) {
            System.out.println("Error saving expenses to CSV.");
        }
    }

}

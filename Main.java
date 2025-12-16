
import java.util.*;

public class Main {
    public static void main(String[] args) {
        System.out.println("Welcome to Expense Tracker!");
        ExpenseDetail expense1 = new ExpenseDetail(1, "Lunch", "Food", 15);
        ExpenseDetail expense2 = new ExpenseDetail(2, "Taxi", 30);
        ExpenseDetail expense3 = new ExpenseDetail(3, "Cinema", "Entertainment", 30);
        expense2.getExpenses();
        expense2.showTotalExpense();
        System.out.println(expense1.editInrease(1, 5));
        System.out.println(expense2.editDecrease(2, 10));
        expense1.getExpenses();
        expense1.showTotalExpense();
        expense1.showAverageExpense();
        expense1.saveExpensesToCSV("Expenses.csv");

    }

}

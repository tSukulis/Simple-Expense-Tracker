import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/*
 * Calculates statistics about Expenses
 */
public class ExpenseManager {
    private ArrayList<Expense> expenses;
    private Map<String, Double> expensesByCategory;
    private Map<String, Double> expensesByDate;


    public ExpenseManager() {
        expenses = new ArrayList<>();
        expensesByCategory = new HashMap<>();
        expensesByDate = new HashMap<>();
    }

    public Map<String, Double> getExpensesByCategory() {
        return expensesByCategory;
    }

    public Map<String, Double> getExpensesByDate() {
        return expensesByDate;
    }

    public void addExpense(double amount, String category, LocalDate date, String description) {
        Expense expense = new Expense(amount, category, date, description);
        expenses.add(expense);
    }

    public ArrayList<Expense> getExpenses() {
        return expenses;
    }

    /*
     * creates and populates an ArrayList with expenses
     * within a specific date range
     */
    public ArrayList<Expense> getExpensesWithinDateRange(LocalDate startDate, LocalDate endDate) {
        ArrayList<Expense> expensesByDate = new ArrayList<>();
        for (Expense expense : expenses) {
            if(expense.getDate().isAfter(startDate) && expense.getDate().isBefore(endDate)) {
                expensesByDate.add(expense);
            }
        }
       return expensesByDate;
    }

    /*
     * Populates the map expensesByCategory
     */
    public void CalculateExpensesByCategory(){
        expensesByCategory.clear();
        for(Expense expense : expenses){
            if(!expensesByCategory.containsKey(expense.getCategory())){
                expensesByCategory.put(expense.getCategory(), expense.getAmount());
            }
            else {
                expensesByCategory.put(expense.getCategory(), expense.getAmount() +expensesByCategory.get(expense.getCategory()));
            }
        }
    }

    /*
     * Populates the map expensesByDate
     */
    public void calculateExpensesByDate(){
        for(Expense expense : expenses){
            if(!expensesByDate.containsKey(expense.getDate())){
                expensesByDate.put(expense.getDate().toString(), expense.getAmount());
            }
            else{
                expensesByDate.put(expense.getDate().toString(), expense.getAmount() +expensesByDate.get(expense.getDate().toString()));
            }
        }
    }

}

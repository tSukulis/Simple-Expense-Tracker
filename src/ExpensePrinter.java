import java.util.ArrayList;
import java.util.Map;

/*
 * a printer utility that displays the data
 * calculated by ExpenseManager
 */
public class ExpensePrinter {

    public static void displayExpenses(ArrayList<Expense> expenses){
        System.out.println("########## Expenses ##########");
        for (Expense expense : expenses){
            System.out.println(expense);
        }
        System.out.println();
    }

    public static void displayExpensesByCategory(Map<String, Double> expensesByCategory){
        System.out.println();
        System.out.println("######### ExpensesByCategory #########");
        for (Map.Entry<String, Double> entry : expensesByCategory.entrySet()){
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }
        System.out.println();
    }

    public static void displayExpensesByDate(Map<String, Double> expensesByDate){
        System.out.println();
        System.out.println("########## Expenses: By Date: (uuuu-MM-dd) #########");
        for (Map.Entry<String, Double> entry : expensesByDate.entrySet()){
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }
        System.out.println();
    }

    public static void displayExpensesBetweenDates(ArrayList<Expense> expenses){
        System.out.println();
        System.out.println("########## Expenses Between Dates ###########");
        for (Expense expense : expenses){
            System.out.println(expense);
        }
        System.out.println();
    }
}

import java.time.DateTimeException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Menu {


    public void run() {
        Scanner sc = new Scanner(System.in);
        ExpenseManager manager = new ExpenseManager();
        while (true) {
            displayMenu();
            int choice;
            try {
                choice = sc.nextInt();
                if(choice < 1 || choice > 6)
                    throw new InputMismatchException();
            } catch (InputMismatchException e) {
                sc.nextLine();
                System.out.println("Invalid Input");
                continue;
            }
            sc.nextLine();
            if (choice == 1) {
              readExpenseFromUser(sc, manager);
            }
            else if (choice == 2) {
                ExpensePrinter.displayExpenses(manager.getExpenses());
            }
            else if (choice == 3) {
                manager.CalculateExpensesByCategory();
                ExpensePrinter.displayExpensesByCategory(manager.getExpensesByCategory());

            }
            else if (choice == 4) {
                try {                           /* read dates from user input */
                    LocalDate date1 = readDate(sc,"Enter start date: format is (DD/MM/YYYY): ");
                    LocalDate date2 = readDate(sc,"Enter end date: format is (DD/MM/YYYY): ");
                    ExpensePrinter.displayExpensesBetweenDates(manager.getExpensesWithinDateRange(date1, date2));
                }catch (DateTimeException e) {
                    System.out.println("Invalid date format");
                    System.out.println();
                }

            }
            else if (choice == 5) {
                manager.calculateExpensesByDate();
                ExpensePrinter.displayExpensesByDate(manager.getExpensesByDate());
            }
            else if (choice == 6) {
                System.out.println("Program will exit now");
                System.exit(0);
            }
        }
    }

    /*
     * Reads data from user input and
     * populates the ArrayList<Expense> expenses
     * in the ExpenseManager class.
     */
    public void readExpenseFromUser(Scanner sc, ExpenseManager manager) {
        try {
            System.out.println("Enter category: FOOD-TRANSPORT-ENTERTAINMENT-BILLS");
            String category = sc.nextLine();
            System.out.println("Enter amount of expenses: ");
            double amount = sc.nextDouble();
            sc.nextLine();
            System.out.println("Enter date (dd/MM/yyyy)");
            String date = sc.nextLine();
            LocalDate date1 = LocalDate.parse(date, DateTimeFormatter.ofPattern("dd/MM/yyyy"));
            System.out.println("Enter description: ");
            String description = sc.nextLine();
            manager.addExpense(amount, category, date1, description);
        } catch (InputMismatchException e) {
            System.out.println("Invalid Input");
            sc.nextLine();
        }
        catch (DateTimeParseException e) {
            System.out.println("Invalid date format");
            sc.nextLine();
        }

    }

    public void displayMenu() {
        System.out.println("##########Menu##########");
        System.out.println("1:  Add Expenses");
        System.out.println("2:  Retrieve Expenses ");
        System.out.println("3:  Retrieve Expenses By Category");
        System.out.println("4:  Retrieve Expenses Within Date Range");
        System.out.println("5:  Retrieve Expenses By Date");
        System.out.println("6:  Exit");
        System.out.println("Enter Choice: ");
    }


    public LocalDate readDate(Scanner sc, String prompt) throws DateTimeException {
        System.out.println(prompt);
        String date = sc.nextLine();
        return LocalDate.parse(date, DateTimeFormatter.ofPattern("dd/MM/yyyy"));


    }
}

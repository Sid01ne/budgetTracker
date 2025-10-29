import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class BudgetTracker {
    //1. A list of to store all transactions
    private static List<Transaction> transactions = new ArrayList<>();

    //2. The main method - entry point of the program
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        //3. Loop to keep showing the menu until user quits
        while (running){
            System.out.println("\n === BUDGET TRACKER ===");
            System.out.println("1. Add a transaction");
            System.out.println("2. Show all transactions");
            System.out.println("3. Calculate total");
            System.out.println("4. Exit");
            System.out.println("Choose an option: ");

            int choice = scanner.nextInt();
            scanner.nextLine(); // Consume leftover newline

            switch (choice){
                case 1 -> addTransactions(scanner);
                case 2 -> showTransactions();
                case 3 -> calculateTotal();
                case 4 -> {
                    System.out.println("Goodbye!");
                    running = false;
                }
                default -> System.out.println("Invalid choice, try again.");
            }
        }

        scanner.close();
    }

    //4. Add a transaction
    private static void addTransactions(Scanner scanner) {
        System.out.print("Description: ");
        String description = scanner.nextLine();

        System.out.print("Amount: ");
        double amount = scanner.nextDouble();
        scanner.nextLine();  // consume the new line

        System.out.print("Type (Earnings/ Expenditures): ");
        String type = scanner.nextLine();

        LocalDate date = LocalDate.now();

        Transaction t = new Transaction(amount, description, type,date);
        transactions.add(t);
        System.out.println("¤ Transaction added!");
    }

    // Show all transactions
    private static void showTransactions() {
        if (transactions.isEmpty()){
            System.out.println("No transactions yet.");
        } else {
            System.out.println("\n--- All Transactions ---");
            for (Transaction t : transactions) {
                System.out.println(t);
            }
        }
    }

    //6. Calculate the total balance
    private static void calculateTotal(){
        double total = 0;
        for (Transaction t : transactions) {
            if (t.getType().equalsIgnoreCase("earnings")) {
                total += t.getAmount();
            } else if (t.getType().equalsIgnoreCase("expenditures")) {
                total -= t.getAmount();
            }
        }
            System.out.println("\n Your current balance: " + total + " €");
    }
}

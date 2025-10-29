import java.time.LocalDate;

public class Transaction {
// Define the main data structure for tracking a single transaction (expenditure or revenue).
        private double amount;
        private String description;
        private String type;
        private LocalDate date;

        public Transaction(double amount, String description, String type, LocalDate date){
            this.amount = amount;
            this.description = description;
            this.type = type;
            this.date = date;
        }

    public double getAmount() {
        return amount;
    }

    public String getDescription(){
            return description;
    }

    public String getType(){
            return type;
    }

    public LocalDate getDate(){
            return date;
    }

    public String toString(){

        return String.format("%-12s | %-8.2f | %s", type, amount, description);
    }

}
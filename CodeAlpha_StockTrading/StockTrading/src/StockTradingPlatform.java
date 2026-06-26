import java.util.*;

class Stock {
    private String symbol;
    private String companyName;
    private double price;

    public Stock(String symbol, String companyName, double price) {
        this.symbol = symbol;
        this.companyName = companyName;
        this.price = price;
    }

    public String getSymbol() {
        return symbol;
    }

    public String getCompanyName() {
        return companyName;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }
}

class Transaction {
    private String type;
    private String stockSymbol;
    private int quantity;
    private double totalAmount;

    public Transaction(String type, String stockSymbol, int quantity, double totalAmount) {
        this.type = type;
        this.stockSymbol = stockSymbol;
        this.quantity = quantity;
        this.totalAmount = totalAmount;
    }

    @Override
    public String toString() {
        return type + " | " + stockSymbol +
                " | Qty: " + quantity +
                " | Amount: ₹" + totalAmount;
    }
}

class Portfolio {
    private double balance;
    private HashMap<String, Integer> holdings;
    private ArrayList<Transaction> transactions;

    public Portfolio(double balance) {
        this.balance = balance;
        holdings = new HashMap<>();
        transactions = new ArrayList<>();
    }

    public double getBalance() {
        return balance;
    }

    public void buyStock(Stock stock, int quantity) {
        double cost = stock.getPrice() * quantity;

        if (cost > balance) {
            System.out.println("Insufficient balance!");
            return;
        }

        balance -= cost;

        holdings.put(stock.getSymbol(),
                holdings.getOrDefault(stock.getSymbol(), 0) + quantity);

        transactions.add(new Transaction(
                "BUY",
                stock.getSymbol(),
                quantity,
                cost));

        System.out.println("Stock purchased successfully.");
    }

    public void sellStock(Stock stock, int quantity) {

        int owned = holdings.getOrDefault(stock.getSymbol(), 0);

        if (owned < quantity) {
            System.out.println("Not enough shares available.");
            return;
        }

        double revenue = stock.getPrice() * quantity;
        balance += revenue;

        holdings.put(stock.getSymbol(), owned - quantity);

        transactions.add(new Transaction(
                "SELL",
                stock.getSymbol(),
                quantity,
                revenue));

        System.out.println("Stock sold successfully.");
    }

    public void displayPortfolio(Map<String, Stock> market) {

        System.out.println("\n----- Portfolio -----");
        System.out.println("Cash Balance: ₹" + balance);

        double totalValue = balance;

        for (String symbol : holdings.keySet()) {
            int qty = holdings.get(symbol);

            if (qty > 0) {
                Stock stock = market.get(symbol);
                double value = qty * stock.getPrice();

                System.out.println(symbol +
                        " | Shares: " + qty +
                        " | Value: ₹" + value);

                totalValue += value;
            }
        }

        System.out.println("Total Portfolio Value: ₹" + totalValue);
    }

    public void showTransactions() {
        System.out.println("\n----- Transactions -----");

        if (transactions.isEmpty()) {
            System.out.println("No transactions found.");
            return;
        }

        for (Transaction t : transactions) {
            System.out.println(t);
        }
    }
}

class User {
    private String name;
    private Portfolio portfolio;

    public User(String name, double initialBalance) {
        this.name = name;
        this.portfolio = new Portfolio(initialBalance);
    }

    public Portfolio getPortfolio() {
        return portfolio;
    }

    public String getName() {
        return name;
    }
}

public class StockTradingPlatform {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Map<String, Stock> market = new HashMap<>();

        market.put("TCS", new Stock("TCS", "Tata Consultancy Services", 3800));
        market.put("INFY", new Stock("INFY", "Infosys", 1600));
        market.put("RELI", new Stock("RELI", "Reliance Industries", 2900));

        User user = new User("Vishal", 100000);

        int choice;

        do {
            System.out.println("\n===== STOCK TRADING PLATFORM =====");
            System.out.println("1. View Market Data");
            System.out.println("2. Buy Stock");
            System.out.println("3. Sell Stock");
            System.out.println("4. View Portfolio");
            System.out.println("5. Transaction History");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.println("\nMarket Data");
                    for (Stock s : market.values()) {
                        System.out.println(
                                s.getSymbol() + " - " +
                                        s.getCompanyName() +
                                        " - ₹" + s.getPrice());
                    }
                    break;

                case 2:
                    System.out.print("Enter Stock Symbol: ");
                    String buySymbol = sc.next();

                    if (!market.containsKey(buySymbol)) {
                        System.out.println("Invalid stock.");
                        break;
                    }

                    System.out.print("Quantity: ");
                    int buyQty = sc.nextInt();

                    user.getPortfolio().buyStock(
                            market.get(buySymbol),
                            buyQty);
                    break;

                case 3:
                    System.out.print("Enter Stock Symbol: ");
                    String sellSymbol = sc.next();

                    if (!market.containsKey(sellSymbol)) {
                        System.out.println("Invalid stock.");
                        break;
                    }

                    System.out.print("Quantity: ");
                    int sellQty = sc.nextInt();

                    user.getPortfolio().sellStock(
                            market.get(sellSymbol),
                            sellQty);
                    break;

                case 4:
                    user.getPortfolio().displayPortfolio(market);
                    break;

                case 5:
                    user.getPortfolio().showTransactions();
                    break;

                case 6:
                    System.out.println("Thank you for using the platform.");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }

        } while (choice != 6);

        sc.close();
    }
}
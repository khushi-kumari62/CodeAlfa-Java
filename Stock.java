import java.util.*;
public class Stock {

    static class stock {
        private String symbol;
        private String name;
        private double price;

        public stock(String symbol, String name, double price) {
            this.symbol = symbol;
            this.name = name;
            this.price = price;
        }

        public String getSymbol() {
            return symbol;
        }

        public String getName() {
            return name;
        }

        public double getPrice() {
            return price;
        }

        public void setPrice(double price) {
            if (price > 0) {
                this.price = price;
            }
        }

        public void display() {
            System.out.printf("%-10s %-20s Rs. %.2f%n",
                    symbol, name, price);
        }
    }

    static class Holding {
        private int quantity;
        private double averagePrice;

        public Holding(int quantity, double averagePrice) {
            this.quantity = quantity;
            this.averagePrice = averagePrice;
        }

        public int getQuantity() {
            return quantity;
        }

        public double getAveragePrice() {
            return averagePrice;
        }

        public void buy(int qty, double price) {
            double totalCost =
                    quantity * averagePrice + qty * price;

            quantity += qty;
            averagePrice = totalCost / quantity;
        }

        public void sell(int qty) {
            quantity -= qty;
            if (quantity == 0) {
                averagePrice = 0;
            }
        }
    }

    static class Transaction {
        private String type;
        private String symbol;
        private int quantity;
        private double price;
        private String time;

        public Transaction(String type, String symbol,
                           int quantity, double price) {
            this.type = type;
            this.symbol = symbol;
            this.quantity = quantity;
            this.price = price;
            this.time = new Date().toString();
        }

        public void display() {
            System.out.printf(
                    "%-5s %-8s Qty: %-5d Price: Rs. %-10.2f %s%n",
                    type, symbol, quantity, price, time);
        }
    }

    static class Portfolio {
        private double balance = 100000.0;

        private Map<String, Holding> holdings = new HashMap<>();
        private List<Transaction> transactions = new ArrayList<>();

        public double getBalance() {
            return balance;
        }

        public void buyStock(stock stock, int qty) {
            if (qty <= 0) {
                System.out.println("Quantity must be positive.");
                return;
            }

            double cost = stock.getPrice() * qty;

            if (cost > balance) {
                System.out.println("Insufficient virtual balance!");
                return;
            }

            Holding holding = holdings.get(stock.getSymbol());

            if (holding == null) {
                holdings.put(stock.getSymbol(),
                        new Holding(qty, stock.getPrice()));
            } else {
                holding.buy(qty, stock.getPrice());
            }

            balance -= cost;

            transactions.add(new Transaction(
                    "BUY", stock.getSymbol(), qty, stock.getPrice()));

            System.out.println("Stock purchased successfully!");
        }

        public void sellStock(stock stock, int qty) {
            if (qty <= 0) {
                System.out.println("Quantity must be positive.");
                return;
            }

            Holding holding = holdings.get(stock.getSymbol());

            if (holding == null || holding.getQuantity() < qty) {
                System.out.println("Not enough shares to sell!");
                return;
            }

            double amount = stock.getPrice() * qty;

            holding.sell(qty);
            balance += amount;

            if (holding.getQuantity() == 0) {
                holdings.remove(stock.getSymbol());
            }

            transactions.add(new Transaction(
                    "SELL", stock.getSymbol(), qty, stock.getPrice()));

            System.out.println("Stock sold successfully!");
        }

        public void displayPortfolio(Map<String, stock> market) {
            System.out.println("\n========== YOUR PORTFOLIO ==========");
            System.out.printf("Available Balance: Rs. %.2f%n", balance);

            double totalValue = 0;
            double totalCost = 0;

            if (holdings.isEmpty()) {
                System.out.println("No stocks in portfolio.");
            }

            for (Map.Entry<String, Holding> entry : holdings.entrySet()) {
                String symbol = entry.getKey();
                Holding holding = entry.getValue();
                stock stock = market.get(symbol);

                double currentValue =
                        holding.getQuantity() * stock.getPrice();

                double invested =
                        holding.getQuantity() * holding.getAveragePrice();

                double profitLoss = currentValue - invested;

                totalValue += currentValue;
                totalCost += invested;

                System.out.printf(
                        "%s | Qty: %d | Avg Buy: Rs. %.2f"
                                + " | Current: Rs. %.2f"
                                + " | Value: Rs. %.2f"
                                + " | P/L: Rs. %.2f%n",
                        symbol, holding.getQuantity(),
                        holding.getAveragePrice(), stock.getPrice(),
                        currentValue, profitLoss);
            }

            System.out.printf("Stock Value: Rs. %.2f%n", totalValue);
            System.out.printf("Total Invested: Rs. %.2f%n", totalCost);
            System.out.printf("Unrealized P/L: Rs. %.2f%n",
                    totalValue - totalCost);
            System.out.printf("Total Portfolio Value: Rs. %.2f%n",
                    balance + totalValue);
        }

        public void displayTransactions() {
            System.out.println("\n========== TRANSACTION HISTORY ==========");

            if (transactions.isEmpty()) {
                System.out.println("No transactions yet.");
                return;
            }

            for (Transaction transaction : transactions) {
                transaction.display();
            }
        }
    }




}


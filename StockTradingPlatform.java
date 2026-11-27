import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Random;
import java.util.Scanner;

public class StockTradingPlatform {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Map<String, Stock.stock> market = new LinkedHashMap<>();

        market.put("TCS", new Stock.stock("TCS", "Tata Consultancy", 3500));
        market.put("INFY", new Stock.stock("INFY", "Infosys", 1800));
        market.put("RELIANCE",
                new Stock.stock("RELIANCE", "Reliance Industries", 2500));
        market.put("HDFC", new Stock.stock("HDFC", "HDFC Bank", 1700));
        market.put("WIPRO", new Stock.stock("WIPRO", "Wipro", 500));

        Stock.Portfolio portfolio = new Stock.Portfolio();

        while (true) {
            System.out.println("\n===== STOCK TRADING PLATFORM =====");
            System.out.println("1. View Market Data");
            System.out.println("2. Buy Stock");
            System.out.println("3. Sell Stock");
            System.out.println("4. View Portfolio");
            System.out.println("5. View Transaction History");
            System.out.println("6. Simulate Market Price Change");
            System.out.println("7. Exit");
            System.out.print("Enter your choice: ");

            try {
                int choice = Integer.parseInt(sc.nextLine().trim());

                switch (choice) {
                    case 1:
                        System.out.println("\n--- MARKET DATA ---");
                        System.out.printf("%-10s %-20s %s%n",
                                "Symbol", "Company", "Price");
                        for (Stock.stock stock : market.values()) {
                            stock.display();
                        }
                        break;

                    case 2:
                    case 3:
                        System.out.print("Enter stock symbol: ");
                        String symbol = sc.nextLine()
                                .trim().toUpperCase();

                        Stock.stock stock = market.get(symbol);

                        if (stock == null) {
                            System.out.println("Invalid stock symbol!");
                            break;
                        }

                        System.out.print("Enter quantity: ");
                        int qty = Integer.parseInt(
                                sc.nextLine().trim());

                        if (choice == 2) {
                            portfolio.buyStock(stock, qty);
                        } else {
                            portfolio.sellStock(stock, qty);
                        }
                        break;

                    case 4:
                        portfolio.displayPortfolio(market);
                        break;

                    case 5:
                        portfolio.displayTransactions();
                        break;

                    case 6:
                        Random random = new Random();

                        for (Stock.stock s : market.values()) {
                            double change =
                                    (random.nextDouble() * 0.10) - 0.05;

                            double newPrice =
                                    s.getPrice() * (1 + change);

                            s.setPrice(newPrice);
                        }

                        System.out.println(
                                "Simulated market prices updated!");
                        break;

                    case 7:
                        System.out.println(
                                "Thank you for using the platform!");
                        sc.close();
                        return;

                    default:
                        System.out.println(
                                "Invalid choice. Try again.");
                }

            } catch (NumberFormatException e) {
                System.out.println(
                        "Please enter a valid number.");
            }
        }
    }
}


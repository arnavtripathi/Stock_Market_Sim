
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;

public class StockMarketSim {

    static String[] tickers = {"AAPL", "MSFT", "GOOGL", "SPY"};
    static String[] dates = new String[100];
    static double[][] prices = new double[100][4];
    static int[] sharesOwned = new int[4];

    static int totalDays = 0;
    static int currentDay = 0;
    static double cashBalance = 10000.00;

    public static void main(String[] args) {
        IO.println("Stock Market Time Machine");
        IO.println("Starting balance: $10,000.00");

        if (!loadStockData()) {
            return;
        }

        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        while (running) {
            IO.println();
            IO.println("===== STOCK MARKET TIME MACHINE =====");
            IO.println("Current Date: " + dates[currentDay]);
            IO.println("Cash: $" + String.format("%.2f", cashBalance));
            IO.println();
            IO.println("1. View Current Stock Prices");
            IO.println("2. Buy Stock");
            IO.println("3. Sell Stock");
            IO.println("4. Advance to Next Trading Day");
            IO.println("5. View Portfolio");
            IO.println("6. End Simulation");
            IO.print("Enter your choice: ");

            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    viewPrices();
                    break;
                case "2":
                    buyStock(scanner);
                    break;
                case "3":
                    sellStock(scanner);
                    break;
                case "4":
                    advanceDay();
                    break;
                case "5":
                    viewPortfolio();
                    break;
                case "6":
                    viewPortfolio();
                    compareBenchmark();
                    IO.println("Simulation ended.");
                    running = false;
                    break;
                default:
                    IO.println("Invalid option. Choose 1-6.");
            }
        }

        scanner.close();
    }

    public static boolean loadStockData() {
        try (BufferedReader reader =
                new BufferedReader(new FileReader("src/data/stocks.csv"))) {

            reader.readLine();
            String line;

            while ((line = reader.readLine()) != null
                    && totalDays < dates.length) {

                String[] values = line.split(",");

                if (values.length != 5) {
                    IO.println("Invalid CSV row.");
                    return false;
                }

                dates[totalDays] = values[0];

                for (int i = 0; i < 4; i++) {
                    prices[totalDays][i] =
                            Double.parseDouble(values[i + 1]);
                }

                totalDays++;
            }

            if (totalDays == 0) {
                IO.println("No stock data found.");
                return false;
            }

            return true;

        } catch (IOException | NumberFormatException e) {
            IO.println("Error loading stock data: " + e.getMessage());
            return false;
        }
    }

    public static void viewPrices() {
        IO.println();
        IO.println("Stock prices for " + dates[currentDay]);

        for (int i = 0; i < tickers.length; i++) {
            IO.println(tickers[i] + ": $" +
                    String.format("%.2f", prices[currentDay][i]));
        }
    }

    public static void buyStock(Scanner scanner) {
        viewPrices();

        IO.print("Enter stock ticker: ");
        String ticker = scanner.nextLine().trim().toUpperCase();

        int stockIndex = -1;

        for (int i = 0; i < tickers.length; i++) {
            if (tickers[i].equals(ticker)) {
                stockIndex = i;
                break;
            }
        }

        if (stockIndex == -1) {
            IO.println("Invalid stock ticker.");
            return;
        }

        IO.print("Enter number of shares: ");

        int amount;

        try {
            amount = Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            IO.println("Please enter a valid whole number.");
            return;
        }

        if (amount <= 0) {
            IO.println("You must buy at least one share.");
            return;
        }

        double price = prices[currentDay][stockIndex];
        double totalCost = price * amount;

        if (totalCost > cashBalance) {
            IO.println("Not enough money to buy these shares.");
            return;
        }

        cashBalance -= totalCost;
        sharesOwned[stockIndex] += amount;

        IO.println("Purchase successful!");
        IO.println("Bought " + amount + " shares of " + ticker);
        IO.println("Total cost: $" + String.format("%.2f", totalCost));
        IO.println("Remaining cash: $" +
                String.format("%.2f", cashBalance));
    }


public static void sellStock(Scanner scanner) {
    viewPrices();

    IO.print("Enter stock ticker to sell: ");
    String ticker = scanner.nextLine().trim().toUpperCase();

    int stockIndex = -1;

    for (int i = 0; i < tickers.length; i++) {
        if (tickers[i].equals(ticker)) {
            stockIndex = i;
            break;
        }
    }

    if (stockIndex == -1) {
        IO.println("Invalid stock ticker.");
        return;
    }

    IO.print("Enter number of shares to sell: ");

    int amount;

    try {
        amount = Integer.parseInt(scanner.nextLine().trim());
    } catch (NumberFormatException e) {
        IO.println("Please enter a valid whole number.");
        return;
    }

    if (amount <= 0) {
        IO.println("You must sell at least one share.");
        return;
    }

    if (amount > sharesOwned[stockIndex]) {
        IO.println("You do not own enough shares.");
        return;
    }

    double price = prices[currentDay][stockIndex];
    double totalSale = price * amount;

    cashBalance += totalSale;
    sharesOwned[stockIndex] -= amount;

    IO.println("Sale successful!");
    IO.println("Sold " + amount + " shares of " + ticker);
    IO.println("Total received: $" +
            String.format("%.2f", totalSale));
    IO.println("Cash balance: $" +
            String.format("%.2f", cashBalance));
}


public static void advanceDay() {
    if (currentDay < totalDays - 1) {
        currentDay++;

        IO.println("Advanced to the next trading day.");
        IO.println("Current date: " + dates[currentDay]);

        viewPrices();
    } else {
        IO.println("You have reached the last available trading day.");
    }
}


public static void viewPortfolio() {
    IO.println();
    IO.println("===== YOUR PORTFOLIO =====");
    IO.println("Date: " + dates[currentDay]);
    IO.println("Available cash: $" +
            String.format("%.2f", cashBalance));

    double investmentsValue = 0;

    for (int i = 0; i < tickers.length; i++) {
        if (sharesOwned[i] > 0) {
            double stockValue =
                    sharesOwned[i] * prices[currentDay][i];

            investmentsValue += stockValue;

            IO.println(tickers[i] + ": " + sharesOwned[i] +
                    " shares | Value: $" +
                    String.format("%.2f", stockValue));
        }
    }

    double totalValue = cashBalance + investmentsValue;
    double profit = totalValue - 10000.00;
    double returnPercent = (profit / 10000.00) * 100;

    IO.println("----------------------------");
    IO.println("Total investment value: $" +
            String.format("%.2f", investmentsValue));
    IO.println("Total portfolio value: $" +
            String.format("%.2f", totalValue));
    IO.println("Profit/Loss: $" +
            String.format("%.2f", profit));
    IO.println("Total return: " +
            String.format("%.2f", returnPercent) + "%");
}


public static void compareBenchmark() {
    // SPY is the fourth stock in CSV (index 3).
    // Compare buying and holding SPY with our portfolio.
    int spyIndex = 3;

    double startingSpyPrice = prices[0][spyIndex];
    double currentSpyPrice = prices[currentDay][spyIndex];

    double benchmarkReturn =
            ((currentSpyPrice - startingSpyPrice)
                    / startingSpyPrice) * 100;

    // Calculate the current value of all owned shares.
    double portfolioValue = cashBalance;

    for (int i = 0; i < tickers.length; i++) {
        portfolioValue +=
                sharesOwned[i] * prices[currentDay][i];
    }

    double portfolioReturn =
            ((portfolioValue - 10000.00) / 10000.00) * 100;

    double difference = portfolioReturn - benchmarkReturn;

    IO.println();
    IO.println("===== MARKET COMPARISON =====");

    IO.println("Your portfolio return: " +
            String.format("%.2f", portfolioReturn) + "%");

    IO.println("S&P 500 (SPY) return: " +
            String.format("%.2f", benchmarkReturn) + "%");

    if (difference > 0) {
        IO.println("You outperformed the benchmark by " +
                String.format("%.2f", difference) +
                " percentage points.");
    } else if (difference < 0) {
        IO.println("You underperformed the benchmark by " +
                String.format("%.2f", -difference) +
                " percentage points.");
    } else {
        IO.println("Your portfolio matched the benchmark.");
    }
}


}
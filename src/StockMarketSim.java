import java.util.Scanner;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class StockMarketSim {

    
public static void main(String[] args) {
    IO.println("Stock Market Time Machine");
    IO.println("Starting balance: $10,000.00");

    Scanner scanner = new Scanner(System.in);
    boolean running = true;

    while (running) {
        IO.println();
        IO.println("===== STOCK MARKET TIME MACHINE =====");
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
                loadStockData();
                break;
            case "2":
                IO.println("Buy stock feature coming next.");
                break;
            case "3":
                IO.println("Sell stock feature coming next.");
                break;
            case "4":
                IO.println("Next trading day feature coming next.");
                break;
            case "5":
                IO.println("Portfolio feature coming next.");
                break;
            case "6":
                IO.println("Simulation ended.");
                running = false;
                break;
            default:
                IO.println("Invalid option. Please select 1-6.");
        }
    }

    scanner.close();
}


    public static void loadStockData() {
        try (BufferedReader reader =
                new BufferedReader(new FileReader("src/data/stocks.csv"))) {

            String line = reader.readLine(); // Skip the CSV header

            while ((line = reader.readLine()) != null) {
                String[] values = line.split(",");

                IO.println("Date: " + values[0]);
                IO.println("AAPL: $" + values[1]);
                IO.println("MSFT: $" + values[2]);
                IO.println("GOOGL: $" + values[3]);
                IO.println("SPY: $" + values[4]);
                IO.println("----------------------");
            }

        } catch (IOException e) {
            IO.println("Error loading stock data: " + e.getMessage());
        }
    }
}

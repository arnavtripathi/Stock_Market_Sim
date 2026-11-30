
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class StockMarketSim {

    public static void main(String[] args) {
        IO.println("Stock Market Time Machine");
        IO.println("Starting balance: $10,000.00");
        IO.println();

        loadStockData();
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

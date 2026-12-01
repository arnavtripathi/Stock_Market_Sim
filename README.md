
# Stock Market Time Machine

A Java-based stock market simulator that lets users practice investing with $10,000 in virtual money using real historical stock prices.

## The Problem

Beginner investors often struggle to understand how their investment decisions affect their financial returns. I wanted to create a program that allows people to experience different market conditions and practice buying and selling stocks without risking real money or knowing future stock prices.

## How It Works

The program starts with $10,000 in virtual cash and loads historical stock prices for Apple (AAPL), Microsoft (MSFT), Alphabet (GOOGL), and SPY from a CSV file.

Users can:
- View stock prices for the current simulated trading day.
- Buy and sell shares using virtual money.
- Advance through historical trading days without seeing future prices.
- View their cash balance, shares owned, portfolio value, and investment returns.
- Compare their performance against SPY, an ETF tracking the S&P 500, when ending the simulation.

### System Diagram

![Stock Market Time Machine System Diagram](System%20Diagram.drawio.png)

## Tech Stack

- **Programming Language:** Java (JDK 25)
- **Libraries:** Scanner, BufferedReader, FileReader
- **Data Storage:** CSV files
- **Development Tools:** Visual Studio Code and GitHub
- **Historical Data Source:** Yahoo Finance via yfinance
- **Interface:** Command-line menu

## Setup and Installation

1. Install Java JDK 25.
2. Clone this repository:

   ```bash
   git clone https://github.com/arnavtripathi/Stock_Market_Sim.git
   ```

3. Open a terminal inside the `Stock_Market_Sim` folder.
4. Run the program:

   ```bash
   java src/StockMarketSim.java
   ```

The CSV dataset is included in the repository, so an internet connection or Python installation is not needed to run the simulator.

## Usage

The program displays six options:

1. View Current Stock Prices
2. Buy Stock
3. Sell Stock
4. Advance to Next Trading Day
5. View Portfolio
6. End Simulation

### Example

After starting with $10,000, the user can select option 2, enter `AAPL`, and purchase 10 shares if sufficient cash is available.

The program calculates the purchase cost, subtracts it from the cash balance, and updates the number of shares owned.

Selecting option 4 advances to the next historical trading day. Selecting option 5 displays the current portfolio value and investment returns.

Selecting option 6 ends the simulation and compares the user's returns with SPY's returns over the same period.

## Stock Data

This project uses historical daily closing prices for Apple, Microsoft, Alphabet, and SPY from Yahoo Finance, downloaded using the yfinance Python library.

The dataset covers January through April 2024 and is stored in `src/data/stocks.csv`.

The simulator uses historical closing prices for educational purposes. It does not account for transaction fees, dividends, or taxes. The SPY benchmark uses price returns rather than total returns.

## Roadmap

- Completed - Set up Java project and GitHub repository
- Completed - Load historical stock prices from CSV files
- Completed - Create interactive trading menu
- Completed - Implement stock buying and selling
- Completed - Add historical trading-day progression
- Completed - Calculate portfolio value and returns
- Completed - Compare performance against SPY
- Future Pending - Add stock price graphs
- Future Pending - Allow users to save and resume simulations
- Future Pending - Support additional stocks

## Demo

Video walkthrough: https://app.screencastify.com/watch/WPjwRvLQy94h02khsB8g

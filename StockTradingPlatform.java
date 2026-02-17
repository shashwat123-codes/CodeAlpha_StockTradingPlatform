import java.util.HashMap;
import java.util.Scanner;

class Stock {
    String name;
    double price;

    Stock(String name, double price) {
        this.name = name;
        this.price = price;
    }
}

class User {
    double balance = 10000;
    HashMap<String, Integer> portfolio = new HashMap<>();

    void buyStock(Stock stock, int quantity) {
        double cost = stock.price * quantity;

        if (cost <= balance) {
            balance -= cost;
            portfolio.put(stock.name,
                    portfolio.getOrDefault(stock.name, 0) + quantity);
            System.out.println("Stock bought successfully!");
        } else {
            System.out.println("Insufficient balance!");
        }
    }

    void sellStock(Stock stock, int quantity) {
        int owned = portfolio.getOrDefault(stock.name, 0);

        if (owned >= quantity) {
            balance += stock.price * quantity;
            portfolio.put(stock.name, owned - quantity);
            System.out.println("Stock sold successfully!");
        } else {
            System.out.println("Not enough stocks to sell!");
        }
    }

    void showPortfolio() {
        System.out.println("\n----- Portfolio -----");
        System.out.println("Balance: " + balance);
        System.out.println("Stocks Owned: " + portfolio);
    }
}

public class StockTradingPlatform {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Stock tata = new Stock("TATA", 1000);
        Stock reliance = new Stock("RELIANCE", 2500);

        User user = new User();

        while (true) {
            System.out.println("\n1. Buy TATA");
            System.out.println("2. Buy RELIANCE");
            System.out.println("3. Sell TATA");
            System.out.println("4. Sell RELIANCE");
            System.out.println("5. View Portfolio");
            System.out.println("6. Exit");

            System.out.print("Choose option: ");
            int choice = sc.nextInt();

            if (choice == 1) {
                System.out.print("Quantity: ");
                int q = sc.nextInt();
                user.buyStock(tata, q);
            } else if (choice == 2) {
                System.out.print("Quantity: ");
                int q = sc.nextInt();
                user.buyStock(reliance, q);
            } else if (choice == 3) {
                System.out.print("Quantity: ");
                int q = sc.nextInt();
                user.sellStock(tata, q);
            } else if (choice == 4) {
                System.out.print("Quantity: ");
                int q = sc.nextInt();
                user.sellStock(reliance, q);
            } else if (choice == 5) {
                user.showPortfolio();
            } else if (choice == 6) {
                break;
            } else {
                System.out.println("Invalid option!");
            }
        }

        sc.close();
    }
}
import java.util.Scanner;

// Main class
public class StockTradingPlatform {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Initial balance
        double balance = 10000;

        // Stocks
        Stock stock1 = new Stock("TCS", 3500);
        Stock stock2 = new Stock("INFOSYS", 1500);
        Stock stock3 = new Stock("WIPRO", 450);

        int tcsQty = 0;
        int infosysQty = 0;
        int wiproQty = 0;

        int choice;

        do {

            System.out.println("\n===== STOCK TRADING PLATFORM =====");
            System.out.println("1. View Stocks");
            System.out.println("2. Buy Stocks");
            System.out.println("3. Sell Stocks");
            System.out.println("4. View Portfolio");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:

                    System.out.println("\nAvailable Stocks:");
                    System.out.println(stock1.stockName + " : Rs." + stock1.stockPrice);
                    System.out.println(stock2.stockName + " : Rs." + stock2.stockPrice);
                    System.out.println(stock3.stockName + " : Rs." + stock3.stockPrice);

                    break;

                case 2:

                    System.out.println("\nSelect Stock to Buy:");
                    System.out.println("1. TCS");
                    System.out.println("2. INFOSYS");
                    System.out.println("3. WIPRO");

                    int buyChoice = sc.nextInt();

                    System.out.print("Enter Quantity: ");
                    int buyQty = sc.nextInt();

                    double totalBuy = 0;

                    if (buyChoice == 1) {

                        totalBuy = buyQty * stock1.stockPrice;

                        if (balance >= totalBuy) {
                            balance = balance - totalBuy;
                            tcsQty = tcsQty + buyQty;

                            System.out.println("TCS Bought Successfully!");
                        } else {
                            System.out.println("Insufficient Balance!");
                        }

                    } else if (buyChoice == 2) {

                        totalBuy = buyQty * stock2.stockPrice;

                        if (balance >= totalBuy) {
                            balance = balance - totalBuy;
                            infosysQty = infosysQty + buyQty;

                            System.out.println("INFOSYS Bought Successfully!");
                        } else {
                            System.out.println("Insufficient Balance!");
                        }

                    } else if (buyChoice == 3) {

                        totalBuy = buyQty * stock3.stockPrice;

                        if (balance >= totalBuy) {
                            balance = balance - totalBuy;
                            wiproQty = wiproQty + buyQty;

                            System.out.println("WIPRO Bought Successfully!");
                        } else {
                            System.out.println("Insufficient Balance!");
                        }

                    } else {

                        System.out.println("Invalid Choice!");
                    }

                    break;

                case 3:

                    System.out.println("\nSelect Stock to Sell:");
                    System.out.println("1. TCS");
                    System.out.println("2. INFOSYS");
                    System.out.println("3. WIPRO");

                    int sellChoice = sc.nextInt();

                    System.out.print("Enter Quantity: ");
                    int sellQty = sc.nextInt();

                    if (sellChoice == 1) {

                        if (tcsQty >= sellQty) {

                            tcsQty = tcsQty - sellQty;
                            balance = balance + (sellQty * stock1.stockPrice);

                            System.out.println("TCS Sold Successfully!");

                        } else {

                            System.out.println("Not Enough TCS Shares!");
                        }

                    } else if (sellChoice == 2) {

                        if (infosysQty >= sellQty) {

                            infosysQty = infosysQty - sellQty;
                            balance = balance + (sellQty * stock2.stockPrice);

                            System.out.println("INFOSYS Sold Successfully!");

                        } else {

                            System.out.println("Not Enough INFOSYS Shares!");
                        }

                    } else if (sellChoice == 3) {

                        if (wiproQty >= sellQty) {

                            wiproQty = wiproQty - sellQty;
                            balance = balance + (sellQty * stock3.stockPrice);

                            System.out.println("WIPRO Sold Successfully!");

                        } else {

                            System.out.println("Not Enough WIPRO Shares!");
                        }

                    } else {

                        System.out.println("Invalid Choice!");
                    }

                    break;

                case 4:

                    System.out.println("\n===== PORTFOLIO =====");
                    System.out.println("Balance : Rs." + balance);

                    System.out.println("TCS Shares     : " + tcsQty);
                    System.out.println("INFOSYS Shares : " + infosysQty);
                    System.out.println("WIPRO Shares   : " + wiproQty);

                    break;

                case 5:

                    System.out.println("Program Closed.");
                    break;

                default:

                    System.out.println("Invalid Choice!");
            }

        } while (choice != 5);

        sc.close();
    }
}

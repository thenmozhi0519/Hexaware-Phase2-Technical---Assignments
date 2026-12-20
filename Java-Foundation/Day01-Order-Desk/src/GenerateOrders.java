import java.io.*;
import java.util.Random;

// 50,000 fake orders create pannum (orders.csv)
public class GenerateOrders {
    public static void main(String[] args) throws Exception {
        PrintWriter pw = new PrintWriter("orders.csv");
        Random rand = new Random(42);

        pw.println("orderId,customerId,amount,createdAt");

        int customerId = 0, amount = 0, hour = 0, minute = 0;

        for (int i = 1; i <= 50000; i++) {
            // Every 1000th order-a previous order-oda copy pannrom (duplicate demo-kku)
            if (i % 1000 != 0) {
                customerId = 1000 + rand.nextInt(5000);
                amount = 100 + rand.nextInt(9900);
                hour = rand.nextInt(24);
                minute = rand.nextInt(60);
            }
            pw.println(i + "," + customerId + "," + amount + ",2026-12-14 " + hour + ":" + minute);
        }

        pw.close();
        System.out.println("orders.csv created with 50000 orders");
    }
}

import java.util.HashSet;

// Task 3: Duplicate orders (same customerId + amount + same minute) - HashSet use panni
public class Task3 {
    public static void main(String[] args) throws Exception {
        Order[] orders = Order.loadAll("orders.csv");

        HashSet<String> seen = new HashSet<String>();
        int duplicateCount = 0;

        for (int i = 0; i < orders.length; i++) {
            // Moonu fields-um serthu oru key
            String key = orders[i].customerId + "|" + orders[i].amount + "|" + orders[i].createdAt;

            // add() false return pannina, antha key already irukku = duplicate
            if (seen.add(key) == false) {
                duplicateCount++;
                if (duplicateCount <= 5) {
                    System.out.println("Duplicate found: order " + orders[i].id
                            + " (customer " + orders[i].customerId
                            + ", amount " + orders[i].amount
                            + ", time " + orders[i].createdAt + ")");
                }
            }
        }

        System.out.println("Total orders checked : " + orders.length);
        System.out.println("Total duplicates     : " + duplicateCount);
    }
}

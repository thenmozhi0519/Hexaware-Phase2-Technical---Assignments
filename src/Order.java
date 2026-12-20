import java.io.*;

// Oru order-oda details
public class Order {
    int id;
    int customerId;
    int amount;
    String createdAt;

    Order(int id, int customerId, int amount, String createdAt) {
        this.id = id;
        this.customerId = customerId;
        this.amount = amount;
        this.createdAt = createdAt;
    }

    // orders.csv-la irundhu ella orders-um array-la load pannum
    static Order[] loadAll(String fileName) throws Exception {
        Order[] orders = new Order[50000];
        BufferedReader br = new BufferedReader(new FileReader(fileName));
        br.readLine();                       // header line skip

        int i = 0;
        String line = br.readLine();
        while (line != null) {
            String[] p = line.split(",");    // comma-va vechi pirikkirom
            orders[i] = new Order(Integer.parseInt(p[0]),
                                  Integer.parseInt(p[1]),
                                  Integer.parseInt(p[2]),
                                  p[3]);
            i++;
            line = br.readLine();
        }
        br.close();
        return orders;
    }
}

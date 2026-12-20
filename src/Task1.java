// Task 1: Linear search vs Binary search (50,000 orders)
public class Task1 {

    // Linear search:O(n)
    static int linearSearch(Order[] orders, int target) {
        for (int i = 0; i < orders.length; i++) {
            if (orders[i].id == target) {
                return i;
            }
        }
        return -1;
    }

    // Binary search:  O(log n)
    static int binarySearch(Order[] orders, int target) {
        int low = 0;
        int high = orders.length - 1;

        while (low <= high) {
            int mid = (low + high) / 2;

            if (orders[mid].id == target) {
                return mid;
            } else if (orders[mid].id < target) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return -1;
    }

    public static void main(String[] args) throws Exception {
        Order[] orders = Order.loadAll("orders.csv");

        System.out.println("Total orders: " + orders.length);

        long start = System.nanoTime();
        for (int t = 50; t <= 50000; t += 50) {
            linearSearch(orders, t);
        }
        long linearTime = System.nanoTime() - start;

        start = System.nanoTime();
        for (int t = 50; t <= 50000; t += 50) {
            binarySearch(orders, t);
        }
        long binaryTime = System.nanoTime() - start;

        System.out.println("Linear search for 1000 orders : " + linearTime / 1000000.0 + " ms");
        System.out.println("Binary search for 1000 orders : " + binaryTime / 1000000.0 + " ms");

        int index = binarySearch(orders, 25000);
        System.out.println("Order 25000 found: customer " + orders[index].customerId
                + ", amount " + orders[index].amount);
    }
}

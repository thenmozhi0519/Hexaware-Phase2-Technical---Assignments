import java.util.Arrays;

// Task 2: Bubble sort O(n^2) vs Merge sort O(n log n) - amount descending
public class Task2 {

    // Bubble sort: pakkathula irukkura rendu-a compare panni, chinna amount-a right-ku thalluvom
    static void bubbleSort(Order[] a) {
        int n = a.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - 1 - i; j++) {
                if (a[j].amount < a[j + 1].amount) {     // descending
                    Order temp = a[j];
                    a[j] = a[j + 1];
                    a[j + 1] = temp;
                }
            }
        }
    }

    // Merge sort: array-a rendu paathiya pirichi, sort panni, appuram merge pannum
    static void mergeSort(Order[] a, int left, int right) {
        if (left >= right) {
            return;
        }
        int mid = (left + right) / 2;
        mergeSort(a, left, mid);
        mergeSort(a, mid + 1, right);
        merge(a, left, mid, right);
    }

    static void merge(Order[] a, int left, int mid, int right) {
        Order[] temp = new Order[right - left + 1];
        int i = left;
        int j = mid + 1;
        int k = 0;

        while (i <= mid && j <= right) {
            if (a[i].amount >= a[j].amount) {            // descending
                temp[k] = a[i];
                i++;
            } else {
                temp[k] = a[j];
                j++;
            }
            k++;
        }
        while (i <= mid) {
            temp[k] = a[i];
            i++;
            k++;
        }
        while (j <= right) {
            temp[k] = a[j];
            j++;
            k++;
        }
        for (int x = 0; x < temp.length; x++) {
            a[left + x] = temp[x];
        }
    }

    public static void main(String[] args) throws Exception {

        // ---------- Part A: first 3 passes trace (paper-la ezhuthi paakka) ----------
        int[] demo = {40, 15, 90, 25, 60, 10};
        System.out.println("Bubble sort trace (descending) on small array");
        System.out.println("Start  : " + Arrays.toString(demo));
        for (int pass = 1; pass <= 3; pass++) {
            for (int j = 0; j < demo.length - pass; j++) {
                if (demo[j] < demo[j + 1]) {
                    int temp = demo[j];
                    demo[j] = demo[j + 1];
                    demo[j + 1] = temp;
                }
            }
            System.out.println("Pass " + pass + " : " + Arrays.toString(demo));
        }
        System.out.println();

        // ---------- Part B: 10,000 orders-la time compare ----------
        Order[] all = Order.loadAll("orders.csv");

        Order[] forBubble = new Order[10000];
        Order[] forMerge = new Order[10000];
        int[] amounts = new int[10000];
        for (int i = 0; i < 10000; i++) {
            forBubble[i] = all[i];
            forMerge[i] = all[i];
            amounts[i] = all[i].amount;
        }

        long start = System.nanoTime();
        bubbleSort(forBubble);
        long bubbleTime = System.nanoTime() - start;

        start = System.nanoTime();
        mergeSort(forMerge, 0, forMerge.length - 1);
        long mergeTime = System.nanoTime() - start;

        start = System.nanoTime();
        Arrays.sort(amounts);                 // Java built-in sort
        long builtInTime = System.nanoTime() - start;

        System.out.println("Sorting 10,000 orders by amount");
        System.out.println("Bubble sort   O(n^2)     : " + bubbleTime / 1000000.0 + " ms");
        System.out.println("Merge sort    O(n log n) : " + mergeTime / 1000000.0 + " ms");
        System.out.println("Built-in sort            : " + builtInTime / 1000000.0 + " ms");
        System.out.println();

        System.out.println("Top 5 orders by amount (merge sort result):");
        for (int i = 0; i < 5; i++) {
            System.out.println("Order " + forMerge[i].id + "  amount " + forMerge[i].amount);
        }
    }
}

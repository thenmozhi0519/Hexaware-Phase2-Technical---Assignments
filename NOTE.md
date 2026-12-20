# Day 1 - Retail Order Desk (Set 1) - Complexity and Data Structure Note

Dataset: orders.csv (50,000 orders: orderId, customerId, amount, createdAt), generated using GenerateOrders.java.

| Task | Technique / Data structure | Time | Space | Why chosen |
|---|---|---|---|---|
| 1. Find order by ID | Linear search vs Binary search (on array sorted by orderId) | Linear O(n), Binary O(log n) | O(1) | Binary search halves the data every step (about 16 steps for 50,000 vs up to 50,000 for linear). It needs sorted data, and sorting once is worth it when many searches happen. |
| 2. Rank orders by amount | Bubble sort vs Merge sort (array of Order objects) | Bubble O(n^2), Merge O(n log n) | Bubble O(1), Merge O(n) | Merge sort is much faster on large data and stable. Bubble sort is simple but slow. Built-in sort is still the best choice in real projects (tuned and well tested). |
| 3. Duplicate orders | HashSet of key "customerId|amount|minute" | O(n) | O(n) | HashSet add/lookup is O(1) on average, so one pass is enough. Comparing every pair would be O(n^2). |
| 4. Undo and dispatch line | Own Stack (LIFO) and own Queue (FIFO), array based | push/pop/enqueue/dequeue O(1) | O(n) | Undo needs the last edit first (Stack). Dispatch must be first come first served (Queue). Own versions were compared with built-in Stack and Queue (LinkedList). |
| 5. Minimum coins for refund | Greedy vs Dynamic Programming | Greedy O(k), DP O(amount x k) | Greedy O(1), DP O(amount) | Greedy is fast and correct for normal denominations (500,200,100,...). It fails for {4,3,1} with amount 6 (greedy 4+1+1 = 3 coins, best 3+3 = 2 coins). DP tries all options and always gives the minimum. (k = number of denominations) |

## Observed timings (from my run)

Replace these with the numbers from your own console output (they change on every machine).

- Task 1: Linear search for 1000 orders = 465.4866 ms , Binary search for 1000 orders =  1.6733  ms
- Task 2: Bubble = 126.106481 ms , Merge = 15.251762 ms , Built-in = 9.933329 ms
 (10,000 orders)
- Task 4: MyStack = 12.6193 ms vs Built-in Stack = 31.294 ms, MyQueue = 11.0438 ms vs Built-in Queue =  20.0918 ms

## What I learned

- Choosing the right data structure changes performance more than writing clever code.
- Big-O is not only theory. It showed up clearly in the timings above.
- Greedy is fast but not always correct. DP is slower but guarantees the best answer.
